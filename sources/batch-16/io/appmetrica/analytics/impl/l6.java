package io.appmetrica.analytics.impl;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l6 implements Ga {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    public final void a(Throwable th, V v) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Ga) it.next()).a(th, v);
        }
    }

    public final void a(Ga... gaArr) {
        ud.j.p(this.a, gaArr);
    }

    public final void a(List<? extends Ga> list) {
        this.a.addAll(list);
    }

    public final void a() {
        this.a.clear();
    }
}
