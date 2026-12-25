package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    public final Context a;

    public final byte[] a() {
        try {
            return hj.a(new StringBuilder(this.a.getPackageName()).reverse().toString());
        } catch (Throwable unused) {
            return new byte[16];
        }
    }

    public final byte[] b() {
        try {
            return hj.a(this.a.getPackageName());
        } catch (Throwable unused) {
            return new byte[16];
        }
    }

    public a(Context context) {
        this.a = context;
    }
}
