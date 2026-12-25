package io.appmetrica.analytics.impl;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class eb {
    public static final B9 a(eb ebVar, K9 k9, JSONObject jSONObject) {
        int i;
        ebVar.getClass();
        B9 b9 = new B9();
        switch (k9.ordinal()) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 6;
                break;
            default:
                throw new td.k();
        }
        b9.a = i;
        b9.b = jSONObject.toString().getBytes(me.d.b);
        return b9;
    }
}
