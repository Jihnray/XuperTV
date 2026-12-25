package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.os.Bundle;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b7 extends x3 {
    private volatile u6 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile u6 f26d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected u6 f27e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f28f;
    private Activity g;
    private volatile boolean h;
    private volatile u6 i;
    private u6 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f29k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f30l;

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(u6 u6Var, u6 u6Var2, long j, boolean z, Bundle bundle) {
        long j2;
        h();
        boolean z2 = false;
        boolean z3 = (u6Var2 != null && u6Var2.c == u6Var.c && r4.y.a(u6Var2.b, u6Var.b) && r4.y.a(u6Var2.a, u6Var.a)) ? false : true;
        if (z && this.f27e != null) {
            z2 = true;
        }
        if (z3) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            o9.y(u6Var, bundle2, true);
            if (u6Var2 != null) {
                String str = u6Var2.a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = u6Var2.b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", u6Var2.c);
            }
            if (z2) {
                p8 p8Var = ((j5) this).a.M().f166e;
                long j3 = j - p8Var.b;
                p8Var.b = j;
                if (j3 > 0) {
                    ((j5) this).a.N().w(bundle2, j3);
                }
            }
            if (!((j5) this).a.z().D()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = true != u6Var.f182e ? "auto" : "app";
            long jCurrentTimeMillis = ((j5) this).a.c().currentTimeMillis();
            if (u6Var.f182e) {
                long j4 = u6Var.f183f;
                if (j4 != 0) {
                    j2 = j4;
                }
                ((j5) this).a.I().v(str3, "_vs", j2, bundle2);
            }
            j2 = jCurrentTimeMillis;
            ((j5) this).a.I().v(str3, "_vs", j2, bundle2);
        }
        if (z2) {
            p(this.f27e, true, j);
        }
        this.f27e = u6Var;
        if (u6Var.f182e) {
            this.j = u6Var;
        }
        ((j5) this).a.L().u(u6Var);
    }

    protected final boolean n() {
        return false;
    }

    public final u6 r() {
        return this.c;
    }

    private final void G(Activity activity, u6 u6Var, boolean z) {
        u6 u6Var2;
        u6 u6Var3 = this.c == null ? this.f26d : this.c;
        if (u6Var.b == null) {
            u6Var2 = new u6(u6Var.a, activity != null ? t(activity.getClass(), "Activity") : null, u6Var.c, u6Var.f182e, u6Var.f183f);
        } else {
            u6Var2 = u6Var;
        }
        this.f26d = this.c;
        this.c = u6Var2;
        ((j5) this).a.a().z(new w6(this, u6Var2, u6Var3, ((j5) this).a.c().elapsedRealtime(), z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(u6 u6Var, boolean z, long j) {
        ((j5) this).a.y().n(((j5) this).a.c().elapsedRealtime());
        if (!((j5) this).a.M().f166e.d(u6Var != null && u6Var.f181d, z, j) || u6Var == null) {
            return;
        }
        u6Var.f181d = false;
    }

    static /* bridge */ /* synthetic */ void w(b7 b7Var, Bundle bundle, u6 u6Var, u6 u6Var2, long j) {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        b7Var.o(u6Var, u6Var2, j, true, ((j5) b7Var).a.N().v0(null, "screen_view", bundle, null, false));
    }

    public final void A(Activity activity) {
        synchronized (this.f30l) {
            this.f29k = false;
            this.h = true;
        }
        long jElapsedRealtime = ((j5) this).a.c().elapsedRealtime();
        if (!((j5) this).a.z().D()) {
            this.c = null;
            ((j5) this).a.a().z(new y6(this, jElapsedRealtime));
        } else {
            u6 u6VarF = F(activity);
            this.f26d = this.c;
            this.c = null;
            ((j5) this).a.a().z(new z6(this, u6VarF, jElapsedRealtime));
        }
    }

    public final void B(Activity activity) {
        synchronized (this.f30l) {
            this.f29k = true;
            if (activity != this.g) {
                synchronized (this.f30l) {
                    this.g = activity;
                    this.h = false;
                }
                if (((j5) this).a.z().D()) {
                    this.i = null;
                    ((j5) this).a.a().z(new a7(this));
                }
            }
        }
        if (!((j5) this).a.z().D()) {
            this.c = this.i;
            ((j5) this).a.a().z(new x6(this));
        } else {
            G(activity, F(activity), false);
            a2 a2VarY = ((j5) this).a.y();
            ((j5) a2VarY).a.a().z(new z0(a2VarY, ((j5) a2VarY).a.c().elapsedRealtime()));
        }
    }

    public final void C(Activity activity, Bundle bundle) {
        u6 u6Var;
        if (!((j5) this).a.z().D() || bundle == null || (u6Var = (u6) this.f28f.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", u6Var.c);
        bundle2.putString("name", u6Var.a);
        bundle2.putString("referrer_name", u6Var.b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x008d, code lost:
    
        if (r5.length() <= 100) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ba, code lost:
    
        if (r6.length() <= 100) goto L39;
     */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D(android.app.Activity r4, java.lang.String r5, java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.b7.D(android.app.Activity, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if (r2 > 100) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        if (r4 > 100) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E(android.os.Bundle r13, long r14) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.b7.E(android.os.Bundle, long):void");
    }

    public final void y(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!((j5) this).a.z().D() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f28f.put(activity, new u6(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    public final void z(Activity activity) {
        synchronized (this.f30l) {
            if (activity == this.g) {
                this.g = null;
            }
        }
        if (((j5) this).a.z().D()) {
            this.f28f.remove(activity);
        }
    }

    public b7(q4 q4Var) {
        super(q4Var);
        this.f30l = new Object();
        this.f28f = new ConcurrentHashMap();
    }

    private final u6 F(Activity activity) {
        a4.n.i(activity);
        u6 u6Var = (u6) this.f28f.get(activity);
        if (u6Var == null) {
            u6 u6Var2 = new u6(null, t(activity.getClass(), "Activity"), ((j5) this).a.N().r0());
            this.f28f.put(activity, u6Var2);
            u6Var = u6Var2;
        }
        if (this.i != null) {
            return this.i;
        }
        return u6Var;
    }

    public final u6 s(boolean z) {
        i();
        h();
        if (!z) {
            return this.f27e;
        }
        u6 u6Var = this.f27e;
        if (u6Var != null) {
            return u6Var;
        }
        return this.j;
    }

    final String t(Class cls, String str) {
        String str2;
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] strArrSplit = canonicalName.split("\\.");
        int length = strArrSplit.length;
        if (length > 0) {
            str2 = strArrSplit[length - 1];
        } else {
            str2 = "";
        }
        int length2 = str2.length();
        ((j5) this).a.z();
        if (length2 > 100) {
            ((j5) this).a.z();
            return str2.substring(0, 100);
        }
        return str2;
    }
}
