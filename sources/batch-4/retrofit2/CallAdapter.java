package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface CallAdapter<R, T> {
    Type a();

    T b(Call<R> call);

    public static abstract class Factory {
        @Nullable
        public abstract CallAdapter<?, ?> a(Type type, Annotation[] annotationArr, Retrofit retrofit);

        protected static Type b(int i, ParameterizedType parameterizedType) {
            return Utils.h(i, parameterizedType);
        }

        protected static Class<?> c(Type type) {
            return Utils.i(type);
        }
    }
}
