package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@IgnoreJRERequirement
final class CompletableFutureCallAdapterFactory extends CallAdapter.Factory {
    static final CallAdapter.Factory a = new CompletableFutureCallAdapterFactory();

    @IgnoreJRERequirement
    private static final class BodyCallAdapter<R> implements CallAdapter<R, CompletableFuture<R>> {
        private final Type a;

        public Type a() {
            return this.a;
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public CompletableFuture<R> b(final Call<R> call) {
            final CompletableFuture<R> completableFuture = new CompletableFuture<R>() { // from class: retrofit2.CompletableFutureCallAdapterFactory.BodyCallAdapter.1
                @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
                public boolean cancel(boolean z) {
                    if (z) {
                        call.cancel();
                    }
                    return super.cancel(z);
                }
            };
            call.w(new Callback<R>() { // from class: retrofit2.CompletableFutureCallAdapterFactory.BodyCallAdapter.2
                public void a(Call<R> call2, Throwable th) {
                    completableFuture.completeExceptionally(th);
                }

                public void b(Call<R> call2, Response<R> response) {
                    if (response.d()) {
                        completableFuture.complete(response.a());
                    } else {
                        completableFuture.completeExceptionally(new HttpException(response));
                    }
                }
            });
            return completableFuture;
        }

        BodyCallAdapter(Type type) {
            this.a = type;
        }
    }

    @IgnoreJRERequirement
    private static final class ResponseCallAdapter<R> implements CallAdapter<R, CompletableFuture<Response<R>>> {
        private final Type a;

        public Type a() {
            return this.a;
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public CompletableFuture<Response<R>> b(final Call<R> call) {
            final CompletableFuture<Response<R>> completableFuture = new CompletableFuture<Response<R>>() { // from class: retrofit2.CompletableFutureCallAdapterFactory.ResponseCallAdapter.1
                @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
                public boolean cancel(boolean z) {
                    if (z) {
                        call.cancel();
                    }
                    return super.cancel(z);
                }
            };
            call.w(new Callback<R>() { // from class: retrofit2.CompletableFutureCallAdapterFactory.ResponseCallAdapter.2
                public void a(Call<R> call2, Throwable th) {
                    completableFuture.completeExceptionally(th);
                }

                public void b(Call<R> call2, Response<R> response) {
                    completableFuture.complete(response);
                }
            });
            return completableFuture;
        }

        ResponseCallAdapter(Type type) {
            this.a = type;
        }
    }

    CompletableFutureCallAdapterFactory() {
    }

    @Nullable
    public CallAdapter<?, ?> a(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (CallAdapter.Factory.c(type) != a.a()) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            Type typeB = CallAdapter.Factory.b(0, (ParameterizedType) type);
            if (CallAdapter.Factory.c(typeB) != Response.class) {
                return new BodyCallAdapter(typeB);
            }
            if (typeB instanceof ParameterizedType) {
                return new ResponseCallAdapter(CallAdapter.Factory.b(0, (ParameterizedType) typeB));
            }
            throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
        }
        throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
    }
}
