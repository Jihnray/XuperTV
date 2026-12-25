package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c4 implements ServiceConnection {
    private final String a;
    final /* synthetic */ d4 b;

    c4(d4 d4Var, String str) {
        this.b = d4Var;
        this.a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.b.a.b().w().a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            com.google.android.gms.internal.measurement.t0 t0VarG = com.google.android.gms.internal.measurement.s0.g(iBinder);
            if (t0VarG == null) {
                this.b.a.b().w().a("Install Referrer Service implementation was not found");
            } else {
                this.b.a.b().v().a("Install Referrer Service connected");
                this.b.a.a().z(new b4(this, t0VarG, this));
            }
        } catch (RuntimeException e8) {
            this.b.a.b().w().b("Exception occurred while calling Install Referrer API", e8);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.b.a.b().v().a("Install Referrer Service disconnected");
    }
}
