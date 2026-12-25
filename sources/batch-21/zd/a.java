package zd;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a {
    public void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        k.f(th, "cause");
        k.f(th2, "exception");
        Method method = a.b;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    public he.c b() {
        return new he.b();
    }
}
