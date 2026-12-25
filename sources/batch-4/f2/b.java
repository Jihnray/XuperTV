package f2;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b<K, V> extends l.a<K, V> {
    private int i;

    @Override // l.i, java.util.Map
    public void clear() {
        this.i = 0;
        super.clear();
    }

    @Override // l.i
    public void j(l.i<? extends K, ? extends V> iVar) {
        this.i = 0;
        super.j(iVar);
    }

    @Override // l.i
    public V k(int i) {
        this.i = 0;
        return (V) super.k(i);
    }

    @Override // l.i
    public V l(int i, V v) {
        this.i = 0;
        return (V) super.l(i, v);
    }

    @Override // l.i, java.util.Map
    public V put(K k2, V v) {
        this.i = 0;
        return (V) super.put(k2, v);
    }

    @Override // l.i, java.util.Map
    public int hashCode() {
        if (this.i == 0) {
            this.i = super.hashCode();
        }
        return this.i;
    }
}
