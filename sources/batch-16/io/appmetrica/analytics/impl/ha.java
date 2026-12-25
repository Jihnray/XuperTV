package io.appmetrica.analytics.impl;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ha extends B4 {
    public final boolean a(Q5 q5, C0174v4 c0174v4) {
        Bundle bundle = q5.m;
        Ya ya = bundle != null ? (Ya) bundle.getParcelable("io.appmetrica.analytics.impl.IdentifiersData") : null;
        if (ya != null) {
            if (ya.d) {
                C0044p4 c0044p4 = c0174v4.b.d.a;
                Boolean bool = c0044p4.n;
                Boolean bool2 = c0044p4.i;
                C0026oa.I.c().c(bool != null ? bool.booleanValue() : true);
                C0026oa.I.h().b(bool2);
            }
        }
        ((B4) this).a.a(ya);
        return false;
    }

    public ha(y4 y4Var) {
        super(y4Var);
    }
}
