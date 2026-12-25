package com.google.firebase.installations;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class b {
    private final FileChannel a;
    private final FileLock b;

    /* JADX WARN: Code duplicated, block: B:34:0x0046 */
    /* JADX WARN: Code duplicated, block: B:36:0x003f */
    static b a(Context context, String str) {
        Throwable e8;
        FileChannel channel;
        FileLock fileLockLock;
        try {
            channel = new RandomAccessFile(new File(context.getFilesDir(), str), "rw").getChannel();
            try {
                fileLockLock = channel.lock();
                try {
                    return new b(channel, fileLockLock);
                } catch (IOException e9) {
                    e8 = e9;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e8);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                } catch (Error e10) {
                    e8 = e10;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e8);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused3) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused4) {
                        }
                    }
                    return null;
                } catch (OverlappingFileLockException e11) {
                    e8 = e11;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e8);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused5) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused6) {
                        }
                    }
                    return null;
                }
            } catch (IOException | Error | OverlappingFileLockException e12) {
                e8 = e12;
                fileLockLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e13) {
            e8 = e13;
            channel = null;
            fileLockLock = null;
        }
    }

    void b() {
        try {
            this.b.release();
            this.a.close();
        } catch (IOException e8) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e8);
        }
    }

    private b(FileChannel fileChannel, FileLock fileLock) {
        this.a = fileChannel;
        this.b = fileLock;
    }
}
