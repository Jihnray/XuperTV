package o9;

import com.google.gson.reflect.TypeToken;
import core.request.result.RecommendList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import td.t;
import v2.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    private static boolean e;
    public static final a a = new a();
    private static final String b = "ColumnDataManager";
    private static final HashMap<String, Object> c = new HashMap<>(8);
    private static HashMap<String, List<RecommendList>> d = new HashMap<>(8);
    private static ArrayList<b> f = new ArrayList<>();

    private a() {
    }

    public final void d() {
        e = true;
        synchronized (f) {
            ArrayList<b> arrayList = f;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).I0();
            }
            t tVar = t.a;
        }
    }

    /* JADX INFO: renamed from: o9.a$a, reason: collision with other inner class name */
    public static final class C0013a extends TypeToken<List<? extends RecommendList>> {
        C0013a() {
        }
    }

    public final Object a(String str) {
        k.f(str, "key");
        return c.get(str);
    }

    public final List<RecommendList> b(String str) {
        k.f(str, "key");
        if (wa.b.e(d)) {
            return null;
        }
        return d.get(str);
    }

    public final List<RecommendList> c(String str) {
        k.f(str, "key");
        String strF = ca.k.a.f(str);
        if (wa.b.c(strF)) {
            return null;
        }
        return (List) d.a().fromJson(strF, new C0013a().getType());
    }

    public final void e(String str, Object obj) {
        k.f(str, "key");
        c.put(str, obj);
    }

    public final void f(String str, List<RecommendList> list) {
        k.f(str, "key");
        if (wa.b.d(list)) {
            return;
        }
        HashMap<String, List<RecommendList>> map = d;
        k.c(list);
        map.put(str, list);
    }

    public final void g(b bVar) {
        k.f(bVar, "notify");
        synchronized (f) {
            Iterator<T> it = f.iterator();
            boolean z = false;
            while (it.hasNext()) {
                if (k.a((b) it.next(), bVar)) {
                    z = true;
                }
            }
            if (!z) {
                f.add(bVar);
                if (e) {
                    ArrayList<b> arrayList = f;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        arrayList.get(size).I0();
                    }
                }
            }
            t tVar = t.a;
        }
    }

    public final void h(String str, List<RecommendList> list) {
        k.f(str, "key");
        if (wa.b.d(list)) {
            return;
        }
        String json = d.a().toJson(list);
        ca.k kVar = ca.k.a;
        k.e(json, "json");
        kVar.g(str, json);
    }

    public final void i(b bVar) {
        k.f(bVar, "notify");
        synchronized (f) {
            ArrayList<b> arrayList = f;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (k.a(arrayList.get(size), bVar)) {
                    f.remove(size);
                }
            }
            t tVar = t.a;
        }
    }
}
