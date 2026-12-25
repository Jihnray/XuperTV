package r4;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.measurement.internal.m3;
import com.google.android.gms.measurement.internal.q4;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k {
    private final j a;

    public final void a(Context context, Intent intent) {
        q4 q4VarH = q4.H(context, null, null);
        m3 m3VarB = q4VarH.b();
        if (intent == null) {
            m3VarB.w().a("Receiver called with null intent");
            return;
        }
        q4VarH.d();
        String action = intent.getAction();
        m3VarB.v().b("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                m3VarB.w().a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            m3VarB.v().a("Starting wakeful intent.");
            this.a.a(context, className);
        }
    }

    public k(j jVar) {
        a4.n.i(jVar);
        this.a = jVar;
    }
}
