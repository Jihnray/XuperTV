package j;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a<K, V> extends b<K, V> {
    private final HashMap<K, b.c<K, V>> e = new HashMap<>();

    public boolean contains(K k) {
        return this.e.containsKey(k);
    }

    @Override // j.b
    protected b.c<K, V> f(K k) {
        return this.e.get(k);
    }

    @Override // j.b
    public V l(K k, V v) {
        b.c<K, V> cVarF = f(k);
        if (cVarF != null) {
            return cVarF.b;
        }
        this.e.put(k, k(k, v));
        return null;
    }

    @Override // j.b
    public V m(K k) {
        V v = (V) super.m(k);
        this.e.remove(k);
        return v;
    }

    public Map.Entry<K, V> o(K k) {
        if (contains(k)) {
            return this.e.get(k).d;
        }
        return null;
    }
}
