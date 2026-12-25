package a2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k1.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f40a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, List<a<?, ?>>> f41b = new HashMap();

    private static class a<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f42a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<R> f43b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final j<T, R> f44c;

        public boolean a(Class<?> cls, Class<?> cls2) {
            return this.f42a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f43b);
        }

        public a(Class<T> cls, Class<R> cls2, j<T, R> jVar) {
            this.f42a = cls;
            this.f43b = cls2;
            this.f44c = jVar;
        }
    }

    private synchronized List<a<?, ?>> c(String str) {
        List<a<?, ?>> arrayList;
        if (!this.f40a.contains(str)) {
            this.f40a.add(str);
        }
        arrayList = this.f41b.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f41b.put(str, arrayList);
        }
        return arrayList;
    }

    public synchronized <T, R> void a(String str, j<T, R> jVar, Class<T> cls, Class<R> cls2) {
        c(str).add(new a<>(cls, cls2, jVar));
    }

    public synchronized <T, R> List<j<T, R>> b(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f40a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f41b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f44c);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized <T, R> List<Class<R>> d(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f40a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f41b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f43b)) {
                        arrayList.add(aVar.f43b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void e(List<String> list) {
        ArrayList<String> arrayList = new ArrayList(this.f40a);
        this.f40a.clear();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.f40a.add(it.next());
        }
        for (String str : arrayList) {
            if (!list.contains(str)) {
                this.f40a.add(str);
            }
        }
    }
}
