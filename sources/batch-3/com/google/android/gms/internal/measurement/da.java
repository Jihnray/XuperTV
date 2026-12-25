package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class da implements xa {
    private static final ja b = new ba();
    private final ja a;

    public da() {
        ja jaVar;
        ja[] jaVarArr = new ja[2];
        jaVarArr[0] = a9.c();
        try {
            jaVar = (ja) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            jaVar = b;
        }
        jaVarArr[1] = jaVar;
        ca caVar = new ca(jaVarArr);
        m9.f(caVar, "messageInfoFactory");
        this.a = caVar;
    }

    private static boolean b(ia iaVar) {
        if (iaVar.d() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.xa
    public final wa a(Class cls) {
        ya.g(cls);
        ia iaVarA = this.a.a(cls);
        if (iaVarA.c()) {
            if (f9.class.isAssignableFrom(cls)) {
                return pa.j(ya.b(), u8.b(), iaVarA.b());
            }
            return pa.j(ya.b0(), u8.a(), iaVarA.b());
        }
        if (f9.class.isAssignableFrom(cls)) {
            if (b(iaVarA)) {
                return oa.F(cls, iaVarA, ra.b(), y9.d(), ya.b(), u8.b(), ha.b());
            }
            return oa.F(cls, iaVarA, ra.b(), y9.d(), ya.b(), null, ha.b());
        }
        if (b(iaVarA)) {
            return oa.F(cls, iaVarA, ra.a(), y9.c(), ya.b0(), u8.a(), ha.a());
        }
        return oa.F(cls, iaVarA, ra.a(), y9.c(), ya.a(), null, ha.a());
    }
}
