package z4;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class y<T> implements x5.b<Set<T>> {
    private volatile Set<T> b = null;
    private volatile Set<x5.b<T>> a = Collections.newSetFromMap(new ConcurrentHashMap());

    private synchronized void d() {
        Iterator<x5.b<T>> it = this.a.iterator();
        while (it.hasNext()) {
            this.b.add(it.next().get());
        }
        this.a = null;
    }

    synchronized void a(x5.b<T> bVar) {
        if (this.b == null) {
            this.a.add(bVar);
        } else {
            this.b.add(bVar.get());
        }
    }

    static y<?> b(Collection<x5.b<?>> collection) {
        return new y<>((Set) collection);
    }

    @Override // x5.b
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public Set<T> get() {
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    this.b = Collections.newSetFromMap(new ConcurrentHashMap());
                    d();
                }
            }
        }
        return Collections.unmodifiableSet(this.b);
    }

    y(Collection<x5.b<T>> collection) {
        this.a.addAll(collection);
    }
}
