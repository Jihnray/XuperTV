package o2;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b {
    private static a a;

    public static void a(Throwable th, String str) {
        a aVar = a;
        if (aVar == null) {
            return;
        }
        aVar.a(new p2.a(str, th));
    }

    public static void b(a aVar) {
        if (aVar == null) {
            return;
        }
        a = aVar;
    }
}
