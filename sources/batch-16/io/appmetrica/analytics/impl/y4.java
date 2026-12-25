package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.ResultReceiver;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y4 implements Fa, Rl, Ha {
    public final Context a;
    public final R4 b;
    public final Bm c;
    public final Ah d;
    public final F4 e;
    public final mn f;
    public ArrayList g;
    public final S4 h;
    public final mg i;
    public final U3 j;
    public final C0098rg k;
    public final Object l;

    public y4(Context context, Il il, R4 r4, C0066q4 c0066q4, mg mgVar) {
        this(context, il, r4, c0066q4, new Ah(c0066q4.b), mgVar, new S4(), new A4(), new C0098rg());
    }

    public static void b(C0066q4 c0066q4) {
        C0026oa.I.c().b(!Boolean.FALSE.equals(c0066q4.b.n));
    }

    public final void a(C0044p4 c0044p4) {
        Ah ah = this.d;
        ah.a = ah.a.mergeFrom(c0044p4);
    }

    public y4(Context context, Il il, R4 r4, C0066q4 c0066q4, Ah ah, mg mgVar, S4 s4, A4 a4, C0098rg c0098rg) {
        this.g = new ArrayList();
        this.l = new Object();
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = r4;
        this.d = ah;
        this.h = s4;
        this.e = A4.a(this);
        b(c0066q4);
        Bm bmA = il.a(applicationContext, r4, c0066q4.a);
        this.c = bmA;
        this.j = V3.a(bmA, C0026oa.k().c());
        this.f = a4.a(this, bmA);
        this.i = mgVar;
        this.k = c0098rg;
        il.a(r4, this);
    }

    public final CounterConfigurationReporterType c() {
        return CounterConfigurationReporterType.COMMUTATION;
    }

    public final C0044p4 d() {
        return this.d.a;
    }

    public final mg e() {
        return this.i;
    }

    public final Context getContext() {
        return this.a;
    }

    public final synchronized void a(C0174v4 c0174v4) {
        this.h.a.add(c0174v4);
        C6.a(c0174v4.c, this.j.a(Gm.a(this.c.e().l)));
    }

    public final synchronized void b(C0174v4 c0174v4) {
        this.h.a.remove(c0174v4);
    }

    public final R4 b() {
        return this.b;
    }

    public final void a(Q5 q5, C0174v4 c0174v4) {
        F4 f4 = this.e;
        f4.getClass();
        f4.a(q5, new E4(c0174v4));
    }

    public final void a(Kl kl, gm gmVar) {
        synchronized (this.l) {
            for (Ya ya : this.g) {
                C6.a(ya.a, kl, this.j.a(ya.c));
            }
            this.g.clear();
        }
    }

    public final void a(gm gmVar) {
        synchronized (this.l) {
            for (C0174v4 c0174v4 : this.h.a) {
                C6.a(c0174v4.c, this.j.a(Gm.a(gmVar.l)));
            }
            ArrayList arrayList = new ArrayList();
            for (Ya ya : this.g) {
                if (dm.a(gmVar, ya.b, ya.c, new Wa())) {
                    C6.a(ya.a, this.j.a(ya.c));
                } else {
                    arrayList.add(ya);
                }
            }
            this.g = new ArrayList(arrayList);
            if (!arrayList.isEmpty()) {
                this.f.c();
            }
        }
    }

    public final void a(Ya ya) {
        ResultReceiver resultReceiver;
        HashMap map;
        List list;
        HashMap map2 = new HashMap();
        if (ya != null) {
            list = ya.b;
            resultReceiver = ya.a;
            map = ya.c;
        } else {
            resultReceiver = null;
            map = map2;
            list = null;
        }
        boolean zA = this.c.a(list, map);
        if (!zA) {
            C6.a(resultReceiver, this.j.a(map));
        }
        if (!this.c.g()) {
            if (zA) {
                C6.a(resultReceiver, this.j.a(map));
            }
        } else {
            synchronized (this.l) {
                if (zA && ya != null) {
                    this.g.add(ya);
                }
            }
            this.f.c();
        }
    }

    public final void a(ResultReceiver resultReceiver) {
        this.k.a(new C0221x4(resultReceiver));
    }

    public final U3 a() {
        return this.j;
    }

    public final void a(C0066q4 c0066q4) {
        this.c.a(c0066q4.a);
        a(c0066q4.b);
    }
}
