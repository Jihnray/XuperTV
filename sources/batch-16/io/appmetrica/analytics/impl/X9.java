package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class X9 {
    public static boolean a(JSONObject jSONObject, String str, boolean z) {
        Boolean boolValueOf;
        if (jSONObject.has(str)) {
            boolValueOf = Boolean.valueOf(jSONObject.getJSONObject(str).getBoolean("enabled"));
        } else {
            boolValueOf = null;
        }
        return ((Boolean) WrapUtils.getOrDefault(boolValueOf, Boolean.valueOf(z))).booleanValue();
    }
}
