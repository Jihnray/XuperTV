package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.r5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0088r5 implements Sc {
    public final String a;

    public final C0088r5 a(String str) {
        return new C0088r5(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0088r5) && kotlin.jvm.internal.k.a(this.a, ((C0088r5) obj).a);
    }

    public static C0088r5 a(C0088r5 c0088r5, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c0088r5.a;
        }
        c0088r5.getClass();
        return new C0088r5(str);
    }

    public final String b() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ConstantModuleEntryPointProvider(className=" + this.a + ')';
    }

    public C0088r5(String str) {
        this.a = str;
    }

    @Override // io.appmetrica.analytics.impl.Sc
    public final String a() {
        return this.a;
    }
}
