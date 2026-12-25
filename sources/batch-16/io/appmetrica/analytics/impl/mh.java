package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mh implements Runnable {
    public final Context a;
    public final Q5 b;
    public final Bundle c;
    public final b4 d;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            I3 i3A = I3.a(this.a, this.c);
            if (i3A == null) {
                return;
            }
            Q3 q3A = Q3.a(i3A);
            fj fjVarV = C0026oa.I.v();
            fjVarV.a(i3A.b.getAppVersion(), i3A.b.getAppBuildNumber());
            fjVarV.a(i3A.b.getDeviceType());
            C0066q4 c0066q4 = new C0066q4(new am(i3A), new C0044p4(i3A.b, hb.c(i3A.a.a.getAsString("PROCESS_CFG_CLIDS"))), i3A.a.b);
            this.d.a(q3A, c0066q4).a(this.b, c0066q4);
        } catch (Throwable th) {
            Rj rj = AbstractC0056pj.a;
            String str = "Exception during processing event with type: " + this.b.d + " (" + this.b.e + "): " + th.getMessage();
            rj.getClass();
            rj.a(new C0078qj(str, th));
        }
    }

    public mh(Context context, Q5 q5, Bundle bundle, b4 b4Var) {
        this.a = context;
        this.b = q5;
        this.c = bundle;
        this.d = b4Var;
    }
}
