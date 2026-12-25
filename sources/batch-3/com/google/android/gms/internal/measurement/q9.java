package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class q9 {
    private static final r8 c = r8.c;
    protected volatile la a;
    private volatile e8 b;

    public int hashCode() {
        return 1;
    }

    public final int a() {
        if (this.b != null) {
            return ((b8) this.b).e.length;
        }
        if (this.a != null) {
            return this.a.e();
        }
        return 0;
    }

    public final e8 b() {
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            if (this.b != null) {
                return this.b;
            }
            if (this.a == null) {
                this.b = e8.b;
            } else {
                this.b = this.a.a();
            }
            return this.b;
        }
    }

    protected final void c(la laVar) {
        if (this.a != null) {
            return;
        }
        synchronized (this) {
            if (this.a == null) {
                try {
                    this.a = laVar;
                    this.b = e8.b;
                } catch (o9 unused) {
                    this.a = laVar;
                    this.b = e8.b;
                }
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q9)) {
            return false;
        }
        q9 q9Var = (q9) obj;
        la laVar = this.a;
        la laVar2 = q9Var.a;
        if (laVar == null && laVar2 == null) {
            return b().equals(q9Var.b());
        }
        if (laVar != null && laVar2 != null) {
            return laVar.equals(laVar2);
        }
        if (laVar != null) {
            q9Var.c(laVar.b());
            return laVar.equals(q9Var.a);
        }
        c(laVar2.b());
        return this.a.equals(laVar2);
    }
}
