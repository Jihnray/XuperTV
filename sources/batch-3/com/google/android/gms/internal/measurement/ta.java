package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class ta {
    private static final ta c = new ta();
    private final ConcurrentMap b = new ConcurrentHashMap();
    private final xa a = new da();

    public static ta a() {
        return c;
    }

    public final wa b(Class cls) {
        m9.f(cls, "messageType");
        wa waVarA = (wa) this.b.get(cls);
        if (waVarA == null) {
            waVarA = this.a.a(cls);
            m9.f(cls, "messageType");
            m9.f(waVarA, "schema");
            wa waVar = (wa) this.b.putIfAbsent(cls, waVarA);
            if (waVar != null) {
                return waVar;
            }
        }
        return waVarA;
    }

    private ta() {
    }
}
