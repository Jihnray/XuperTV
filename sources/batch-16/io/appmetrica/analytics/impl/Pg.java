package io.appmetrica.analytics.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Pg extends Sg {
    public final boolean a(Q5 q5) {
        String value = q5.getValue();
        if (TextUtils.isEmpty(value)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            if (!"open".equals(jSONObject.optString("type"))) {
                return false;
            }
            yo yoVar = ((Sg) this).a.t;
            synchronized (yoVar) {
                yoVar.c(yoVar.b() + 1);
            }
            if (!a(jSONObject.optString("link"))) {
                return false;
            }
            q5.n = Boolean.TRUE;
            b();
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void b() {
        yo yoVar = ((Sg) this).a.t;
        synchronized (yoVar) {
            yoVar.a(yoVar.a() + 1);
        }
        ((Sg) this).a.z();
        N8 n8 = ((Sg) this).a.l;
        if (n8.c == null) {
            n8.a();
        }
        P8 p8 = n8.c;
        p8.getClass();
        p8.b = new HashSet();
        p8.d = 0;
        P8 p9 = n8.c;
        p9.a = true;
        S8 s8 = n8.b;
        IBinaryDataHelper iBinaryDataHelper = s8.c;
        R8 r8 = s8.b;
        s8.a.getClass();
        iBinaryDataHelper.insert("event_hashes", r8.toByteArray(Q8.a(p9)));
    }

    public Pg(Y4 y4) {
        super(y4);
    }

    public final boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                String queryParameter = Uri.parse(str).getQueryParameter("referrer");
                if (!TextUtils.isEmpty(queryParameter)) {
                    n2 n2Var = ((Sg) this).a.t().y;
                    for (String str2 : Uri.decode(queryParameter).split("&")) {
                        String strDecode = Uri.decode(str2);
                        int iIndexOf = strDecode.indexOf("=");
                        if (iIndexOf >= 0 && a(Uri.decode(strDecode.substring(0, iIndexOf)), Uri.decode(strDecode.substring(iIndexOf + 1)), n2Var)) {
                            return true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean a(String str, String str2, n2 n2Var) {
        Object obj;
        if ("reattribution".equals(str) && "1".equals(str2)) {
            return true;
        }
        if (n2Var == null) {
            return false;
        }
        for (Pair pair : n2Var.a) {
            if (mo.a(pair.first, str) && ((obj = pair.second) == null || ((m2) obj).a.equals(str2))) {
                return true;
            }
        }
        return false;
    }
}
