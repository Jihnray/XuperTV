package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class z5 implements Runnable {
    final /* synthetic */ Bundle a;
    final /* synthetic */ p6 b;

    z5(p6 p6Var, Bundle bundle) {
        this.b = p6Var;
        this.a = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p6 p6Var = this.b;
        Bundle bundle = this.a;
        p6Var.h();
        p6Var.i();
        a4.n.i(bundle);
        String strE = a4.n.e(bundle.getString("name"));
        if (!((j5) p6Var).a.o()) {
            ((j5) p6Var).a.b().v().a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            ((j5) p6Var).a.L().s(new d(bundle.getString("app_id"), "", new k9(strE, 0L, null, ""), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), ((j5) p6Var).a.N().w0(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
