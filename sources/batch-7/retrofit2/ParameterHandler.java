package retrofit2;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.Nullable;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class ParameterHandler<T> {

    static final class Field<T> extends ParameterHandler<T> {
        private final String a;
        private final Converter<T, String> b;
        private final boolean c;

        @Override // retrofit2.ParameterHandler
        void a(RequestBuilder requestBuilder, @Nullable T t) {
            String str;
            if (t == null || (str = (String) this.b.a(t)) == null) {
                return;
            }
            requestBuilder.a(this.a, str, this.c);
        }

        Field(String str, Converter<T, String> converter, boolean z) {
            this.a = (String) Utils.b(str, "name == null");
            this.b = converter;
            this.c = z;
        }
    }

    static final class Header<T> extends ParameterHandler<T> {
        private final String a;
        private final Converter<T, String> b;

        @Override // retrofit2.ParameterHandler
        void a(RequestBuilder requestBuilder, @Nullable T t) {
            String str;
            if (t == null || (str = (String) this.b.a(t)) == null) {
                return;
            }
            requestBuilder.b(this.a, str);
        }

        Header(String str, Converter<T, String> converter) {
            this.a = (String) Utils.b(str, "name == null");
            this.b = converter;
        }
    }

    static final class Headers extends ParameterHandler<okhttp3.Headers> {
        private final Method a;
        private final int b;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public void a(RequestBuilder requestBuilder, @Nullable okhttp3.Headers headers) {
            if (headers == null) {
                throw Utils.p(this.a, this.b, "Headers parameter must not be null.", new Object[0]);
            }
            requestBuilder.c(headers);
        }

        Headers(Method method, int i) {
            this.a = method;
            this.b = i;
        }
    }

    static final class Part<T> extends ParameterHandler<T> {
        private final Method a;
        private final int b;
        private final okhttp3.Headers c;
        private final Converter<T, RequestBody> d;

        @Override // retrofit2.ParameterHandler
        void a(RequestBuilder requestBuilder, @Nullable T t) {
            if (t == null) {
                return;
            }
            try {
                requestBuilder.d(this.c, (RequestBody) this.d.a(t));
            } catch (IOException e) {
                throw Utils.p(this.a, this.b, "Unable to convert " + t + " to RequestBody", e);
            }
        }

        Part(Method method, int i, okhttp3.Headers headers, Converter<T, RequestBody> converter) {
            this.a = method;
            this.b = i;
            this.c = headers;
            this.d = converter;
        }
    }

    static final class Path<T> extends ParameterHandler<T> {
        private final Method a;
        private final int b;
        private final String c;
        private final Converter<T, String> d;
        private final boolean e;

        @Override // retrofit2.ParameterHandler
        void a(RequestBuilder requestBuilder, @Nullable T t) {
            if (t != null) {
                requestBuilder.f(this.c, (String) this.d.a(t), this.e);
                return;
            }
            throw Utils.p(this.a, this.b, "Path parameter \"" + this.c + "\" value must not be null.", new Object[0]);
        }

        Path(Method method, int i, String str, Converter<T, String> converter, boolean z) {
            this.a = method;
            this.b = i;
            this.c = (String) Utils.b(str, "name == null");
            this.d = converter;
            this.e = z;
        }
    }

    static final class Query<T> extends ParameterHandler<T> {
        private final String a;
        private final Converter<T, String> b;
        private final boolean c;

        @Override // retrofit2.ParameterHandler
        void a(RequestBuilder requestBuilder, @Nullable T t) {
            String str;
            if (t == null || (str = (String) this.b.a(t)) == null) {
                return;
            }
            requestBuilder.g(this.a, str, this.c);
        }

        Query(String str, Converter<T, String> converter, boolean z) {
            this.a = (String) Utils.b(str, "name == null");
            this.b = converter;
            this.c = z;
        }
    }

    static final class QueryName<T> extends ParameterHandler<T> {
        private final Converter<T, String> a;
        private final boolean b;

        @Override // retrofit2.ParameterHandler
        void a(RequestBuilder requestBuilder, @Nullable T t) {
            if (t == null) {
                return;
            }
            requestBuilder.g((String) this.a.a(t), null, this.b);
        }

        QueryName(Converter<T, String> converter, boolean z) {
            this.a = converter;
            this.b = z;
        }
    }

    static final class RawPart extends ParameterHandler<MultipartBody.Part> {
        static final RawPart a = new RawPart();

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public void a(RequestBuilder requestBuilder, @Nullable MultipartBody.Part part) {
            if (part != null) {
                requestBuilder.e(part);
            }
        }

        private RawPart() {
        }
    }

    static final class RelativeUrl extends ParameterHandler<Object> {
        private final Method a;
        private final int b;

        @Override // retrofit2.ParameterHandler
        void a(RequestBuilder requestBuilder, @Nullable Object obj) {
            if (obj == null) {
                throw Utils.p(this.a, this.b, "@Url parameter is null.", new Object[0]);
            }
            requestBuilder.m(obj);
        }

        RelativeUrl(Method method, int i) {
            this.a = method;
            this.b = i;
        }
    }

    static final class Tag<T> extends ParameterHandler<T> {
        final Class<T> a;

        @Override // retrofit2.ParameterHandler
        void a(RequestBuilder requestBuilder, @Nullable T t) {
            requestBuilder.h(this.a, t);
        }

        Tag(Class<T> cls) {
            this.a = cls;
        }
    }

    ParameterHandler() {
    }

    abstract void a(RequestBuilder requestBuilder, @Nullable T t);

    static final class Body<T> extends ParameterHandler<T> {
        private final Method a;
        private final int b;
        private final Converter<T, RequestBody> c;

        @Override // retrofit2.ParameterHandler
        void a(RequestBuilder requestBuilder, @Nullable T t) {
            if (t == null) {
                throw Utils.p(this.a, this.b, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                requestBuilder.l((RequestBody) this.c.a(t));
            } catch (IOException e) {
                throw Utils.q(this.a, e, this.b, "Unable to convert " + t + " to RequestBody", new Object[0]);
            }
        }

        Body(Method method, int i, Converter<T, RequestBody> converter) {
            this.a = method;
            this.b = i;
            this.c = converter;
        }
    }

    static final class FieldMap<T> extends ParameterHandler<Map<String, T>> {
        private final Method a;
        private final int b;
        private final Converter<T, String> c;
        private final boolean d;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public void a(RequestBuilder requestBuilder, @Nullable Map<String, T> map) {
            if (map == null) {
                throw Utils.p(this.a, this.b, "Field map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw Utils.p(this.a, this.b, "Field map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw Utils.p(this.a, this.b, "Field map contained null value for key '" + key + "'.", new Object[0]);
                }
                String str = (String) this.c.a(value);
                if (str == null) {
                    throw Utils.p(this.a, this.b, "Field map value '" + value + "' converted to null by " + this.c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                requestBuilder.a(key, str, this.d);
            }
        }

        FieldMap(Method method, int i, Converter<T, String> converter, boolean z) {
            this.a = method;
            this.b = i;
            this.c = converter;
            this.d = z;
        }
    }

    static final class HeaderMap<T> extends ParameterHandler<Map<String, T>> {
        private final Method a;
        private final int b;
        private final Converter<T, String> c;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public void a(RequestBuilder requestBuilder, @Nullable Map<String, T> map) {
            if (map == null) {
                throw Utils.p(this.a, this.b, "Header map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw Utils.p(this.a, this.b, "Header map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw Utils.p(this.a, this.b, "Header map contained null value for key '" + key + "'.", new Object[0]);
                }
                requestBuilder.b(key, (String) this.c.a(value));
            }
        }

        HeaderMap(Method method, int i, Converter<T, String> converter) {
            this.a = method;
            this.b = i;
            this.c = converter;
        }
    }

    static final class PartMap<T> extends ParameterHandler<Map<String, T>> {
        private final Method a;
        private final int b;
        private final Converter<T, RequestBody> c;
        private final String d;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public void a(RequestBuilder requestBuilder, @Nullable Map<String, T> map) {
            if (map == null) {
                throw Utils.p(this.a, this.b, "Part map was null.", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw Utils.p(this.a, this.b, "Part map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw Utils.p(this.a, this.b, "Part map contained null value for key '" + key + "'.", new Object[0]);
                }
                requestBuilder.d(okhttp3.Headers.of(new String[]{"Content-Disposition", "form-data; name=\"" + key + "\"", "Content-Transfer-Encoding", this.d}), (RequestBody) this.c.a(value));
            }
        }

        PartMap(Method method, int i, Converter<T, RequestBody> converter, String str) {
            this.a = method;
            this.b = i;
            this.c = converter;
            this.d = str;
        }
    }

    static final class QueryMap<T> extends ParameterHandler<Map<String, T>> {
        private final Method a;
        private final int b;
        private final Converter<T, String> c;
        private final boolean d;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public void a(RequestBuilder requestBuilder, @Nullable Map<String, T> map) {
            if (map == null) {
                throw Utils.p(this.a, this.b, "Query map was null", new Object[0]);
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    throw Utils.p(this.a, this.b, "Query map contained null key.", new Object[0]);
                }
                T value = entry.getValue();
                if (value == null) {
                    throw Utils.p(this.a, this.b, "Query map contained null value for key '" + key + "'.", new Object[0]);
                }
                String str = (String) this.c.a(value);
                if (str == null) {
                    throw Utils.p(this.a, this.b, "Query map value '" + value + "' converted to null by " + this.c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                }
                requestBuilder.g(key, str, this.d);
            }
        }

        QueryMap(Method method, int i, Converter<T, String> converter, boolean z) {
            this.a = method;
            this.b = i;
            this.c = converter;
            this.d = z;
        }
    }

    final ParameterHandler<Object> b() {
        return new ParameterHandler<Object>() { // from class: retrofit2.ParameterHandler.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // retrofit2.ParameterHandler
            void a(RequestBuilder requestBuilder, @Nullable Object obj) {
                if (obj == null) {
                    return;
                }
                int length = Array.getLength(obj);
                for (int i = 0; i < length; i++) {
                    ParameterHandler.this.a(requestBuilder, Array.get(obj, i));
                }
            }
        };
    }

    final ParameterHandler<Iterable<T>> c() {
        return new ParameterHandler<Iterable<T>>() { // from class: retrofit2.ParameterHandler.1
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // retrofit2.ParameterHandler
            /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
            public void a(RequestBuilder requestBuilder, @Nullable Iterable<T> iterable) {
                if (iterable == null) {
                    return;
                }
                Iterator<T> it = iterable.iterator();
                while (it.hasNext()) {
                    ParameterHandler.this.a(requestBuilder, it.next());
                }
            }
        };
    }
}
