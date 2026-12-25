package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class vo implements uo {
    public final D8 a;

    public vo() {
        this(new D8());
    }

    public vo(D8 d8) {
        this.a = d8;
    }

    public final byte[] a(O8 o8, lh lhVar) {
        if (!((Y4) lhVar.l).B() && !TextUtils.isEmpty(o8.b)) {
            try {
                JSONObject jSONObject = new JSONObject(o8.b);
                jSONObject.remove("preloadInfo");
                o8.b = jSONObject.toString();
            } catch (Throwable unused) {
            }
        }
        return this.a.a(o8, lhVar);
    }
}
