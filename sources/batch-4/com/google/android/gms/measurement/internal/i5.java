package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i5 extends r4.e {
    private final g9 a;
    private Boolean b;
    private String c;

    @Override // r4.f
    public final List A(String str, String str2, String str3) {
        l0(str, true);
        try {
            return (List) this.a.a().s(new x4(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e8) {
            this.a.b().r().b("Failed to get conditional user properties as", e8);
            return Collections.emptyList();
        }
    }

    @Override // r4.f
    public final void I(t9 t9Var) {
        k0(t9Var, false);
        j0(new g5(this, t9Var));
    }

    @Override // r4.f
    public final List J(String str, String str2, t9 t9Var) {
        k0(t9Var, false);
        String str3 = t9Var.a;
        a4.n.i(str3);
        try {
            return (List) this.a.a().s(new w4(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e8) {
            this.a.b().r().b("Failed to get conditional user properties", e8);
            return Collections.emptyList();
        }
    }

    @Override // r4.f
    public final List V(String str, String str2, boolean z, t9 t9Var) {
        k0(t9Var, false);
        String str3 = t9Var.a;
        a4.n.i(str3);
        try {
            List<m9> list = (List) this.a.a().s(new u4(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (m9 m9Var : list) {
                if (z || !o9.W(m9Var.c)) {
                    arrayList.add(new k9(m9Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e8) {
            this.a.b().r().c("Failed to query user properties. appId", m3.z(t9Var.a), e8);
            return Collections.emptyList();
        }
    }

    @Override // r4.f
    public final void l(t9 t9Var) {
        k0(t9Var, false);
        j0(new z4(this, t9Var));
    }

    @Override // r4.f
    public final void m(final Bundle bundle, t9 t9Var) {
        k0(t9Var, false);
        final String str = t9Var.a;
        a4.n.i(str);
        j0(new Runnable() { // from class: com.google.android.gms.measurement.internal.r4
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i0(str, bundle);
            }
        });
    }

    @Override // r4.f
    public final List o(String str, String str2, String str3, boolean z) {
        l0(str, true);
        try {
            List<m9> list = (List) this.a.a().s(new v4(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (m9 m9Var : list) {
                if (z || !o9.W(m9Var.c)) {
                    arrayList.add(new k9(m9Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e8) {
            this.a.b().r().c("Failed to get user properties as. appId", m3.z(str), e8);
            return Collections.emptyList();
        }
    }

    @Override // r4.f
    public final List q(t9 t9Var, boolean z) {
        k0(t9Var, false);
        String str = t9Var.a;
        a4.n.i(str);
        try {
            List<m9> list = (List) this.a.a().s(new f5(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (m9 m9Var : list) {
                if (z || !o9.W(m9Var.c)) {
                    arrayList.add(new k9(m9Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e8) {
            this.a.b().r().c("Failed to get user properties. appId", m3.z(t9Var.a), e8);
            return null;
        }
    }

    @Override // r4.f
    public final String v(t9 t9Var) {
        k0(t9Var, false);
        return this.a.j0(t9Var);
    }

    private final void g(v vVar, t9 t9Var) {
        this.a.e();
        this.a.j(vVar, t9Var);
    }

    @Override // r4.f
    public final void N(long j, String str, String str2, String str3) {
        j0(new h5(this, str2, str3, str, j));
    }

    @Override // r4.f
    public final void U(t9 t9Var) {
        a4.n.e(t9Var.a);
        a4.n.i(t9Var.v);
        a5 a5Var = new a5(this, t9Var);
        a4.n.i(a5Var);
        if (this.a.a().C()) {
            a5Var.run();
        } else {
            this.a.a().A(a5Var);
        }
    }

    @Override // r4.f
    public final void X(t9 t9Var) {
        a4.n.e(t9Var.a);
        l0(t9Var.a, false);
        j0(new y4(this, t9Var));
    }

    final void h0(v vVar, t9 t9Var) {
        if (!this.a.a0().C(t9Var.a)) {
            g(vVar, t9Var);
            return;
        }
        this.a.b().v().b("EES config found for", t9Var.a);
        k4 k4VarA0 = this.a.a0();
        String str = t9Var.a;
        com.google.android.gms.internal.measurement.e1 e1Var = TextUtils.isEmpty(str) ? null : (com.google.android.gms.internal.measurement.e1) k4VarA0.j.d(str);
        if (e1Var == null) {
            this.a.b().v().b("EES not loaded for", t9Var.a);
            g(vVar, t9Var);
            return;
        }
        try {
            Map mapI = this.a.g0().I(vVar.b.i(), true);
            String strA = r4.q.a(vVar.a);
            if (strA == null) {
                strA = vVar.a;
            }
            if (e1Var.e(new com.google.android.gms.internal.measurement.b(strA, vVar.f190d, mapI))) {
                if (e1Var.g()) {
                    this.a.b().v().b("EES edited event", vVar.a);
                    g(this.a.g0().A(e1Var.a().b()), t9Var);
                } else {
                    g(vVar, t9Var);
                }
                if (e1Var.f()) {
                    for (com.google.android.gms.internal.measurement.b bVar : e1Var.a().c()) {
                        this.a.b().v().b("EES logging created event", bVar.d());
                        g(this.a.g0().A(bVar), t9Var);
                    }
                    return;
                }
                return;
            }
        } catch (com.google.android.gms.internal.measurement.a2 unused) {
            this.a.b().r().c("EES error. appId, eventName", t9Var.b, vVar.a);
        }
        this.a.b().v().b("EES was not applied to event", vVar.a);
        g(vVar, t9Var);
    }

    final v i(v vVar, t9 t9Var) {
        t tVar;
        if ("_cmp".equals(vVar.a) && (tVar = vVar.b) != null && tVar.f() != 0) {
            String strO = vVar.b.o("_cis");
            if ("referrer broadcast".equals(strO) || "referrer API".equals(strO)) {
                this.a.b().u().b("Event has been filtered ", vVar.toString());
                return new v("_cmpx", vVar.b, vVar.c, vVar.f190d);
            }
        }
        return vVar;
    }

    final /* synthetic */ void i0(String str, Bundle bundle) {
        l lVarW = this.a.W();
        lVarW.h();
        lVarW.i();
        byte[] bArrJ = lVarW.b.g0().B(new q(((j5) lVarW).a, "", str, "dep", 0L, 0L, bundle)).j();
        ((j5) lVarW).a.b().v().c("Saving default event parameters, appId, data size", ((j5) lVarW).a.D().d(str), Integer.valueOf(bArrJ.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrJ);
        try {
            if (lVarW.P().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                ((j5) lVarW).a.b().r().b("Failed to insert default event parameters (got -1). appId", m3.z(str));
            }
        } catch (SQLiteException e8) {
            ((j5) lVarW).a.b().r().c("Error storing default event parameters. appId", m3.z(str), e8);
        }
    }

    public i5(g9 g9Var, String str) {
        a4.n.i(g9Var);
        this.a = g9Var;
        this.c = null;
    }

    private final void k0(t9 t9Var, boolean z) {
        a4.n.i(t9Var);
        a4.n.e(t9Var.a);
        l0(t9Var.a, false);
        this.a.h0().L(t9Var.b, t9Var.q);
    }

    private final void l0(String str, boolean z) {
        boolean z2;
        if (!TextUtils.isEmpty(str)) {
            try {
                if (z) {
                    if (this.b == null) {
                        if (!"com.google.android.gms".equals(this.c) && !e4.n.a(this.a.f(), Binder.getCallingUid()) && !x3.r.a(this.a.f()).c(Binder.getCallingUid())) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        this.b = Boolean.valueOf(z2);
                    }
                    if (this.b.booleanValue()) {
                        return;
                    }
                }
                if (this.c == null && x3.q.i(this.a.f(), Binder.getCallingUid(), str)) {
                    this.c = str;
                }
                if (str.equals(this.c)) {
                    return;
                } else {
                    throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
                }
            } catch (SecurityException e8) {
                this.a.b().r().b("Measurement Service called with invalid calling package. appId", m3.z(str));
                throw e8;
            }
        }
        this.a.b().r().a("Measurement Service called without app package");
        throw new SecurityException("Measurement Service called without app package");
    }

    @Override // r4.f
    public final void H(v vVar, t9 t9Var) {
        a4.n.i(vVar);
        k0(t9Var, false);
        j0(new b5(this, vVar, t9Var));
    }

    @Override // r4.f
    public final void O(v vVar, String str, String str2) {
        a4.n.i(vVar);
        a4.n.e(str);
        l0(str, true);
        j0(new c5(this, vVar, str));
    }

    @Override // r4.f
    public final void Q(k9 k9Var, t9 t9Var) {
        a4.n.i(k9Var);
        k0(t9Var, false);
        j0(new e5(this, k9Var, t9Var));
    }

    @Override // r4.f
    public final void Z(d dVar, t9 t9Var) {
        a4.n.i(dVar);
        a4.n.i(dVar.c);
        k0(t9Var, false);
        d dVar2 = new d(dVar);
        dVar2.a = t9Var.a;
        j0(new s4(this, dVar2, t9Var));
    }

    final void j0(Runnable runnable) {
        a4.n.i(runnable);
        if (this.a.a().C()) {
            runnable.run();
        } else {
            this.a.a().z(runnable);
        }
    }

    @Override // r4.f
    public final void p(d dVar) {
        a4.n.i(dVar);
        a4.n.i(dVar.c);
        a4.n.e(dVar.a);
        l0(dVar.a, true);
        j0(new t4(this, new d(dVar)));
    }

    @Override // r4.f
    public final byte[] s(v vVar, String str) {
        a4.n.e(str);
        a4.n.i(vVar);
        l0(str, true);
        this.a.b().q().b("Log and bundle. event", this.a.X().d(vVar.a));
        long jA = this.a.c().a() / 1000000;
        try {
            byte[] bArr = (byte[]) this.a.a().t(new d5(this, vVar, str)).get();
            if (bArr == null) {
                this.a.b().r().b("Log and bundle returned null. appId", m3.z(str));
                bArr = new byte[0];
            }
            this.a.b().q().d("Log and bundle processed. event, size, time_ms", this.a.X().d(vVar.a), Integer.valueOf(bArr.length), Long.valueOf((this.a.c().a() / 1000000) - jA));
            return bArr;
        } catch (InterruptedException | ExecutionException e8) {
            this.a.b().r().d("Failed to log and bundle. appId, event, error", m3.z(str), this.a.X().d(vVar.a), e8);
            return null;
        }
    }
}
