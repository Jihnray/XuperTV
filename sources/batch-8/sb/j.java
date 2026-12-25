package sb;

import a.TheRouterServiceProvideInjecter;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.therouter.router.RouteItem;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import ob.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j {
    private static volatile boolean b;
    private static final g<RouteItem> a = new g<>();
    private static final Gson c = new Gson();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f() {
        ob.j.d("RouteMap", "will be add route map from： initDefaultRouteMap()", null, 4, null);
        TheRouterServiceProvideInjecter.initDefaultRouteMap();
        b = true;
        i();
        l.g(new i());
    }

    public static final synchronized void c(RouteItem routeItem) {
        k.f(routeItem, "routeItem");
        String path = routeItem.getPath();
        if (me.l.g(path, "/", false, 2, null)) {
            path = path.substring(0, path.length() - 1);
            k.e(path, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        ob.j.d("addRouteItem", "add " + path, null, 4, null);
        a.put(path, routeItem);
    }

    public static final synchronized void d(Collection<RouteItem> collection) {
        if (collection != null) {
            if (!collection.isEmpty()) {
                Iterator<RouteItem> it = collection.iterator();
                while (it.hasNext()) {
                    c(it.next());
                }
            }
        }
    }

    public static final void e() {
        l.f(new h());
    }

    public static final boolean h() {
        return b;
    }

    public static final void i() {
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(a.a(ob.d.c(), ob.b.a()), Charset.forName("UTF-8"));
            try {
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                try {
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb2.append(line);
                        sb2.append("\n");
                        try {
                            throw th;
                        } catch (Throwable th) {
                            ce.b.a(inputStreamReader, th);
                            throw th;
                        }
                    }
                    String string = sb2.toString();
                    k.e(string, "stringBuilder.toString()");
                    ob.j.d("RouteMap", "will be add route map from assets: " + string, null, 4, null);
                    if (!TextUtils.isEmpty(string)) {
                        Object objFromJson = c.fromJson(string, new a().getType());
                        k.e(objFromJson, "gson.fromJson(content, o…eItem?>?>() {}.getType())");
                        d((List) objFromJson);
                    }
                    t tVar = t.a;
                    ce.b.a(bufferedReader, null);
                    ce.b.a(inputStreamReader, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        ce.b.a(bufferedReader, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    ce.b.a(inputStreamReader, th4);
                    throw th5;
                }
            }
        } catch (Exception e) {
            ob.j.c("RouteMap", "initRouteMap InputStreamReader error", new b(e));
        }
    }

    public static final synchronized RouteItem j(String str) {
        RouteItem routeItemCopy;
        if (str == null) {
            str = "";
        }
        String strH = ob.i.d(str).h();
        if (me.l.g(strH, "/", false, 2, null)) {
            strH = strH.substring(0, strH.length() - 1);
            k.e(strH, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        RouteItem routeItem = (RouteItem) a.get(strH);
        routeItemCopy = routeItem != null ? routeItem.copy() : null;
        if (routeItemCopy != null) {
            routeItemCopy.setPath(strH);
        }
        return routeItemCopy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g() {
        e.h();
    }
}
