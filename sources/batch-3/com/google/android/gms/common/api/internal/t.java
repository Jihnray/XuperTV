package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class t extends z3.r {
    protected final v4.i b;

    protected abstract void h(m mVar);

    @Override // com.google.android.gms.common.api.internal.x
    public final void a(Status status) {
        this.b.d(new y3.b(status));
    }

    @Override // com.google.android.gms.common.api.internal.x
    public final void b(Exception exc) {
        this.b.d(exc);
    }

    public t(int i, v4.i iVar) {
        super(i);
        this.b = iVar;
    }

    @Override // com.google.android.gms.common.api.internal.x
    public final void c(m mVar) throws DeadObjectException {
        try {
            h(mVar);
        } catch (DeadObjectException e) {
            a(x.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(x.e(e2));
        } catch (RuntimeException e3) {
            this.b.d(e3);
        }
    }
}
