package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final Class<?> f1159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final Field f1160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final Field f1161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final Method f1162d;
    protected static final Method e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final Method f1163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Handler f1164g = new Handler(Looper.getMainLooper());

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f1165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f1166b;

        a(d dVar, Object obj) {
            this.f1165a = dVar;
            this.f1166b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1165a.f1171a = this.f1166b;
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Application f1167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f1168b;

        b(Application application, d dVar) {
            this.f1167a = application;
            this.f1168b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1167a.unregisterActivityLifecycleCallbacks(this.f1168b);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f1169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f1170b;

        c(Object obj, Object obj2) {
            this.f1169a = obj;
            this.f1170b = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = e.f1162d;
                if (method != null) {
                    method.invoke(this.f1169a, this.f1170b, Boolean.FALSE, "AppCompat recreation");
                } else {
                    e.e.invoke(this.f1169a, this.f1170b, Boolean.FALSE);
                }
            } catch (RuntimeException e) {
                if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                    throw e;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
            }
        }
    }

    private static final class d implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Activity f1172b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f1173c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f1174d = false;
        private boolean e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f1175f = false;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f1172b == activity) {
                this.f1172b = null;
                this.e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.e || this.f1175f || this.f1174d || !e.h(this.f1171a, this.f1173c, activity)) {
                return;
            }
            this.f1175f = true;
            this.f1171a = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f1172b == activity) {
                this.f1174d = true;
            }
        }

        d(Activity activity) {
            this.f1172b = activity;
            this.f1173c = activity.hashCode();
        }
    }

    private static Method c(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    protected static boolean h(Object obj, int i, Activity activity) {
        try {
            Object obj2 = f1161c.get(activity);
            if (obj2 == obj && activity.hashCode() == i) {
                f1164g.postAtFrontOfQueue(new c(f1160b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    static {
        Class<?> clsA = a();
        f1159a = clsA;
        f1160b = b();
        f1161c = f();
        f1162d = d(clsA);
        e = c(clsA);
        f1163f = e(clsA);
    }

    private static Class<?> a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method e(Class<?> cls) {
        if (g() && cls != null) {
            try {
                Class<?> cls2 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        int i = Build.VERSION.SDK_INT;
        return i == 26 || i == 27;
    }

    static boolean i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (g() && f1163f == null) {
            return false;
        }
        if (e == null && f1162d == null) {
            return false;
        }
        try {
            Object obj2 = f1161c.get(activity);
            if (obj2 == null || (obj = f1160b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            d dVar = new d(activity);
            application.registerActivityLifecycleCallbacks(dVar);
            f1164g.post(new a(dVar, obj2));
            try {
                if (g()) {
                    Method method = f1163f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                return true;
            } finally {
                f1164g.post(new b(application, dVar));
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
