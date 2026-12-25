package kd;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import core.request.proxy.bean.CombinedParams;
import core.request.proxy.bean.CustomParamsSerializer;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d {
    public static final d a = new d();
    private static Gson b;

    private d() {
    }

    public final Gson a() {
        if (b == null) {
            synchronized (d.class) {
                if (b == null) {
                    b = new GsonBuilder().registerTypeAdapter(CombinedParams.class, new CustomParamsSerializer()).disableHtmlEscaping().create();
                }
                t tVar = t.a;
            }
        }
        return b;
    }
}
