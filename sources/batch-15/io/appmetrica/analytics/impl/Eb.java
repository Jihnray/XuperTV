package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Eb implements InterfaceC0020c {
    public final InterfaceC0027g0 a;
    public final En b = new En();

    public static final void a(Eb eb2, V v) {
        eb2.a.a(v);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0020c
    public final void onAppNotResponding() {
        StackTraceElement[] stackTraceElementArrB;
        En en = this.b;
        Thread threadA = en.a.a();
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
        V v = new V((xn) en.b.apply(threadA, stackTraceElementArrB), en.a(threadA, null), en.c.a());
        ((A9) c4.l().c.a()).b.post(new bp(this, v));
    }

    public Eb(InterfaceC0027g0 interfaceC0027g0) {
        this.a = interfaceC0027g0;
    }
}
