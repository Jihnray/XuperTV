package t0;

import com.advertlib.bean.AdReportRequest;
import com.advertlib.bean.AdvertBean;
import com.advertlib.bean.AdvertResult;
import com.advertlib.bean.ReportResult;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import df.h;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import okhttp3.ConnectionPool;
import okhttp3.Dns;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Retrofit;
import td.f;
import td.g;
import u0.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b {
    private String a;
    private String b;
    private Dns c;
    private Interceptor d;
    private final ConnectionPool e;
    private final String f;
    private final f g;
    private final Gson h;
    private final String i;
    private long j;

    public static final class a implements Function<Throwable, Observable<AdvertResult>> {
        final /* synthetic */ RequestBody b;

        a(RequestBody requestBody) {
            this.b = requestBody;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Observable<AdvertResult> apply(Throwable th) {
            k.f(th, "t");
            return b.this.e().b(b.this.d(), b.this.g(), this.b);
        }
    }

    /* JADX INFO: renamed from: t0.b$b, reason: collision with other inner class name */
    static final class C0000b extends l implements ee.a<t0.a> {
        C0000b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final t0.a invoke() {
            return (t0.a) b.this.f().b(t0.a.class);
        }
    }

    public static final class c implements Function<Throwable, Observable<ReportResult>> {
        final /* synthetic */ RequestBody b;

        c(RequestBody requestBody) {
            this.b = requestBody;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Observable<ReportResult> apply(Throwable th) {
            k.f(th, "t");
            return b.this.e().a(b.this.d(), b.this.g(), this.b);
        }
    }

    public b(String str, String str2, Dns dns, Interceptor interceptor, ConnectionPool connectionPool) {
        k.f(str, "mainUrl");
        k.f(str2, "secondUrl");
        k.f(dns, "dns");
        k.f(connectionPool, "connectionPool");
        this.a = str;
        this.b = str2;
        this.c = dns;
        this.d = interceptor;
        this.e = connectionPool;
        this.f = b.class.getSimpleName();
        this.g = g.a(new C0000b());
        this.i = "http";
        this.j = 15L;
        Gson gsonCreate = new GsonBuilder().disableHtmlEscaping().create();
        k.e(gsonCreate, "GsonBuilder().disableHtmlEscaping().create()");
        this.h = gsonCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final t0.a e() {
        Object value = this.g.getValue();
        k.e(value, "<get-mAdApi>(...)");
        return (t0.a) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Retrofit f() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        long j = this.j;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderDns = builder.connectTimeout(j, timeUnit).readTimeout(this.j, timeUnit).writeTimeout(this.j, timeUnit).connectionPool(this.e).dns(this.c);
        Interceptor interceptor = this.d;
        if (interceptor != null) {
            builderDns.addInterceptor(interceptor);
        }
        X509TrustManager x509TrustManagerA = u0.a.a();
        if (x509TrustManagerA != null) {
            builderDns.sslSocketFactory(new e(x509TrustManagerA), x509TrustManagerA);
        }
        OkHttpClient okHttpClientBuild = builderDns.build();
        k.e(okHttpClientBuild, "builder.build()");
        Retrofit retrofitE = new Retrofit.Builder().c("http://www.baidu.com").g(okHttpClientBuild).a(h.d()).b(ef.a.f()).e();
        k.e(retrofitE, "Builder()\n              …\n                .build()");
        return retrofitE;
    }

    private final RequestBody k(String str) {
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json"), str);
        k.e(requestBodyCreate, "create(MediaType.parse(\"application/json\"), str)");
        return requestBodyCreate;
    }

    public final Observable<AdvertResult> c(AdvertBean advertBean) {
        k.f(advertBean, "bean");
        String json = this.h.toJson(advertBean);
        k.e(json, "mGson.toJson(bean)");
        RequestBody requestBodyK = k(json);
        Observable<AdvertResult> observableOnErrorResumeNext = e().b(this.i, this.a, requestBodyK).onErrorResumeNext(new a(requestBodyK));
        k.e(observableOnErrorResumeNext, "fun getAd(bean: AdvertBe…                })\n\n    }");
        return observableOnErrorResumeNext;
    }

    public final String d() {
        return this.i;
    }

    public final String g() {
        return this.b;
    }

    public final void h(String str, String str2) {
        k.f(str, "mainUrl");
        k.f(str2, "secondUrl");
        this.a = str;
        this.b = str2;
    }

    public final Observable<ReportResult> i(AdReportRequest adReportRequest) {
        k.f(adReportRequest, "bean");
        String json = this.h.toJson(adReportRequest);
        k.e(json, "mGson.toJson(bean)");
        RequestBody requestBodyK = k(json);
        Observable<ReportResult> observableOnErrorResumeNext = e().a(this.i, this.a, requestBodyK).onErrorResumeNext(new c(requestBodyK));
        k.e(observableOnErrorResumeNext, "fun reportAd(bean: AdRep…\n                })\n    }");
        return observableOnErrorResumeNext;
    }

    public final Call<ResponseBody> j(String str) {
        k.f(str, "videoUrl");
        return e().c(str);
    }
}
