package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class y5 implements Runnable {
    final /* synthetic */ Bundle a;
    final /* synthetic */ p6 b;

    y5(p6 p6Var, Bundle bundle) {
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
        String string = bundle.getString("name");
        String string2 = bundle.getString("origin");
        a4.n.e(string);
        a4.n.e(string2);
        a4.n.i(bundle.get("value"));
        if (!((j5) p6Var).a.o()) {
            ((j5) p6Var).a.b().v().a("Conditional property not set since app measurement is disabled");
            return;
        }
        k9 k9Var = new k9(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        try {
            v vVarW0 = ((j5) p6Var).a.N().w0(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            ((j5) p6Var).a.L().s(new d(bundle.getString("app_id"), string2, k9Var, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), ((j5) p6Var).a.N().w0(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), vVarW0, bundle.getLong("time_to_live"), ((j5) p6Var).a.N().w0(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
