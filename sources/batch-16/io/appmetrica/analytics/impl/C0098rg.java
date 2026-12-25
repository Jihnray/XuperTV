package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.rg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0098rg implements lg {
    public final HashSet a;
    public boolean b;
    public C0031og c;

    public C0098rg() {
        this(C0026oa.k().u());
    }

    @Override // io.appmetrica.analytics.impl.lg
    public final synchronized void a(C0031og c0031og) {
        if (c0031og != null) {
            LoggerStorage.getMainPublicOrAnonymousLogger().info("Received referrer from source %s: %s", c0031og.d.a, c0031og.a);
        }
        this.c = c0031og;
        this.b = true;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((gg) it.next()).a(this.c);
        }
        this.a.clear();
    }

    public C0098rg(mg mgVar) {
        this.a = new HashSet();
        mgVar.a(new C0259yl(this));
        mgVar.a();
    }

    public final synchronized void a(gg ggVar) {
        this.a.add(ggVar);
        if (this.b) {
            ggVar.a(this.c);
            this.a.remove(ggVar);
        }
    }
}
