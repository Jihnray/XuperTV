package d1;

import java.net.Proxy;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.k;
import okhttp3.Dns;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a implements d {
    private String b;
    private String c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f453e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Dns f455k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Interceptor f456l;
    private String a = a.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f452d = e.GET.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HashMap<String, String> f454f = new HashMap<>();
    private HashMap<String, String> g = new HashMap<>();
    private String h = "";
    private int i = 15000;
    private int j = 15000;

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            e1.a aVarC = c(true);
            if (aVarC.c()) {
                b bVar = this.f453e;
                if (bVar != null) {
                    bVar.a(this, aVarC);
                    return;
                }
                return;
            }
        } catch (Exception unused) {
        }
        try {
            e1.a aVarC2 = c(false);
            b bVar2 = this.f453e;
            if (bVar2 != null) {
                bVar2.a(this, aVarC2);
            }
        } catch (Exception e8) {
            b bVar3 = this.f453e;
            if (bVar3 != null) {
                bVar3.b(this, e8);
            }
        }
    }

    private final e1.a c(boolean z) throws Throwable {
        Throwable th;
        Exception e8;
        e1.a aVar = new e1.a();
        String strD = d(z);
        if (strD == null || strD.length() == 0) {
            return aVar;
        }
        Response response = null;
        response = null;
        try {
            try {
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                builder.proxy(Proxy.NO_PROXY);
                X509TrustManager x509TrustManagerA = c.a();
                k.e(x509TrustManagerA, "getTrustAllCert()");
                builder.sslSocketFactory(new f(x509TrustManagerA), x509TrustManagerA);
                Interceptor interceptor = this.f456l;
                if (interceptor != null) {
                    builder.addInterceptor(interceptor);
                }
                long j = this.j;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                OkHttpClient okHttpClientBuild = builder.readTimeout(j, timeUnit).connectTimeout(this.i, timeUnit).dns(this.f455k).build();
                Request.Builder builderAddHeader = new Request.Builder().url(strD).addHeader("User-Agent", "BigBee/3.7.1");
                for (Map.Entry<String, String> entry : this.f454f.entrySet()) {
                    builderAddHeader.addHeader(entry.getKey(), entry.getValue());
                }
                if (k.a(this.f452d, e.POST.e())) {
                    RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), this.h);
                    k.e(requestBodyCreate, "create(MediaType.parse(\"…et=utf-8\"), mRequestJson)");
                    builderAddHeader.post(requestBodyCreate);
                }
                Response responseExecute = okHttpClientBuild.newCall(builderAddHeader.build()).execute();
                try {
                    aVar.f(responseExecute.code());
                    if (responseExecute.code() == 200) {
                        ResponseBody responseBodyBody = responseExecute.body();
                        aVar.e(responseBodyBody != null ? responseBodyBody.string() : null);
                        String str = responseExecute.headers().get("reportClock");
                        aVar.d(str == null || str.length() == 0 ? g1.a.a.c() : Long.parseLong(str));
                    }
                    responseExecute.close();
                    return aVar;
                } catch (Exception e9) {
                    response = responseExecute;
                    e8 = e9;
                    e8.printStackTrace();
                    throw e8;
                } catch (Throwable th2) {
                    response = responseExecute;
                    th = th2;
                    if (response != null) {
                        response.close();
                    }
                    throw th;
                }
            } catch (Exception e10) {
                e8 = e10;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private final String d(boolean z) {
        return z ? this.b : this.c;
    }

    public final a a(b bVar) {
        k.f(bVar, "callback");
        this.f453e = bVar;
        return this;
    }

    public final a b(Dns dns) {
        k.f(dns, "dns");
        this.f455k = dns;
        return this;
    }

    public final a e(Interceptor interceptor) {
        this.f456l = interceptor;
        return this;
    }

    public final a f(e eVar) {
        k.f(eVar, "requestMethod");
        this.f452d = eVar.e();
        return this;
    }

    public final a g(String str, String str2) {
        k.f(str, "mainUrl");
        k.f(str2, "reserveUrl");
        this.b = str;
        this.c = str2;
        return this;
    }

    public a() {
        Dns dns = Dns.SYSTEM;
        k.e(dns, "SYSTEM");
        this.f455k = dns;
    }
}
