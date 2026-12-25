package io.appmetrica.analytics.impl;

import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.u4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class AbstractC0150u4 extends Bd {
    public final Object f;

    public final void a(eo eoVar) {
        if (f()) {
            K2 k2 = ((Bd) this).d;
            int i = ((Bd) this).b;
            go goVarA = k2.a(eoVar, (go) ((HashMap) eoVar.a.get(i)).get(((Bd) this).a), this);
            if (goVarA != null) {
                a(goVarA);
            }
        }
    }

    public abstract void a(go goVar);

    public final Object g() {
        return this.f;
    }

    public AbstractC0150u4(int i, String str, Object obj, to toVar, K2 k2) {
        super(i, str, toVar, k2);
        this.f = obj;
    }
}
