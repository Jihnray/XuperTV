package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class x {
    public final int a;

    public x(int i) {
        this.a = i;
    }

    public abstract void a(Status status);

    public abstract void b(Exception exc);

    public abstract void c(m mVar);

    public abstract void d(e eVar, boolean z);

    static /* bridge */ /* synthetic */ Status e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage());
    }
}
