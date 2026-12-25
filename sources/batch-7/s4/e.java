package s4;

import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e {
    public static final y3.a.g a;
    public static final y3.a.g b;
    public static final y3.a.a c;
    static final y3.a.a d;
    public static final Scope e;
    public static final Scope f;
    public static final y3.a g;
    public static final y3.a h;

    static {
        y3.a.g gVar = new y3.a.g();
        a = gVar;
        y3.a.g gVar2 = new y3.a.g();
        b = gVar2;
        b bVar = new b();
        c = bVar;
        c cVar = new c();
        d = cVar;
        e = new Scope("profile");
        f = new Scope("email");
        g = new y3.a("SignIn.API", bVar, gVar);
        h = new y3.a("SignIn.INTERNAL_API", cVar, gVar2);
    }
}
