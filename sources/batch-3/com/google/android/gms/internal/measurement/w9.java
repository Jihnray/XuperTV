package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class w9 extends y9 {
    /* synthetic */ w9(v9 v9Var) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.y9
    final void a(Object obj, long j) {
        ((l9) yb.k(obj, j)).c();
    }

    @Override // com.google.android.gms.internal.measurement.y9
    final void b(Object obj, Object obj2, long j) {
        l9 l9VarJ = (l9) yb.k(obj, j);
        l9 l9Var = (l9) yb.k(obj2, j);
        int size = l9VarJ.size();
        int size2 = l9Var.size();
        if (size > 0 && size2 > 0) {
            if (!l9VarJ.d()) {
                l9VarJ = l9VarJ.j(size2 + size);
            }
            l9VarJ.addAll(l9Var);
        }
        if (size > 0) {
            l9Var = l9VarJ;
        }
        yb.x(obj, j, l9Var);
    }
}
