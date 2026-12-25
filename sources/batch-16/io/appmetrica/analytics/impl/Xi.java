package io.appmetrica.analytics.impl;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Xi extends Sg {
    public final C0160uf b;

    public Xi(Y4 y4) {
        this(y4, C0026oa.k().t());
    }

    public Xi(Y4 y4, C0160uf c0160uf) {
        super(y4);
        this.b = c0160uf;
    }

    public final boolean a(Q5 q5) {
        JSONObject jSONObjectOptJSONObject;
        try {
            jSONObjectOptJSONObject = new JSONObject(q5.getValue()).optJSONObject("preloadInfo");
        } catch (Throwable unused) {
            jSONObjectOptJSONObject = null;
        }
        this.b.b(C0097rf.a(jSONObjectOptJSONObject));
        return false;
    }
}
