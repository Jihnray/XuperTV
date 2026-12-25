package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dh extends Sg {
    public final boolean a(Q5 q5) {
        Ek ekB;
        Uk uk;
        l9 l9Var = ((Sg) this).a.n;
        Sk sk = l9Var.c;
        if (sk.g == 0) {
            ekB = sk.d.b();
            Ek ekB2 = sk.e.b();
            if ((ekB == null ? -1L : ekB.d) <= (ekB2 != null ? ekB2.d : -1L)) {
                ekB = ekB2;
            }
        } else {
            ekB = sk.f;
        }
        if (ekB != null) {
            uk = new Uk();
            uk.a = ekB.d;
            long andIncrement = ekB.f.getAndIncrement();
            Vk vk = ekB.b;
            vk.a(Vk.g, Long.valueOf(ekB.f.get()));
            vk.b();
            uk.b = andIncrement;
            uk.c = TimeUnit.MILLISECONDS.toSeconds(ekB.j);
            uk.d = ekB.c.a;
        } else {
            long j = q5.j;
            long jA = sk.b.a();
            M6 m6 = sk.a.e;
            Wk wk = Wk.BACKGROUND;
            m6.a(jA, wk, j);
            Uk uk2 = new Uk();
            uk2.a = jA;
            uk2.d = wk;
            uk2.b = 0L;
            uk2.c = 0L;
            uk = uk2;
        }
        l9Var.a(q5, uk);
        return false;
    }

    public dh(Y4 y4) {
        super(y4);
    }
}
