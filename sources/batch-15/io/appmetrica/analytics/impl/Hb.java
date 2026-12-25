package io.appmetrica.analytics.impl;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Hb implements InterfaceC0032k2 {
    public final n4 a;

    @Override // io.appmetrica.analytics.impl.InterfaceC0032k2
    public final go a(eo eoVar, go goVar) {
        int i = eoVar.b;
        int i2 = this.a.a;
        if (i == i2) {
            if (((go) ((HashMap) eoVar.a.get(goVar.b)).get(new String(goVar.a))) != null) {
                ((HashMap) eoVar.a.get(goVar.b)).put(new String(goVar.a), goVar);
            }
        } else if (i < i2) {
            ((HashMap) eoVar.a.get(goVar.b)).put(new String(goVar.a), goVar);
            eoVar.b++;
        }
        return goVar;
    }

    public Hb(n4 n4Var) {
        this.a = n4Var;
    }
}
