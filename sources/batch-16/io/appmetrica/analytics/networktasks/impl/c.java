package io.appmetrica.analytics.networktasks.impl;

import android.net.Uri;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c {
    public final String a;

    public static String a(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        Uri uri = Uri.parse(str);
        return k.a("http", uri.getScheme()) ? uri.buildUpon().scheme("https").build().toString() : str;
    }

    public c(String str) {
        this.a = a(str);
    }
}
