package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class n6 implements Runnable {
    final /* synthetic */ boolean a;
    final /* synthetic */ Uri b;
    final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ o6 f115e;

    n6(o6 o6Var, boolean z, Uri uri, String str, String str2) {
        this.f115e = o6Var;
        this.a = z;
        this.b = uri;
        this.c = str;
        this.f114d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleT0;
        Bundle bundleT1;
        o6 o6Var = this.f115e;
        boolean z = this.a;
        Uri uri = this.b;
        String str = this.c;
        String str2 = this.f114d;
        o6Var.a.h();
        try {
            o9 o9VarN = ((j5) o6Var.a).a.N();
            if (TextUtils.isEmpty(str2)) {
                bundleT0 = null;
            } else if (str2.contains("gclid") || str2.contains("utm_campaign") || str2.contains("utm_source") || str2.contains("utm_medium") || str2.contains("utm_id") || str2.contains("dclid") || str2.contains("srsltid")) {
                bundleT0 = o9VarN.t0(Uri.parse("https://google.com/search?".concat(str2)));
                if (bundleT0 != null) {
                    bundleT0.putString("_cis", "referrer");
                }
            } else {
                ((j5) o9VarN).a.b().q().a("Activity created with data 'referrer' without required params");
                bundleT0 = null;
            }
            if (z && (bundleT1 = ((j5) o6Var.a).a.N().t0(uri)) != null) {
                bundleT1.putString("_cis", "intent");
                if (!bundleT1.containsKey("gclid") && bundleT0 != null && bundleT0.containsKey("gclid")) {
                    bundleT1.putString("_cer", String.format("gclid=%s", bundleT0.getString("gclid")));
                }
                o6Var.a.u(str, "_cmp", bundleT1);
                o6Var.a.n.a(str, bundleT1);
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            ((j5) o6Var.a).a.b().q().b("Activity created with referrer", str2);
            if (((j5) o6Var.a).a.z().B(null, c3.a0)) {
                if (bundleT0 != null) {
                    o6Var.a.u(str, "_cmp", bundleT0);
                    o6Var.a.n.a(str, bundleT0);
                } else {
                    ((j5) o6Var.a).a.b().q().b("Referrer does not contain valid parameters", str2);
                }
                o6Var.a.K("auto", "_ldl", null, true);
                return;
            }
            if (!str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                ((j5) o6Var.a).a.b().q().a("Activity created with data 'referrer' without required params");
            } else {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                o6Var.a.K("auto", "_ldl", str2, true);
            }
        } catch (RuntimeException e8) {
            ((j5) o6Var.a).a.b().r().b("Throwable caught in handleReferrerForOnActivityCreated", e8);
        }
    }
}
