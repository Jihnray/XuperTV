package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class b4 implements Runnable {
    final /* synthetic */ com.google.android.gms.internal.measurement.t0 a;
    final /* synthetic */ ServiceConnection b;
    final /* synthetic */ c4 c;

    b4(c4 c4Var, com.google.android.gms.internal.measurement.t0 t0Var, ServiceConnection serviceConnection) {
        this.c = c4Var;
        this.a = t0Var;
        this.b = serviceConnection;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x011b */
    /* JADX WARN: Code duplicated, block: B:39:0x0133 */
    @Override // java.lang.Runnable
    public final void run() {
        c4 c4Var = this.c;
        d4 d4Var = c4Var.b;
        String strA = c4.a(c4Var);
        com.google.android.gms.internal.measurement.t0 t0Var = this.a;
        ServiceConnection serviceConnection = this.b;
        d4Var.a.a().h();
        Bundle bundle = new Bundle();
        bundle.putString("package_name", strA);
        Bundle bundle2 = null;
        try {
            Bundle bundleA = t0Var.a(bundle);
            if (bundleA == null) {
                d4Var.a.b().r().a("Install Referrer Service returned a null response");
            } else {
                bundle2 = bundleA;
            }
        } catch (Exception e) {
            d4Var.a.b().r().b("Exception occurred while retrieving the Install Referrer", e.getMessage());
        }
        d4Var.a.a().h();
        q4.t();
        if (bundle2 != null) {
            long j = bundle2.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j == 0) {
                d4Var.a.b().w().a("Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundle2.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    d4Var.a.b().r().a("No referrer defined in Install Referrer response");
                } else {
                    d4Var.a.b().v().b("InstallReferrer API result", string);
                    Bundle bundleT0 = d4Var.a.N().t0(Uri.parse("?".concat(string)));
                    if (bundleT0 == null) {
                        d4Var.a.b().r().a("No campaign params defined in Install Referrer result");
                    } else {
                        String string2 = bundleT0.getString("medium");
                        if (string2 == null || "(not set)".equalsIgnoreCase(string2) || "organic".equalsIgnoreCase(string2)) {
                            if (j == d4Var.a.F().f.a()) {
                                d4Var.a.b().v().a("Logging Install Referrer campaign from module while it may have already been logged.");
                            }
                            if (d4Var.a.o()) {
                                d4Var.a.F().f.b(j);
                                d4Var.a.b().v().b("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                                bundleT0.putString("_cis", "referrer API v2");
                                d4Var.a.I().t("auto", "_cmp", bundleT0, strA);
                            }
                        } else {
                            long j3 = bundle2.getLong("referrer_click_timestamp_seconds", 0L) * 1000;
                            if (j3 == 0) {
                                d4Var.a.b().r().a("Install Referrer is missing click timestamp for ad campaign");
                            } else {
                                bundleT0.putLong("click_timestamp", j3);
                                if (j == d4Var.a.F().f.a()) {
                                    d4Var.a.b().v().a("Logging Install Referrer campaign from module while it may have already been logged.");
                                }
                                if (d4Var.a.o()) {
                                    d4Var.a.F().f.b(j);
                                    d4Var.a.b().v().b("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                                    bundleT0.putString("_cis", "referrer API v2");
                                    d4Var.a.I().t("auto", "_cmp", bundleT0, strA);
                                }
                            }
                        }
                    }
                }
            }
        }
        d4.b.b().c(d4Var.a.f(), serviceConnection);
    }
}
