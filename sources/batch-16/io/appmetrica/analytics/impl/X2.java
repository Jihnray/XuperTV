package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class X2 extends Di {
    public X2(Context context, String str) {
        super(context, str, "bool");
    }

    public final Object a(int i) {
        return Boolean.valueOf(((Di) this).a.getResources().getBoolean(i));
    }

    public final Boolean b(int i) {
        return Boolean.valueOf(((Di) this).a.getResources().getBoolean(i));
    }
}
