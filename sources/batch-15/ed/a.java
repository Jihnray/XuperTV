package ed;

import android.os.SystemClock;
import c3.d;
import core.request.converterFactory.bean.ResultException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.SSLException;
import kotlin.jvm.internal.k;
import me.l;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import retrofit2.HttpException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a implements Interceptor {
    private final String a;

    /* JADX WARN: Code duplicated, block: B:12:0x00c3 */
    /* JADX WARN: Code duplicated, block: B:9:0x0091 */
    public Response intercept(Interceptor.Chain chain) throws Exception {
        Exception e;
        int i;
        boolean z;
        int iA;
        k.f(chain, "chain");
        Request request = chain.request();
        Request.Builder builderAddHeader = request.newBuilder().addHeader("Content-Type", "application/json;charset=utf-8");
        jd.a aVar = jd.a.a;
        Request.Builder builderAddHeader2 = builderAddHeader.addHeader("apk", aVar.a()).addHeader("apkVer", aVar.c().toString()).addHeader("spkgVer", aVar.j());
        URL url = request.url().url();
        String path = url.getPath();
        Request requestBuild = builderAddHeader2.build();
        String strA = d.a(url.getHost(), d.a);
        url.getProtocol();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        w2.a aVar2 = w2.a.a;
        k.e(strA, "host");
        aVar2.E(strA);
        try {
            Response responseProceed = chain.proceed(requestBuild);
            int iCode = responseProceed.code();
            i = 200;
            try {
                if (iCode != 200 && iCode != 304) {
                    z0.c cVar = z0.c.a;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    k.e(path, "path");
                    i = 2;
                    z0.c.e(cVar, jElapsedRealtime, jElapsedRealtime2, path, strA, iCode, "", null, true, null, 0, 832, null);
                } else if (iCode == 304) {
                    k.e(path, "path");
                    if (l.t(path, "/epg/v2/live/app", false, 2, null)) {
                        i = 2;
                    } else {
                        z0.c cVar2 = z0.c.a;
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                        k.e(path, "path");
                        i = 2;
                        z0.c.e(cVar2, jElapsedRealtime, jElapsedRealtime3, path, strA, iCode, "", null, true, null, 0, 832, null);
                    }
                } else {
                    i = 2;
                }
                k.e(responseProceed, "mResponse");
                return responseProceed;
            } catch (Exception e2) {
                e = e2;
                if (!(e instanceof ResultException)) {
                    String message = e.getMessage();
                    if (message != null) {
                        z = l.t(message, "Canceled", false, i, null);
                    }
                    if (!z) {
                        if (e instanceof HttpException) {
                            iA = ((HttpException) e).a();
                        } else if (e instanceof TimeoutException) {
                            iA = 50010;
                        } else if (e instanceof ConnectException) {
                            iA = 50011;
                        } else if (e instanceof SocketTimeoutException) {
                            iA = 50012;
                        } else if (e instanceof SSLException) {
                            iA = 50013;
                        } else {
                            iA = e instanceof UnknownHostException ? 50014 : 50015;
                        }
                        z0.c cVar3 = z0.c.a;
                        long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                        String str = path;
                        k.e(str, "path");
                        z0.c.e(cVar3, jElapsedRealtime, jElapsedRealtime4, str, strA, iA, "", null, true, null, 0, 832, null);
                    }
                }
                throw e;
            }
        } catch (Exception e3) {
            e = e3;
            strA = strA;
            path = path;
            i = 2;
        }
    }

    public a() {
        String simpleName = a.class.getSimpleName();
        k.e(simpleName, "javaClass.simpleName");
        this.a = simpleName;
    }
}
