package io.appmetrica.analytics.impl;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class S4 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    public final void a(g4 g4Var) {
        this.a.add(g4Var);
    }

    public final List<g4> a() {
        return this.a;
    }

    public final void b(g4 g4Var) {
        this.a.remove(g4Var);
    }
}
