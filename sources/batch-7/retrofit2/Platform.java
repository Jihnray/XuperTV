package retrofit2;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class Platform {
    private static final Platform a = e();

    static class Android extends Platform {

        static class MainThreadExecutor implements Executor {
            private final Handler a = new Handler(Looper.getMainLooper());

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.a.post(runnable);
            }

            MainThreadExecutor() {
            }
        }

        @Override // retrofit2.Platform
        List<? extends CallAdapter.Factory> a(@Nullable Executor executor) {
            if (executor == null) {
                throw new AssertionError();
            }
            DefaultCallAdapterFactory defaultCallAdapterFactory = new DefaultCallAdapterFactory(executor);
            return Build.VERSION.SDK_INT >= 24 ? Arrays.asList(CompletableFutureCallAdapterFactory.a, defaultCallAdapterFactory) : Collections.singletonList(defaultCallAdapterFactory);
        }

        @Override // retrofit2.Platform
        public Executor b() {
            return new MainThreadExecutor();
        }

        @Override // retrofit2.Platform
        List<? extends Converter.Factory> c() {
            return Build.VERSION.SDK_INT >= 24 ? Collections.singletonList(OptionalConverterFactory.a) : Collections.emptyList();
        }

        @Override // retrofit2.Platform
        int d() {
            return Build.VERSION.SDK_INT >= 24 ? 1 : 0;
        }

        @Override // retrofit2.Platform
        @IgnoreJRERequirement
        boolean h(Method method) {
            if (Build.VERSION.SDK_INT < 24) {
                return false;
            }
            return method.isDefault();
        }

        Android() {
        }
    }

    @IgnoreJRERequirement
    static class Java8 extends Platform {
        @Override // retrofit2.Platform
        int d() {
            return 1;
        }

        @Override // retrofit2.Platform
        List<? extends CallAdapter.Factory> a(@Nullable Executor executor) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(CompletableFutureCallAdapterFactory.a);
            arrayList.add(new DefaultCallAdapterFactory(executor));
            return Collections.unmodifiableList(arrayList);
        }

        @Override // retrofit2.Platform
        List<? extends Converter.Factory> c() {
            return Collections.singletonList(OptionalConverterFactory.a);
        }

        Java8() {
        }

        @Override // retrofit2.Platform
        Object g(Method method, Class<?> cls, Object obj, @Nullable Object... objArr) throws NoSuchMethodException {
            Constructor declaredConstructor = g.a().getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            return h.a(declaredConstructor.newInstance(cls, -1)).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
        }

        @Override // retrofit2.Platform
        boolean h(Method method) {
            return method.isDefault();
        }
    }

    Platform() {
    }

    @Nullable
    Executor b() {
        return null;
    }

    int d() {
        return 0;
    }

    boolean h(Method method) {
        return false;
    }

    private static Platform e() {
        try {
            Class.forName("android.os.Build");
            return new Android();
        } catch (ClassNotFoundException unused) {
            try {
                Class.forName("java.util.Optional");
                return new Java8();
            } catch (ClassNotFoundException unused2) {
                return new Platform();
            }
        }
    }

    static Platform f() {
        return a;
    }

    List<? extends CallAdapter.Factory> a(@Nullable Executor executor) {
        return Collections.singletonList(new DefaultCallAdapterFactory(executor));
    }

    @Nullable
    Object g(Method method, Class<?> cls, Object obj, @Nullable Object... objArr) {
        throw new UnsupportedOperationException();
    }

    List<? extends Converter.Factory> c() {
        return Collections.emptyList();
    }
}
