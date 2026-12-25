package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v extends z3.r {
    private final c b;
    private final v4.i c;
    private final z3.j d;

    @Override // com.google.android.gms.common.api.internal.x
    public final void a(Status status) {
        this.c.d(this.d.a(status));
    }

    @Override // com.google.android.gms.common.api.internal.x
    public final void b(Exception exc) {
        this.c.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.x
    public final void c(m mVar) throws DeadObjectException {
        try {
            this.b.b(mVar.v(), this.c);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(x.e(e2));
        } catch (RuntimeException e3) {
            this.c.d(e3);
        }
    }

    @Override // com.google.android.gms.common.api.internal.x
    public final void d(e eVar, boolean z) {
        eVar.b(this.c, z);
    }

    @Override // z3.r
    public final boolean f(m mVar) {
        return this.b.c();
    }

    @Override // z3.r
    public final x3.d[] g(m mVar) {
        return this.b.e();
    }

    public v(int i, c cVar, v4.i iVar, z3.j jVar) {
        super(i);
        this.c = iVar;
        this.b = cVar;
        this.d = jVar;
        if (i == 2 && cVar.c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }
}
