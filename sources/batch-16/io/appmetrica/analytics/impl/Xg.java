package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Xg extends Sg {
    public final yo b;

    public Xg(Y4 y4) {
        this(y4, y4.u());
    }

    public Xg(Y4 y4, yo yoVar) {
        super(y4);
        this.b = yoVar;
    }

    public final boolean a(Q5 q5) {
        Y4 y4 = ((Sg) this).a;
        if (this.b.c()) {
            return false;
        }
        if (!this.b.d()) {
            l9 l9Var = y4.n;
            l9Var.c.b(Q5.a(q5, cb.EVENT_TYPE_FIRST_ACTIVATION));
        }
        yo yoVar = this.b;
        synchronized (yoVar) {
            zo zoVar = yoVar.a;
            zoVar.a(zoVar.a().put("first_event_done", true));
        }
        return false;
    }
}
