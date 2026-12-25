package z4;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class v implements u5.d, u5.c {
    private final Map<Class<?>, ConcurrentHashMap<u5.b<Object>, Executor>> a = new HashMap();
    private Queue<u5.a<?>> b = new ArrayDeque();
    private final Executor c;

    private synchronized Set<Map.Entry<u5.b<Object>, Executor>> e(u5.a<?> aVar) {
        ConcurrentHashMap<u5.b<Object>, Executor> concurrentHashMap;
        concurrentHashMap = this.a.get(aVar.b());
        return concurrentHashMap == null ? Collections.emptySet() : concurrentHashMap.entrySet();
    }

    @Override // u5.d
    public synchronized <T> void a(Class<T> cls, Executor executor, u5.b<? super T> bVar) {
        e0.b(cls);
        e0.b(bVar);
        e0.b(executor);
        if (!this.a.containsKey(cls)) {
            this.a.put(cls, new ConcurrentHashMap<>());
        }
        this.a.get(cls).put(bVar, executor);
    }

    void d() {
        Queue<u5.a<?>> queue;
        synchronized (this) {
            queue = this.b;
            if (queue != null) {
                this.b = null;
            } else {
                queue = null;
            }
        }
        if (queue != null) {
            Iterator<u5.a<?>> it = queue.iterator();
            while (it.hasNext()) {
                g(it.next());
            }
        }
    }

    @Override // u5.d
    public <T> void b(Class<T> cls, u5.b<? super T> bVar) {
        a(cls, this.c, bVar);
    }

    v(Executor executor) {
        this.c = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(Map.Entry entry, u5.a aVar) {
        ((u5.b) entry.getKey()).a(aVar);
    }

    public void g(final u5.a<?> aVar) {
        e0.b(aVar);
        synchronized (this) {
            Queue<u5.a<?>> queue = this.b;
            if (queue != null) {
                queue.add(aVar);
                return;
            }
            for (final Map.Entry<u5.b<Object>, Executor> entry : e(aVar)) {
                entry.getValue().execute(new Runnable() { // from class: z4.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        v.f(entry, aVar);
                    }
                });
            }
        }
    }
}
