package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.ad;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class aa extends z9 {
    private final com.google.android.gms.internal.measurement.n3 g;
    final /* synthetic */ b h;

    @Override // com.google.android.gms.measurement.internal.z9
    final boolean b() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.z9
    final boolean c() {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aa(b bVar, String str, int i, com.google.android.gms.internal.measurement.n3 n3Var) {
        super(str, i);
        this.h = bVar;
        this.g = n3Var;
    }

    @Override // com.google.android.gms.measurement.internal.z9
    final int a() {
        return this.g.y();
    }

    final boolean k(Long l, Long l2, com.google.android.gms.internal.measurement.i5 i5Var, boolean z) {
        boolean z2;
        Object obj;
        ad.c();
        boolean zB = this.h.a.z().B(this.a, c3.W);
        boolean zF = this.g.F();
        boolean zG = this.g.G();
        boolean zH = this.g.H();
        if (!zF && !zG && !zH) {
            z2 = false;
        } else {
            z2 = true;
        }
        Boolean boolJ = null;
        Integer numValueOf = null;
        boolJ = null;
        boolJ = null;
        boolJ = null;
        boolJ = null;
        if (z && !z2) {
            k3 k3VarV = this.h.a.b().v();
            Integer numValueOf2 = Integer.valueOf(this.b);
            if (this.g.I()) {
                numValueOf = Integer.valueOf(this.g.y());
            }
            k3VarV.c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", numValueOf2, numValueOf);
            return true;
        }
        com.google.android.gms.internal.measurement.g3 g3VarZ = this.g.z();
        boolean zF2 = g3VarZ.F();
        if (i5Var.Q()) {
            if (!g3VarZ.H()) {
                this.h.a.b().w().b("No number filter for long property. property", this.h.a.D().f(i5Var.D()));
            } else {
                boolJ = z9.j(z9.h(i5Var.z(), g3VarZ.A()), zF2);
            }
        } else if (i5Var.O()) {
            if (!g3VarZ.H()) {
                this.h.a.b().w().b("No number filter for double property. property", this.h.a.D().f(i5Var.D()));
            } else {
                boolJ = z9.j(z9.g(i5Var.y(), g3VarZ.A()), zF2);
            }
        } else if (i5Var.S()) {
            if (!g3VarZ.J()) {
                if (!g3VarZ.H()) {
                    this.h.a.b().w().b("No string or number filter defined. property", this.h.a.D().f(i5Var.D()));
                } else if (j9.N(i5Var.F())) {
                    boolJ = z9.j(z9.i(i5Var.F(), g3VarZ.A()), zF2);
                } else {
                    this.h.a.b().w().c("Invalid user property value for Numeric number filter. property, value", this.h.a.D().f(i5Var.D()), i5Var.F());
                }
            } else {
                boolJ = z9.j(z9.f(i5Var.F(), g3VarZ.B(), this.h.a.b()), zF2);
            }
        } else {
            this.h.a.b().w().b("User property has no value, property", this.h.a.D().f(i5Var.D()));
        }
        k3 k3VarV2 = this.h.a.b().v();
        if (boolJ == null) {
            obj = "null";
        } else {
            obj = boolJ;
        }
        k3VarV2.b("Property filter result", obj);
        if (boolJ == null) {
            return false;
        }
        this.c = Boolean.TRUE;
        if (zH && !boolJ.booleanValue()) {
            return true;
        }
        if (!z || this.g.F()) {
            this.d = boolJ;
        }
        if (boolJ.booleanValue() && z2 && i5Var.R()) {
            long jA = i5Var.A();
            if (l != null) {
                jA = l.longValue();
            }
            if (zB && this.g.F() && !this.g.G() && l2 != null) {
                jA = l2.longValue();
            }
            if (this.g.G()) {
                this.f = Long.valueOf(jA);
            } else {
                this.e = Long.valueOf(jA);
            }
        }
        return true;
    }
}
