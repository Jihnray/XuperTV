package z4;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class o extends z4.a implements p5.a {
    private static final x5.b<Set<Object>> h = new x5.b() { // from class: z4.l
        @Override // x5.b
        public final Object get() {
            return Collections.emptySet();
        }
    };
    private final Map<d<?>, x5.b<?>> a;
    private final Map<Class<?>, x5.b<?>> b;
    private final Map<Class<?>, y<?>> c;
    private final List<x5.b<ComponentRegistrar>> d;
    private final v e;
    private final AtomicReference<Boolean> f;
    private final j g;

    public static final class b {
        private final Executor a;
        private final List<x5.b<ComponentRegistrar>> b = new ArrayList();
        private final List<d<?>> c = new ArrayList();
        private j d = j.a;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ ComponentRegistrar f(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }

        public b b(d<?> dVar) {
            this.c.add(dVar);
            return this;
        }

        public b c(final ComponentRegistrar componentRegistrar) {
            this.b.add(new x5.b() { // from class: z4.p
                @Override // x5.b
                public final Object get() {
                    return o.b.f(componentRegistrar);
                }
            });
            return this;
        }

        public b d(Collection<x5.b<ComponentRegistrar>> collection) {
            this.b.addAll(collection);
            return this;
        }

        public o e() {
            return new o(this.a, this.b, this.c, this.d);
        }

        public b g(j jVar) {
            this.d = jVar;
            return this;
        }

        b(Executor executor) {
            this.a = executor;
        }
    }

    @Override // z4.e
    public synchronized <T> x5.b<T> b(Class<T> cls) {
        e0.c(cls, "Null interface requested.");
        return (x5.b) this.b.get(cls);
    }

    @Override // z4.e
    public synchronized <T> x5.b<Set<T>> c(Class<T> cls) {
        y<?> yVar = this.c.get(cls);
        if (yVar != null) {
            return yVar;
        }
        return (x5.b<Set<T>>) h;
    }

    private o(Executor executor, Iterable<x5.b<ComponentRegistrar>> iterable, Collection<d<?>> collection, j jVar) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.f = new AtomicReference<>();
        v vVar = new v(executor);
        this.e = vVar;
        this.g = jVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(d.q(vVar, v.class, u5.d.class, u5.c.class));
        arrayList.add(d.q(this, p5.a.class, new Class[0]));
        for (d<?> dVar : collection) {
            if (dVar != null) {
                arrayList.add(dVar);
            }
        }
        this.d = m(iterable);
        j(arrayList);
    }

    public static b i(Executor executor) {
        return new b(executor);
    }

    private void j(List<d<?>> list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<x5.b<ComponentRegistrar>> it = this.d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = it.next().get();
                    if (componentRegistrar != null) {
                        list.addAll(this.g.a(componentRegistrar));
                        it.remove();
                    }
                } catch (w e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            if (this.a.isEmpty()) {
                q.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.a.keySet());
                arrayList2.addAll(list);
                q.a(arrayList2);
            }
            for (final d<?> dVar : list) {
                this.a.put(dVar, new x(new x5.b() { // from class: z4.k
                    @Override // x5.b
                    public final Object get() {
                        return this.a.n(dVar);
                    }
                }));
            }
            arrayList.addAll(s(list));
            arrayList.addAll(t());
            r();
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((Runnable) it2.next()).run();
        }
        q();
    }

    private static <T> List<T> m(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    private void q() {
        Boolean bool = this.f.get();
        if (bool != null) {
            k(this.a, bool.booleanValue());
        }
    }

    private void r() {
        for (d<?> dVar : this.a.keySet()) {
            for (r rVar : dVar.e()) {
                if (rVar.g() && !this.c.containsKey(rVar.c())) {
                    this.c.put(rVar.c(), y.b(Collections.emptySet()));
                } else if (this.b.containsKey(rVar.c())) {
                    continue;
                } else {
                    if (rVar.f()) {
                        throw new z(String.format("Unsatisfied dependency for component %s: %s", dVar, rVar.c()));
                    }
                    if (!rVar.g()) {
                        this.b.put(rVar.c(), d0.e());
                    }
                }
            }
        }
    }

    private List<Runnable> s(List<d<?>> list) {
        ArrayList arrayList = new ArrayList();
        for (d<?> dVar : list) {
            if (dVar.n()) {
                final x5.b<?> bVar = this.a.get(dVar);
                for (Class<? super Object> cls : dVar.h()) {
                    if (this.b.containsKey(cls)) {
                        final d0 d0Var = (d0) this.b.get(cls);
                        arrayList.add(new Runnable() { // from class: z4.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                d0Var.j(bVar);
                            }
                        });
                    } else {
                        this.b.put(cls, bVar);
                    }
                }
            }
        }
        return arrayList;
    }

    private List<Runnable> t() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry<d<?>, x5.b<?>> entry : this.a.entrySet()) {
            d<?> key = entry.getKey();
            if (!key.n()) {
                x5.b<?> value = entry.getValue();
                for (Class<? super Object> cls : key.h()) {
                    if (!map.containsKey(cls)) {
                        map.put(cls, new HashSet());
                    }
                    ((Set) map.get(cls)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.c.containsKey(entry2.getKey())) {
                final y<?> yVar = this.c.get(entry2.getKey());
                for (final x5.b bVar : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: z4.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            yVar.a(bVar);
                        }
                    });
                }
            } else {
                this.c.put((Class) entry2.getKey(), y.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    public void l(boolean z) {
        HashMap map;
        if (z3.c0.a(this.f, null, Boolean.valueOf(z))) {
            synchronized (this) {
                map = new HashMap(this.a);
            }
            k(map, z);
        }
    }

    private void k(Map<d<?>, x5.b<?>> map, boolean z) {
        for (Map.Entry<d<?>, x5.b<?>> entry : map.entrySet()) {
            d<?> key = entry.getKey();
            x5.b<?> value = entry.getValue();
            if (key.l() || (key.m() && z)) {
                value.get();
            }
        }
        this.e.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object n(d dVar) {
        return dVar.f().a(new f0(dVar, this));
    }

    @Override // z4.a, z4.e
    public /* bridge */ /* synthetic */ Object a(Class cls) {
        return super.a(cls);
    }

    @Override // z4.a, z4.e
    public /* bridge */ /* synthetic */ Set d(Class cls) {
        return super.d(cls);
    }

    @Override // z4.e
    public <T> x5.a<T> e(Class<T> cls) {
        x5.b<T> bVarB = b(cls);
        if (bVarB == null) {
            return d0.e();
        }
        if (bVarB instanceof d0) {
            return (d0) bVarB;
        }
        return d0.i(bVarB);
    }
}
