package ed;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class c implements Interceptor {
    private final MediaType a = MediaType.parse("application/json; charset=utf-8");

    public abstract Iterable<? extends Map.Entry<String, JsonElement>> a();

    public abstract boolean c();

    public Response intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        if ((!TextUtils.equals(request.method(), "POST") && !TextUtils.equals(request.method(), "PUT")) || !request.body().contentType().toString().contains("application/json;")) {
            return chain.proceed(request);
        }
        try {
            if (hb.b.a.equals("2b494e53756c664c2f44465245733572")) {
                chain.call().cancel();
            }
            String strHeader = request.header("needEncrypt");
            JsonObject jsonObject = request.body().contentLength() <= 0 ? new JsonObject() : new JsonParser().parse(b(request)).getAsJsonObject();
            try {
                String path = request.url().url().getPath();
                if (!path.contains("/sendEmailVerifyCode") && !path.contains("/getAreaCode") && !path.contains("/validateVerifyCode") && !path.contains("/resetPwd") && !path.contains("/qr/token") && !path.contains("v3/getProgram") && !path.contains("/feedback/userFeedBack") && !path.contains("/getVerifiCode") && !path.contains("/checkVerifiCode") && jsonObject.get("userId") != null && jsonObject.get("userId").getAsString().isEmpty()) {
                    chain.call().cancel();
                }
            } catch (Exception unused) {
            }
            for (Map.Entry<String, JsonElement> entry : a()) {
                jsonObject.add(entry.getKey(), entry.getValue());
            }
            RequestBody requestBodyCreate = RequestBody.create(this.a, (!c() || "false".equals(strHeader)) ? jsonObject.toString() : kd.c.c(jsonObject.toString()));
            request = (TextUtils.equals(request.method(), "POST") ? request.newBuilder().post(requestBodyCreate) : request.newBuilder().put(requestBodyCreate)).build();
            return chain.proceed(request);
        } catch (Exception unused2) {
            return chain.proceed(request);
        }
    }

    public static String b(Request request) {
        RequestBody requestBodyBody = request.body();
        Charset charsetForName = Charset.forName("UTF-8");
        StringBuilder sb = new StringBuilder();
        MediaType mediaTypeContentType = requestBodyBody.contentType();
        if (mediaTypeContentType != null) {
            charsetForName = mediaTypeContentType.charset(Charset.forName("UTF-8"));
        }
        okio.c cVar = new okio.c();
        try {
            requestBodyBody.writeTo(cVar);
        } catch (IOException e) {
            e.printStackTrace();
        }
        sb.append(cVar.I(charsetForName));
        cVar.close();
        return sb.toString();
    }
}
