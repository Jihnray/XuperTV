package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class Retrofit {
    private final Map<Method, ServiceMethod<?>> a = new ConcurrentHashMap();
    final okhttp3.Call.Factory b;
    final HttpUrl c;
    final List<Converter.Factory> d;
    final List<CallAdapter.Factory> e;

    @Nullable
    final Executor f;
    final boolean g;

    public static final class Builder {
        private final Platform a;

        @Nullable
        private okhttp3.Call.Factory b;

        @Nullable
        private HttpUrl c;
        private final List<Converter.Factory> d;
        private final List<CallAdapter.Factory> e;

        @Nullable
        private Executor f;
        private boolean g;

        Builder(Platform platform) {
            this.d = new ArrayList();
            this.e = new ArrayList();
            this.a = platform;
        }

        public Builder a(CallAdapter.Factory factory) {
            this.e.add((CallAdapter.Factory) Utils.b(factory, "factory == null"));
            return this;
        }

        public Builder b(Converter.Factory factory) {
            this.d.add((Converter.Factory) Utils.b(factory, "factory == null"));
            return this;
        }

        public Builder c(String str) {
            Utils.b(str, "baseUrl == null");
            return d(HttpUrl.get(str));
        }

        public Builder d(HttpUrl httpUrl) {
            Utils.b(httpUrl, "baseUrl == null");
            List listPathSegments = httpUrl.pathSegments();
            if ("".equals(listPathSegments.get(listPathSegments.size() - 1))) {
                this.c = httpUrl;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + httpUrl);
        }

        public Retrofit e() {
            if (this.c == null) {
                throw new IllegalStateException("Base URL required.");
            }
            okhttp3.Call.Factory okHttpClient = this.b;
            if (okHttpClient == null) {
                okHttpClient = new OkHttpClient();
            }
            okhttp3.Call.Factory factory = okHttpClient;
            Executor executorB = this.f;
            if (executorB == null) {
                executorB = this.a.b();
            }
            Executor executor = executorB;
            ArrayList arrayList = new ArrayList(this.e);
            arrayList.addAll(this.a.a(executor));
            ArrayList arrayList2 = new ArrayList(this.d.size() + 1 + this.a.d());
            arrayList2.add(new BuiltInConverters());
            arrayList2.addAll(this.d);
            arrayList2.addAll(this.a.c());
            return new Retrofit(factory, this.c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor, this.g);
        }

        public Builder f(okhttp3.Call.Factory factory) {
            this.b = (okhttp3.Call.Factory) Utils.b(factory, "factory == null");
            return this;
        }

        public Builder g(OkHttpClient okHttpClient) {
            return f((okhttp3.Call.Factory) Utils.b(okHttpClient, "client == null"));
        }

        public Builder() {
            this(Platform.f());
        }
    }

    public CallAdapter<?, ?> a(Type type, Annotation[] annotationArr) {
        return e(null, type, annotationArr);
    }

    public <T> Converter<T, RequestBody> h(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return f(null, type, annotationArr, annotationArr2);
    }

    public <T> Converter<ResponseBody, T> i(Type type, Annotation[] annotationArr) {
        return g(null, type, annotationArr);
    }

    ServiceMethod<?> d(Method method) {
        ServiceMethod<?> serviceMethodB;
        ServiceMethod<?> serviceMethod = this.a.get(method);
        if (serviceMethod != null) {
            return serviceMethod;
        }
        synchronized (this.a) {
            serviceMethodB = this.a.get(method);
            if (serviceMethodB == null) {
                serviceMethodB = ServiceMethod.b(this, method);
                this.a.put(method, serviceMethodB);
            }
        }
        return serviceMethodB;
    }

    public CallAdapter<?, ?> e(@Nullable CallAdapter.Factory factory, Type type, Annotation[] annotationArr) {
        Utils.b(type, "returnType == null");
        Utils.b(annotationArr, "annotations == null");
        int iIndexOf = this.e.indexOf(factory) + 1;
        int size = this.e.size();
        for (int i = iIndexOf; i < size; i++) {
            CallAdapter<?, ?> callAdapterA = this.e.get(i).a(type, annotationArr, this);
            if (callAdapterA != null) {
                return callAdapterA;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        if (factory != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.e.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.e.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.e.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> Converter<T, RequestBody> f(@Nullable Converter.Factory factory, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Utils.b(type, "type == null");
        Utils.b(annotationArr, "parameterAnnotations == null");
        Utils.b(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.d.indexOf(factory) + 1;
        int size = this.d.size();
        for (int i = iIndexOf; i < size; i++) {
            Converter<T, RequestBody> converterC = this.d.get(i).c(type, annotationArr, annotationArr2, this);
            if (converterC != null) {
                return converterC;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (factory != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.d.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.d.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> Converter<ResponseBody, T> g(@Nullable Converter.Factory factory, Type type, Annotation[] annotationArr) {
        Utils.b(type, "type == null");
        Utils.b(annotationArr, "annotations == null");
        int iIndexOf = this.d.indexOf(factory) + 1;
        int size = this.d.size();
        for (int i = iIndexOf; i < size; i++) {
            Converter<ResponseBody, T> converterD = this.d.get(i).d(type, annotationArr, this);
            if (converterD != null) {
                return converterD;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (factory != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < iIndexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.d.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.d.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> Converter<T, String> j(Type type, Annotation[] annotationArr) {
        Utils.b(type, "type == null");
        Utils.b(annotationArr, "annotations == null");
        int size = this.d.size();
        for (int i = 0; i < size; i++) {
            Converter<T, String> converterE = this.d.get(i).e(type, annotationArr, this);
            if (converterE != null) {
                return converterE;
            }
        }
        return BuiltInConverters.ToStringConverter.a;
    }

    Retrofit(okhttp3.Call.Factory factory, HttpUrl httpUrl, List<Converter.Factory> list, List<CallAdapter.Factory> list2, @Nullable Executor executor, boolean z) {
        this.b = factory;
        this.c = httpUrl;
        this.d = list;
        this.e = list2;
        this.f = executor;
        this.g = z;
    }

    private void c(Class<?> cls) {
        Platform platformF = Platform.f();
        for (Method method : cls.getDeclaredMethods()) {
            if (!platformF.h(method) && !Modifier.isStatic(method.getModifiers())) {
                d(method);
            }
        }
    }

    public <T> T b(final Class<T> cls) {
        Utils.v(cls);
        if (this.g) {
            c(cls);
        }
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: retrofit2.Retrofit.1
            private final Platform a = Platform.f();
            private final Object[] b = new Object[0];

            @Override // java.lang.reflect.InvocationHandler
            @Nullable
            public Object invoke(Object obj, Method method, @Nullable Object[] objArr) {
                if (method.getDeclaringClass() == Object.class) {
                    return method.invoke(this, objArr);
                }
                if (this.a.h(method)) {
                    return this.a.g(method, cls, obj, objArr);
                }
                ServiceMethod<?> serviceMethodD = Retrofit.this.d(method);
                if (objArr == null) {
                    objArr = this.b;
                }
                return serviceMethodD.a(objArr);
            }
        });
    }
}
