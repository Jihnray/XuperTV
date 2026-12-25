package com.fort.andjni;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class JniLib {
    public static native byte cB(Object... objArr);

    public static native char cC(Object... objArr);

    public static native double cD(Object... objArr);

    public static native float cF(Object... objArr);

    public static native int cI(Object... objArr);

    public static native long cJ(Object... objArr);

    public static native Object cL(Object... objArr);

    public static native short cS(Object... objArr);

    public static native void cV(Object... objArr);

    public static native boolean cZ(Object... objArr);

    static {
        try {
            System.loadLibrary("dexjni");
        } catch (UnsatisfiedLinkError e) {
            e.printStackTrace();
        }
    }

    public static Object InvokeObject(Object... args) throws Exception {
        Object thisObj = args[0];
        Method method = (Method) args[1];
        Object[] newArgs = new Object[args.length - 2];
        for (int i = 0; i < args.length - 2; i++) {
            newArgs[i] = args[i + 2];
        }
        try {
            return method.invoke(thisObj, newArgs);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    public static Class<?>[] getAllSuperClassesAndInterfaces(Class<?> clazz) {
        HashSet<Class<?>> result = new HashSet<>();
        getAllSuperClassesAndInterfaces(clazz, result);
        return (Class[]) result.toArray(new Class[result.size()]);
    }

    private static void getAllSuperClassesAndInterfaces(Class<?> clazz, HashSet<Class<?>> result) {
        if (clazz != null && clazz != Object.class) {
            Class<?> superclass = clazz.getSuperclass();
            if (superclass != null) {
                result.add(superclass);
                getAllSuperClassesAndInterfaces(superclass, result);
            }
            Class<?>[] interfaces = clazz.getInterfaces();
            for (Class<?> iface : interfaces) {
                if (result.add(iface)) {
                    getAllSuperClassesAndInterfaces(iface, result);
                }
            }
        }
    }
}
