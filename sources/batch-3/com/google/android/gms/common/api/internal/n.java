package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class n {
    private final z3.b a;
    private final x3.d b;

    /* synthetic */ n(z3.b bVar, x3.d dVar, z3.n nVar) {
        this.a = bVar;
        this.b = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof n)) {
            n nVar = (n) obj;
            if (a4.m.a(this.a, nVar.a) && a4.m.a(this.b, nVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return a4.m.b(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return a4.m.c(this).a("key", this.a).a("feature", this.b).toString();
    }
}
