package kotlin.jvm.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class x {
    private static final y a;
    private static final ke.c[] b;

    static {
        y yVar = null;
        try {
            yVar = (y) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (yVar == null) {
            yVar = new y();
        }
        a = yVar;
        b = new ke.c[0];
    }

    public static ke.e a(i iVar) {
        return a.a(iVar);
    }

    public static ke.c b(Class cls) {
        return a.b(cls);
    }

    public static ke.d c(Class cls) {
        return a.c(cls, "");
    }

    public static ke.f d(n nVar) {
        return a.d(nVar);
    }

    public static ke.g e(p pVar) {
        return a.e(pVar);
    }

    public static String f(h hVar) {
        return a.f(hVar);
    }

    public static String g(l lVar) {
        return a.g(lVar);
    }
}
