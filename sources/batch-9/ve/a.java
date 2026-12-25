package ve;

import java.util.concurrent.TimeUnit;
import okhttp3.Dns;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a {
    public static String a(String str, Dns dns, Interceptor interceptor) {
        try {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            OkHttpClient.Builder builderConnectTimeout = builder.readTimeout(5L, timeUnit).connectTimeout(5L, timeUnit);
            if (dns != null) {
                builderConnectTimeout.dns(dns);
            }
            if (interceptor != null) {
                builderConnectTimeout.addInterceptor(interceptor);
            }
            Response responseExecute = builderConnectTimeout.build().newCall(new Request.Builder().url(str).addHeader("accept", "*/*").addHeader("connection", "Keep-Alive").build()).execute();
            if (responseExecute.body() == null || responseExecute.code() != 200) {
                return null;
            }
            return responseExecute.body().string();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
