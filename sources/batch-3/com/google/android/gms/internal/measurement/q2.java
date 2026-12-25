package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class q2 extends o2 {
    final /* synthetic */ Bundle e;
    final /* synthetic */ Activity f;
    final /* synthetic */ y2 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    q2(y2 y2Var, Bundle bundle, Activity activity) {
        super(y2Var.a, true);
        this.g = y2Var;
        this.e = bundle;
        this.f = activity;
    }

    @Override // com.google.android.gms.internal.measurement.o2
    final void a() {
        Bundle bundle;
        if (this.e != null) {
            bundle = new Bundle();
            if (this.e.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = this.e.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        ((h1) a4.n.i(this.g.a.i)).onActivityCreated(h4.b.g0(this.f), bundle, this.b);
    }
}
