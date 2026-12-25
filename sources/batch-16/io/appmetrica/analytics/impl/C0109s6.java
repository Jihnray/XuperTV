package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.s6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0109s6 implements Df {
    public static final C0089r6 b = new C0089r6();
    public final Df a;

    public C0109s6() {
        this(null, 1, null);
    }

    public final String a() {
        return this.a.a();
    }

    public final boolean b() {
        try {
            String strA = this.a.a();
            return (strA == null || strA.length() <= 0 || me.l.t(strA, ":", false, 2, null)) ? false : true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public C0109s6(Df df) {
        this.a = df;
    }

    public final boolean a(String str) {
        try {
            String strA = this.a.a();
            if (strA == null || strA.length() <= 0) {
                return false;
            }
            StringBuilder sb = new StringBuilder(":");
            sb.append(str);
            return me.l.g(strA, sb.toString(), false, 2, null);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0109s6(Df df, int i, kotlin.jvm.internal.g gVar) {
        if ((i & 1) != 0) {
            b.getClass();
            df = C0089r6.a();
        }
        this(df);
    }
}
