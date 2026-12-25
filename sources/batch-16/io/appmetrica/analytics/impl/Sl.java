package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.networktasks.internal.NetworkResponseHandler;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Sl implements NetworkResponseHandler {
    public final Zl a;
    public final W2 b;

    public Sl() {
        this(new Zl(), new W2());
    }

    public Sl(Zl zl, W2 w2) {
        this.a = zl;
        this.b = w2;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.NetworkResponseHandler
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final em handle(ResponseDataHolder responseDataHolder) {
        List list;
        String strOptString;
        String strOptString2;
        if (200 == responseDataHolder.getResponseCode()) {
            byte[] responseData = responseDataHolder.getResponseData();
            Map<String, List<String>> responseHeaders = responseDataHolder.getResponseHeaders();
            if (responseHeaders != null) {
                list = (List) CollectionUtils.getFromMapIgnoreCase(responseHeaders, "Content-Encoding");
            } else {
                list = null;
            }
            if (!mo.a((Collection) list) && "encrypted".equals(list.get(0))) {
                responseData = this.b.a(responseDataHolder.getResponseData());
            }
            if (responseData != null) {
                Zl zl = this.a;
                zl.getClass();
                em emVar = new em();
                int i = 1;
                try {
                    zl.h.getClass();
                    gb gbVar = new gb(new String(responseData, "UTF-8"));
                    JSONObject jSONObjectOptJSONObject = gbVar.optJSONObject("device_id");
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("hash");
                        strOptString2 = jSONObjectOptJSONObject.optString("value");
                    } else {
                        strOptString = "";
                        strOptString2 = "";
                    }
                    emVar.h = strOptString2;
                    emVar.i = strOptString;
                    zl.a(emVar, gbVar);
                    if (!TextUtils.isEmpty(emVar.i)) {
                        i = 2;
                    }
                    emVar.a = i;
                } catch (Throwable unused) {
                    emVar = new em();
                    emVar.a = 1;
                }
                if (2 == emVar.a) {
                    return emVar;
                }
            }
        }
        return null;
    }
}
