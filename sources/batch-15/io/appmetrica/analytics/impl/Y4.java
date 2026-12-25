package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class Y4 implements Qa, Fa, InterfaceC0034kh {
    public final Context a;
    public final R4 b;
    public final Xe c;
    public final af d;
    public final M6 e;
    public final ui f;
    public final Y8 g;
    public final j0 h;
    public final k0 i;
    public final Sk j;
    public final Rg k;
    public final N8 l;
    public final PublicLogger m;
    public final l9 n;
    public final T4 o;
    public final r9 p;
    public final n3 q;
    public final TimePassedChecker r;
    public final uf s;
    public final yo t;
    public final Kk u;
    public final q2 v;

    public Y4(Context context, gm gmVar, R4 r4, p4 p4Var, ih ihVar, W4 w4) {
        this(context, r4, new k0(), new TimePassedChecker(), new d5(context, r4, p4Var, w4, gmVar, ihVar, oa.k().w().c(), PackageManagerUtils.getAppVersionCodeInt(context), oa.k().l(), new Q4()), p4Var);
    }

    public void C() {
    }

    @Override // io.appmetrica.analytics.impl.Qa, io.appmetrica.analytics.impl.Rl
    public final void a(Kl kl, gm gmVar) {
    }

    @Override // io.appmetrica.analytics.impl.Fa
    public final R4 b() {
        return this.b;
    }

    public final synchronized void e() {
        ((l5) this.p).d();
    }

    public final boolean A() {
        lh lhVar = (lh) this.k.a();
        return lhVar.n && this.r.didTimePassSeconds(this.n.k, lhVar.t, "should force send permissions");
    }

    public final boolean B() {
        gm gmVar;
        uf ufVar = this.s;
        ufVar.h.a(ufVar.a);
        boolean z = ((rf) ufVar.c()).d;
        Rg rg = this.k;
        synchronized (rg) {
            gmVar = rg.c.a;
        }
        return !(z && gmVar.q);
    }

    @Override // io.appmetrica.analytics.impl.Qa
    public final void a(Q5 q5) {
        String strA = Rf.a("Event received on service", cb.a(q5.d), q5.getName(), q5.getValue());
        if (strA != null) {
            this.m.info(strA, new Object[0]);
        }
        String str = this.b.b;
        if (TextUtils.isEmpty(str) || "-1".equals(str)) {
            return;
        }
        this.f.a(q5, new ti());
    }

    public final void b(Q5 q5) {
        this.h.a(q5.f);
        i0 i0VarA = this.h.a();
        k0 k0Var = this.i;
        Xe xe = this.c;
        synchronized (k0Var) {
            if (i0VarA.b > xe.d().b) {
                xe.a(i0VarA).b();
                this.m.info("Save new app environment for %s. Value: %s", new Object[]{this.b, i0VarA.a});
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.Fa
    public CounterConfigurationReporterType c() {
        return CounterConfigurationReporterType.MANUAL;
    }

    public final void d() {
        j0 j0Var = this.h;
        synchronized (j0Var) {
            j0Var.a = new Gc();
        }
        this.i.a(this.h.a(), this.c);
    }

    public final q2 f() {
        return this.v;
    }

    public final n3 g() {
        return this.q;
    }

    @Override // io.appmetrica.analytics.impl.Fa
    public final Context getContext() {
        return this.a;
    }

    public final Xe h() {
        return this.c;
    }

    public final M6 i() {
        return this.e;
    }

    public final N8 j() {
        return this.l;
    }

    public final Y8 k() {
        return this.g;
    }

    public final l9 l() {
        return this.n;
    }

    public final r9 m() {
        return this.p;
    }

    public final lh n() {
        return (lh) this.k.a();
    }

    public final String o() {
        return this.c.j();
    }

    public final PublicLogger p() {
        return this.m;
    }

    public final af q() {
        return this.d;
    }

    public final Kk r() {
        return this.u;
    }

    public final Sk s() {
        return this.j;
    }

    public final gm t() {
        gm gmVar;
        Rg rg = this.k;
        synchronized (rg) {
            gmVar = rg.c.a;
        }
        return gmVar;
    }

    public final yo u() {
        return this.t;
    }

    public final void v() {
        l9 l9Var = this.n;
        int i = l9Var.j;
        l9Var.l = i;
        l9Var.a.a(i).b();
    }

    public final boolean x() {
        lh lhVar = (lh) this.k.a();
        return lhVar.n && lhVar.isIdentifiersValid() && this.r.didTimePassSeconds(this.n.k, lhVar.s, "need to check permissions");
    }

    public final boolean y() {
        l9 l9Var = this.n;
        return l9Var.l < l9Var.j && ((lh) this.k.a()).o && ((lh) this.k.a()).isIdentifiersValid();
    }

    public final void z() {
        Rg rg = this.k;
        synchronized (rg) {
            rg.a = null;
        }
    }

    public final void w() {
        int iOptInt;
        int libraryApiLevel = AppMetrica.getLibraryApiLevel();
        yo yoVar = this.t;
        synchronized (yoVar) {
            iOptInt = yoVar.a.a().optInt("last_migration_api_level", 0);
        }
        Integer numValueOf = Integer.valueOf(iOptInt);
        if (numValueOf.intValue() < libraryApiLevel) {
            this.o.getClass();
            List listB = ud.j.b(new V4(this));
            int iIntValue = numValueOf.intValue();
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                ((U4) it.next()).a(iIntValue);
            }
            this.t.b(libraryApiLevel);
        }
    }

    public Y4(Context context, R4 r4, k0 k0Var, TimePassedChecker timePassedChecker, d5 d5Var, p4 p4Var) {
        this.a = context.getApplicationContext();
        this.b = r4;
        this.i = k0Var;
        this.r = timePassedChecker;
        yo yoVarF = d5Var.f();
        this.t = yoVarF;
        this.s = oa.k().t();
        Xe xeA = d5Var.e().a();
        this.c = xeA;
        this.v = d5Var.a(xeA);
        Rg rgA = d5Var.a(this);
        this.k = rgA;
        PublicLogger publicLoggerA = d5Var.d().a();
        this.m = publicLoggerA;
        this.d = oa.k().y();
        j0 j0VarA = k0Var.a(r4, publicLoggerA, xeA);
        this.h = j0VarA;
        this.l = d5Var.a();
        M6 m6B = d5Var.b(this);
        this.e = m6B;
        wi wiVarD = d5Var.d(this);
        this.o = d5.b();
        w();
        Sk skA = d5.a(this, yoVarF, new X4(this));
        this.j = skA;
        publicLoggerA.info("Read app environment for component %s. Value: %s", new Object[]{r4.toString(), j0VarA.a().a});
        Kk kkC = d5Var.c();
        this.u = kkC;
        this.n = d5Var.a(xeA, yoVarF, skA, m6B, j0VarA, kkC, wiVarD);
        Y8 y8C = d5.c(this);
        this.g = y8C;
        this.f = d5.a(this, y8C);
        this.q = d5Var.b(xeA);
        this.p = d5Var.a(wiVarD, m6B, rgA, p4Var, r4, xeA);
        m6B.e();
    }

    @Override // io.appmetrica.analytics.impl.Qa, io.appmetrica.analytics.impl.Fa
    public synchronized void a(p4 p4Var) {
        long jLongValue;
        this.k.a(p4Var);
        boolean z = false;
        if (Boolean.TRUE.equals(p4Var.h)) {
            this.m.setEnabled(true);
        } else {
            if (Boolean.FALSE.equals(p4Var.h)) {
                this.m.setEnabled(false);
            }
        }
        q2 q2Var = this.v;
        Set<String> set = p4Var.o;
        long jCurrentTimeMillis = q2Var.d.currentTimeMillis();
        boolean z2 = false;
        for (String str : set) {
            Long l = (Long) q2Var.e.get(str);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
                z2 = true;
            }
            if (jCurrentTimeMillis - jLongValue > q2Var.b) {
                q2Var.e.put(str, Long.valueOf(jCurrentTimeMillis));
                z = true;
            }
        }
        if (z) {
            q2Var.a(q2Var.e);
            q2Var.a.a(q2Var.e);
        }
        if (z2) {
            this.k.e();
        }
    }

    @Override // io.appmetrica.analytics.impl.Qa, io.appmetrica.analytics.impl.Rl
    public final synchronized void a(gm gmVar) {
        this.k.a(gmVar);
        ((l5) this.p).e();
    }

    public final void a(String str) {
        this.c.j(str).b();
    }
}
