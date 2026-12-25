package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a8 implements ServiceConnection, a4.c.a, a4.c.b {
    private volatile boolean a;
    private volatile i3 b;
    final /* synthetic */ b8 c;

    protected a8(b8 b8Var) {
        this.c = b8Var;
    }

    public final void b(int i) {
        a4.n.d("MeasurementServiceConnection.onConnectionSuspended");
        this.c.a.b().q().a("Service connection suspended");
        this.c.a.a().z(new y7(this));
    }

    public final void c(Intent intent) {
        this.c.h();
        Context contextF = this.c.a.f();
        d4.b bVarB = d4.b.b();
        synchronized (this) {
            if (this.a) {
                this.c.a.b().v().a("Connection attempt already in progress");
                return;
            }
            this.c.a.b().v().a("Using local app measurement service");
            this.a = true;
            bVarB.a(contextF, intent, b8.I(this.c), 129);
        }
    }

    public final void d() {
        this.c.h();
        Context contextF = this.c.a.f();
        synchronized (this) {
            if (this.a) {
                this.c.a.b().v().a("Connection attempt already in progress");
                return;
            }
            if (this.b != null && (this.b.f() || this.b.i())) {
                this.c.a.b().v().a("Already awaiting connection attempt");
                return;
            }
            this.b = new i3(contextF, Looper.getMainLooper(), this, this);
            this.c.a.b().v().a("Connecting to remote service");
            this.a = true;
            a4.n.i(this.b);
            this.b.q();
        }
    }

    public final void e() {
        if (this.b != null && (this.b.i() || this.b.f())) {
            this.b.h();
        }
        this.b = null;
    }

    public final void g(x3.b bVar) {
        a4.n.d("MeasurementServiceConnection.onConnectionFailed");
        m3 m3VarE = this.c.a.E();
        if (m3VarE != null) {
            m3VarE.w().b("Service connection failed", bVar);
        }
        synchronized (this) {
            this.a = false;
            this.b = null;
        }
        this.c.a.a().z(new z7(this));
    }

    public final void i(Bundle bundle) {
        a4.n.d("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                a4.n.i(this.b);
                this.c.a.a().z(new x7(this, (r4.f) this.b.D()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.b = null;
                this.a = false;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        a4.n.d("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.a = false;
                this.c.a.b().r().a("Service connected with null binder");
                return;
            }
            r4.f d3Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    d3Var = iInterfaceQueryLocalInterface instanceof r4.f ? (r4.f) iInterfaceQueryLocalInterface : new d3(iBinder);
                    this.c.a.b().v().a("Bound to IMeasurementService interface");
                } else {
                    this.c.a.b().r().b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.c.a.b().r().a("Service connect failed to get IMeasurementService");
            }
            if (d3Var == null) {
                this.a = false;
                try {
                    d4.b.b().c(this.c.a.f(), b8.I(this.c));
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.c.a.a().z(new v7(this, d3Var));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        a4.n.d("MeasurementServiceConnection.onServiceDisconnected");
        this.c.a.b().q().a("Service disconnected");
        this.c.a.a().z(new w7(this, componentName));
    }
}
