package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Deprecated
final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static a f18c = new a();
    private final Map<Class<?>, C0001a> a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, Boolean> f19b = new HashMap();

    /* JADX INFO: renamed from: androidx.lifecycle.a$a, reason: collision with other inner class name */
    @Deprecated
    static class C0001a {
        final Map<d.a, List<b>> a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map<b, d.a> f20b;

        private static void b(List<b> list, i iVar, d.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).a(iVar, aVar, obj);
                }
            }
        }

        void a(i iVar, d.a aVar, Object obj) {
            b(this.a.get(aVar), iVar, aVar, obj);
            b(this.a.get(d.a.ON_ANY), iVar, aVar, obj);
        }

        C0001a(Map<b, d.a> map) {
            this.f20b = map;
            for (Map.Entry<b, d.a> entry : map.entrySet()) {
                d.a value = entry.getValue();
                List<b> arrayList = this.a.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.a.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }
    }

    @Deprecated
    static final class b {
        final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Method f21b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.f21b.getName().equals(bVar.f21b.getName());
        }

        void a(i iVar, d.a aVar, Object obj) {
            try {
                int i = this.a;
                if (i == 0) {
                    this.f21b.invoke(obj, new Object[0]);
                } else if (i == 1) {
                    this.f21b.invoke(obj, iVar);
                } else {
                    if (i != 2) {
                        return;
                    }
                    this.f21b.invoke(obj, iVar, aVar);
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e2) {
                throw new RuntimeException("Failed to call observer method", e2.getCause());
            }
        }

        public int hashCode() {
            return (this.a * 31) + this.f21b.getName().hashCode();
        }

        b(int i, Method method) {
            this.a = i;
            this.f21b = method;
            method.setAccessible(true);
        }
    }

    C0001a c(Class<?> cls) {
        C0001a c0001a = this.a.get(cls);
        return c0001a != null ? c0001a : a(cls, null);
    }

    boolean d(Class<?> cls) {
        Boolean bool = this.f19b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrB = b(cls);
        for (Method method : methodArrB) {
            if (((p) method.getAnnotation(p.class)) != null) {
                a(cls, methodArrB);
                return true;
            }
        }
        this.f19b.put(cls, Boolean.FALSE);
        return false;
    }

    a() {
    }

    private C0001a a(Class<?> cls, Method[] methodArr) {
        int i;
        C0001a c0001aC;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (c0001aC = c(superclass)) != null) {
            map.putAll(c0001aC.f20b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<b, d.a> entry : c(cls2).f20b.entrySet()) {
                e(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            p pVar = (p) method.getAnnotation(p.class);
            if (pVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (i.class.isAssignableFrom(parameterTypes[0])) {
                        i = 1;
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                } else {
                    i = 0;
                }
                d.a aVarValue = pVar.value();
                if (parameterTypes.length > 1) {
                    if (d.a.class.isAssignableFrom(parameterTypes[1])) {
                        if (aVarValue == d.a.ON_ANY) {
                            i = 2;
                        } else {
                            throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                        }
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                }
                if (parameterTypes.length <= 2) {
                    e(map, new b(i, method), aVarValue, cls);
                    z = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        C0001a c0001a = new C0001a(map);
        this.a.put(cls, c0001a);
        this.f19b.put(cls, Boolean.valueOf(z));
        return c0001a;
    }

    private Method[] b(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
        }
    }

    private void e(Map<b, d.a> map, b bVar, d.a aVar, Class<?> cls) {
        d.a aVar2 = map.get(bVar);
        if (aVar2 != null && aVar != aVar2) {
            throw new IllegalArgumentException("Method " + bVar.f21b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
        }
        if (aVar2 == null) {
            map.put(bVar, aVar);
        }
    }
}
