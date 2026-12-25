package ec;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static b f548f;
    public static final l a = new l();
    private static final String b = "TitanCallback";
    private static final List<zb.b> c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<zb.c> f546d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Handler f547e = new Handler(Looper.getMainLooper());
    private static zb.b g = new a();
    private static zb.c h = new b();

    private l() {
    }

    public final void d(zb.b bVar, zb.c cVar) {
        kotlin.jvm.internal.k.f(bVar, "playerCallback");
        kotlin.jvm.internal.k.f(cVar, "rangerCallback");
        List<zb.b> list = c;
        if (!list.contains(bVar)) {
            list.add(bVar);
        }
        List<zb.c> list2 = f546d;
        if (list2.contains(cVar)) {
            return;
        }
        list2.add(cVar);
    }

    public final b e() {
        return f548f;
    }

    public final zb.b f() {
        return g;
    }

    public final zb.c g() {
        return h;
    }

    public final void h(zb.b bVar, zb.c cVar) {
        kotlin.jvm.internal.k.f(bVar, "playerCallback");
        kotlin.jvm.internal.k.f(cVar, "rangerCallback");
        List<zb.b> list = c;
        if (list.contains(bVar)) {
            list.remove(bVar);
        }
        List<zb.c> list2 = f546d;
        if (list2.contains(cVar)) {
            list2.remove(cVar);
        }
    }

    public final void i(b bVar) {
        f548f = bVar;
    }
}
