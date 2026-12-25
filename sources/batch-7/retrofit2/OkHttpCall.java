package retrofit2;

import java.io.IOException;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.ResponseBody;
import okio.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class OkHttpCall<T> implements Call<T> {
    private final RequestFactory a;
    private final Object[] b;
    private final okhttp3.Call.Factory c;
    private final Converter<ResponseBody, T> d;
    private volatile boolean e;

    @GuardedBy("this")
    @Nullable
    private okhttp3.Call f;

    @GuardedBy("this")
    @Nullable
    private Throwable g;

    @GuardedBy("this")
    private boolean h;

    static final class ExceptionCatchingResponseBody extends ResponseBody {
        private final ResponseBody a;
        private final okio.e b;

        @Nullable
        IOException c;

        void a() throws IOException {
            IOException iOException = this.c;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.a.close();
        }

        public long contentLength() {
            return this.a.contentLength();
        }

        public MediaType contentType() {
            return this.a.contentType();
        }

        public okio.e source() {
            return this.b;
        }

        ExceptionCatchingResponseBody(ResponseBody responseBody) {
            this.a = responseBody;
            this.b = l.d(new okio.h(responseBody.source()) { // from class: retrofit2.OkHttpCall.ExceptionCatchingResponseBody.1
                public long read(okio.c cVar, long j) throws IOException {
                    try {
                        return super.read(cVar, j);
                    } catch (IOException e) {
                        ExceptionCatchingResponseBody.this.c = e;
                        throw e;
                    }
                }
            });
        }
    }

    static final class NoContentResponseBody extends ResponseBody {

        @Nullable
        private final MediaType a;
        private final long b;

        public long contentLength() {
            return this.b;
        }

        public MediaType contentType() {
            return this.a;
        }

        public okio.e source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }

        NoContentResponseBody(@Nullable MediaType mediaType, long j) {
            this.a = mediaType;
            this.b = j;
        }
    }

    @Override // retrofit2.Call
    public void cancel() {
        okhttp3.Call call;
        this.e = true;
        synchronized (this) {
            call = this.f;
        }
        if (call != null) {
            call.cancel();
        }
    }

    @Override // retrofit2.Call
    public Response<T> execute() {
        okhttp3.Call callB;
        synchronized (this) {
            if (this.h) {
                throw new IllegalStateException("Already executed.");
            }
            this.h = true;
            Throwable th = this.g;
            if (th != null) {
                if (th instanceof IOException) {
                    throw ((IOException) th);
                }
                if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                }
                throw ((Error) th);
            }
            callB = this.f;
            if (callB == null) {
                try {
                    callB = b();
                    this.f = callB;
                } catch (IOException | Error | RuntimeException e) {
                    Utils.t(e);
                    this.g = e;
                    throw e;
                }
            }
        }
        if (this.e) {
            callB.cancel();
        }
        return c(callB.execute());
    }

    @Override // retrofit2.Call
    public synchronized Request request() {
        Throwable e;
        okhttp3.Call call = this.f;
        if (call != null) {
            return call.request();
        }
        Throwable th = this.g;
        if (th != null) {
            if (th instanceof IOException) {
                throw new RuntimeException("Unable to create request.", this.g);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            okhttp3.Call callB = b();
            this.f = callB;
            return callB.request();
        } catch (IOException e2) {
            this.g = e2;
            throw new RuntimeException("Unable to create request.", e2);
        } catch (Error e3) {
            e = e3;
            Utils.t(e);
            this.g = e;
            throw e;
        } catch (RuntimeException e4) {
            e = e4;
            Utils.t(e);
            this.g = e;
            throw e;
        }
    }

    private okhttp3.Call b() {
        okhttp3.Call callNewCall = this.c.newCall(this.a.a(this.b));
        if (callNewCall != null) {
            return callNewCall;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    @Override // retrofit2.Call
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public OkHttpCall<T> clone() {
        return new OkHttpCall<>(this.a, this.b, this.c, this.d);
    }

    @Override // retrofit2.Call
    public boolean isCanceled() {
        boolean z = true;
        if (this.e) {
            return true;
        }
        synchronized (this) {
            okhttp3.Call call = this.f;
            if (call == null || !call.isCanceled()) {
                z = false;
            }
        }
        return z;
    }

    @Override // retrofit2.Call
    public void w(final Callback<T> callback) {
        okhttp3.Call call;
        Throwable th;
        Utils.b(callback, "callback == null");
        synchronized (this) {
            if (this.h) {
                throw new IllegalStateException("Already executed.");
            }
            this.h = true;
            call = this.f;
            th = this.g;
            if (call == null && th == null) {
                try {
                    okhttp3.Call callB = b();
                    this.f = callB;
                    call = callB;
                } catch (Throwable th2) {
                    th = th2;
                    Utils.t(th);
                    this.g = th;
                }
            }
        }
        if (th != null) {
            callback.a(this, th);
            return;
        }
        if (this.e) {
            call.cancel();
        }
        call.enqueue(new okhttp3.Callback() { // from class: retrofit2.OkHttpCall.1
            private void a(Throwable th3) {
                try {
                    callback.a(OkHttpCall.this, th3);
                } catch (Throwable th4) {
                    Utils.t(th4);
                    th4.printStackTrace();
                }
            }

            public void onResponse(okhttp3.Call call2, okhttp3.Response response) {
                try {
                    try {
                        callback.b(OkHttpCall.this, OkHttpCall.this.c(response));
                    } catch (Throwable th3) {
                        Utils.t(th3);
                        th3.printStackTrace();
                    }
                } catch (Throwable th4) {
                    Utils.t(th4);
                    a(th4);
                }
            }

            public void onFailure(okhttp3.Call call2, IOException iOException) {
                a(iOException);
            }
        });
    }

    OkHttpCall(RequestFactory requestFactory, Object[] objArr, okhttp3.Call.Factory factory, Converter<ResponseBody, T> converter) {
        this.a = requestFactory;
        this.b = objArr;
        this.c = factory;
        this.d = converter;
    }

    Response<T> c(okhttp3.Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        okhttp3.Response responseBuild = response.newBuilder().body(new NoContentResponseBody(responseBodyBody.contentType(), responseBodyBody.contentLength())).build();
        int iCode = responseBuild.code();
        if (iCode >= 200 && iCode < 300) {
            if (iCode != 204 && iCode != 205) {
                ExceptionCatchingResponseBody exceptionCatchingResponseBody = new ExceptionCatchingResponseBody(responseBodyBody);
                try {
                    return Response.f(this.d.a(exceptionCatchingResponseBody), responseBuild);
                } catch (RuntimeException e) {
                    exceptionCatchingResponseBody.a();
                    throw e;
                }
            }
            responseBodyBody.close();
            return Response.f(null, responseBuild);
        }
        try {
            return Response.c(Utils.a(responseBodyBody), responseBuild);
        } finally {
            responseBodyBody.close();
        }
    }
}
