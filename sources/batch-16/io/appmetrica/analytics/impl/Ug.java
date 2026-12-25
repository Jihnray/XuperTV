package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.IReporter;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Ug extends Sg {
    public final IReporter b;

    public final boolean a(Q5 q5) {
        Hc hc = (Hc) Hc.c.get(q5.d);
        HashMap map = new HashMap();
        map.put("type", hc.a);
        map.put("delivery_method", hc.b);
        this.b.reportEvent("crash_saved", map);
        return false;
    }

    public Ug(Y4 y4, IReporter iReporter) {
        super(y4);
        this.b = iReporter;
    }
}
