package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h extends j5 {
    private Boolean b;
    private g c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f65d;

    public final boolean B(String str, b3 b3Var) {
        if (str == null) {
            return ((Boolean) b3Var.a(null)).booleanValue();
        }
        String strE = this.c.e(str, b3Var.b());
        return TextUtils.isEmpty(strE) ? ((Boolean) b3Var.a(null)).booleanValue() : ((Boolean) b3Var.a(Boolean.valueOf("1".equals(strE)))).booleanValue();
    }

    public final double k(String str, b3 b3Var) {
        if (str == null) {
            return ((Double) b3Var.a(null)).doubleValue();
        }
        String strE = this.c.e(str, b3Var.b());
        if (TextUtils.isEmpty(strE)) {
            return ((Double) b3Var.a(null)).doubleValue();
        }
        try {
            return ((Double) b3Var.a(Double.valueOf(Double.parseDouble(strE)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) b3Var.a(null)).doubleValue();
        }
    }

    public final int o(String str, b3 b3Var) {
        if (str == null) {
            return ((Integer) b3Var.a(null)).intValue();
        }
        String strE = this.c.e(str, b3Var.b());
        if (TextUtils.isEmpty(strE)) {
            return ((Integer) b3Var.a(null)).intValue();
        }
        try {
            return ((Integer) b3Var.a(Integer.valueOf(Integer.parseInt(strE)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) b3Var.a(null)).intValue();
        }
    }

    public final long r(String str, b3 b3Var) {
        if (str == null) {
            return ((Long) b3Var.a(null)).longValue();
        }
        String strE = this.c.e(str, b3Var.b());
        if (TextUtils.isEmpty(strE)) {
            return ((Long) b3Var.a(null)).longValue();
        }
        try {
            return ((Long) b3Var.a(Long.valueOf(Long.parseLong(strE)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) b3Var.a(null)).longValue();
        }
    }

    final Bundle s() {
        try {
            if (((j5) this).a.f().getPackageManager() == null) {
                ((j5) this).a.b().r().a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoC = g4.e.a(((j5) this).a.f()).c(((j5) this).a.f().getPackageName(), 128);
            if (applicationInfoC != null) {
                return applicationInfoC.metaData;
            }
            ((j5) this).a.b().r().a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e8) {
            ((j5) this).a.b().r().b("Failed to load metadata: Package name not found", e8);
            return null;
        }
    }

    final void z(g gVar) {
        this.c = gVar;
    }

    public static final long I() {
        return ((Long) c3.f35e.a(null)).longValue();
    }

    public static final long i() {
        return ((Long) c3.E.a(null)).longValue();
    }

    private final String j(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            a4.n.i(str3);
            return str3;
        } catch (ClassNotFoundException e8) {
            ((j5) this).a.b().r().b("Could not find SystemProperties class", e8);
            return "";
        } catch (IllegalAccessException e9) {
            ((j5) this).a.b().r().b("Could not access SystemProperties.get()", e9);
            return "";
        } catch (NoSuchMethodException e10) {
            ((j5) this).a.b().r().b("Could not find SystemProperties.get() method", e10);
            return "";
        } catch (InvocationTargetException e11) {
            ((j5) this).a.b().r().b("SystemProperties.get() threw an exception", e11);
            return "";
        }
    }

    public final boolean A() {
        Boolean boolT = t("google_analytics_adid_collection_enabled");
        return boolT == null || boolT.booleanValue();
    }

    public final boolean C(String str) {
        return "1".equals(this.c.e(str, "gaia_collection_enabled"));
    }

    public final boolean D() {
        Boolean boolT = t("google_analytics_automatic_screen_reporting_enabled");
        return boolT == null || boolT.booleanValue();
    }

    public final boolean E() {
        ((j5) this).a.d();
        Boolean boolT = t("firebase_analytics_collection_deactivated");
        return boolT != null && boolT.booleanValue();
    }

    public final boolean F(String str) {
        return "1".equals(this.c.e(str, "measurement.event_sampling_enabled"));
    }

    final boolean G() {
        if (this.b == null) {
            Boolean boolT = t("app_measurement_lite");
            this.b = boolT;
            if (boolT == null) {
                this.b = Boolean.FALSE;
            }
        }
        return this.b.booleanValue() || !((j5) this).a.s();
    }

    @EnsuresNonNull({"this.isMainProcess"})
    public final boolean H() {
        if (this.f65d == null) {
            synchronized (this) {
                if (this.f65d == null) {
                    ApplicationInfo applicationInfo = ((j5) this).a.f().getApplicationInfo();
                    String strA = e4.l.a();
                    if (applicationInfo != null) {
                        String str = applicationInfo.processName;
                        boolean z = false;
                        if (str != null && str.equals(strA)) {
                            z = true;
                        }
                        this.f65d = Boolean.valueOf(z);
                    }
                    if (this.f65d == null) {
                        this.f65d = Boolean.TRUE;
                        ((j5) this).a.b().r().a("My process not in the list of running processes");
                    }
                }
            }
        }
        return this.f65d.booleanValue();
    }

    final int l(String str) {
        return p(str, c3.I, 500, 2000);
    }

    public final int m() {
        o9 o9VarN = ((j5) this).a.N();
        Boolean boolJ = ((j5) o9VarN).a.L().J();
        if (o9VarN.o0() < 201500) {
            return (boolJ == null || boolJ.booleanValue()) ? 25 : 100;
        }
        return 100;
    }

    public final int n(String str) {
        return p(str, c3.J, 25, 100);
    }

    public final long q() {
        ((j5) this).a.d();
        return 73000L;
    }

    public final String u() {
        return j("debug.firebase.analytics.app", "");
    }

    public final String v() {
        return j("debug.deferred.deeplink", "");
    }

    final String w() {
        ((j5) this).a.d();
        return "FA";
    }

    public final String x(String str, b3 b3Var) {
        return str == null ? (String) b3Var.a(null) : (String) b3Var.a(this.c.e(str, b3Var.b()));
    }

    final List y(String str) {
        Integer numValueOf;
        a4.n.e("analytics.safelisted_events");
        Bundle bundleS = s();
        if (bundleS == null) {
            ((j5) this).a.b().r().a("Failed to load metadata: Metadata bundle is null");
            numValueOf = null;
        } else if (bundleS.containsKey("analytics.safelisted_events")) {
            numValueOf = Integer.valueOf(bundleS.getInt("analytics.safelisted_events"));
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            try {
                String[] stringArray = ((j5) this).a.f().getResources().getStringArray(numValueOf.intValue());
                if (stringArray == null) {
                    return null;
                }
                return Arrays.asList(stringArray);
            } catch (Resources.NotFoundException e8) {
                ((j5) this).a.b().r().b("Failed to load string array from metadata: resource not found", e8);
            }
        }
        return null;
    }

    h(q4 q4Var) {
        super(q4Var);
        this.c = new g() { // from class: com.google.android.gms.measurement.internal.f
            @Override // com.google.android.gms.measurement.internal.g
            public final String e(String str, String str2) {
                return null;
            }
        };
    }

    public final int p(String str, b3 b3Var, int i, int i2) {
        return Math.max(Math.min(o(str, b3Var), i2), i);
    }

    final Boolean t(String str) {
        a4.n.e(str);
        Bundle bundleS = s();
        if (bundleS == null) {
            ((j5) this).a.b().r().a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (!bundleS.containsKey(str)) {
            return null;
        }
        return Boolean.valueOf(bundleS.getBoolean(str));
    }
}
