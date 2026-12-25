package a4;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z0 extends l0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ c f203g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(c cVar, int i, Bundle bundle) {
        super(cVar, i, null);
        this.f203g = cVar;
    }

    @Override // a4.l0
    protected final void f(x3.b bVar) {
        if (this.f203g.t() && c.h0(this.f203g)) {
            c.d0(this.f203g, 16);
        } else {
            this.f203g.p.c(bVar);
            this.f203g.L(bVar);
        }
    }

    @Override // a4.l0
    protected final boolean g() {
        this.f203g.p.c(x3.b.e);
        return true;
    }
}
