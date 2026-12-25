package l;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap<K, V> f1774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1777d;
    private int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1779g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1780h;

    protected V a(K k) {
        return null;
    }

    protected void b(boolean z2, K k, V v, V v2) {
    }

    public final void c() {
        l(-1);
    }

    public final synchronized int e() {
        return this.f1776c;
    }

    public final synchronized int i() {
        return this.f1775b;
    }

    protected int j(K k, V v) {
        return 1;
    }

    public final synchronized Map<K, V> k() {
        return new LinkedHashMap(this.f1774a);
    }

    public void l(int i) {
        K key;
        V value;
        while (true) {
            synchronized (this) {
                if (this.f1775b < 0 || (this.f1774a.isEmpty() && this.f1775b != 0)) {
                    break;
                }
                if (this.f1775b > i && !this.f1774a.isEmpty()) {
                    Map.Entry<K, V> next = this.f1774a.entrySet().iterator().next();
                    key = next.getKey();
                    value = next.getValue();
                    this.f1774a.remove(key);
                    this.f1775b -= h(key, value);
                    this.f1778f++;
                }
                return;
            }
            b(true, key, value, null);
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    public final synchronized String toString() {
        int i;
        int i2;
        i = this.f1779g;
        i2 = this.f1780h + i;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f1776c), Integer.valueOf(this.f1779g), Integer.valueOf(this.f1780h), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }

    public final V d(K k) {
        V vPut;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            V v = this.f1774a.get(k);
            if (v != null) {
                this.f1779g++;
                return v;
            }
            this.f1780h++;
            V vA = a(k);
            if (vA == null) {
                return null;
            }
            synchronized (this) {
                this.e++;
                vPut = this.f1774a.put(k, vA);
                if (vPut != null) {
                    this.f1774a.put(k, vPut);
                } else {
                    this.f1775b += h(k, vA);
                }
            }
            if (vPut != null) {
                b(false, k, vA, vPut);
                return vPut;
            }
            l(this.f1776c);
            return vA;
        }
    }

    public final V f(K k, V v) {
        V vPut;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f1777d++;
            this.f1775b += h(k, v);
            vPut = this.f1774a.put(k, v);
            if (vPut != null) {
                this.f1775b -= h(k, vPut);
            }
        }
        if (vPut != null) {
            b(false, k, vPut, v);
        }
        l(this.f1776c);
        return vPut;
    }

    public final V g(K k) {
        V vRemove;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            vRemove = this.f1774a.remove(k);
            if (vRemove != null) {
                this.f1775b -= h(k, vRemove);
            }
        }
        if (vRemove != null) {
            b(false, k, vRemove, null);
        }
        return vRemove;
    }

    public g(int i) {
        if (i > 0) {
            this.f1776c = i;
            this.f1774a = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private int h(K k, V v) {
        int iJ = j(k, v);
        if (iJ >= 0) {
            return iJ;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v);
    }
}
