package kotlin.jvm.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class y {
    public ke.e a(i iVar) {
        return iVar;
    }

    public ke.f d(n nVar) {
        return nVar;
    }

    public ke.g e(p pVar) {
        return pVar;
    }

    public ke.c b(Class cls) {
        return new e(cls);
    }

    public ke.d c(Class cls, String str) {
        return new m(cls, str);
    }

    public String f(h hVar) {
        String string = hVar.getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            return string.substring(21);
        }
        return string;
    }

    public String g(l lVar) {
        return f(lVar);
    }
}
