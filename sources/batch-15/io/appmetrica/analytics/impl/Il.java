package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Il {
    public final qa a = new qa();
    public final HashMap b = new HashMap();
    public gm c = null;
    public final Gl d = new Gl(this);

    public static final Il a() {
        return Hl.a;
    }

    public final Bm a(Context context, R4 r4, am amVar) {
        Bm bm = (Bm) this.b.get(r4.a);
        boolean z = true;
        if (bm == null) {
            synchronized (this.b) {
                bm = (Bm) this.b.get(r4.a);
                if (bm == null) {
                    bm = new Bm(new Cm(context, r4.a, amVar, this.d));
                    bm.f();
                    this.b.put(r4.a, bm);
                    z = false;
                }
            }
        }
        if (z) {
            bm.a(amVar);
        }
        return bm;
    }

    public final void a(R4 r4, Rl rl) {
        synchronized (this.b) {
            this.a.a(r4.a, rl);
            gm gmVar = this.c;
            if (gmVar != null) {
                rl.a(gmVar);
            }
        }
    }
}
