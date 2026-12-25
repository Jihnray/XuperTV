package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b8 extends x3 {
    private final a8 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private r4.f f31d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Boolean f32e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o f33f;
    private final s8 g;
    private final List h;
    private final o i;

    final Boolean J() {
        return this.f32e;
    }

    protected final boolean n() {
        return false;
    }

    private final t9 C(boolean z) {
        Pair pairA;
        ((j5) this).a.d();
        e3 e3VarB = ((j5) this).a.B();
        String str = null;
        if (z) {
            m3 m3VarB = ((j5) this).a.b();
            if (((j5) m3VarB).a.F().d != null && (pairA = ((j5) m3VarB).a.F().d.a()) != null && pairA != a4.x) {
                str = String.valueOf(pairA.second) + ":" + ((String) pairA.first);
            }
        }
        return e3VarB.q(str);
    }

    private final boolean G() {
        ((j5) this).a.d();
        return true;
    }

    protected b8(q4 q4Var) {
        super(q4Var);
        this.h = new ArrayList();
        this.g = new s8(q4Var.c());
        this.c = new a8(this);
        this.f33f = new l7(this, q4Var);
        this.i = new n7(this, q4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        h();
        ((j5) this).a.b().v().b("Processing queued up service tasks", Integer.valueOf(this.h.size()));
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e8) {
                ((j5) this).a.b().r().b("Task exception while flushing queue", e8);
            }
        }
        this.h.clear();
        this.i.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        h();
        this.g.b();
        o oVar = this.f33f;
        ((j5) this).a.z();
        oVar.d(((Long) c3.K.a(null)).longValue());
    }

    private final void F(Runnable runnable) {
        h();
        if (z()) {
            runnable.run();
            return;
        }
        int size = this.h.size();
        ((j5) this).a.z();
        if (size >= 1000) {
            ((j5) this).a.b().r().a("Discarding data. Max runnable queue size reached");
            return;
        }
        this.h.add(runnable);
        this.i.d(60000L);
        P();
    }

    static /* bridge */ /* synthetic */ void M(b8 b8Var, ComponentName componentName) {
        b8Var.h();
        if (b8Var.f31d != null) {
            b8Var.f31d = null;
            ((j5) b8Var).a.b().v().b("Disconnected from device MeasurementService", componentName);
            b8Var.h();
            b8Var.P();
        }
    }

    final boolean A() {
        h();
        i();
        if (!B() || ((j5) this).a.N().o0() >= ((Integer) c3.h0.a(null)).intValue()) {
            return true;
        }
        return false;
    }

    final boolean B() {
        Boolean boolValueOf;
        h();
        i();
        if (this.f32e == null) {
            h();
            i();
            a4 a4VarF = ((j5) this).a.F();
            a4VarF.h();
            boolean z = false;
            if (!a4VarF.o().contains("use_service")) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(a4VarF.o().getBoolean("use_service", false));
            }
            boolean z2 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                ((j5) this).a.d();
                if (((j5) this).a.B().o() == 1) {
                    z = true;
                } else {
                    ((j5) this).a.b().v().a("Checking service availability");
                    int iP0 = ((j5) this).a.N().p0(12451000);
                    if (iP0 != 0) {
                        if (iP0 != 1) {
                            if (iP0 != 2) {
                                if (iP0 != 3) {
                                    if (iP0 != 9) {
                                        if (iP0 != 18) {
                                            ((j5) this).a.b().w().b("Unexpected service status", Integer.valueOf(iP0));
                                        } else {
                                            ((j5) this).a.b().w().a("Service updating");
                                        }
                                    } else {
                                        ((j5) this).a.b().w().a("Service invalid");
                                    }
                                } else {
                                    ((j5) this).a.b().w().a("Service disabled");
                                }
                            } else {
                                ((j5) this).a.b().q().a("Service container out of date");
                                if (((j5) this).a.N().o0() >= 17443) {
                                    if (boolValueOf != null) {
                                        z2 = false;
                                    }
                                    z = z2;
                                }
                            }
                            z2 = false;
                        } else {
                            ((j5) this).a.b().v().a("Service missing");
                        }
                    } else {
                        ((j5) this).a.b().v().a("Service available");
                    }
                    z = true;
                }
                if (!z && ((j5) this).a.z().G()) {
                    ((j5) this).a.b().r().a("No way to upload. Consider using the full version of Analytics");
                } else if (z2) {
                    a4 a4VarF2 = ((j5) this).a.F();
                    a4VarF2.h();
                    SharedPreferences.Editor editorEdit = a4VarF2.o().edit();
                    editorEdit.putBoolean("use_service", z);
                    editorEdit.apply();
                }
                z2 = z;
            }
            this.f32e = Boolean.valueOf(z2);
        }
        return this.f32e.booleanValue();
    }

    protected final void O() {
        h();
        i();
        t9 t9VarC = C(true);
        ((j5) this).a.C().r();
        F(new h7(this, t9VarC));
    }

    final void P() {
        h();
        i();
        if (z()) {
            return;
        }
        if (!B()) {
            if (!((j5) this).a.z().G()) {
                ((j5) this).a.d();
                List<ResolveInfo> listQueryIntentServices = ((j5) this).a.f().getPackageManager().queryIntentServices(new Intent().setClassName(((j5) this).a.f(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
                if (listQueryIntentServices != null && !listQueryIntentServices.isEmpty()) {
                    Intent intent = new Intent("com.google.android.gms.measurement.START");
                    Context contextF = ((j5) this).a.f();
                    ((j5) this).a.d();
                    intent.setComponent(new ComponentName(contextF, "com.google.android.gms.measurement.AppMeasurementService"));
                    this.c.c(intent);
                    return;
                }
                ((j5) this).a.b().r().a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
                return;
            }
            return;
        }
        this.c.d();
    }

    public final void Q() {
        h();
        i();
        this.c.e();
        try {
            d4.b.b().c(((j5) this).a.f(), this.c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f31d = null;
    }

    public final void R(com.google.android.gms.internal.measurement.k1 k1Var) {
        h();
        i();
        F(new g7(this, C(false), k1Var));
    }

    public final void S(AtomicReference atomicReference) {
        h();
        i();
        F(new f7(this, atomicReference, C(false)));
    }

    protected final void T(com.google.android.gms.internal.measurement.k1 k1Var, String str, String str2) {
        h();
        i();
        F(new t7(this, str, str2, C(false), k1Var));
    }

    protected final void U(AtomicReference atomicReference, String str, String str2, String str3) {
        h();
        i();
        F(new s7(this, atomicReference, null, str2, str3, C(false)));
    }

    protected final void V(com.google.android.gms.internal.measurement.k1 k1Var, String str, String str2, boolean z) {
        h();
        i();
        F(new c7(this, str, str2, C(false), z, k1Var));
    }

    protected final void W(AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        h();
        i();
        F(new u7(this, atomicReference, null, str2, str3, C(false), z));
    }

    protected final void o(v vVar, String str) {
        a4.n.i(vVar);
        h();
        i();
        G();
        F(new q7(this, true, C(true), ((j5) this).a.C().v(vVar), vVar, str));
    }

    public final void p(com.google.android.gms.internal.measurement.k1 k1Var, v vVar, String str) {
        h();
        i();
        if (((j5) this).a.N().p0(12451000) != 0) {
            ((j5) this).a.b().w().a("Not bundling data. Service unavailable or out of date");
            ((j5) this).a.N().G(k1Var, new byte[0]);
        } else {
            F(new m7(this, vVar, str, k1Var));
        }
    }

    protected final void q() {
        h();
        i();
        t9 t9VarC = C(false);
        G();
        ((j5) this).a.C().q();
        F(new e7(this, t9VarC));
    }

    final void r(r4.f fVar, b4.a aVar, t9 t9Var) {
        int size;
        h();
        i();
        G();
        ((j5) this).a.z();
        int i = 0;
        int i2 = 100;
        while (i < 1001 && i2 == 100) {
            ArrayList arrayList = new ArrayList();
            List listP = ((j5) this).a.C().p(100);
            if (listP != null) {
                arrayList.addAll(listP);
                size = listP.size();
            } else {
                size = 0;
            }
            if (aVar != null && size < 100) {
                arrayList.add(aVar);
            }
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                b4.a aVar2 = (b4.a) arrayList.get(i3);
                if (aVar2 instanceof v) {
                    try {
                        fVar.H((v) aVar2, t9Var);
                    } catch (RemoteException e8) {
                        ((j5) this).a.b().r().b("Failed to send event to the service", e8);
                    }
                } else if (aVar2 instanceof k9) {
                    try {
                        fVar.Q((k9) aVar2, t9Var);
                    } catch (RemoteException e9) {
                        ((j5) this).a.b().r().b("Failed to send user property to the service", e9);
                    }
                } else if (aVar2 instanceof d) {
                    try {
                        fVar.Z((d) aVar2, t9Var);
                    } catch (RemoteException e10) {
                        ((j5) this).a.b().r().b("Failed to send conditional user property to the service", e10);
                    }
                } else {
                    ((j5) this).a.b().r().a("Discarding data. Unrecognized parcel type.");
                }
            }
            i++;
            i2 = size;
        }
    }

    protected final void s(d dVar) {
        a4.n.i(dVar);
        h();
        i();
        ((j5) this).a.d();
        F(new r7(this, true, C(true), ((j5) this).a.C().u(dVar), new d(dVar), dVar));
    }

    protected final void t(boolean z) {
        h();
        i();
        if (z) {
            G();
            ((j5) this).a.C().q();
        }
        if (A()) {
            F(new p7(this, C(false)));
        }
    }

    protected final void u(u6 u6Var) {
        h();
        i();
        F(new j7(this, u6Var));
    }

    public final void v(Bundle bundle) {
        h();
        i();
        F(new k7(this, C(false), bundle));
    }

    protected final void w() {
        h();
        i();
        F(new o7(this, C(true)));
    }

    protected final void x(r4.f fVar) {
        h();
        a4.n.i(fVar);
        this.f31d = fVar;
        E();
        D();
    }

    protected final void y(k9 k9Var) {
        h();
        i();
        G();
        F(new d7(this, C(true), ((j5) this).a.C().w(k9Var), k9Var));
    }

    public final boolean z() {
        h();
        i();
        if (this.f31d != null) {
            return true;
        }
        return false;
    }
}
