package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class an implements uo {
    public final byte[] a(O8 o8, lh lhVar) {
        return !TextUtils.isEmpty(o8.b) ? StringUtils.getUTF8Bytes(o8.b) : new byte[0];
    }
}
