package io.appmetrica.analytics.impl;

import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class G2 {
    public final Gf a;
    public final Fa b;

    public final boolean a(Q5 q5, F2 f2) {
        Iterator it = ((W8) this.a.a(q5.d)).a.iterator();
        while (it.hasNext()) {
            if (f2.a(it.next(), q5)) {
                return true;
            }
        }
        return false;
    }

    public final Gf b() {
        return this.a;
    }

    public G2(Gf gf, Fa fa2) {
        this.a = gf;
        this.b = fa2;
    }

    public final Fa a() {
        return this.b;
    }
}
