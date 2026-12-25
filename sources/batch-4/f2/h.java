package f2;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h<T, Y> {
    private final Map<T, a<Y>> a = new LinkedHashMap(100, 0.75f, true);
    private final long b;
    private long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f564d;

    public synchronized Y g(T t) {
        a<Y> aVar;
        aVar = this.a.get(t);
        return aVar != null ? aVar.a : null;
    }

    public synchronized long h() {
        return this.c;
    }

    protected int i(Y y) {
        return 1;
    }

    protected void j(T t, Y y) {
    }

    public synchronized Y k(T t, Y y) {
        int i = i(y);
        long j = i;
        if (j >= this.c) {
            j(t, y);
            return null;
        }
        if (y != null) {
            this.f564d += j;
        }
        a<Y> aVarPut = this.a.put(t, y == null ? null : new a<>(y, i));
        if (aVarPut != null) {
            this.f564d -= (long) aVarPut.b;
            if (!aVarPut.a.equals(y)) {
                j(t, aVarPut.a);
            }
        }
        f();
        return aVarPut != null ? aVarPut.a : null;
    }

    public synchronized Y l(T t) {
        a<Y> aVarRemove = this.a.remove(t);
        if (aVarRemove == null) {
            return null;
        }
        this.f564d -= (long) aVarRemove.b;
        return aVarRemove.a;
    }

    protected synchronized void m(long j) {
        while (this.f564d > j) {
            Iterator<Map.Entry<T, a<Y>>> it = this.a.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.f564d -= (long) value.b;
            T key = next.getKey();
            it.remove();
            j(key, value.a);
        }
    }

    static final class a<Y> {
        final Y a;
        final int b;

        a(Y y, int i) {
            this.a = y;
            this.b = i;
        }
    }

    private void f() {
        m(this.c);
    }

    public void b() {
        m(0L);
    }

    public h(long j) {
        this.b = j;
        this.c = j;
    }
}
