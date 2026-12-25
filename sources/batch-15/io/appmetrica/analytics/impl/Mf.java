package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Mf implements uo, z8 {
    @Override // io.appmetrica.analytics.impl.z8
    public final int a(J8 j8) {
        return 2;
    }

    @Override // io.appmetrica.analytics.impl.uo
    public final byte[] a(O8 o8, lh lhVar) {
        return TextUtils.isEmpty(o8.b) ? new byte[0] : Base64.decode(o8.b, 0);
    }
}
