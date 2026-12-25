package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class HttpServiceMethod<ResponseT, ReturnT> extends ServiceMethod<ReturnT> {
    private final RequestFactory a;
    private final okhttp3.Call.Factory b;
    private final Converter<ResponseBody, ResponseT> c;

    static final class CallAdapted<ResponseT, ReturnT> extends HttpServiceMethod<ResponseT, ReturnT> {
        private final CallAdapter<ResponseT, ReturnT> d;

        @Override // retrofit2.HttpServiceMethod
        protected ReturnT c(Call<ResponseT> call, Object[] objArr) {
            return (ReturnT) this.d.b(call);
        }

        CallAdapted(RequestFactory requestFactory, okhttp3.Call.Factory factory, Converter<ResponseBody, ResponseT> converter, CallAdapter<ResponseT, ReturnT> callAdapter) {
            super(requestFactory, factory, converter);
            this.d = callAdapter;
        }
    }

    static final class SuspendForBody<ResponseT> extends HttpServiceMethod<ResponseT, Object> {
        private final CallAdapter<ResponseT, Call<ResponseT>> d;
        private final boolean e;

        @Override // retrofit2.HttpServiceMethod
        protected Object c(Call<ResponseT> call, Object[] objArr) {
            Call call2 = (Call) this.d.b(call);
            wd.d dVar = (wd.d) objArr[objArr.length - 1];
            try {
                return this.e ? KotlinExtensions.b(call2, dVar) : KotlinExtensions.a(call2, dVar);
            } catch (Exception e) {
                return KotlinExtensions.d(e, dVar);
            }
        }

        SuspendForBody(RequestFactory requestFactory, okhttp3.Call.Factory factory, Converter<ResponseBody, ResponseT> converter, CallAdapter<ResponseT, Call<ResponseT>> callAdapter, boolean z) {
            super(requestFactory, factory, converter);
            this.d = callAdapter;
            this.e = z;
        }
    }

    static final class SuspendForResponse<ResponseT> extends HttpServiceMethod<ResponseT, Object> {
        private final CallAdapter<ResponseT, Call<ResponseT>> d;

        @Override // retrofit2.HttpServiceMethod
        protected Object c(Call<ResponseT> call, Object[] objArr) {
            Call call2 = (Call) this.d.b(call);
            wd.d dVar = (wd.d) objArr[objArr.length - 1];
            try {
                return KotlinExtensions.c(call2, dVar);
            } catch (Exception e) {
                return KotlinExtensions.d(e, dVar);
            }
        }

        SuspendForResponse(RequestFactory requestFactory, okhttp3.Call.Factory factory, Converter<ResponseBody, ResponseT> converter, CallAdapter<ResponseT, Call<ResponseT>> callAdapter) {
            super(requestFactory, factory, converter);
            this.d = callAdapter;
        }
    }

    @Nullable
    protected abstract ReturnT c(Call<ResponseT> call, Object[] objArr);

    static <ResponseT, ReturnT> HttpServiceMethod<ResponseT, ReturnT> f(Retrofit retrofit, Method method, RequestFactory requestFactory) {
        Type genericReturnType;
        boolean z;
        boolean z2 = requestFactory.k;
        Annotation[] annotations = method.getAnnotations();
        if (z2) {
            Type[] genericParameterTypes = method.getGenericParameterTypes();
            Type typeG = Utils.g(0, (ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]);
            if (Utils.i(typeG) == Response.class && (typeG instanceof ParameterizedType)) {
                typeG = Utils.h(0, (ParameterizedType) typeG);
                z = true;
            } else {
                z = false;
            }
            genericReturnType = new Utils.ParameterizedTypeImpl(null, Call.class, typeG);
            annotations = SkipCallbackExecutorImpl.a(annotations);
        } else {
            genericReturnType = method.getGenericReturnType();
            z = false;
        }
        CallAdapter callAdapterD = d(retrofit, method, genericReturnType, annotations);
        Type typeA = callAdapterD.a();
        if (typeA == okhttp3.Response.class) {
            throw Utils.n(method, "'" + Utils.i(typeA).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        }
        if (typeA == Response.class) {
            throw Utils.n(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        if (requestFactory.c.equals("HEAD") && !Void.class.equals(typeA)) {
            throw Utils.n(method, "HEAD method must use Void as response type.", new Object[0]);
        }
        Converter converterE = e(retrofit, method, typeA);
        okhttp3.Call.Factory factory = retrofit.b;
        if (z2) {
            return z ? new SuspendForResponse(requestFactory, factory, converterE, callAdapterD) : new SuspendForBody(requestFactory, factory, converterE, callAdapterD, false);
        }
        return new CallAdapted(requestFactory, factory, converterE, callAdapterD);
    }

    @Override // retrofit2.ServiceMethod
    @Nullable
    final ReturnT a(Object[] objArr) {
        return c(new OkHttpCall(this.a, objArr, this.b, this.c), objArr);
    }

    HttpServiceMethod(RequestFactory requestFactory, okhttp3.Call.Factory factory, Converter<ResponseBody, ResponseT> converter) {
        this.a = requestFactory;
        this.b = factory;
        this.c = converter;
    }

    private static <ResponseT, ReturnT> CallAdapter<ResponseT, ReturnT> d(Retrofit retrofit, Method method, Type type, Annotation[] annotationArr) {
        try {
            return (CallAdapter<ResponseT, ReturnT>) retrofit.a(type, annotationArr);
        } catch (RuntimeException e) {
            throw Utils.o(method, e, "Unable to create call adapter for %s", type);
        }
    }

    private static <ResponseT> Converter<ResponseBody, ResponseT> e(Retrofit retrofit, Method method, Type type) {
        try {
            return retrofit.i(type, method.getAnnotations());
        } catch (RuntimeException e) {
            throw Utils.o(method, e, "Unable to create converter for %s", type);
        }
    }
}
