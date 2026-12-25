package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.nc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0003nc extends f {
    public final void b(Q5 q5, C0066q4 c0066q4) {
        boolean zBooleanValue = ((Boolean) WrapUtils.getOrDefault(c0066q4.b.b, Boolean.FALSE)).booleanValue();
        Lb lbM = C0026oa.I.m();
        lbM.a(zBooleanValue);
        lbM.a(c0066q4.b.c);
        Boolean bool = c0066q4.b.n;
        if (bool != null) {
            C0026oa.I.c().b(bool.booleanValue());
        }
        ((f) this).b.a(q5, c0066q4);
    }

    public C0003nc(Context context, Cg cg) {
        super(context, cg);
    }
}
