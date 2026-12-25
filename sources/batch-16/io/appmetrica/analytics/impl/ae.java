package io.appmetrica.analytics.impl;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ae implements to {
    public final String a;

    public final ro a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return new ro(this, true, "");
        }
        return new ro(this, false, this.a + " is empty.");
    }

    public ae(String str) {
        this.a = str;
    }
}
