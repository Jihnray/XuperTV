package eb;

import android.content.Context;
import android.os.SystemClock;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.SSLException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import retrofit2.HttpException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements Interceptor {
    private final Context a;
    private final String b;

    public c(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        this.a = context;
        String simpleName = c.class.getSimpleName();
        kotlin.jvm.internal.k.e(simpleName, "javaClass.simpleName");
        this.b = simpleName;
    }

    public Response intercept(Interceptor.Chain chain) throws Exception {
        int iA;
        kotlin.jvm.internal.k.f(chain, "chain");
        Request request = chain.request();
        URL url = request.url().url();
        String path = url.getPath();
        Request requestBuild = request.newBuilder().build();
        String strA = c3.d.a(url.getHost(), c3.d.a);
        url.getProtocol();
        SystemClock.elapsedRealtime();
        try {
            Response responseProceed = chain.proceed(requestBuild);
            int iCode = responseProceed.code();
            if (iCode != 200) {
                f fVar = f.a;
                Context context = this.a;
                kotlin.jvm.internal.k.e(path, "path");
                kotlin.jvm.internal.k.e(strA, "host");
                fVar.a(context, path, strA, iCode, e0.a.n());
            }
            kotlin.jvm.internal.k.e(responseProceed, "mResponse");
            return responseProceed;
        } catch (Exception e) {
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
                f fVar2 = f.a;
                Context context2 = this.a;
                kotlin.jvm.internal.k.e(path, "path");
                kotlin.jvm.internal.k.e(strA, "host");
                fVar2.a(context2, path, strA, iA, e0.a.n());
            }
            throw e;
        }
    }
}
