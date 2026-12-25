package com.google.android.gms.common.api.internal;

import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class a0 implements Runnable {
    private final y a;
    final /* synthetic */ b0 b;

    a0(b0 b0Var, y yVar) {
        this.b = b0Var;
        this.a = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.b) {
            x3.b bVarB = this.a.b();
            if (bVarB.k()) {
                b0 b0Var = this.b;
                b0Var.a.startActivityForResult(GoogleApiActivity.a(b0Var.b(), (PendingIntent) a4.n.i(bVarB.i()), this.a.a(), false), 1);
                return;
            }
            b0 b0Var2 = this.b;
            if (b0Var2.e.b(b0Var2.b(), bVarB.f(), null) != null) {
                b0 b0Var3 = this.b;
                b0Var3.e.v(b0Var3.b(), this.b.a, bVarB.f(), 2, this.b);
            } else {
                if (bVarB.f() != 18) {
                    this.b.l(bVarB, this.a.a());
                    return;
                }
                b0 b0Var4 = this.b;
                Dialog dialogQ = b0Var4.e.q(b0Var4.b(), this.b);
                b0 b0Var5 = this.b;
                b0Var5.e.r(b0Var5.b().getApplicationContext(), new z(this, dialogQ));
            }
        }
    }
}
