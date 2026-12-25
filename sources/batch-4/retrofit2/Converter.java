package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface Converter<F, T> {
    @Nullable
    T a(F f4);

    public static abstract class Factory {
        @Nullable
        public Converter<?, RequestBody> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
            return null;
        }

        @Nullable
        public Converter<ResponseBody, ?> d(Type type, Annotation[] annotationArr, Retrofit retrofit) {
            return null;
        }

        @Nullable
        public Converter<?, String> e(Type type, Annotation[] annotationArr, Retrofit retrofit) {
            return null;
        }

        protected static Type a(int i, ParameterizedType parameterizedType) {
            return Utils.h(i, parameterizedType);
        }

        protected static Class<?> b(Type type) {
            return Utils.i(type);
        }
    }
}
