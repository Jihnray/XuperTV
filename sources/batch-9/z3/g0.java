package z3;

import com.google.android.gms.common.api.internal.LifecycleCallback;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class g0 implements Runnable {
    final /* synthetic */ LifecycleCallback a;
    final /* synthetic */ String b;
    final /* synthetic */ h0 c;

    g0(h0 h0Var, LifecycleCallback lifecycleCallback, String str) {
        this.c = h0Var;
        this.a = lifecycleCallback;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h0 h0Var = this.c;
        if (h0Var.p0 > 0) {
            this.a.f(h0Var.q0 != null ? h0Var.q0.getBundle(this.b) : null);
        }
        if (this.c.p0 >= 2) {
            this.a.j();
        }
        if (this.c.p0 >= 3) {
            this.a.h();
        }
        if (this.c.p0 >= 4) {
            this.a.k();
        }
        if (this.c.p0 >= 5) {
            this.a.g();
        }
    }
}
