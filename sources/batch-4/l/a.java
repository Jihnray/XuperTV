package l;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a<K, V> extends i<K, V> implements Map<K, V> {
    h<K, V> h;

    /* JADX INFO: renamed from: l.a$a, reason: collision with other inner class name */
    class C0017a extends h<K, V> {
        C0017a() {
        }

        protected void a() {
            a.this.clear();
        }

        protected Object b(int i, int i2) {
            return a.this.b[(i << 1) + i2];
        }

        protected Map<K, V> c() {
            return a.this;
        }

        protected int d() {
            return a.this.c;
        }

        protected int e(Object obj) {
            return a.this.f(obj);
        }

        protected int f(Object obj) {
            return a.this.h(obj);
        }

        protected void g(K k2, V v) {
            a.this.put(k2, v);
        }

        protected void h(int i) {
            a.this.k(i);
        }

        protected V i(int i, V v) {
            return a.this.l(i, v);
        }
    }

    public a() {
    }

    public a(int i) {
        super(i);
    }

    private h<K, V> n() {
        if (this.h == null) {
            this.h = new C0017a();
        }
        return this.h;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        c(this.c + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return n().l();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return n().m();
    }

    public boolean o(Collection<?> collection) {
        return h.p(this, collection);
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return n().n();
    }
}
