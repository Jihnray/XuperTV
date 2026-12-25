package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k0.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    private static volatile a d;
    private static final Object e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Context f165c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set<Class<? extends j0.a<?>>> f164b = new HashSet();
    final Map<Class<?>, Object> a = new HashMap();

    public static a d(Context context) {
        if (d == null) {
            synchronized (e) {
                if (d == null) {
                    d = new a(context);
                }
            }
        }
        return d;
    }

    void a() {
        try {
            try {
                b.a("Startup");
                b(this.f165c.getPackageManager().getProviderInfo(new ComponentName(this.f165c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
                b.b();
            } catch (PackageManager.NameNotFoundException e2) {
                throw new j0.b(e2);
            }
        } catch (Throwable th) {
            b.b();
            throw th;
        }
    }

    void b(Bundle bundle) {
        String string = this.f165c.getString(R$string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (j0.a.class.isAssignableFrom(cls)) {
                            this.f164b.add((Class<? extends j0.a<?>>) cls);
                        }
                    }
                }
                Iterator<Class<? extends j0.a<?>>> it = this.f164b.iterator();
                while (it.hasNext()) {
                    c(it.next(), hashSet);
                }
            } catch (ClassNotFoundException e2) {
                throw new j0.b(e2);
            }
        }
    }

    a(Context context) {
        this.f165c = context.getApplicationContext();
    }

    private <T> T c(Class<? extends j0.a<?>> cls, Set<Class<?>> set) {
        T t;
        try {
            if (b.d()) {
                b.a(cls.getSimpleName());
            }
            if (!set.contains(cls)) {
                if (!this.a.containsKey(cls)) {
                    set.add(cls);
                    try {
                        j0.a<?> aVarNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        List<Class<? extends j0.a<?>>> listA = aVarNewInstance.a();
                        if (!listA.isEmpty()) {
                            for (Class<? extends j0.a<?>> cls2 : listA) {
                                if (!this.a.containsKey(cls2)) {
                                    c(cls2, set);
                                }
                            }
                        }
                        t = (T) aVarNewInstance.create(this.f165c);
                        set.remove(cls);
                        this.a.put(cls, t);
                    } catch (Throwable th) {
                        throw new j0.b(th);
                    }
                } else {
                    t = (T) this.a.get(cls);
                }
                b.b();
                return t;
            }
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        } catch (Throwable th2) {
            b.b();
            throw th2;
        }
    }
}
