package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l9 {
    public final Xe a;
    public final yo b;
    public final Sk c;
    public final M6 d;
    public final I8 e;
    public final Kk f;
    public final j0 g;
    public final a5 h;
    public final TimeProvider i;
    public final int j;
    public long k;
    public int l;

    public final void a(Q5 q5, Uk uk) {
        Map map = q5.p;
        Kk kk = this.f;
        kk.getClass();
        map.putAll(new HashMap(kk.b));
        q5.c(this.a.j());
        q5.o = Integer.valueOf(this.b.b());
        i0 i0VarA = this.g.a();
        I8 i8 = this.e;
        i8.getClass();
        H8 h8 = (H8) i8.b.a(cb.a(q5.d));
        M6 m6 = this.d;
        A8 a8A = h8.a(q5);
        int i = q5.d;
        yo yoVar = this.b;
        i7 i7Var = new i7(m6.g, uk, i, yoVar, a8A, (lh) m6.h.k.a(), i0VarA);
        Long lValueOf = Long.valueOf(uk.a);
        Wk wk = uk.d;
        Long lValueOf2 = Long.valueOf(uk.b);
        cb cbVarA = cb.a(i7Var.h.d);
        long jOptLong = 0;
        if (!AbstractC0226x9.g.contains(cb.a(i))) {
            synchronized (yoVar) {
                JSONObject jSONObjectA = yoVar.a.a();
                jOptLong = jSONObjectA.optLong("global_number", 0L);
                yoVar.a.a(jSONObjectA.put("global_number", 1 + jOptLong));
            }
        }
        m6.a(m6.l.fromModel(new f7(lValueOf, wk, lValueOf2, cbVarA, Long.valueOf(jOptLong), Long.valueOf(uk.c), i7Var.a())));
        this.h.a.h();
    }

    public l9(Xe xe, yo yoVar, Sk sk, M6 m6, j0 j0Var, I8 i8, Kk kk, int i, a5 a5Var, SystemTimeProvider systemTimeProvider) {
        this.a = xe;
        this.b = yoVar;
        this.c = sk;
        this.d = m6;
        this.g = j0Var;
        this.e = i8;
        this.f = kk;
        this.j = i;
        this.i = systemTimeProvider;
        this.h = a5Var;
        this.k = xe.i();
        this.l = xe.h();
    }
}
