package com.bumptech.glide.manager;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u implements k {
    private final Set<c2.j<?>> a = Collections.newSetFromMap(new WeakHashMap());

    public void a() {
        this.a.clear();
    }

    public List<c2.j<?>> b() {
        return f2.l.k(this.a);
    }

    public void c(c2.j<?> jVar) {
        this.a.add(jVar);
    }

    public void d(c2.j<?> jVar) {
        this.a.remove(jVar);
    }

    public void onDestroy() {
        Iterator it = f2.l.k(this.a).iterator();
        while (it.hasNext()) {
            ((c2.j) it.next()).onDestroy();
        }
    }

    public void onStart() {
        Iterator it = f2.l.k(this.a).iterator();
        while (it.hasNext()) {
            ((c2.j) it.next()).onStart();
        }
    }

    public void onStop() {
        Iterator it = f2.l.k(this.a).iterator();
        while (it.hasNext()) {
            ((c2.j) it.next()).onStop();
        }
    }
}
