package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class a5 implements Runnable {
    final /* synthetic */ t9 a;
    final /* synthetic */ i5 b;

    a5(i5 i5Var, t9 t9Var) {
        this.b = i5Var;
        this.a = t9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i5.g0(this.b).e();
        g9 g9VarG0 = i5.g0(this.b);
        t9 t9Var = this.a;
        g9VarG0.a().h();
        g9VarG0.g();
        a4.n.e(t9Var.a);
        r4.b bVarB = r4.b.b(t9Var.v);
        r4.b bVarV = g9VarG0.V(t9Var.a);
        g9VarG0.b().v().c("Setting consent, package, consent", t9Var.a, bVarB);
        g9VarG0.A(t9Var.a, bVarB);
        if (bVarB.k(bVarV)) {
            g9VarG0.v(t9Var);
        }
    }
}
