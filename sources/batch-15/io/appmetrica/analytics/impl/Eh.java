package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Eh extends Y4 {
    public final String w;
    public final F6 x;

    public Eh(Context context, R4 r4, p4 p4Var, F6 f6, gm gmVar, W4 w4, t9 t9Var) {
        this(context, r4, new k0(), new TimePassedChecker(), new d5(context, r4, p4Var, w4, gmVar, new zh(f6), oa.k().w().c(), PackageManagerUtils.getAppVersionCodeInt(context), oa.k().l(), t9Var), f6, p4Var);
    }

    @Override // io.appmetrica.analytics.impl.Y4, io.appmetrica.analytics.impl.Qa, io.appmetrica.analytics.impl.Fa
    public final synchronized void a(p4 p4Var) {
        super.a(p4Var);
        this.x.a(this.w, p4Var.i);
    }

    public Eh(Context context, R4 r4, k0 k0Var, TimePassedChecker timePassedChecker, d5 d5Var, F6 f6, p4 p4Var) {
        super(context, r4, k0Var, timePassedChecker, d5Var, p4Var);
        this.w = r4.b();
        this.x = f6;
    }
}
