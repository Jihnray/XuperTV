package retrofit2;

import ff.l;
import ff.m;
import ff.n;
import ff.o;
import ff.p;
import ff.q;
import ff.r;
import ff.s;
import ff.t;
import ff.u;
import ff.v;
import ff.x;
import ff.y;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class RequestFactory {
    private final Method a;
    private final HttpUrl b;
    final String c;

    @Nullable
    private final String d;

    @Nullable
    private final Headers e;

    @Nullable
    private final MediaType f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final ParameterHandler<?>[] j;
    final boolean k;

    static final class Builder {
        private static final Pattern x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
        private static final Pattern y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");
        final Retrofit a;
        final Method b;
        final Annotation[] c;
        final Annotation[][] d;
        final Type[] e;
        boolean f;
        boolean g;
        boolean h;
        boolean i;
        boolean j;
        boolean k;
        boolean l;
        boolean m;

        @Nullable
        String n;
        boolean o;
        boolean p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f6q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @Nullable
        String f7r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        @Nullable
        Headers f8s;

        @Nullable
        MediaType t;

        @Nullable
        Set<String> u;

        @Nullable
        ParameterHandler<?>[] v;
        boolean w;

        @Nullable
        private ParameterHandler<?> f(int i, Type type, @Nullable Annotation[] annotationArr, boolean z) {
            ParameterHandler<?> parameterHandler;
            if (annotationArr != null) {
                parameterHandler = null;
                for (Annotation annotation : annotationArr) {
                    ParameterHandler<?> parameterHandlerG = g(i, type, annotationArr, annotation);
                    if (parameterHandlerG != null) {
                        if (parameterHandler != null) {
                            throw Utils.p(this.b, i, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        parameterHandler = parameterHandlerG;
                    }
                }
            } else {
                parameterHandler = null;
            }
            if (parameterHandler != null) {
                return parameterHandler;
            }
            if (z) {
                try {
                    if (Utils.i(type) == wd.d.class) {
                        this.w = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw Utils.p(this.b, i, "No Retrofit annotation found.", new Object[0]);
        }

        private static Class<?> a(Class<?> cls) {
            if (Boolean.TYPE == cls) {
                return Boolean.class;
            }
            if (Byte.TYPE == cls) {
                return Byte.class;
            }
            if (Character.TYPE == cls) {
                return Character.class;
            }
            if (Double.TYPE == cls) {
                return Double.class;
            }
            if (Float.TYPE == cls) {
                return Float.class;
            }
            if (Integer.TYPE == cls) {
                return Integer.class;
            }
            if (Long.TYPE == cls) {
                return Long.class;
            }
            return Short.TYPE == cls ? Short.class : cls;
        }

        private Headers c(String[] strArr) {
            Headers.Builder builder = new Headers.Builder();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                    throw Utils.n(this.b, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                    try {
                        this.t = MediaType.get(strTrim);
                    } catch (IllegalArgumentException e) {
                        throw Utils.o(this.b, e, "Malformed content type: %s", strTrim);
                    }
                } else {
                    builder.add(strSubstring, strTrim);
                }
            }
            return builder.build();
        }

        private void d(String str, String str2, boolean z) {
            String str3 = this.n;
            if (str3 != null) {
                throw Utils.n(this.b, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.n = str;
            this.o = z;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (x.matcher(strSubstring).find()) {
                    throw Utils.n(this.b, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.f7r = str2;
            this.u = h(str2);
        }

        private void e(Annotation annotation) {
            if (annotation instanceof ff.b) {
                d("DELETE", ((ff.b) annotation).value(), false);
                return;
            }
            if (annotation instanceof ff.f) {
                d("GET", ((ff.f) annotation).value(), false);
                return;
            }
            if (annotation instanceof ff.g) {
                d("HEAD", ((ff.g) annotation).value(), false);
                return;
            }
            if (annotation instanceof n) {
                d("PATCH", ((n) annotation).value(), true);
                return;
            }
            if (annotation instanceof o) {
                d("POST", ((o) annotation).value(), true);
                return;
            }
            if (annotation instanceof p) {
                d("PUT", ((p) annotation).value(), true);
                return;
            }
            if (annotation instanceof m) {
                d("OPTIONS", ((m) annotation).value(), false);
                return;
            }
            if (annotation instanceof ff.h) {
                ff.h hVar = (ff.h) annotation;
                d(hVar.method(), hVar.path(), hVar.hasBody());
                return;
            }
            if (annotation instanceof ff.k) {
                String[] strArrValue = ((ff.k) annotation).value();
                if (strArrValue.length == 0) {
                    throw Utils.n(this.b, "@Headers annotation is empty.", new Object[0]);
                }
                this.f8s = c(strArrValue);
                return;
            }
            if (annotation instanceof l) {
                if (this.p) {
                    throw Utils.n(this.b, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f6q = true;
            } else if (annotation instanceof ff.e) {
                if (this.f6q) {
                    throw Utils.n(this.b, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.p = true;
            }
        }

        @Nullable
        private ParameterHandler<?> g(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof y) {
                j(i, type);
                if (this.m) {
                    throw Utils.p(this.b, i, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.i) {
                    throw Utils.p(this.b, i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.j) {
                    throw Utils.p(this.b, i, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.k) {
                    throw Utils.p(this.b, i, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.l) {
                    throw Utils.p(this.b, i, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f7r != null) {
                    throw Utils.p(this.b, i, "@Url cannot be used with @%s URL", this.n);
                }
                this.m = true;
                if (type == HttpUrl.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                    return new ParameterHandler.RelativeUrl(this.b, i);
                }
                throw Utils.p(this.b, i, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (annotation instanceof s) {
                j(i, type);
                if (this.j) {
                    throw Utils.p(this.b, i, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.k) {
                    throw Utils.p(this.b, i, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.l) {
                    throw Utils.p(this.b, i, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.m) {
                    throw Utils.p(this.b, i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f7r == null) {
                    throw Utils.p(this.b, i, "@Path can only be used with relative url on @%s", this.n);
                }
                this.i = true;
                s sVar = (s) annotation;
                String strValue = sVar.value();
                i(i, strValue);
                return new ParameterHandler.Path(this.b, i, strValue, this.a.j(type, annotationArr), sVar.encoded());
            }
            if (annotation instanceof t) {
                j(i, type);
                t tVar = (t) annotation;
                String strValue2 = tVar.value();
                boolean zEncoded = tVar.encoded();
                Class<?> clsI = Utils.i(type);
                this.j = true;
                if (!Iterable.class.isAssignableFrom(clsI)) {
                    return clsI.isArray() ? new ParameterHandler.Query(strValue2, this.a.j(a(clsI.getComponentType()), annotationArr), zEncoded).b() : new ParameterHandler.Query(strValue2, this.a.j(type, annotationArr), zEncoded);
                }
                if (type instanceof ParameterizedType) {
                    return new ParameterHandler.Query(strValue2, this.a.j(Utils.h(0, (ParameterizedType) type), annotationArr), zEncoded).c();
                }
                throw Utils.p(this.b, i, clsI.getSimpleName() + " must include generic type (e.g., " + clsI.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof v) {
                j(i, type);
                boolean zEncoded2 = ((v) annotation).encoded();
                Class<?> clsI2 = Utils.i(type);
                this.k = true;
                if (!Iterable.class.isAssignableFrom(clsI2)) {
                    return clsI2.isArray() ? new ParameterHandler.QueryName(this.a.j(a(clsI2.getComponentType()), annotationArr), zEncoded2).b() : new ParameterHandler.QueryName(this.a.j(type, annotationArr), zEncoded2);
                }
                if (type instanceof ParameterizedType) {
                    return new ParameterHandler.QueryName(this.a.j(Utils.h(0, (ParameterizedType) type), annotationArr), zEncoded2).c();
                }
                throw Utils.p(this.b, i, clsI2.getSimpleName() + " must include generic type (e.g., " + clsI2.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof u) {
                j(i, type);
                Class<?> clsI3 = Utils.i(type);
                this.l = true;
                if (!Map.class.isAssignableFrom(clsI3)) {
                    throw Utils.p(this.b, i, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type typeJ = Utils.j(type, clsI3, Map.class);
                if (!(typeJ instanceof ParameterizedType)) {
                    throw Utils.p(this.b, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) typeJ;
                Type typeH = Utils.h(0, parameterizedType);
                if (String.class == typeH) {
                    return new ParameterHandler.QueryMap(this.b, i, this.a.j(Utils.h(1, parameterizedType), annotationArr), ((u) annotation).encoded());
                }
                throw Utils.p(this.b, i, "@QueryMap keys must be of type String: " + typeH, new Object[0]);
            }
            if (annotation instanceof ff.i) {
                j(i, type);
                String strValue3 = ((ff.i) annotation).value();
                Class<?> clsI4 = Utils.i(type);
                if (!Iterable.class.isAssignableFrom(clsI4)) {
                    return clsI4.isArray() ? new ParameterHandler.Header(strValue3, this.a.j(a(clsI4.getComponentType()), annotationArr)).b() : new ParameterHandler.Header(strValue3, this.a.j(type, annotationArr));
                }
                if (type instanceof ParameterizedType) {
                    return new ParameterHandler.Header(strValue3, this.a.j(Utils.h(0, (ParameterizedType) type), annotationArr)).c();
                }
                throw Utils.p(this.b, i, clsI4.getSimpleName() + " must include generic type (e.g., " + clsI4.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof ff.j) {
                if (type == Headers.class) {
                    return new ParameterHandler.Headers(this.b, i);
                }
                j(i, type);
                Class<?> clsI5 = Utils.i(type);
                if (!Map.class.isAssignableFrom(clsI5)) {
                    throw Utils.p(this.b, i, "@HeaderMap parameter type must be Map.", new Object[0]);
                }
                Type typeJ2 = Utils.j(type, clsI5, Map.class);
                if (!(typeJ2 instanceof ParameterizedType)) {
                    throw Utils.p(this.b, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) typeJ2;
                Type typeH2 = Utils.h(0, parameterizedType2);
                if (String.class == typeH2) {
                    return new ParameterHandler.HeaderMap(this.b, i, this.a.j(Utils.h(1, parameterizedType2), annotationArr));
                }
                throw Utils.p(this.b, i, "@HeaderMap keys must be of type String: " + typeH2, new Object[0]);
            }
            if (annotation instanceof ff.c) {
                j(i, type);
                if (!this.p) {
                    throw Utils.p(this.b, i, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                ff.c cVar = (ff.c) annotation;
                String strValue4 = cVar.value();
                boolean zEncoded3 = cVar.encoded();
                this.f = true;
                Class<?> clsI6 = Utils.i(type);
                if (!Iterable.class.isAssignableFrom(clsI6)) {
                    return clsI6.isArray() ? new ParameterHandler.Field(strValue4, this.a.j(a(clsI6.getComponentType()), annotationArr), zEncoded3).b() : new ParameterHandler.Field(strValue4, this.a.j(type, annotationArr), zEncoded3);
                }
                if (type instanceof ParameterizedType) {
                    return new ParameterHandler.Field(strValue4, this.a.j(Utils.h(0, (ParameterizedType) type), annotationArr), zEncoded3).c();
                }
                throw Utils.p(this.b, i, clsI6.getSimpleName() + " must include generic type (e.g., " + clsI6.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof ff.d) {
                j(i, type);
                if (!this.p) {
                    throw Utils.p(this.b, i, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> clsI7 = Utils.i(type);
                if (!Map.class.isAssignableFrom(clsI7)) {
                    throw Utils.p(this.b, i, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type typeJ3 = Utils.j(type, clsI7, Map.class);
                if (!(typeJ3 instanceof ParameterizedType)) {
                    throw Utils.p(this.b, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) typeJ3;
                Type typeH3 = Utils.h(0, parameterizedType3);
                if (String.class == typeH3) {
                    Converter converterJ = this.a.j(Utils.h(1, parameterizedType3), annotationArr);
                    this.f = true;
                    return new ParameterHandler.FieldMap(this.b, i, converterJ, ((ff.d) annotation).encoded());
                }
                throw Utils.p(this.b, i, "@FieldMap keys must be of type String: " + typeH3, new Object[0]);
            }
            if (annotation instanceof q) {
                j(i, type);
                if (!this.f6q) {
                    throw Utils.p(this.b, i, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
                q qVar = (q) annotation;
                this.g = true;
                String strValue5 = qVar.value();
                Class<?> clsI8 = Utils.i(type);
                if (strValue5.isEmpty()) {
                    if (!Iterable.class.isAssignableFrom(clsI8)) {
                        if (clsI8.isArray()) {
                            if (MultipartBody.Part.class.isAssignableFrom(clsI8.getComponentType())) {
                                return ParameterHandler.RawPart.a.b();
                            }
                            throw Utils.p(this.b, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        if (MultipartBody.Part.class.isAssignableFrom(clsI8)) {
                            return ParameterHandler.RawPart.a;
                        }
                        throw Utils.p(this.b, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    if (type instanceof ParameterizedType) {
                        if (MultipartBody.Part.class.isAssignableFrom(Utils.i(Utils.h(0, (ParameterizedType) type)))) {
                            return ParameterHandler.RawPart.a.c();
                        }
                        throw Utils.p(this.b, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    throw Utils.p(this.b, i, clsI8.getSimpleName() + " must include generic type (e.g., " + clsI8.getSimpleName() + "<String>)", new Object[0]);
                }
                Headers headersOf = Headers.of(new String[]{"Content-Disposition", "form-data; name=\"" + strValue5 + "\"", "Content-Transfer-Encoding", qVar.encoding()});
                if (!Iterable.class.isAssignableFrom(clsI8)) {
                    if (!clsI8.isArray()) {
                        if (MultipartBody.Part.class.isAssignableFrom(clsI8)) {
                            throw Utils.p(this.b, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                        return new ParameterHandler.Part(this.b, i, headersOf, this.a.h(type, annotationArr, this.c));
                    }
                    Class<?> clsA = a(clsI8.getComponentType());
                    if (MultipartBody.Part.class.isAssignableFrom(clsA)) {
                        throw Utils.p(this.b, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new ParameterHandler.Part(this.b, i, headersOf, this.a.h(clsA, annotationArr, this.c)).b();
                }
                if (type instanceof ParameterizedType) {
                    Type typeH4 = Utils.h(0, (ParameterizedType) type);
                    if (MultipartBody.Part.class.isAssignableFrom(Utils.i(typeH4))) {
                        throw Utils.p(this.b, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new ParameterHandler.Part(this.b, i, headersOf, this.a.h(typeH4, annotationArr, this.c)).c();
                }
                throw Utils.p(this.b, i, clsI8.getSimpleName() + " must include generic type (e.g., " + clsI8.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof r) {
                j(i, type);
                if (!this.f6q) {
                    throw Utils.p(this.b, i, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                }
                this.g = true;
                Class<?> clsI9 = Utils.i(type);
                if (!Map.class.isAssignableFrom(clsI9)) {
                    throw Utils.p(this.b, i, "@PartMap parameter type must be Map.", new Object[0]);
                }
                Type typeJ4 = Utils.j(type, clsI9, Map.class);
                if (!(typeJ4 instanceof ParameterizedType)) {
                    throw Utils.p(this.b, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType4 = (ParameterizedType) typeJ4;
                Type typeH5 = Utils.h(0, parameterizedType4);
                if (String.class == typeH5) {
                    Type typeH6 = Utils.h(1, parameterizedType4);
                    if (MultipartBody.Part.class.isAssignableFrom(Utils.i(typeH6))) {
                        throw Utils.p(this.b, i, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                    }
                    return new ParameterHandler.PartMap(this.b, i, this.a.h(typeH6, annotationArr, this.c), ((r) annotation).encoding());
                }
                throw Utils.p(this.b, i, "@PartMap keys must be of type String: " + typeH5, new Object[0]);
            }
            if (annotation instanceof ff.a) {
                j(i, type);
                if (this.p || this.f6q) {
                    throw Utils.p(this.b, i, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                }
                if (this.h) {
                    throw Utils.p(this.b, i, "Multiple @Body method annotations found.", new Object[0]);
                }
                try {
                    Converter converterH = this.a.h(type, annotationArr, this.c);
                    this.h = true;
                    return new ParameterHandler.Body(this.b, i, converterH);
                } catch (RuntimeException e) {
                    throw Utils.q(this.b, e, i, "Unable to create @Body converter for %s", type);
                }
            }
            if (!(annotation instanceof x)) {
                return null;
            }
            j(i, type);
            Class<?> clsI10 = Utils.i(type);
            for (int i2 = i - 1; i2 >= 0; i2--) {
                ParameterHandler<?> parameterHandler = this.v[i2];
                if ((parameterHandler instanceof ParameterHandler.Tag) && ((ParameterHandler.Tag) parameterHandler).a.equals(clsI10)) {
                    throw Utils.p(this.b, i, "@Tag type " + clsI10.getName() + " is duplicate of parameter #" + (i2 + 1) + " and would always overwrite its value.", new Object[0]);
                }
            }
            return new ParameterHandler.Tag(clsI10);
        }

        static Set<String> h(String str) {
            Matcher matcher = x.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        private void i(int i, String str) {
            if (!y.matcher(str).matches()) {
                throw Utils.p(this.b, i, "@Path parameter name must match %s. Found: %s", x.pattern(), str);
            }
            if (!this.u.contains(str)) {
                throw Utils.p(this.b, i, "URL \"%s\" does not contain \"{%s}\".", this.f7r, str);
            }
        }

        RequestFactory b() {
            for (Annotation annotation : this.c) {
                e(annotation);
            }
            if (this.n == null) {
                throw Utils.n(this.b, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.o) {
                if (this.f6q) {
                    throw Utils.n(this.b, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.p) {
                    throw Utils.n(this.b, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.d.length;
            this.v = new ParameterHandler[length];
            int i = length - 1;
            int i2 = 0;
            while (true) {
                boolean z = true;
                if (i2 >= length) {
                    break;
                }
                ParameterHandler<?>[] parameterHandlerArr = this.v;
                Type type = this.e[i2];
                Annotation[] annotationArr = this.d[i2];
                if (i2 != i) {
                    z = false;
                }
                parameterHandlerArr[i2] = f(i2, type, annotationArr, z);
                i2++;
            }
            if (this.f7r == null && !this.m) {
                throw Utils.n(this.b, "Missing either @%s URL or @Url parameter.", this.n);
            }
            boolean z2 = this.p;
            if (!z2 && !this.f6q && !this.o && this.h) {
                throw Utils.n(this.b, "Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z2 && !this.f) {
                throw Utils.n(this.b, "Form-encoded method must contain at least one @Field.", new Object[0]);
            }
            if (!this.f6q || this.g) {
                return new RequestFactory(this);
            }
            throw Utils.n(this.b, "Multipart method must contain at least one @Part.", new Object[0]);
        }

        Builder(Retrofit retrofit, Method method) {
            this.a = retrofit;
            this.b = method;
            this.c = method.getAnnotations();
            this.e = method.getGenericParameterTypes();
            this.d = method.getParameterAnnotations();
        }

        private void j(int i, Type type) {
            if (!Utils.k(type)) {
            } else {
                throw Utils.p(this.b, i, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }
    }

    static RequestFactory b(Retrofit retrofit, Method method) {
        return new Builder(retrofit, method).b();
    }

    Request a(Object[] objArr) {
        ParameterHandler<?>[] parameterHandlerArr = this.j;
        int length = objArr.length;
        if (length != parameterHandlerArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + parameterHandlerArr.length + ")");
        }
        RequestBuilder requestBuilder = new RequestBuilder(this.c, this.b, this.d, this.e, this.f, this.g, this.h, this.i);
        if (this.k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            parameterHandlerArr[i].a(requestBuilder, objArr[i]);
        }
        return requestBuilder.k().tag(Invocation.class, new Invocation(this.a, arrayList)).build();
    }

    RequestFactory(Builder builder) {
        this.a = builder.b;
        this.b = builder.a.c;
        this.c = builder.n;
        this.d = builder.f7r;
        this.e = builder.f8s;
        this.f = builder.t;
        this.g = builder.o;
        this.h = builder.p;
        this.i = builder.f6q;
        this.j = builder.v;
        this.k = builder.w;
    }
}
