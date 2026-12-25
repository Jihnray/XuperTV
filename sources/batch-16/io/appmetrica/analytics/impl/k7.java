package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k7 implements Converter {
    public final me a;

    public k7() {
        this(null, 1, null);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0023o7 fromModel(j7 j7Var) {
        C0023o7 c0023o7 = new C0023o7();
        Boolean bool = j7Var.a;
        if (bool != null) {
            c0023o7.a = this.a.fromModel(Boolean.valueOf(bool.booleanValue())).intValue();
        }
        Double d = j7Var.c;
        if (d != null) {
            c0023o7.c = d.doubleValue();
        }
        Double d2 = j7Var.b;
        if (d2 != null) {
            c0023o7.b = d2.doubleValue();
        }
        Long l = j7Var.h;
        if (l != null) {
            c0023o7.h = l.longValue();
        }
        Integer num = j7Var.f;
        if (num != null) {
            c0023o7.f = num.intValue();
        }
        Integer num2 = j7Var.e;
        if (num2 != null) {
            c0023o7.e = num2.intValue();
        }
        Integer num3 = j7Var.g;
        if (num3 != null) {
            c0023o7.g = num3.intValue();
        }
        Integer num4 = j7Var.d;
        if (num4 != null) {
            c0023o7.d = num4.intValue();
        }
        String str = j7Var.i;
        if (str != null) {
            c0023o7.i = str;
        }
        String str2 = j7Var.j;
        if (str2 != null) {
            c0023o7.j = str2;
        }
        return c0023o7;
    }

    public k7(me meVar) {
        this.a = meVar;
    }

    public /* synthetic */ k7(me meVar, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? new me() : meVar);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final j7 toModel(C0023o7 c0023o7) {
        if (c0023o7 == null) {
            return new j7(null, null, null, null, null, null, null, null, null, null);
        }
        C0023o7 c0023o8 = new C0023o7();
        Boolean boolA = this.a.a(c0023o7.a);
        Double dValueOf = Double.valueOf(c0023o7.c);
        Double d = ((dValueOf.doubleValue() > c0023o8.c ? 1 : (dValueOf.doubleValue() == c0023o8.c ? 0 : -1)) == 0) ^ true ? dValueOf : null;
        Double dValueOf2 = Double.valueOf(c0023o7.b);
        Double d2 = (dValueOf2.doubleValue() == c0023o8.b) ^ true ? dValueOf2 : null;
        Long lValueOf = Long.valueOf(c0023o7.h);
        Long l = lValueOf.longValue() != c0023o8.h ? lValueOf : null;
        Integer numValueOf = Integer.valueOf(c0023o7.f);
        Integer num = numValueOf.intValue() != c0023o8.f ? numValueOf : null;
        Integer numValueOf2 = Integer.valueOf(c0023o7.e);
        if (numValueOf2.intValue() == c0023o8.e) {
            numValueOf2 = null;
        }
        Integer numValueOf3 = Integer.valueOf(c0023o7.g);
        Integer num2 = numValueOf3.intValue() != c0023o8.g ? numValueOf3 : null;
        Integer numValueOf4 = Integer.valueOf(c0023o7.d);
        Integer num3 = numValueOf4.intValue() != c0023o8.d ? numValueOf4 : null;
        String str = c0023o7.i;
        String str2 = kotlin.jvm.internal.k.a(str, c0023o8.i) ^ true ? str : null;
        String str3 = c0023o7.j;
        return new j7(boolA, d2, d, num3, numValueOf2, num, num2, l, str2, kotlin.jvm.internal.k.a(str3, c0023o8.j) ^ true ? str3 : null);
    }
}
