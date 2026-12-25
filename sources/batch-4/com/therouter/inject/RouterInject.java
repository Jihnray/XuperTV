package com.therouter.inject;

import a.TheRouterServiceProvideInjecter;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import androidx.annotation.Keep;
import dalvik.system.DexFile;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import qb.e;
import rb.d;
import rb.f;
import rb.g;
import rb.i;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class RouterInject {
    private final i<rb.b> a = new i<>(16);
    private final LinkedList<rb.b> b = new LinkedList<>();
    private final d c = new d();

    static final class a extends l implements ee.a<t> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Exception f444e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Exception exc) {
            super(0);
            this.f444e = exc;
        }

        public final void b() {
            this.f444e.printStackTrace();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return t.a;
        }
    }

    static final class b extends l implements ee.a<t> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Exception f445e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Exception exc) {
            super(0);
            this.f445e = exc;
        }

        public final void b() {
            this.f445e.printStackTrace();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return t.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(RouterInject routerInject, Context context) {
        k.f(routerInject, "this$0");
        TheRouterServiceProvideInjecter.trojan();
        if (routerInject.a.isEmpty()) {
            routerInject.i(context);
        }
    }

    private final <T> T e(Class<T> cls, Object... objArr) {
        Class[] clsArr;
        Iterator<rb.b> it = this.b.iterator();
        T t = null;
        while (it.hasNext()) {
            t = (T) it.next().interception(cls, Arrays.copyOf(objArr, objArr.length));
            if (t != null) {
                com.therouter.inject.a.c("mCustomInterceptors::===" + cls + "===" + t.getClass().getSimpleName() + t.hashCode(), null, 2, null);
                return t;
            }
        }
        this.a.readLock().lock();
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            t = (T) ((rb.b) it2.next()).interception(cls, Arrays.copyOf(objArr, objArr.length));
            if (t != null) {
                com.therouter.inject.a.c("interception::===" + cls + "===" + t.getClass().getSimpleName() + t.hashCode(), null, 2, null);
                try {
                    this.a.readLock().unlock();
                } catch (Exception unused) {
                }
                return t;
            }
        }
        try {
            this.a.readLock().unlock();
        } catch (Exception unused2) {
        }
        if (cls.isInterface()) {
            com.therouter.inject.a.c(cls + " is interface, but do not have @ServiceProvider", null, 2, null);
            return t;
        }
        String name = cls.getName();
        k.e(name, "tClass.name");
        if (j(name)) {
            com.therouter.inject.a.c(cls + " is primitive data types, but do not have @ServiceProvider", null, 2, null);
            return t;
        }
        if (!(objArr.length == 0)) {
            clsArr = new Class[objArr.length];
            int length = objArr.length;
            for (int i = 0; i < length; i++) {
                Object obj = objArr[i];
                clsArr[i] = obj != null ? obj.getClass() : null;
            }
        } else {
            clsArr = new Class[0];
        }
        try {
            Constructor<T> declaredConstructor = cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
            k.e(declaredConstructor, "tClass.getDeclaredConstructor(*paramsClass)");
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (Exception e8) {
            com.therouter.inject.a.b(cls.toString() + " do not have @ServiceProvider class. And constructor error::" + e8.getMessage(), new a(e8));
            return t;
        }
    }

    private final void g(Context context) {
        i<rb.b> iVar;
        try {
            try {
                if (context == null) {
                    return;
                }
                try {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
                    k.e(applicationInfo, "context.packageManager.g…o(context.packageName, 0)");
                    Enumeration<String> enumerationEntries = new DexFile(applicationInfo.sourceDir).entries();
                    k.e(enumerationEntries, "dexfile.entries()");
                    byte b2 = 0;
                    while (enumerationEntries.hasMoreElements()) {
                        String strNextElement = enumerationEntries.nextElement();
                        if (strNextElement == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        String str = strNextElement;
                        if (me.l.o(str, "a.ServiceProvider__TheRouter__", false, 2, null)) {
                            if (b2 <= 0) {
                                this.a.writeLock().lock();
                                b2 = 1;
                            }
                            Class<?> cls = Class.forName(str);
                            if (rb.b.class.isAssignableFrom(cls) && !k.a(rb.b.class, cls)) {
                                i<rb.b> iVar2 = this.a;
                                Object objNewInstance = cls.newInstance();
                                if (objNewInstance == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type com.therouter.inject.Interceptor");
                                }
                                iVar2.add((rb.b) objNewInstance);
                            }
                        } else if (b2 > 0) {
                            try {
                                this.a.writeLock().unlock();
                            } catch (Exception unused) {
                            }
                            b2 = -1;
                        }
                    }
                    iVar = this.a;
                } catch (Exception e8) {
                    com.therouter.inject.a.b("getAllDI error", new b(e8));
                    iVar = this.a;
                }
                iVar.writeLock().unlock();
            } catch (Throwable th) {
                try {
                    this.a.writeLock().unlock();
                } catch (Exception unused2) {
                }
                throw th;
            }
        } catch (Exception unused3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(RouterInject routerInject, Context context) {
        k.f(routerInject, "this$0");
        routerInject.g(context);
    }

    @Keep
    public final void addInterceptor(rb.b bVar) {
        k.f(bVar, "factory");
        this.b.addFirst(bVar);
    }

    public final void c(Context context) {
        ob.l.f(new f(this, context));
    }

    public final <T> T f(Class<T> cls, Object... objArr) {
        k.f(cls, "clazz");
        k.f(objArr, "params");
        String str = "";
        for (Object obj : objArr) {
            str = str + obj + ", ";
        }
        e.b(new qb.f(cls + ".provider(" + str + ')'));
        T t = (T) this.c.b(cls, Arrays.copyOf(objArr, objArr.length));
        if (t != null) {
            return t;
        }
        T t2 = (T) e(cls, Arrays.copyOf(objArr, objArr.length));
        return t2 != null ? (T) this.c.c(cls, t2, Arrays.copyOf(objArr, objArr.length)) : t2;
    }

    public final void i(Context context) {
        ob.l.f(new g(this, context));
    }

    @Keep
    public final void privateAddInterceptor(rb.b bVar) {
        k.f(bVar, "factory");
        this.a.add(bVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:55:0x00b9 */
    private final boolean j(String str) {
        switch (str) {
            case "kotlin.Int":
                return true;
            case "java.lang.Integer":
                return true;
            case "kotlin.Byte":
                return true;
            case "kotlin.Char":
                return true;
            case "kotlin.Long":
                return true;
            case "kotlin.Float":
                return true;
            case "kotlin.Short":
                return true;
            case "java.lang.Float":
                return true;
            case "java.lang.Short":
                return true;
            case "kotlin.Double":
                return true;
            case "java.lang.Character":
                return true;
            case "java.lang.Boolean":
                return true;
            case "java.lang.Byte":
                return true;
            case "java.lang.Long":
                return true;
            case "kotlin.Boolean":
                return true;
            case "java.lang.Double":
                return true;
            case "java.lang.String":
                return true;
            default:
                return false;
        }
    }

    public final void k(Context context) {
        TheRouterServiceProvideInjecter.trojan();
        if (this.a.isEmpty()) {
            i(context);
        }
    }
}
