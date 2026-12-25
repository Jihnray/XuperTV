package com.bumptech.glide.manager;

import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class p {
    private final Set<b2.e> a = Collections.newSetFromMap(new WeakHashMap());
    private final Set<b2.e> b = new HashSet();
    private boolean c;

    public boolean a(b2.e eVar) {
        boolean z = true;
        if (eVar == null) {
            return true;
        }
        boolean zRemove = this.a.remove(eVar);
        if (!this.b.remove(eVar) && !zRemove) {
            z = false;
        }
        if (z) {
            eVar.clear();
        }
        return z;
    }

    public void c() {
        this.c = true;
        for (b2.e eVar : f2.l.k(this.a)) {
            if (eVar.isRunning() || eVar.j()) {
                eVar.clear();
                this.b.add(eVar);
            }
        }
    }

    public void d() {
        this.c = true;
        for (b2.e eVar : f2.l.k(this.a)) {
            if (eVar.isRunning()) {
                eVar.pause();
                this.b.add(eVar);
            }
        }
    }

    public void f() {
        this.c = false;
        for (b2.e eVar : f2.l.k(this.a)) {
            if (!eVar.j() && !eVar.isRunning()) {
                eVar.i();
            }
        }
        this.b.clear();
    }

    public void b() {
        Iterator it = f2.l.k(this.a).iterator();
        while (it.hasNext()) {
            a((b2.e) it.next());
        }
        this.b.clear();
    }

    public void e() {
        for (b2.e eVar : f2.l.k(this.a)) {
            if (!eVar.j() && !eVar.g()) {
                eVar.clear();
                if (this.c) {
                    this.b.add(eVar);
                } else {
                    eVar.i();
                }
            }
        }
    }

    public void g(b2.e eVar) {
        this.a.add(eVar);
        if (!this.c) {
            eVar.i();
            return;
        }
        eVar.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.b.add(eVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.a.size() + ", isPaused=" + this.c + "}";
    }
}
