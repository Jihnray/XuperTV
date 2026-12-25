package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ICrashTransformer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Ch extends AbstractC0033k6 {
    public final Xn d;

    public Ch(Context context, Xn xn, j6 j6Var, ICrashTransformer iCrashTransformer) {
        this(xn, j6Var, iCrashTransformer, new N9(context));
    }

    public Ch(Xn xn, j6 j6Var, ICrashTransformer iCrashTransformer, N9 n9) {
        super(j6Var, iCrashTransformer, n9);
        this.d = xn;
    }
}
