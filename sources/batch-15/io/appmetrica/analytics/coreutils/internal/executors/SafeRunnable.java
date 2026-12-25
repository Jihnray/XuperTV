package io.appmetrica.analytics.coreutils.internal.executors;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class SafeRunnable implements Runnable {
    public abstract void runSafety();

    @Override // java.lang.Runnable
    public void run() {
        try {
            runSafety();
        } catch (Throwable unused) {
        }
    }
}
