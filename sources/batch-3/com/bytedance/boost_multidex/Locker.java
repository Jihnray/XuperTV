package com.bytedance.boost_multidex;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class Locker {
    private FileLock cacheLock;
    private FileChannel lockChannel;
    private File lockFile;
    private RandomAccessFile lockRaf;

    Locker(File file) {
        this.lockFile = file;
    }

    void close() {
        FileLock fileLock = this.cacheLock;
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (IOException unused) {
            }
        }
        Monitor.get().logInfo("Released lock " + this.lockFile.getPath());
        Utility.closeQuietly(this.lockChannel);
        Utility.closeQuietly(this.lockRaf);
    }

    void lock() throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.lockFile, "rw");
        this.lockRaf = randomAccessFile;
        try {
            this.lockChannel = randomAccessFile.getChannel();
            try {
                Monitor.get().logInfo("Blocking on lock " + this.lockFile.getPath());
                this.cacheLock = this.lockChannel.lock();
                Monitor.get().logInfo("Acquired on lock " + this.lockFile.getPath());
            } catch (IOException e) {
                Utility.closeQuietly(this.lockChannel);
                throw e;
            }
        } catch (IOException e2) {
            Utility.closeQuietly(this.lockRaf);
            throw e2;
        }
    }

    boolean test() {
        Monitor monitor;
        StringBuilder sb;
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.lockFile, "rw");
        this.lockRaf = randomAccessFile;
        this.lockChannel = randomAccessFile.getChannel();
        boolean z = false;
        try {
            try {
                Monitor.get().logInfo("Blocking on lock " + this.lockFile.getPath());
                FileLock fileLockTryLock = this.lockChannel.tryLock();
                this.cacheLock = fileLockTryLock;
                z = fileLockTryLock != null;
                monitor = Monitor.get();
                sb = new StringBuilder();
            } catch (IOException unused) {
                Monitor.get().logInfo("Aborting on lock " + this.lockFile.getPath());
                monitor = Monitor.get();
                sb = new StringBuilder();
            }
            sb.append("Acquired on lock ");
            sb.append(this.lockFile.getPath());
            monitor.logInfo(sb.toString());
            return z;
        } catch (Throwable th) {
            Monitor.get().logInfo("Acquired on lock " + this.lockFile.getPath());
            throw th;
        }
    }
}
