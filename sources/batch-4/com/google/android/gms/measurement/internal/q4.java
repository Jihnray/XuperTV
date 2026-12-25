package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.xc;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.checkerframework.dataflow.qual.Pure;
import org.checkerframework.dataflow.qual.SideEffectFree;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q4 implements l5 {
    private static volatile q4 H;
    private volatile Boolean A;
    protected Boolean B;
    protected Boolean C;
    private volatile boolean D;
    private int E;
    final long G;
    private final Context a;
    private final String b;
    private final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f151f;
    private final h g;
    private final a4 h;
    private final m3 i;
    private final o4 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final r8 f152k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final o9 f153l;
    private final h3 m;
    private final e4.d n;
    private final b7 o;
    private final p6 p;
    private final a2 q;
    private final s6 r;
    private final String s;
    private g3 t;
    private b8 u;
    private p v;
    private e3 w;
    private Boolean y;
    private long z;
    private boolean x = false;
    private final AtomicInteger F = new AtomicInteger(0);

    @Pure
    public final h3 D() {
        return this.m;
    }

    public final m3 E() {
        m3 m3Var = this.i;
        if (m3Var == null || !m3Var.n()) {
            return null;
        }
        return m3Var;
    }

    @SideEffectFree
    final o4 G() {
        return this.j;
    }

    @Pure
    public final String O() {
        return this.b;
    }

    @Pure
    public final String P() {
        return this.c;
    }

    @Pure
    public final String Q() {
        return this.f149d;
    }

    @Pure
    public final String R() {
        return this.s;
    }

    @Pure
    public final e4.d c() {
        return this.n;
    }

    @Pure
    public final c d() {
        return this.f151f;
    }

    @Pure
    public final Context f() {
        return this.a;
    }

    final void i() {
        this.E++;
    }

    @Pure
    public final boolean s() {
        return this.f150e;
    }

    @Pure
    public final h z() {
        return this.g;
    }

    public static q4 H(Context context, com.google.android.gms.internal.measurement.q1 q1Var, Long l2) {
        Bundle bundle;
        if (q1Var != null && (q1Var.e == null || q1Var.f == null)) {
            q1Var = new com.google.android.gms.internal.measurement.q1(q1Var.a, q1Var.b, q1Var.c, q1Var.d, null, null, q1Var.g, null);
        }
        a4.n.i(context);
        a4.n.i(context.getApplicationContext());
        if (H == null) {
            synchronized (q4.class) {
                if (H == null) {
                    H = new q4(new o5(context, q1Var, l2));
                }
            }
        } else if (q1Var != null && (bundle = q1Var.g) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            a4.n.i(H);
            H.A = Boolean.valueOf(q1Var.g.getBoolean("dataCollectionDefaultEnabled"));
        }
        a4.n.i(H);
        return H;
    }

    static final void t() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    private static final void u(j5 j5Var) {
        if (j5Var == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private static final void v(x3 x3Var) {
        if (x3Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!x3Var.m()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(x3Var.getClass())));
        }
    }

    private static final void w(k5 k5Var) {
        if (k5Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!k5Var.n()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(k5Var.getClass())));
        }
    }

    @Pure
    public final p A() {
        w(this.v);
        return this.v;
    }

    @Pure
    public final e3 B() {
        v(this.w);
        return this.w;
    }

    @Pure
    public final g3 C() {
        v(this.t);
        return this.t;
    }

    @Pure
    public final a4 F() {
        u(this.h);
        return this.h;
    }

    @Pure
    public final p6 I() {
        v(this.p);
        return this.p;
    }

    @Pure
    public final s6 J() {
        w(this.r);
        return this.r;
    }

    @Pure
    public final b7 K() {
        v(this.o);
        return this.o;
    }

    @Pure
    public final b8 L() {
        v(this.u);
        return this.u;
    }

    @Pure
    public final r8 M() {
        v(this.f152k);
        return this.f152k;
    }

    @Pure
    public final o9 N() {
        u(this.f153l);
        return this.f153l;
    }

    @Pure
    public final o4 a() {
        w(this.j);
        return this.j;
    }

    @Pure
    public final m3 b() {
        w(this.i);
        return this.i;
    }

    final void g() {
        this.F.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c */
    final /* synthetic */ void h(String str, int i, Throwable th, byte[] bArr, Map map) {
        List<ResolveInfo> listQueryIntentActivities;
        if (i == 200 || i == 204) {
            if (th == null) {
                F().r.a(true);
                if (bArr != null || bArr.length == 0) {
                    b().q().a("Deferred Deep Link response empty.");
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr));
                    String strOptString = jSONObject.optString("deeplink", "");
                    String strOptString2 = jSONObject.optString("gclid", "");
                    double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                    if (TextUtils.isEmpty(strOptString)) {
                        b().q().a("Deferred Deep Link is empty.");
                        return;
                    }
                    o9 o9VarN = N();
                    q4 q4Var = ((j5) o9VarN).a;
                    if (!TextUtils.isEmpty(strOptString) && (listQueryIntentActivities = ((j5) o9VarN).a.a.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0)) != null && !listQueryIntentActivities.isEmpty()) {
                        Bundle bundle = new Bundle();
                        bundle.putString("gclid", strOptString2);
                        bundle.putString("_cis", "ddp");
                        this.p.u("auto", "_cmp", bundle);
                        o9 o9VarN2 = N();
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        try {
                            SharedPreferences.Editor editorEdit = ((j5) o9VarN2).a.a.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                            editorEdit.putString("deeplink", strOptString);
                            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(dOptDouble));
                            if (editorEdit.commit()) {
                                ((j5) o9VarN2).a.a.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                                return;
                            }
                            return;
                        } catch (RuntimeException e8) {
                            ((j5) o9VarN2).a.b().r().b("Failed to persist Deferred Deep Link. exception", e8);
                            return;
                        }
                    }
                    b().w().c("Deferred Deep Link validation failed. gclid, deep link", strOptString2, strOptString);
                    return;
                } catch (JSONException e9) {
                    b().r().b("Failed to parse the Deferred Deep Link response. exception", e9);
                    return;
                }
            }
        } else if (i == 304) {
            i = 304;
            if (th == null) {
                F().r.a(true);
                if (bArr != null) {
                }
                b().q().a("Deferred Deep Link response empty.");
                return;
            }
        }
        b().w().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i), th);
    }

    public final boolean n() {
        return this.A != null && this.A.booleanValue();
    }

    @Pure
    public final boolean q() {
        return TextUtils.isEmpty(this.b);
    }

    protected final boolean r() {
        if (!this.x) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        a().h();
        Boolean bool = this.y;
        if (bool == null || this.z == 0 || (!bool.booleanValue() && Math.abs(this.n.elapsedRealtime() - this.z) > 1000)) {
            this.z = this.n.elapsedRealtime();
            boolean z = true;
            Boolean boolValueOf = Boolean.valueOf(N().S("android.permission.INTERNET") && N().S("android.permission.ACCESS_NETWORK_STATE") && (g4.e.a(this.a).f() || this.g.G() || (o9.Y(this.a) && o9.Z(this.a, false))));
            this.y = boolValueOf;
            if (boolValueOf.booleanValue()) {
                if (!N().L(B().t(), B().r()) && TextUtils.isEmpty(B().r())) {
                    z = false;
                }
                this.y = Boolean.valueOf(z);
            }
        }
        return this.y.booleanValue();
    }

    @Pure
    public final a2 y() {
        a2 a2Var = this.q;
        if (a2Var != null) {
            return a2Var;
        }
        throw new IllegalStateException("Component not created");
    }

    q4(o5 o5Var) {
        long jCurrentTimeMillis;
        Bundle bundle;
        a4.n.i(o5Var);
        Context context = o5Var.a;
        c cVar = new c(context);
        this.f151f = cVar;
        z2.a = cVar;
        this.a = context;
        this.b = o5Var.b;
        this.c = o5Var.c;
        this.f149d = o5Var.f123d;
        this.f150e = o5Var.h;
        this.A = o5Var.f124e;
        this.s = o5Var.j;
        this.D = true;
        com.google.android.gms.internal.measurement.q1 q1Var = o5Var.g;
        if (q1Var != null && (bundle = q1Var.g) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.B = (Boolean) obj;
            }
            Object obj2 = q1Var.g.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.C = (Boolean) obj2;
            }
        }
        com.google.android.gms.internal.measurement.a7.e(context);
        e4.d dVarB = e4.g.b();
        this.n = dVarB;
        Long l2 = o5Var.i;
        if (l2 != null) {
            jCurrentTimeMillis = l2.longValue();
        } else {
            jCurrentTimeMillis = dVarB.currentTimeMillis();
        }
        this.G = jCurrentTimeMillis;
        this.g = new h(this);
        a4 a4Var = new a4(this);
        a4Var.l();
        this.h = a4Var;
        m3 m3Var = new m3(this);
        m3Var.l();
        this.i = m3Var;
        o9 o9Var = new o9(this);
        o9Var.l();
        this.f153l = o9Var;
        this.m = new h3(new n5(o5Var, this));
        this.q = new a2(this);
        b7 b7Var = new b7(this);
        b7Var.j();
        this.o = b7Var;
        p6 p6Var = new p6(this);
        p6Var.j();
        this.p = p6Var;
        r8 r8Var = new r8(this);
        r8Var.j();
        this.f152k = r8Var;
        s6 s6Var = new s6(this);
        s6Var.l();
        this.r = s6Var;
        o4 o4Var = new o4(this);
        o4Var.l();
        this.j = o4Var;
        com.google.android.gms.internal.measurement.q1 q1Var2 = o5Var.g;
        boolean z = q1Var2 == null || q1Var2.b == 0;
        if (context.getApplicationContext() instanceof Application) {
            p6 p6VarI = I();
            if (((j5) p6VarI).a.a.getApplicationContext() instanceof Application) {
                Application application = (Application) ((j5) p6VarI).a.a.getApplicationContext();
                if (p6VarI.c == null) {
                    p6VarI.c = new o6(p6VarI, null);
                }
                if (z) {
                    application.unregisterActivityLifecycleCallbacks(p6VarI.c);
                    application.registerActivityLifecycleCallbacks(p6VarI.c);
                    ((j5) p6VarI).a.b().v().a("Registered activity lifecycle callback");
                }
            }
        } else {
            b().w().a("Application context is not an Application");
        }
        o4Var.z(new p4(this, o5Var));
    }

    static /* bridge */ /* synthetic */ void e(q4 q4Var, o5 o5Var) {
        q4Var.a().h();
        q4Var.g.w();
        p pVar = new p(q4Var);
        pVar.l();
        q4Var.v = pVar;
        e3 e3Var = new e3(q4Var, o5Var.f125f);
        e3Var.j();
        q4Var.w = e3Var;
        g3 g3Var = new g3(q4Var);
        g3Var.j();
        q4Var.t = g3Var;
        b8 b8Var = new b8(q4Var);
        b8Var.j();
        q4Var.u = b8Var;
        q4Var.f153l.m();
        q4Var.h.m();
        q4Var.w.k();
        k3 k3VarU = q4Var.b().u();
        q4Var.g.q();
        k3VarU.b("App measurement initialized, version", 73000L);
        q4Var.b().u().a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strS = e3Var.s();
        if (TextUtils.isEmpty(q4Var.b)) {
            if (q4Var.N().T(strS)) {
                q4Var.b().u().a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                q4Var.b().u().a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strS)));
            }
        }
        q4Var.b().q().a("Debug-level message logging enabled");
        if (q4Var.E != q4Var.F.get()) {
            q4Var.b().r().c("Not all components initialized", Integer.valueOf(q4Var.E), Integer.valueOf(q4Var.F.get()));
        }
        q4Var.x = true;
    }

    public final void j() {
        a().h();
        w(J());
        String strS = B().s();
        Pair pairP = F().p(strS);
        if (this.g.A() && !((Boolean) pairP.second).booleanValue() && !TextUtils.isEmpty((CharSequence) pairP.first)) {
            s6 s6VarJ = J();
            s6VarJ.k();
            ConnectivityManager connectivityManager = (ConnectivityManager) ((j5) s6VarJ).a.a.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = null;
            if (connectivityManager != null) {
                try {
                    activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                } catch (SecurityException unused) {
                }
            }
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                o9 o9VarN = N();
                ((j5) B()).a.g.q();
                URL urlS = o9VarN.s(73000L, strS, (String) pairP.first, F().s.a() - 1);
                if (urlS != null) {
                    s6 s6VarJ2 = J();
                    r4.n nVar = new r4.n(this);
                    s6VarJ2.h();
                    s6VarJ2.k();
                    a4.n.i(urlS);
                    a4.n.i(nVar);
                    ((j5) s6VarJ2).a.a().y(new r6(s6VarJ2, strS, urlS, null, null, nVar, null));
                    return;
                }
                return;
            }
            b().w().a("Network is not available for Deferred Deep Link request. Skipping");
            return;
        }
        b().q().a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
    }

    final void k(boolean z) {
        this.A = Boolean.valueOf(z);
    }

    public final void l(boolean z) {
        a().h();
        this.D = z;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00af */
    protected final void m(com.google.android.gms.internal.measurement.q1 q1Var) {
        r4.b bVar;
        a().h();
        r4.b bVarQ = F().q();
        a4 a4VarF = F();
        q4 q4Var = ((j5) a4VarF).a;
        a4VarF.h();
        int i = 100;
        int i2 = a4VarF.o().getInt("consent_source", 100);
        h hVar = this.g;
        q4 q4Var2 = ((j5) hVar).a;
        Boolean boolT = hVar.t("google_analytics_default_allow_ad_storage");
        h hVar2 = this.g;
        q4 q4Var3 = ((j5) hVar2).a;
        Boolean boolT2 = hVar2.t("google_analytics_default_allow_analytics_storage");
        if ((boolT != null || boolT2 != null) && F().w(-10)) {
            bVar = new r4.b(boolT, boolT2);
            i = -10;
        } else if (!TextUtils.isEmpty(B().t()) && (i2 == 0 || i2 == 30 || i2 == 10 || i2 == 30 || i2 == 30 || i2 == 40)) {
            I().G(r4.b.b, -10, this.G);
            bVar = null;
        } else if (TextUtils.isEmpty(B().t()) && q1Var != null && q1Var.g != null && F().w(30)) {
            bVar = r4.b.a(q1Var.g);
            if (!bVar.equals(r4.b.b)) {
                i = 30;
            } else {
                bVar = null;
            }
        } else {
            bVar = null;
        }
        if (bVar != null) {
            I().G(bVar, i, this.G);
            bVarQ = bVar;
        }
        I().J(bVarQ);
        if (F().e.a() == 0) {
            b().v().b("Persisting first open", Long.valueOf(this.G));
            F().e.b(this.G);
        }
        I().n.c();
        if (!r()) {
            if (o()) {
                if (!N().S("android.permission.INTERNET")) {
                    b().r().a("App is missing INTERNET permission");
                }
                if (!N().S("android.permission.ACCESS_NETWORK_STATE")) {
                    b().r().a("App is missing ACCESS_NETWORK_STATE permission");
                }
                if (!g4.e.a(this.a).f() && !this.g.G()) {
                    if (!o9.Y(this.a)) {
                        b().r().a("AppMeasurementReceiver not registered/enabled");
                    }
                    if (!o9.Z(this.a, false)) {
                        b().r().a("AppMeasurementService not registered/enabled");
                    }
                }
                b().r().a("Uploading is not possible. App measurement disabled");
            }
        } else {
            if (!TextUtils.isEmpty(B().t()) || !TextUtils.isEmpty(B().r())) {
                o9 o9VarN = N();
                String strT = B().t();
                a4 a4VarF2 = F();
                a4VarF2.h();
                String string = a4VarF2.o().getString("gmp_app_id", null);
                String strR = B().r();
                a4 a4VarF3 = F();
                a4VarF3.h();
                if (o9VarN.b0(strT, string, strR, a4VarF3.o().getString("admob_app_id", null))) {
                    b().u().a("Rechecking which service to use due to a GMP App Id change");
                    a4 a4VarF4 = F();
                    a4VarF4.h();
                    Boolean boolR = a4VarF4.r();
                    SharedPreferences.Editor editorEdit = a4VarF4.o().edit();
                    editorEdit.clear();
                    editorEdit.apply();
                    if (boolR != null) {
                        a4VarF4.s(boolR);
                    }
                    C().q();
                    this.u.Q();
                    this.u.P();
                    F().e.b(this.G);
                    F().g.b(null);
                }
                a4 a4VarF5 = F();
                String strT2 = B().t();
                a4VarF5.h();
                SharedPreferences.Editor editorEdit2 = a4VarF5.o().edit();
                editorEdit2.putString("gmp_app_id", strT2);
                editorEdit2.apply();
                a4 a4VarF6 = F();
                String strR2 = B().r();
                a4VarF6.h();
                SharedPreferences.Editor editorEdit3 = a4VarF6.o().edit();
                editorEdit3.putString("admob_app_id", strR2);
                editorEdit3.apply();
            }
            if (!F().q().i(r4.a.c)) {
                F().g.b(null);
            }
            I().C(F().g.a());
            xc.c();
            if (this.g.B(null, c3.f36e0)) {
                try {
                    ((j5) N()).a.a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                } catch (ClassNotFoundException unused) {
                    if (!TextUtils.isEmpty(F().t.a())) {
                        b().w().a("Remote config removed with active feature rollouts");
                        F().t.b(null);
                    }
                }
            }
            if (!TextUtils.isEmpty(B().t()) || !TextUtils.isEmpty(B().r())) {
                boolean zO = o();
                if (!F().u() && !this.g.E()) {
                    F().t(!zO);
                }
                if (zO) {
                    I().f0();
                }
                M().f165d.a();
                L().S(new AtomicReference());
                L().v(F().w.a());
            }
        }
        F().n.a(true);
    }

    public final boolean o() {
        if (x() == 0) {
            return true;
        }
        return false;
    }

    public final boolean p() {
        a().h();
        return this.D;
    }

    public final int x() {
        a().h();
        if (this.g.E()) {
            return 1;
        }
        Boolean bool = this.C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        a().h();
        if (!this.D) {
            return 8;
        }
        Boolean boolR = F().r();
        if (boolR != null) {
            if (boolR.booleanValue()) {
                return 0;
            }
            return 3;
        }
        h hVar = this.g;
        c cVar = ((j5) hVar).a.f151f;
        Boolean boolT = hVar.t("firebase_analytics_collection_enabled");
        if (boolT != null) {
            if (boolT.booleanValue()) {
                return 0;
            }
            return 4;
        }
        Boolean bool2 = this.B;
        if (bool2 != null) {
            if (bool2.booleanValue()) {
                return 0;
            }
            return 5;
        }
        if (this.A == null || this.A.booleanValue()) {
            return 0;
        }
        return 7;
    }
}
