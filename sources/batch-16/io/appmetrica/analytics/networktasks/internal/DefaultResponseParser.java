package io.appmetrica.analytics.networktasks.internal;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class DefaultResponseParser {

    public static class Response {
        public final String mStatus;

        public String toString() {
            return "Response{mStatus='" + this.mStatus + "'}";
        }

        public Response(String str) {
            this.mStatus = str;
        }
    }

    public Response parse(byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length > 0) {
                    return new Response(new JSONObject(new String(bArr, "UTF-8")).optString("status"));
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
