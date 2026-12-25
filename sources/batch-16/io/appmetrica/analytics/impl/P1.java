package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class P1 implements Thread.UncaughtExceptionHandler {
    public static final AtomicBoolean e = new AtomicBoolean();
    public final Ga a;
    public final C0109s6 b = c4.l().n();
    public final C0045p6 c = new C0045p6();
    public final En d = new En();

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        StackTraceElement[] stackTraceElementArrB;
        try {
            e.set(true);
            Ga ga = this.a;
            C0239xn c0239xnApply = this.c.apply(thread);
            En en = this.d;
            Thread threadA = en.a.a();
            ArrayList arrayListA = en.a(threadA, thread);
            if (thread != threadA) {
                try {
                    stackTraceElementArrB = en.a.b();
                    if (stackTraceElementArrB == null) {
                        try {
                            stackTraceElementArrB = threadA.getStackTrace();
                        } catch (SecurityException unused) {
                        }
                    }
                } catch (SecurityException unused2) {
                    stackTraceElementArrB = null;
                }
                arrayListA.add(0, (C0239xn) en.b.apply(threadA, stackTraceElementArrB));
            }
            ga.a(th, new V(c0239xnApply, arrayListA, this.b.a.a()));
        } catch (Throwable th2) {
            LoggerStorage.getMainPublicOrAnonymousLogger().error(th2, th2.getMessage(), new Object[0]);
        }
    }

    public P1(l6 l6Var) {
        this.a = l6Var;
    }
}
