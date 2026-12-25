package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.ce;
import com.google.android.gms.internal.measurement.je;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e3 extends x3 {
    private String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f56d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f57e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f58f;
    private String g;
    private long h;
    private final long i;
    private List j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f59k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f60l;
    private String m;
    private String n;
    private String o;
    private long p;
    private String q;

    protected final boolean n() {
        return true;
    }

    final List u() {
        return this.j;
    }

    @EnsuresNonNull({"appId", "appStore", "appName", "gmpAppId", "gaAppId"})
    protected final void l() {
        String str;
        String string;
        String packageName = ((j5) this).a.f().getPackageName();
        PackageManager packageManager = ((j5) this).a.f().getPackageManager();
        int i = Integer.MIN_VALUE;
        String installerPackageName = "unknown";
        String str2 = "Unknown";
        if (packageManager == null) {
            ((j5) this).a.b().r().b("PackageManager is null, app identity information might be inaccurate. appId", m3.z(packageName));
            string = "Unknown";
        } else {
            try {
                installerPackageName = packageManager.getInstallerPackageName(packageName);
            } catch (IllegalArgumentException unused) {
                ((j5) this).a.b().r().b("Error retrieving app installer package name. appId", m3.z(packageName));
            }
            if (installerPackageName == null) {
                installerPackageName = "manual_install";
            } else if ("com.android.vending".equals(installerPackageName)) {
                installerPackageName = "";
            }
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(((j5) this).a.f().getPackageName(), 0);
                if (packageInfo != null) {
                    CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                    string = !TextUtils.isEmpty(applicationLabel) ? applicationLabel.toString() : "Unknown";
                    try {
                        str2 = packageInfo.versionName;
                        i = packageInfo.versionCode;
                    } catch (PackageManager.NameNotFoundException unused2) {
                        str = str2;
                        str2 = string;
                        ((j5) this).a.b().r().c("Error retrieving package info. appId, appName", m3.z(packageName), str2);
                        string = str2;
                        str2 = str;
                    }
                } else {
                    string = "Unknown";
                }
            } catch (PackageManager.NameNotFoundException unused3) {
                str = "Unknown";
            }
        }
        this.c = packageName;
        this.f58f = installerPackageName;
        this.f56d = str2;
        this.f57e = i;
        this.g = string;
        this.h = 0L;
        boolean z = !TextUtils.isEmpty(((j5) this).a.O()) && "am".equals(((j5) this).a.P());
        int iX = ((j5) this).a.x();
        switch (iX) {
            case 0:
                ((j5) this).a.b().v().a("App measurement collection enabled");
                break;
            case 1:
                ((j5) this).a.b().u().a("App measurement deactivated via the manifest");
                break;
            case 2:
                ((j5) this).a.b().v().a("App measurement deactivated via the init parameters");
                break;
            case 3:
                ((j5) this).a.b().u().a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                break;
            case 4:
                ((j5) this).a.b().u().a("App measurement disabled via the manifest");
                break;
            case 5:
                ((j5) this).a.b().v().a("App measurement disabled via the init parameters");
                break;
            case 6:
                ((j5) this).a.b().x().a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                break;
            case 7:
                ((j5) this).a.b().u().a("App measurement disabled via the global data collection setting");
                break;
            default:
                ((j5) this).a.b().u().a("App measurement disabled due to denied storage consent");
                break;
        }
        this.m = "";
        this.n = "";
        ((j5) this).a.d();
        if (z) {
            this.n = ((j5) this).a.O();
        }
        try {
            String strB = r4.x.b(((j5) this).a.f(), "google_app_id", ((j5) this).a.R());
            this.m = true != TextUtils.isEmpty(strB) ? strB : "";
            if (!TextUtils.isEmpty(strB)) {
                Context contextF = ((j5) this).a.f();
                String strR = ((j5) this).a.R();
                a4.n.i(contextF);
                Resources resources = contextF.getResources();
                if (TextUtils.isEmpty(strR)) {
                    strR = r4.m.a(contextF);
                }
                this.n = r4.m.b("admob_app_id", resources, strR);
            }
            if (iX == 0) {
                ((j5) this).a.b().v().c("App measurement enabled for app package, google app id", this.c, TextUtils.isEmpty(this.m) ? this.n : this.m);
            }
        } catch (IllegalStateException e8) {
            ((j5) this).a.b().r().c("Fetching Google App Id failed with exception. appId", m3.z(packageName), e8);
        }
        this.j = null;
        ((j5) this).a.d();
        List listY = ((j5) this).a.z().y("analytics.safelisted_events");
        if (listY == null) {
            this.j = listY;
        } else if (listY.isEmpty()) {
            ((j5) this).a.b().x().a("Safelisted event list is empty. Ignoring");
        } else {
            Iterator it = listY.iterator();
            do {
                if (!it.hasNext()) {
                    this.j = listY;
                }
            } while (((j5) this).a.N().Q("safelisted event", (String) it.next()));
        }
        if (packageManager != null) {
            this.f60l = g4.b.a(((j5) this).a.f()) ? 1 : 0;
        } else {
            this.f60l = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00f1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v38, types: [com.google.android.gms.measurement.internal.j5, com.google.android.gms.measurement.internal.o9] */
    /* JADX WARN: Type inference failed for: r9v39, types: [com.google.android.gms.measurement.internal.j5] */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v48 */
    /* JADX WARN: Type inference failed for: r9v49 */
    /* JADX WARN: Type inference failed for: r9v50 */
    final t9 q(String str) {
        String str2;
        String str3;
        long j;
        String str4;
        String str5;
        long j2;
        h();
        String strS = s();
        String strT = t();
        i();
        String str6 = this.f56d;
        i();
        long j3 = this.f57e;
        i();
        a4.n.i(this.f58f);
        String str7 = this.f58f;
        ((j5) this).a.z().q();
        i();
        h();
        long j4 = this.h;
        long j5 = j4;
        if (j4 == 0) {
            ?? N = ((j5) this).a.N();
            Context contextF = ((j5) this).a.f();
            String packageName = ((j5) this).a.f().getPackageName();
            N.h();
            a4.n.i(contextF);
            a4.n.e(packageName);
            PackageManager packageManager = contextF.getPackageManager();
            MessageDigest messageDigestT = o9.t();
            long j6 = -1;
            j6 = -1;
            if (messageDigestT == null) {
                ((j5) N).a.b().r().a("Could not get MD5 instance");
                j2 = j6;
            } else if (packageManager != null) {
                try {
                    if (N.V(contextF, packageName)) {
                        j6 = 0;
                        N = N;
                    } else {
                        Signature[] signatureArr = g4.e.a(contextF).e(((j5) N).a.f().getPackageName(), 64).signatures;
                        if (signatureArr == null || signatureArr.length <= 0) {
                            ((j5) N).a.b().w().a("Could not get signatures");
                            N = N;
                        } else {
                            long jQ0 = o9.q0(messageDigestT.digest(signatureArr[0].toByteArray()));
                            j6 = jQ0;
                            N = jQ0;
                        }
                    }
                    j2 = j6;
                } catch (PackageManager.NameNotFoundException e8) {
                    ((j5) N).a.b().r().b("Package name not found", e8);
                    j2 = 0;
                }
            } else {
                j2 = 0;
            }
            this.h = j2;
            j5 = j2;
        }
        long j7 = j5;
        boolean zO = ((j5) this).a.o();
        boolean z = !((j5) this).a.F().p;
        h();
        if (((j5) this).a.o()) {
            je.c();
            if (((j5) this).a.z().B(null, c3.c0)) {
                ((j5) this).a.b().v().a("Disabled IID for tests.");
                str2 = null;
            } else {
                try {
                    Class<?> clsLoadClass = ((j5) this).a.f().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                    if (clsLoadClass == null) {
                        str2 = null;
                    } else {
                        try {
                            Object objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, ((j5) this).a.f());
                            if (objInvoke == null) {
                                str2 = null;
                            } else {
                                try {
                                    str2 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(objInvoke, new Object[0]);
                                } catch (Exception unused) {
                                    ((j5) this).a.b().x().a("Failed to retrieve Firebase Instance Id");
                                    str2 = null;
                                }
                            }
                        } catch (Exception unused2) {
                            ((j5) this).a.b().y().a("Failed to obtain Firebase Analytics instance");
                        }
                    }
                } catch (ClassNotFoundException unused3) {
                }
            }
        } else {
            str2 = null;
        }
        q4 q4Var = ((j5) this).a;
        long jA = q4Var.F().e.a();
        long jMin = jA == 0 ? q4Var.G : Math.min(q4Var.G, jA);
        i();
        int i = this.f60l;
        boolean zA = ((j5) this).a.z().A();
        a4 a4VarF = ((j5) this).a.F();
        a4VarF.h();
        boolean z2 = a4VarF.o().getBoolean("deferred_analytics_collection", false);
        i();
        String str8 = this.n;
        Boolean boolT = ((j5) this).a.z().t("google_analytics_default_allow_ad_personalization_signals");
        Boolean boolValueOf = boolT == null ? null : Boolean.valueOf(!boolT.booleanValue());
        long j8 = this.i;
        List list = this.j;
        String strH = ((j5) this).a.F().q().h();
        if (this.f59k == null) {
            str3 = str8;
            j = j8;
            if (((j5) this).a.z().B(null, c3.z0)) {
                this.f59k = ((j5) this).a.N().q();
            } else {
                this.f59k = "";
            }
        } else {
            str3 = str8;
            j = j8;
        }
        String str9 = this.f59k;
        ce.c();
        if (((j5) this).a.z().B(null, c3.u0)) {
            h();
            if (this.p == 0) {
                str4 = str9;
            } else {
                str4 = str9;
                long jCurrentTimeMillis = ((j5) this).a.c().currentTimeMillis() - this.p;
                if (this.o != null && jCurrentTimeMillis > 86400000 && this.q == null) {
                    v();
                }
            }
            if (this.o == null) {
                v();
            }
            str5 = this.o;
        } else {
            str4 = str9;
            str5 = null;
        }
        return new t9(strS, strT, str6, j3, str7, 73000L, j7, str, zO, z, str2, 0L, jMin, i, zA, z2, str3, boolValueOf, j, list, (String) null, strH, str4, str5);
    }

    final boolean w(String str) {
        String str2 = this.q;
        boolean z = false;
        if (str2 != null && !str2.equals(str)) {
            z = true;
        }
        this.q = str;
        return z;
    }

    e3(q4 q4Var, long j) {
        super(q4Var);
        this.p = 0L;
        this.q = null;
        this.i = j;
    }

    final int o() {
        i();
        return this.f60l;
    }

    final int p() {
        i();
        return this.f57e;
    }

    final String r() {
        i();
        return this.n;
    }

    final String s() {
        i();
        a4.n.i(this.c);
        return this.c;
    }

    final String t() {
        h();
        i();
        a4.n.i(this.m);
        return this.m;
    }

    final void v() {
        String str;
        String str2;
        h();
        if (!((j5) this).a.F().q().i(r4.a.c)) {
            ((j5) this).a.b().q().a("Analytics Storage consent is not granted");
            str = null;
        } else {
            byte[] bArr = new byte[16];
            ((j5) this).a.N().u().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        }
        k3 k3VarQ = ((j5) this).a.b().q();
        Object[] objArr = new Object[1];
        if (str == null) {
            str2 = "null";
        } else {
            str2 = "not null";
        }
        objArr[0] = str2;
        k3VarQ.a(String.format("Resetting session stitching token to %s", objArr));
        this.o = str;
        this.p = ((j5) this).a.c().currentTimeMillis();
    }
}
