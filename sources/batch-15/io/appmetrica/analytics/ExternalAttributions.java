package io.appmetrica.analytics;

import io.appmetrica.analytics.impl.Bc;
import io.appmetrica.analytics.impl.K9;
import io.appmetrica.analytics.impl.fb;
import io.appmetrica.analytics.impl.fe;
import io.appmetrica.analytics.impl.je;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ExternalAttributions {
    public static ExternalAttribution adjust(Object obj) {
        return obj == null ? new fe(K9.ADJUST) : new je(K9.ADJUST, obj);
    }

    public static ExternalAttribution airbridge(Map<String, String> map) {
        return map == null ? new fe(K9.AIRBRIDGE) : new Bc(K9.AIRBRIDGE, map);
    }

    public static ExternalAttribution appsflyer(Map<String, Object> map) {
        return map == null ? new fe(K9.APPSFLYER) : new Bc(K9.APPSFLYER, map);
    }

    public static ExternalAttribution kochava(JSONObject jSONObject) {
        return jSONObject == null ? new fe(K9.KOCHAVA) : new fb(K9.KOCHAVA, jSONObject);
    }

    public static ExternalAttribution singular(Map<String, Object> map) {
        return map == null ? new fe(K9.SINGULAR) : new Bc(K9.SINGULAR, map);
    }

    public static ExternalAttribution tenjin(Map<String, String> map) {
        return map == null ? new fe(K9.TENJIN) : new Bc(K9.TENJIN, map);
    }
}
