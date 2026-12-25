package retrofit2;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class ServiceMethod<T> {
    ServiceMethod() {
    }

    @Nullable
    abstract T a(Object[] objArr);

    static <T> ServiceMethod<T> b(Retrofit retrofit, Method method) {
        RequestFactory requestFactoryB = RequestFactory.b(retrofit, method);
        Type genericReturnType = method.getGenericReturnType();
        if (!Utils.k(genericReturnType)) {
            if (genericReturnType != Void.TYPE) {
                return HttpServiceMethod.f(retrofit, method, requestFactoryB);
            }
            throw Utils.n(method, "Service methods cannot return void.", new Object[0]);
        }
        throw Utils.n(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
    }
}
