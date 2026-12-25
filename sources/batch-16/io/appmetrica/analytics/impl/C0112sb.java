package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.sb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0112sb extends InterruptionSafeThread {
    public final /* synthetic */ C0133tb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0112sb(C0133tb c0133tb, String str) {
        super(str);
        this.a = c0133tb;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        HashMap map;
        synchronized (this.a.a) {
            C0133tb.a(this.a);
            this.a.e = true;
            this.a.a.notifyAll();
        }
        while (isRunning()) {
            synchronized (this) {
                if (this.a.b.size() == 0) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                }
                map = new HashMap(this.a.b);
                this.a.b.clear();
            }
            if (map.size() > 0) {
                C0133tb.a(this.a, map);
                map.clear();
            }
        }
    }
}
