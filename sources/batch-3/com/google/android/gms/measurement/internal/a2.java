package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a2 extends a3 {
    private final Map b;
    private final Map c;
    private long d;

    private final void o(long j, u6 u6Var) {
        if (u6Var == null) {
            this.a.b().v().a("Not logging ad exposure. No active activity");
            return;
        }
        if (j < 1000) {
            this.a.b().v().b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j);
        o9.y(u6Var, bundle, true);
        this.a.I().u("am", "_xa", bundle);
    }

    private final void p(String str, long j, u6 u6Var) {
        if (u6Var == null) {
            this.a.b().v().a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j < 1000) {
            this.a.b().v().b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j);
        o9.y(u6Var, bundle, true);
        this.a.I().u("am", "_xu", bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(long j) {
        Iterator it = this.b.keySet().iterator();
        while (it.hasNext()) {
            this.b.put((String) it.next(), Long.valueOf(j));
        }
        if (this.b.isEmpty()) {
            return;
        }
        this.d = j;
    }

    public final void l(String str, long j) {
        if (str == null || str.length() == 0) {
            this.a.b().r().a("Ad unit id must be a non-empty string");
        } else {
            this.a.a().z(new a(this, str, j));
        }
    }

    public final void m(String str, long j) {
        if (str == null || str.length() == 0) {
            this.a.b().r().a("Ad unit id must be a non-empty string");
        } else {
            this.a.a().z(new y(this, str, j));
        }
    }

    public final void n(long j) {
        u6 u6VarS = this.a.K().s(false);
        for (String str : this.b.keySet()) {
            p(str, j - ((Long) this.b.get(str)).longValue(), u6VarS);
        }
        if (!this.b.isEmpty()) {
            o(j - this.d, u6VarS);
        }
        q(j);
    }

    public a2(q4 q4Var) {
        super(q4Var);
        this.c = new l.a();
        this.b = new l.a();
    }

    static /* synthetic */ void i(a2 a2Var, String str, long j) {
        a2Var.h();
        a4.n.e(str);
        if (a2Var.c.isEmpty()) {
            a2Var.d = j;
        }
        Integer num = (Integer) a2Var.c.get(str);
        if (num != null) {
            a2Var.c.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (a2Var.c.size() >= 100) {
            a2Var.a.b().w().a("Too many ads visible");
        } else {
            a2Var.c.put(str, 1);
            a2Var.b.put(str, Long.valueOf(j));
        }
    }

    static /* synthetic */ void j(a2 a2Var, String str, long j) {
        a2Var.h();
        a4.n.e(str);
        Integer num = (Integer) a2Var.c.get(str);
        if (num != null) {
            u6 u6VarS = a2Var.a.K().s(false);
            int iIntValue = num.intValue() - 1;
            if (iIntValue == 0) {
                a2Var.c.remove(str);
                Long l = (Long) a2Var.b.get(str);
                if (l == null) {
                    a2Var.a.b().r().a("First ad unit exposure time was never set");
                } else {
                    long jLongValue = l.longValue();
                    a2Var.b.remove(str);
                    a2Var.p(str, j - jLongValue, u6VarS);
                }
                if (a2Var.c.isEmpty()) {
                    long j3 = a2Var.d;
                    if (j3 == 0) {
                        a2Var.a.b().r().a("First ad exposure time was never set");
                        return;
                    } else {
                        a2Var.o(j - j3, u6VarS);
                        a2Var.d = 0L;
                        return;
                    }
                }
                return;
            }
            a2Var.c.put(str, Integer.valueOf(iIntValue));
            return;
        }
        a2Var.a.b().r().b("Call to endAdUnitExposure for unknown ad unit id", str);
    }
}
