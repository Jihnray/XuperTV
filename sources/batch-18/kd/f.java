package kd;

import java.net.Proxy;
import kotlin.jvm.internal.k;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f {
    public static final OkHttpClient.Builder a(OkHttpClient.Builder builder, int i) {
        k.f(builder, "<this>");
        OkHttpClient.Builder builderProxy = builder.proxy(Proxy.NO_PROXY);
        k.e(builderProxy, "this.proxy(Proxy.NO_PROXY)");
        return builderProxy;
    }
}
