package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Jd {
    public final ee.l a;

    public final Kd a(Context context, Tg tg) {
        return new Kd(context, tg, this.a, new hp(), cb.w, "actual");
    }

    public final Kd b(Context context, Tg tg) {
        return new Kd(context, tg, this.a, new gp(), cb.x, "prev session");
    }

    public Jd(Od od) {
        this.a = od;
    }

    public static final InterfaceC0019bl a(G0 g0) {
        return new Hd(g0.f.d);
    }

    public static final InterfaceC0019bl b(G0 g0) {
        return new X();
    }
}
