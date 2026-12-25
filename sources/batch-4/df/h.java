package df;

import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import retrofit2.CallAdapter;
import retrofit2.Response;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h extends CallAdapter.Factory {

    @Nullable
    private final Scheduler a;
    private final boolean b;

    public static h d() {
        return new h(null, false);
    }

    private h(@Nullable Scheduler scheduler, boolean z) {
        this.a = scheduler;
        this.b = z;
    }

    @Override // retrofit2.CallAdapter.Factory
    @Nullable
    public CallAdapter<?, ?> a(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        boolean z;
        boolean z2;
        boolean z3;
        Type typeB;
        boolean z4;
        boolean z5;
        String str;
        Class<?> clsC = CallAdapter.Factory.c(type);
        if (clsC == Completable.class) {
            return new g(Void.class, this.a, this.b, false, true, false, false, false, true);
        }
        if (clsC == Flowable.class) {
            z = true;
        } else {
            z = false;
        }
        if (clsC == Single.class) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (clsC == Maybe.class) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (clsC != Observable.class && !z && !z2 && !z3) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            if (!z) {
                if (!z2) {
                    if (z3) {
                        str = "Maybe";
                    } else {
                        str = "Observable";
                    }
                } else {
                    str = "Single";
                }
            } else {
                str = "Flowable";
            }
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type typeB2 = CallAdapter.Factory.b(0, (ParameterizedType) type);
        Class<?> clsC2 = CallAdapter.Factory.c(typeB2);
        if (clsC2 == Response.class) {
            if (typeB2 instanceof ParameterizedType) {
                typeB = CallAdapter.Factory.b(0, (ParameterizedType) typeB2);
                z4 = false;
            } else {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
        } else {
            if (clsC2 == e.class) {
                if (typeB2 instanceof ParameterizedType) {
                    typeB = CallAdapter.Factory.b(0, (ParameterizedType) typeB2);
                    z4 = true;
                } else {
                    throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
                }
            } else {
                typeB = typeB2;
                z4 = false;
                z5 = true;
            }
            return new g(typeB, this.a, this.b, z4, z5, z, z2, z3, false);
        }
        z5 = false;
        return new g(typeB, this.a, this.b, z4, z5, z, z2, z3, false);
    }
}
