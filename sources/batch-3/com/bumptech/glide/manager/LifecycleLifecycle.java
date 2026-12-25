package com.bumptech.glide.manager;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class LifecycleLifecycle implements j, androidx.lifecycle.h {
    private final Set<k> a = new HashSet();
    private final androidx.lifecycle.d b;

    @Override // com.bumptech.glide.manager.j
    public void d(k kVar) {
        this.a.add(kVar);
        if (this.b.b() == androidx.lifecycle.d.b.a) {
            kVar.onDestroy();
        } else if (this.b.b().e(androidx.lifecycle.d.b.d)) {
            kVar.onStart();
        } else {
            kVar.onStop();
        }
    }

    @Override // com.bumptech.glide.manager.j
    public void e(k kVar) {
        this.a.remove(kVar);
    }

    @androidx.lifecycle.p(androidx.lifecycle.d.a.ON_DESTROY)
    public void onDestroy(androidx.lifecycle.i iVar) {
        Iterator it = f2.l.k(this.a).iterator();
        while (it.hasNext()) {
            ((k) it.next()).onDestroy();
        }
        iVar.q0().c(this);
    }

    @androidx.lifecycle.p(androidx.lifecycle.d.a.ON_START)
    public void onStart(androidx.lifecycle.i iVar) {
        Iterator it = f2.l.k(this.a).iterator();
        while (it.hasNext()) {
            ((k) it.next()).onStart();
        }
    }

    @androidx.lifecycle.p(androidx.lifecycle.d.a.ON_STOP)
    public void onStop(androidx.lifecycle.i iVar) {
        Iterator it = f2.l.k(this.a).iterator();
        while (it.hasNext()) {
            ((k) it.next()).onStop();
        }
    }

    LifecycleLifecycle(androidx.lifecycle.d dVar) {
        this.b = dVar;
        dVar.a(this);
    }
}
