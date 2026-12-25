package pb;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.k;
import ob.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class Digraph {
    private volatile boolean e;
    private final HashMap<String, e> a = new HashMap<>();
    private final HashMap<String, f> b = new HashMap<>();
    private final CopyOnWriteArrayList<e> c = new CopyOnWriteArrayList<>();
    private final CopyOnWriteArrayList<Runnable> d = new CopyOnWriteArrayList<>();
    private final List<e> f = new ArrayList();

    public final boolean a(Runnable runnable) {
        k.f(runnable, "r");
        return this.d.add(runnable);
    }

    public final void b() {
        f fVarF = f("TheRouter_Before_Initialization");
        this.b.put("TheRouter_Before_Initialization", fVarF);
        fVarF.k();
        Collection<e> collectionValues = this.a.values();
        k.e(collectionValues, "tasks.values");
        for (e eVar : collectionValues) {
            if (!eVar.c() && eVar.d().size() == 1 && eVar.d().contains("TheRouter_Before_Initialization")) {
                eVar.k();
            }
        }
    }

    public final Set<e> d(e eVar) {
        k.f(eVar, "root");
        HashSet hashSet = new HashSet();
        for (String str : eVar.d()) {
            e eVar2 = this.a.get(str);
            if (eVar2 == null) {
                HashMap<String, f> map = this.b;
                k.e(str, "key");
                map.put(str, h(str));
            } else {
                hashSet.add(eVar2);
            }
        }
        return hashSet;
    }

    public final boolean e() {
        return this.e;
    }

    public final f f(String str) {
        k.f(str, "name");
        f fVarH = this.b.get(str);
        if (fVarH == null) {
            fVarH = h(str);
            this.b.put(str, fVarH);
        }
        k.e(fVarH, "virtualTasks[name] ?: le…vtask\n        vtask\n    }");
        return fVarH;
    }

    public final void g() {
        for (e eVar : this.a.values()) {
            k.e(eVar, "task");
            c(eVar);
        }
        this.e = true;
        Iterator<T> it = this.d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void i(String str) {
        k.f(str, "name");
        Collection<f> collectionValues = this.b.values();
        k.e(collectionValues, "virtualTasks.values");
        for (f fVar : collectionValues) {
            if (fVar.d().contains(str)) {
                fVar.n();
            }
        }
    }

    public final void j() {
        for (e eVar : this.c) {
            if (eVar.h()) {
                boolean z = true;
                for (String str : eVar.d()) {
                    f fVar = this.a.get(str);
                    if (fVar == null) {
                        fVar = this.b.get(str);
                    }
                    if (fVar != null && !fVar.g()) {
                        z = false;
                    }
                }
                if (z) {
                    j.d("FlowTask", "do flow task:" + eVar.f(), null, 4, null);
                    eVar.k();
                }
            }
        }
    }

    private final void c(e eVar) {
        if (!eVar.g()) {
            Set<e> setD = d(eVar);
            if (a.d(setD)) {
                if (!this.f.contains(eVar)) {
                    this.f.add(eVar);
                    Iterator<e> it = setD.iterator();
                    while (it.hasNext()) {
                        c(it.next());
                    }
                    this.f.remove(eVar);
                    if (!this.c.contains(eVar)) {
                        this.c.add(eVar);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("TheRouter::Digraph::Cyclic dependency " + a.c(this.f, eVar));
            }
            if (!this.c.contains(eVar)) {
                this.c.add(eVar);
            }
        }
    }

    private final f h(String str) {
        f fVar;
        int iHashCode = str.hashCode();
        if (iHashCode != -570693157) {
            if (iHashCode != -136502702) {
                if (iHashCode == 1312134309 && str.equals("TheRouter_Initialization")) {
                    return new f("TheRouter_Initialization", "TheRouter_Before_Initialization");
                }
            } else if (str.equals("TheRouter_activity_splash")) {
                return new f("TheRouter_activity_splash", "TheRouter_Initialization");
            }
        } else {
            if (str.equals("TheRouter_Before_Initialization")) {
                fVar = new f(str, null, 2, null);
            }
            return fVar;
        }
        fVar = new f(str, "TheRouter_Initialization");
        return fVar;
    }
}
