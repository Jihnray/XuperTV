package io.appmetrica.analytics.impl;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class df {
    public final String a;
    public final JSONObject b;
    public final T7 c;

    public final String toString() {
        return "Candidate{trackingId='" + this.a + "', additionalParams=" + this.b + ", source=" + this.c + '}';
    }

    public df(String str, JSONObject jSONObject, T7 t7) {
        this.a = str;
        this.b = jSONObject;
        this.c = t7;
    }
}
