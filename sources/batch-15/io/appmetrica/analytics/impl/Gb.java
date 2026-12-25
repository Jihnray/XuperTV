package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Gb {
    public final P2 a;
    public final h2 b;
    public final ArrayList c;

    public final synchronized void a() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((mk) it.next()).onCreate();
        }
    }

    public Gb(P2 p2, h2 h2Var) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.a = p2;
        arrayList.add(p2);
        this.b = h2Var;
        arrayList.add(h2Var);
    }

    public final synchronized void a(na naVar) {
        this.c.add(naVar);
    }
}
