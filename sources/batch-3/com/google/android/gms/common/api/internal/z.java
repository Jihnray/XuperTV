package com.google.android.gms.common.api.internal;

import android.app.Dialog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class z extends z3.p {
    final /* synthetic */ Dialog a;
    final /* synthetic */ a0 b;

    z(a0 a0Var, Dialog dialog) {
        this.b = a0Var;
        this.a = dialog;
    }

    @Override // z3.p
    public final void a() {
        this.b.b.o();
        if (this.a.isShowing()) {
            this.a.dismiss();
        }
    }
}
