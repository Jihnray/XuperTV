package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Cg implements Rl, Ha {
    public final Context a;
    public final R4 b;
    public final S4 c;
    public final Bm d;
    public final Qa e;

    public Cg(Context context, R4 r4, q4 q4Var, Z4 z4, S4 s4, Il il) {
        this.a = context;
        this.b = r4;
        this.c = s4;
        Bm bmA = il.a(context, r4, q4Var.a);
        this.d = bmA;
        this.e = z4.a(context, r4, q4Var.b, bmA);
        il.a(r4, this);
    }

    public final R4 a() {
        return this.b;
    }

    public final Context b() {
        return this.a;
    }

    public final void a(InterfaceC0028g4 interfaceC0028g4) {
        this.c.a.add(interfaceC0028g4);
    }

    public final void b(InterfaceC0028g4 interfaceC0028g4) {
        this.c.a.remove(interfaceC0028g4);
    }

    @Override // io.appmetrica.analytics.impl.Rl
    public final void a(gm gmVar) {
        ((Y4) this.e).a(gmVar);
    }

    @Override // io.appmetrica.analytics.impl.Rl
    public final void a(Kl kl, gm gmVar) {
        ((Y4) this.e).getClass();
    }

    @Override // io.appmetrica.analytics.impl.Ha
    public final void a(q4 q4Var) {
        this.d.a(q4Var.a);
        this.e.a(q4Var.b);
    }

    public Cg(Context context, R4 r4, q4 q4Var, Z4 z4) {
        this(context, r4, q4Var, z4, new S4(), Il.a());
    }

    public final void a(Q5 q5, q4 q4Var) {
        if (!x9.c.contains(cb.a(q5.d))) {
            this.e.a(q4Var.b);
        }
        ((Y4) this.e).a(q5);
    }
}
