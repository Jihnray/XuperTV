package a4;

import android.app.PendingIntent;
import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class l0 extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f161d;
    public final Bundle e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ c f162f;

    @Override // a4.v0
    protected final void b() {
    }

    protected abstract void f(x3.b bVar);

    protected abstract boolean g();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected l0(c cVar, int i, Bundle bundle) {
        super(cVar, Boolean.TRUE);
        this.f162f = cVar;
        this.f161d = i;
        this.e = bundle;
    }

    @Override // a4.v0
    protected final /* bridge */ /* synthetic */ void a(Object obj) {
        if (this.f161d != 0) {
            this.f162f.i0(1, null);
            Bundle bundle = this.e;
            f(new x3.b(this.f161d, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (g()) {
                return;
            }
            this.f162f.i0(1, null);
            f(new x3.b(8, null));
        }
    }
}
