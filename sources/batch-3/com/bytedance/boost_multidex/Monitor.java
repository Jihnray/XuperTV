package com.bytedance.boost_multidex;

import android.os.Looper;
import android.os.MessageQueue;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Monitor {
    private static final boolean enableLog = true;
    private static Monitor sMonitor;
    private ScheduledExecutorService mExecutor = Executors.newScheduledThreadPool(1);
    private String mProcessName;

    static Monitor get() {
        return sMonitor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ScheduledExecutorService getExecutor() {
        return this.mExecutor;
    }

    static void init(Monitor monitor) {
        if (monitor == null) {
            monitor = new Monitor();
        }
        sMonitor = monitor;
    }

    protected void doAfterInstall(final Runnable runnable) {
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.boost_multidex.Monitor.1
            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                Monitor.this.getExecutor().schedule(runnable, 5000L, TimeUnit.MILLISECONDS);
                return false;
            }
        });
    }

    protected void doBeforeHandleOpt() {
        try {
            Thread.sleep(10000L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    String getProcessName() {
        return this.mProcessName;
    }

    protected boolean isEnableNativeCheckSum() {
        return enableLog;
    }

    protected void loadLibrary(String str) {
        System.loadLibrary(str);
    }

    protected void logDebug(String str) {
        Log.d(Constants.TAG, str);
    }

    protected void logError(String str) {
        Log.println(6, Constants.TAG, str);
    }

    protected void logErrorAfterInstall(String str, Throwable th) {
        Log.e(Constants.TAG, str, th);
    }

    protected void logInfo(String str) {
        Log.i(Constants.TAG, str);
    }

    protected void logWarning(String str) {
        Log.w(Constants.TAG, str);
    }

    protected void reportAfterInstall(long j, long j3, long j4, String str) {
        Log.println(4, Constants.TAG, "Cost time: " + j + ", free space: " + j3 + ", reduced space: " + j4 + ", holder: " + str);
    }

    public Monitor setExecutor(ScheduledExecutorService scheduledExecutorService) {
        this.mExecutor = scheduledExecutorService;
        return this;
    }

    public Monitor setProcessName(String str) {
        this.mProcessName = str;
        return this;
    }

    protected void logError(String str, Throwable th) {
        Log.e(Constants.TAG, str, th);
    }

    protected void logWarning(String str, Throwable th) {
        Log.w(Constants.TAG, str, th);
    }
}
