package zd;

import java.lang.reflect.Method;
import kotlin.jvm.internal.k;
import ud.d;

/* JADX INFO: Access modifiers changed from: private */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a$a {
    public static final a$a a = new a$a();
    public static final Method b;
    public static final Method c;

    private a$a() {
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003e */
    static {
        Method method;
        Method method2;
        boolean z;
        Method[] methods = Throwable.class.getMethods();
        k.e(methods, "throwableMethods");
        int length = methods.length;
        int i = 0;
        while (true) {
            method = null;
            if (i >= length) {
                method2 = null;
                break;
            }
            method2 = methods[i];
            if (k.a(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                k.e(parameterTypes, "it.parameterTypes");
                if (k.a(d.o(parameterTypes), Throwable.class)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                break;
            } else {
                i++;
            }
        }
        b = method2;
        for (Method method3 : methods) {
            if (k.a(method3.getName(), "getSuppressed")) {
                method = method3;
                break;
            }
        }
        c = method;
    }
}
