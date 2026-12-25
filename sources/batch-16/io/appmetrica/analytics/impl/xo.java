package io.appmetrica.analytics.impl;

import android.util.Base64;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class xo {
    public final zo a;

    public static final JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("device_id", JsonUtils.optStringOrNullable(jSONObject2, "device_id", JsonUtils.optStringOrNull(jSONObject, "device_id")));
        jSONObject3.put("device_id_hash", JsonUtils.optStringOrNullable(jSONObject2, "device_id_hash", JsonUtils.optStringOrNull(jSONObject, "device_id_hash")));
        jSONObject3.put("referrer", JsonUtils.optStringOrNullable(jSONObject2, "referrer", JsonUtils.optStringOrNull(jSONObject, "referrer")));
        jSONObject3.put("referrer_checked", JsonUtils.optBooleanOrNullable(jSONObject2, "referrer_checked", JsonUtils.optBooleanOrNullable(jSONObject, "referrer_checked", Boolean.FALSE)));
        jSONObject3.put("last_migration_api_level", hb.a(jSONObject2, "last_migration_api_level", hb.a(jSONObject, "last_migration_api_level", -1)));
        return jSONObject3;
    }

    public final synchronized void b(String str) {
        zo zoVar = this.a;
        zoVar.a(zoVar.a().put("device_id_hash", str));
    }

    public final synchronized boolean c() {
        return this.a.a().optBoolean("referrer_checked", false);
    }

    public final synchronized void d() {
        zo zoVar = this.a;
        zoVar.a(zoVar.a().put("referrer_checked", true));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027 */
    public final synchronized C0031og b() {
        C0031og c0031og;
        String strOptStringOrNull = JsonUtils.optStringOrNull(this.a.a(), "referrer");
        if (strOptStringOrNull != null) {
            try {
                byte[] bArrDecode = Base64.decode(strOptStringOrNull.getBytes(me.d.b), 0);
                if (bArrDecode == null || bArrDecode.length == 0) {
                    c0031og = null;
                } else {
                    c0031og = new C0031og(bArrDecode);
                }
            } catch (Throwable unused) {
            }
        } else {
            c0031og = null;
        }
        return c0031og;
    }

    public xo(af afVar, ca caVar) {
        this.a = new zo(afVar, caVar, new Ao() { // from class: io.appmetrica.analytics.impl.mr
            public final JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
                return xo.a(jSONObject, jSONObject2);
            }
        });
    }

    public final synchronized void a(String str) {
        zo zoVar = this.a;
        zoVar.a(zoVar.a().put("device_id", str));
    }

    public final synchronized String a() {
        return JsonUtils.optStringOrNull(this.a.a(), "device_id_hash");
    }

    public final synchronized void a(C0031og c0031og) {
        zo zoVar = this.a;
        zoVar.a(zoVar.a().put("referrer", c0031og != null ? new String(Base64.encode(c0031og.a(), 0), me.d.b) : null));
    }
}
