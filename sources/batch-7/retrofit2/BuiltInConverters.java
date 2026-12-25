package retrofit2;

import ff.w;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class BuiltInConverters extends Converter.Factory {
    private boolean a = true;

    static final class RequestBodyConverter implements Converter<RequestBody, RequestBody> {
        static final RequestBodyConverter a = new RequestBodyConverter();

        RequestBodyConverter() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public RequestBody a(RequestBody requestBody) {
            return requestBody;
        }
    }

    static final class StreamingResponseBodyConverter implements Converter<ResponseBody, ResponseBody> {
        static final StreamingResponseBodyConverter a = new StreamingResponseBodyConverter();

        StreamingResponseBodyConverter() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public ResponseBody a(ResponseBody responseBody) {
            return responseBody;
        }
    }

    static final class BufferingResponseBodyConverter implements Converter<ResponseBody, ResponseBody> {
        static final BufferingResponseBodyConverter a = new BufferingResponseBodyConverter();

        BufferingResponseBodyConverter() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public ResponseBody a(ResponseBody responseBody) {
            try {
                return Utils.a(responseBody);
            } finally {
                responseBody.close();
            }
        }
    }

    static final class ToStringConverter implements Converter<Object, String> {
        static final ToStringConverter a = new ToStringConverter();

        ToStringConverter() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public String a(Object obj) {
            return obj.toString();
        }
    }

    static final class UnitResponseBodyConverter implements Converter<ResponseBody, t> {
        static final UnitResponseBodyConverter a = new UnitResponseBodyConverter();

        UnitResponseBodyConverter() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public t a(ResponseBody responseBody) {
            responseBody.close();
            return t.a;
        }
    }

    static final class VoidResponseBodyConverter implements Converter<ResponseBody, Void> {
        static final VoidResponseBodyConverter a = new VoidResponseBodyConverter();

        VoidResponseBodyConverter() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public Void a(ResponseBody responseBody) {
            responseBody.close();
            return null;
        }
    }

    @Nullable
    public Converter<?, RequestBody> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        if (RequestBody.class.isAssignableFrom(Utils.i(type))) {
            return RequestBodyConverter.a;
        }
        return null;
    }

    @Nullable
    public Converter<ResponseBody, ?> d(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (type == ResponseBody.class) {
            return Utils.m(annotationArr, w.class) ? StreamingResponseBodyConverter.a : BufferingResponseBodyConverter.a;
        }
        if (type == Void.class) {
            return VoidResponseBodyConverter.a;
        }
        if (!this.a || type != t.class) {
            return null;
        }
        try {
            return UnitResponseBodyConverter.a;
        } catch (NoClassDefFoundError unused) {
            this.a = false;
            return null;
        }
    }

    BuiltInConverters() {
    }
}
