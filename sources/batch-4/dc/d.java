package dc;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d {
    public static final d a = new d();
    private static int b = 2;
    private static int c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f473d;

    public interface a {
        boolean a();

        int b();

        int c();
    }

    private d() {
    }

    public final int a() {
        return b;
    }

    public final int b() {
        return c;
    }

    public final void c(a aVar) {
        k.f(aVar, "config");
        b = aVar.c();
        c = aVar.b();
        f473d = aVar.a();
    }

    public final boolean d() {
        return f473d;
    }
}
