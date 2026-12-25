package jd;

import com.dcs.bean.DomainInfo;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.X509TrustManager;
import kd.e;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Retrofit;
import td.f;
import td.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b {
    public static final C0001b d = new C0001b(null);
    private static String e = "";
    private static String f = "";
    private static final f<DomainInfo> g = h.a(a.e);
    private cd.a b;
    private final String a = b.class.getSimpleName();
    private long c = 15L;

    static final class a extends l implements ee.a<DomainInfo> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final DomainInfo invoke() {
            return w2.a.a.i();
        }
    }

    /* JADX INFO: renamed from: jd.b$b, reason: collision with other inner class name */
    public static final class C0001b {
        private C0001b() {
        }

        public /* synthetic */ C0001b(g gVar) {
            this();
        }
    }

    private final Retrofit b() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        long j = this.c;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderConnectionPool = builder.connectTimeout(j, timeUnit).readTimeout(this.c, timeUnit).writeTimeout(this.c, timeUnit).connectionPool(e.a());
        k.e(builderConnectionPool, "Builder()\n              …izer.getConnectionPool())");
        OkHttpClient.Builder builderDns = kd.f.a(builderConnectionPool, 2).addInterceptor(new ed.a()).addInterceptor(new ed.b()).dns(c.a.c());
        X509TrustManager x509TrustManagerA = kd.a.a();
        if (x509TrustManagerA != null) {
            builderDns.sslSocketFactory(new kd.h(x509TrustManagerA), x509TrustManagerA);
        }
        OkHttpClient okHttpClientBuild = builderDns.build();
        k.e(okHttpClientBuild, "builder.build()");
        Retrofit retrofitE = new Retrofit.Builder().c("http://www.baidu.com").g(okHttpClientBuild).a(df.h.d()).b(dd.a.f(true, new dd.e())).e();
        k.e(retrofitE, "Builder()\n              …\n                .build()");
        return retrofitE;
    }

    public final Call<ResponseBody> a(String str, String str2, String str3, int i, String str4) {
        k.f(str, "protocol");
        k.f(str2, "epgIp");
        k.f(str3, "timeZone");
        k.f(str4, "epgFileMd5");
        Call<ResponseBody> callT = this.b.t(str, str2, str3, i, str4);
        k.e(callT, "mPortalApi.downloadEpgIn…ne, liveType, epgFileMd5)");
        return callT;
    }

    public b() {
        Object objB = b().b(cd.a.class);
        k.e(objB, "getRetrofit().create(PortalApi::class.java)");
        this.b = (cd.a) objB;
    }
}
