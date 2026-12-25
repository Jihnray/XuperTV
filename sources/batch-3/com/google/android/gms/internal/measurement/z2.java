package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z2 {
    private static volatile z2 j;
    private final String a;
    protected final e4.d b;
    protected final ExecutorService c;
    private final q4.a d;
    private final List e;
    private int f;
    private boolean g;
    private final String h;
    private volatile h1 i;

    protected static final boolean j() {
        return true;
    }

    public final void H(String str, Bundle bundle) {
        l(null, str, bundle, false, true, null);
    }

    public final void I(String str, String str2, Bundle bundle) {
        l(str, str2, bundle, true, true, null);
    }

    public final q4.a q() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(Exception exc, boolean z, boolean z2) {
        this.g |= z;
        if (z) {
            Log.w(this.a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            a(5, "Error with data collection. Data lost.", exc, null, null);
        }
        Log.w(this.a, "Error with data collection. Data lost.", exc);
    }

    private final void l(String str, String str2, Bundle bundle, boolean z, boolean z2, Long l) {
        m(new m2(this, l, str, str2, bundle, z, z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(o2 o2Var) {
        this.c.execute(o2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(String str, String str2) {
        return (str2 == null || str == null || j()) ? false : true;
    }

    public final Map A(String str, String str2, boolean z) {
        d1 d1Var = new d1();
        m(new g2(this, str, str2, z, d1Var));
        Bundle bundleG = d1Var.g(5000L);
        if (bundleG == null || bundleG.size() == 0) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap(bundleG.size());
        for (String str3 : bundleG.keySet()) {
            Object obj = bundleG.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    public final void E(String str) {
        m(new y1(this, str));
    }

    public final void F(String str, String str2, Bundle bundle) {
        m(new t1(this, str, str2, bundle));
    }

    public final void G(String str) {
        m(new z1(this, str));
    }

    public final void a(int i, String str, Object obj, Object obj2, Object obj3) {
        m(new h2(this, false, 5, str, obj, null, null));
    }

    public final void c(Bundle bundle) {
        m(new s1(this, bundle));
    }

    public final void d(Activity activity, String str, String str2) {
        m(new w1(this, activity, str, str2));
    }

    public final void e(boolean z) {
        m(new k2(this, z));
    }

    public final void f(String str) {
        m(new v1(this, str));
    }

    public final void g(String str, String str2, Object obj, boolean z) {
        m(new n2(this, str, str2, obj, z));
    }

    public final int o(String str) {
        d1 d1Var = new d1();
        m(new j2(this, str, d1Var));
        Integer num = (Integer) d1.g0(d1Var.g(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final long p() {
        d1 d1Var = new d1();
        m(new d2(this, d1Var));
        Long l = (Long) d1.g0(d1Var.g(500L), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ this.b.currentTimeMillis()).nextLong();
        int i = this.f + 1;
        this.f = i;
        return jNextLong + ((long) i);
    }

    protected final h1 s(Context context, boolean z) {
        try {
            return g1.asInterface(DynamiteModule.d(context, DynamiteModule.e, ModuleDescriptor.MODULE_ID).c("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.a e) {
            k(e, true, false);
            return null;
        }
    }

    public final String v() {
        d1 d1Var = new d1();
        m(new c2(this, d1Var));
        return d1Var.i(50L);
    }

    public final String w() {
        d1 d1Var = new d1();
        m(new f2(this, d1Var));
        return d1Var.i(500L);
    }

    public final String x() {
        d1 d1Var = new d1();
        m(new e2(this, d1Var));
        return d1Var.i(500L);
    }

    public final String y() {
        d1 d1Var = new d1();
        m(new b2(this, d1Var));
        return d1Var.i(500L);
    }

    public final List z(String str, String str2) {
        d1 d1Var = new d1();
        m(new u1(this, str, str2, d1Var));
        List list = (List) d1.g0(d1Var.g(5000L), List.class);
        return list == null ? Collections.emptyList() : list;
    }

    protected z2(Context context, String str, String str2, String str3, Bundle bundle) {
        boolean z;
        if (str != null && n(str2, str3)) {
            this.a = str;
        } else {
            this.a = "FA";
        }
        this.b = e4.g.b();
        b1.a();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new i2(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.d = new q4.a(this);
        this.e = new ArrayList();
        try {
            if (r4.x.b(context, "google_app_id", r4.m.a(context)) != null && !j()) {
                this.h = null;
                this.g = true;
                Log.w(this.a, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
                return;
            }
        } catch (IllegalStateException unused) {
        }
        if (!n(str2, str3)) {
            this.h = "fa";
            if (str2 != null && str3 != null) {
                Log.v(this.a, "Deferring to Google Analytics for Firebase for event data collection. https://goo.gl/J1sWQy");
            } else {
                if (str2 == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z ^ (str3 == null)) {
                    Log.w(this.a, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            }
        } else {
            this.h = str2;
        }
        m(new x1(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new y2(this));
        }
    }

    public static z2 t(Context context, String str, String str2, String str3, Bundle bundle) {
        a4.n.i(context);
        if (j == null) {
            synchronized (z2.class) {
                if (j == null) {
                    j = new z2(context, str, str2, str3, bundle);
                }
            }
        }
        return j;
    }

    public final void b(r4.u uVar) {
        a4.n.i(uVar);
        synchronized (this.e) {
            for (int i = 0; i < this.e.size(); i++) {
                if (uVar.equals(((Pair) this.e.get(i)).first)) {
                    Log.w(this.a, "OnEventListener already registered.");
                    return;
                }
            }
            p2 p2Var = new p2(uVar);
            this.e.add(new Pair(uVar, p2Var));
            if (this.i != null) {
                try {
                    this.i.registerOnMeasurementEventListener(p2Var);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w(this.a, "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            m(new l2(this, p2Var));
        }
    }
}
