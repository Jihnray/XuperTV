package eb;

import android.os.SystemClock;
import core.request.converterFactory.bean.ResultException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.SSLException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import retrofit2.HttpException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e implements Interceptor {
    public static final a b = new a(null);
    private static final Set<String> c = new LinkedHashSet();
    private final String a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    public Response intercept(Interceptor.Chain chain) throws Exception {
        Exception e;
        int iA;
        kotlin.jvm.internal.k.f(chain, "chain");
        Request request = chain.request();
        URL url = request.url().url();
        ?? path = url.getPath();
        Request requestBuild = request.newBuilder().build();
        String strA = c3.d.a(url.getHost(), c3.d.a);
        url.getProtocol();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            Response responseProceed = chain.proceed(requestBuild);
            int iCode = responseProceed.code();
            path = 200;
            try {
                if (iCode != 200) {
                    String str = url.getHost() + iCode;
                    Set<String> set = c;
                    if (!set.contains(str)) {
                        set.add(str);
                        z0.c cVar = z0.c.a;
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        kotlin.jvm.internal.k.e(path, "path");
                        kotlin.jvm.internal.k.e(strA, "host");
                        z0.c.e(cVar, jElapsedRealtime, jElapsedRealtime2, path, strA, iCode, e0.a.n(), null, true, null, 0, 832, null);
                    }
                }
                kotlin.jvm.internal.k.e(responseProceed, "mResponse");
                return responseProceed;
            } catch (Exception e2) {
                e = e2;
                if (!(e instanceof ResultException)) {
                    String message = e.getMessage();
                    boolean z = false;
                    if (message != null && me.l.t(message, "Canceled", false, 2, null)) {
                        z = true;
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
                        String str2 = url.getHost() + iA;
                        Set<String> set2 = c;
                        if (!set2.contains(str2)) {
                            set2.add(str2);
                            z0.c cVar2 = z0.c.a;
                            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                            kotlin.jvm.internal.k.e(path, "path");
                            String str3 = strA;
                            kotlin.jvm.internal.k.e(str3, "host");
                            z0.c.e(cVar2, jElapsedRealtime, jElapsedRealtime3, path, str3, iA, e0.a.n(), null, true, null, 0, 832, null);
                        }
                    }
                }
                throw e;
            }
        } catch (Exception e3) {
            e = e3;
            strA = strA;
            path = path;
        }
    }

    public e() {
        String simpleName = e.class.getSimpleName();
        kotlin.jvm.internal.k.e(simpleName, "javaClass.simpleName");
        this.a = simpleName;
    }
}
