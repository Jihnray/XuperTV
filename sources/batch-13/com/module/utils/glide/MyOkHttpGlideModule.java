package com.module.utils.glide;

import android.app.ActivityManager;
import android.content.Context;
import android.util.Log;
import com.bumptech.glide.c;
import com.bumptech.glide.i;
import com.bumptech.glide.integration.okhttp3.b;
import java.io.InputStream;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.X509TrustManager;
import kd.h;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import o1.f;
import o1.j;
import okhttp3.OkHttpClient;
import pa.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MyOkHttpGlideModule extends z1.a {
    public static final a b = new a(null);
    private static final long c = 104857600L;
    private static final long d = 1073741824L;
    private static boolean e;
    private final int a = 15;

    public boolean c() {
        return false;
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final boolean a() {
            return MyOkHttpGlideModule.e;
        }
    }

    public void a(Context context, c cVar, i iVar) {
        k.f(context, "context");
        k.f(cVar, "glide");
        k.f(iVar, "registry");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.proxy(Proxy.NO_PROXY);
        long j = this.a;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(j, timeUnit).readTimeout(this.a, timeUnit).writeTimeout(this.a, timeUnit).addInterceptor(new da.a()).dns(d.e.a());
        Log.e("AddGlideErrorInter", "初始化：AddGlideErrorInterceptor");
        X509TrustManager x509TrustManagerA = kd.a.a();
        if (x509TrustManagerA != null) {
            builder.sslSocketFactory(new h(x509TrustManagerA), x509TrustManagerA);
        }
        OkHttpClient okHttpClientBuild = builder.build();
        k.e(okHttpClientBuild, "builder.build()");
        iVar.r(q1.i.class, InputStream.class, new b.a(okHttpClientBuild));
    }

    public void b(Context context, com.bumptech.glide.d dVar) {
        k.f(context, "context");
        k.f(dVar, "builder");
        dVar.f(6);
        Object systemService = context.getSystemService("activity");
        k.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        boolean z = memoryInfo.totalMem < d;
        e = z;
        if (z) {
            j jVarA = new j.a(context).a();
            dVar.c((b2.i) ((b2.i) new b2.i().l(k1.b.b)).e());
            dVar.g(new o1.h(((long) jVarA.d()) / 2));
            long jB = ((long) jVarA.b()) / 2;
            if (jB > 2097152) {
                dVar.b(new n1.k(jB));
            }
        }
        dVar.e(new f(context, c));
    }
}
