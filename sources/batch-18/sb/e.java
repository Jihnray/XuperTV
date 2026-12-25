package sb;

import com.therouter.router.RouteItem;
import ee.l;
import ee.p;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.k;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e {
    private static final LinkedList<f> a = new LinkedList<>();
    private static final HashMap<String, SoftReference<Object>> b = new HashMap<>();
    private static final List<wb.c> c = new ArrayList();
    private static final List<wb.d> d = new ArrayList();
    private static final List<wb.e> e = new ArrayList();
    private static wb.b f = new wb.b();
    private static p<? super RouteItem, ? super l<? super RouteItem, t>, t> g = a.e;

    static final class a extends kotlin.jvm.internal.l implements p<RouteItem, l<? super RouteItem, ? extends t>, t> {
        public static final a e = new a();

        a() {
            super(2);
        }

        public final void b(RouteItem routeItem, l<? super RouteItem, t> lVar) {
            k.f(routeItem, "route");
            k.f(lVar, "callback");
            lVar.invoke(routeItem);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((RouteItem) obj, (l) obj2);
            return t.a;
        }
    }

    public static final HashMap<String, SoftReference<Object>> g() {
        return b;
    }

    public static final void h() {
        Iterator<T> it = a.iterator();
        while (it.hasNext()) {
            ((f) it.next()).a().invoke();
        }
        a.clear();
    }
}
