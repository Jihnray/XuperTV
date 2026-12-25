package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l {
    public static final l a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Class<?>, Integer> f27b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<Class<?>, List<Constructor<? extends c>>> f28c = new HashMap();

    private l() {
    }

    private final c a(Constructor<? extends c> constructor, Object obj) {
        try {
            c cVarNewInstance = constructor.newInstance(obj);
            kotlin.jvm.internal.k.e(cVarNewInstance, "{\n            constructo…tance(`object`)\n        }");
            return cVarNewInstance;
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    public static final String c(String str) {
        kotlin.jvm.internal.k.f(str, "className");
        return me.l.m(str, ".", "_", false, 4, null) + "_LifecycleAdapter";
    }

    private final int d(Class<?> cls) {
        Map<Class<?>, Integer> map = f27b;
        Integer num = map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iG = g(cls);
        map.put(cls, Integer.valueOf(iG));
        return iG;
    }

    private final boolean e(Class<?> cls) {
        return cls != null && h.class.isAssignableFrom(cls);
    }

    public static final g f(Object obj) {
        kotlin.jvm.internal.k.f(obj, "object");
        boolean z = obj instanceof g;
        boolean z2 = obj instanceof b;
        if (z && z2) {
            return new DefaultLifecycleObserverAdapter((b) obj, (g) obj);
        }
        if (z2) {
            return new DefaultLifecycleObserverAdapter((b) obj, null);
        }
        if (z) {
            return (g) obj;
        }
        Class<?> cls = obj.getClass();
        l lVar = a;
        if (lVar.d(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(obj);
        }
        List<Constructor<? extends c>> list = f28c.get(cls);
        kotlin.jvm.internal.k.c(list);
        List<Constructor<? extends c>> list2 = list;
        if (list2.size() == 1) {
            return new SingleGeneratedAdapterObserver(lVar.a(list2.get(0), obj));
        }
        int size = list2.size();
        c[] cVarArr = new c[size];
        for (int i = 0; i < size; i++) {
            cVarArr[i] = a.a(list2.get(i), obj);
        }
        return new CompositeGeneratedAdaptersObserver(cVarArr);
    }

    private final Constructor<? extends c> b(Class<?> cls) {
        String name;
        boolean z;
        boolean z2;
        try {
            Package r0 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            if (r0 != null) {
                name = r0.getName();
            } else {
                name = "";
            }
            kotlin.jvm.internal.k.e(name, "fullPackage");
            if (name.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                kotlin.jvm.internal.k.e(canonicalName, "name");
                canonicalName = canonicalName.substring(name.length() + 1);
                kotlin.jvm.internal.k.e(canonicalName, "this as java.lang.String).substring(startIndex)");
            }
            kotlin.jvm.internal.k.e(canonicalName, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
            String strC = c(canonicalName);
            if (name.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                strC = name + '.' + strC;
            }
            Class<?> cls2 = Class.forName(strC);
            kotlin.jvm.internal.k.d(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
                return declaredConstructor;
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    private final int g(Class<?> cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends c> constructorB = b(cls);
        if (constructorB != null) {
            f28c.put(cls, ud.j.b(constructorB));
            return 2;
        }
        if (a.f18c.d(cls)) {
            return 1;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (e(superclass)) {
            kotlin.jvm.internal.k.e(superclass, "superclass");
            if (d(superclass) == 1) {
                return 1;
            }
            List<Constructor<? extends c>> list = f28c.get(superclass);
            kotlin.jvm.internal.k.c(list);
            arrayList = new ArrayList(list);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        kotlin.jvm.internal.k.e(interfaces, "klass.interfaces");
        for (Class<?> cls2 : interfaces) {
            if (e(cls2)) {
                kotlin.jvm.internal.k.e(cls2, "intrface");
                if (d(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                List<Constructor<? extends c>> list2 = f28c.get(cls2);
                kotlin.jvm.internal.k.c(list2);
                arrayList.addAll(list2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f28c.put(cls, arrayList);
        return 2;
    }
}
