package io.appmetrica.analytics.impl;

import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Xk {
    public final C0015o a;
    public final n5 b;
    public final ActivityLifecycleListener c;
    public final ActivityLifecycleListener d;
    public final C0061q e;
    public final m f;
    public boolean g;

    public Xk(C0015o c0015o, m mVar) {
        this(c0015o, mVar, new n5(), new C0061q());
    }

    public final void a(final Activity activity, ActivityEvent activityEvent) {
        synchronized (this) {
            n5 n5Var = this.b;
            be beVar = new be() { // from class: io.appmetrica.analytics.impl.cq
                @Override // io.appmetrica.analytics.impl.be
                public final void consume(Object obj) {
                    this.a.a(activity, (ic) obj);
                }
            };
            n5Var.getClass();
            c4.l().c.a().execute(new m5(n5Var, beVar));
        }
    }

    public final void b(final Activity activity, ActivityEvent activityEvent) {
        synchronized (this) {
            n5 n5Var = this.b;
            be beVar = new be() { // from class: io.appmetrica.analytics.impl.zp
                @Override // io.appmetrica.analytics.impl.be
                public final void consume(Object obj) {
                    this.a.b(activity, (ic) obj);
                }
            };
            n5Var.getClass();
            c4.l().c.a().execute(new m5(n5Var, beVar));
        }
    }

    public Xk(C0015o c0015o, m mVar, n5 n5Var, C0061q c0061q) {
        this.g = false;
        this.a = c0015o;
        this.f = mVar;
        this.b = n5Var;
        this.e = c0061q;
        this.c = new ActivityLifecycleListener() { // from class: io.appmetrica.analytics.impl.aq
            public final void onEvent(Activity activity, ActivityEvent activityEvent) {
                this.a.a(activity, activityEvent);
            }
        };
        this.d = new ActivityLifecycleListener() { // from class: io.appmetrica.analytics.impl.bq
            public final void onEvent(Activity activity, ActivityEvent activityEvent) {
                this.a.b(activity, activityEvent);
            }
        };
    }

    public final void a(Activity activity, ic icVar) {
        if (this.g && this.e.a(activity, EnumC0039p.RESUMED)) {
            icVar.a(activity);
        }
    }

    public final void b(Activity activity, ic icVar) {
        if (this.g && this.e.a(activity, EnumC0039p.PAUSED)) {
            icVar.b(activity);
        }
    }

    public final synchronized EnumC0000n a() {
        if (!this.g) {
            this.a.registerListener(this.c, ActivityEvent.RESUMED);
            this.a.registerListener(this.d, ActivityEvent.PAUSED);
            this.g = true;
        }
        return this.a.b;
    }
}
