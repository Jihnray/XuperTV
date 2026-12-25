package io.appmetrica.analytics.impl;

import android.os.HandlerThread;
import io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class db extends HandlerThread implements IInterruptionSafeThread {
    public volatile boolean a;

    public final synchronized boolean isRunning() {
        return this.a;
    }

    public final synchronized void stopRunning() {
        this.a = false;
        interrupt();
    }

    public db(String str) {
        super(str);
        this.a = true;
    }
}
