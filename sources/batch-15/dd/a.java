package dd;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a extends Converter.Factory {
    private final Gson a;
    private d b;

    public static a f(boolean z, d dVar) {
        return new a(cc.c.a(), z, dVar);
    }

    public Converter<?, RequestBody> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        return new b(this.a, this.a.getAdapter(TypeToken.get(type)));
    }

    public Converter<ResponseBody, ?> d(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return new c(this.a, this.a.getAdapter(TypeToken.get(type)), type, annotationArr, this.b);
    }

    private a(Gson gson, boolean z, d dVar) {
        if (gson != null) {
            this.a = gson;
            this.b = dVar;
            return;
        }
        throw new NullPointerException("gson == null");
    }
}
