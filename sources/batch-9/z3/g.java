package z3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g implements y3.a.f, ServiceConnection {
    private final String a;
    private final String b;
    private final ComponentName c;
    private final Context d;
    private final c e;
    private final Handler f;
    private final h g;
    private IBinder h;
    private boolean i;
    private String j;
    private String k;

    public final void d(a4.i iVar, Set<Scope> set) {
    }

    public final void e(a4.c.e eVar) {
    }

    public final boolean j() {
        return false;
    }

    public final int k() {
        return 0;
    }

    public final x3.d[] l() {
        return new x3.d[0];
    }

    public final String m() {
        return this.j;
    }

    public final boolean n() {
        return false;
    }

    final /* synthetic */ void p() {
        this.i = false;
        this.h = null;
        this.e.b(1);
    }

    final /* synthetic */ void q(IBinder iBinder) {
        this.i = false;
        this.h = iBinder;
        String.valueOf(iBinder);
        this.e.i(new Bundle());
    }

    public final void r(String str) {
        this.k = str;
    }

    public final String g() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        a4.n.i(this.c);
        return this.c.getPackageName();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        this.f.post(new Runnable() { // from class: z3.t
            @Override // java.lang.Runnable
            public final void run() {
                this.a.q(iBinder);
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f.post(new Runnable() { // from class: z3.s
            @Override // java.lang.Runnable
            public final void run() {
                this.a.p();
            }
        });
    }

    private final void s() {
        if (Thread.currentThread() == this.f.getLooper().getThread()) {
        } else {
            throw new IllegalStateException("This method should only run on the NonGmsServiceBrokerClient's handler thread.");
        }
    }

    public final Set<Scope> a() {
        return Collections.emptySet();
    }

    public final void b(String str) {
        s();
        this.j = str;
        h();
    }

    public final void c(a4.c.c cVar) {
        s();
        String.valueOf(this.h);
        if (i()) {
            try {
                b("connect() called when already connected");
            } catch (Exception unused) {
            }
        }
        try {
            Intent intent = new Intent();
            ComponentName componentName = this.c;
            if (componentName != null) {
                intent.setComponent(componentName);
            } else {
                intent.setPackage(this.a).setAction(this.b);
            }
            boolean zBindService = this.d.bindService(intent, this, a4.h.a());
            this.i = zBindService;
            if (!zBindService) {
                this.h = null;
                this.g.g(new x3.b(16));
            }
            String.valueOf(this.h);
        } catch (SecurityException e) {
            this.i = false;
            this.h = null;
            throw e;
        }
    }

    public final boolean f() {
        s();
        return this.i;
    }

    public final void h() {
        s();
        String.valueOf(this.h);
        try {
            this.d.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        this.i = false;
        this.h = null;
    }

    public final boolean i() {
        s();
        if (this.h != null) {
            return true;
        }
        return false;
    }
}
