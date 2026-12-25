package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class N9 {
    public final Context a;
    public final Wm b;
    public final X2 c;
    public final SafePackageManager d;

    public N9(Context context, Wm wm, X2 x2, SafePackageManager safePackageManager) {
        this.a = context;
        this.b = wm;
        this.c = x2;
        this.d = safePackageManager;
    }

    public N9(Context context) {
        this(context, new Wm(context, "io.appmetrica.analytics.build_id"), new X2(context, "io.appmetrica.analytics.is_offline"), new SafePackageManager());
    }
}
