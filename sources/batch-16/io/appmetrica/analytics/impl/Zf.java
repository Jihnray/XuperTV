package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Zf implements Xf {
    public final /* synthetic */ fg a;

    public Zf(fg fgVar) {
        this.a = fgVar;
    }

    @Override // io.appmetrica.analytics.impl.Xf
    public final void a() {
        fg fgVar = this.a;
        Aa aa = fgVar.b;
        Yf yf = new Yf(fgVar);
        aa.getClass();
        try {
            FutureTask futureTask = new FutureTask(new CallableC0271za(aa));
            C0026oa.I.d.a.getClass();
            new InterruptionSafeThread(futureTask, "IAA-SHMSR-" + Ad.a.incrementAndGet()).start();
            C0031og c0031og = (C0031og) futureTask.get(5L, TimeUnit.SECONDS);
            mo.a(aa.b);
            fg.a(fgVar, c0031og, fg.a(fgVar));
        } catch (Throwable th) {
            try {
                yf.a(th);
            } finally {
                mo.a(aa.b);
            }
        }
    }
}
