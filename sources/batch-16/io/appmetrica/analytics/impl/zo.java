package io.appmetrica.analytics.impl;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zo {
    public final Co a;
    public final Co b;
    public final Ao c;
    public JSONObject d;

    public final synchronized JSONObject a() {
        JSONObject jSONObject;
        if (this.d == null) {
            JSONObject jSONObjectA = this.c.a(a(this.a), a(this.b));
            this.d = jSONObjectA;
            a(jSONObjectA);
        }
        jSONObject = this.d;
        if (jSONObject == null) {
            kotlin.jvm.internal.k.u("fileContents");
            jSONObject = null;
        }
        return jSONObject;
    }

    public zo(Co co, Co co2, Ao ao) {
        this.a = co;
        this.b = co2;
        this.c = ao;
    }

    public static JSONObject a(Co co) {
        try {
            String strA = co.a();
            return strA != null ? new JSONObject(strA) : new JSONObject();
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    public final synchronized void a(JSONObject jSONObject) {
        String string = jSONObject.toString();
        try {
            this.a.a(string);
        } catch (Throwable unused) {
        }
        try {
            this.b.a(string);
        } catch (Throwable unused2) {
        }
    }
}
