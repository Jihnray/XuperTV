package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class M1 {
    public static B1 d;
    public final Context a;
    public final A1 b;
    public z1 c;

    public final void b() {
        oa.a(this.a);
        PublicLogger.Companion.init(this.a);
        Context context = this.a;
        A1 a1 = this.b;
        if (d == null) {
            C1 c1 = new C1(context, a1, new e5(context));
            fk fkVar = oa.I.v;
            F1 f1 = new F1(c1);
            LinkedHashMap linkedHashMap = fkVar.a;
            Object arrayList = linkedHashMap.get(1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(1, arrayList);
            }
            ((List) arrayList).add(f1);
            d = c1;
        }
        B1 b1 = d;
        if (b1 != null) {
            this.c = new z1(b1);
            oa oaVar = oa.I;
            oaVar.f = new nj(oaVar.a, new oj(b1));
            ((C1) b1).onCreate();
        }
    }

    public final boolean c(Intent intent) {
        B1 b1 = d;
        if (b1 != null) {
            ((C1) b1).b(intent);
        }
        String action = intent.getAction();
        return (action == null || !me.l.o(action, "io.appmetrica.analytics.ACTION_SERVICE_WAKELOCK", false, 2, null)) && intent.getData() == null;
    }

    public final void d() {
        d = null;
    }

    public M1(Context context, A1 a1) {
        this.a = context;
        this.b = a1;
    }

    public final void a(Intent intent, int i) {
        B1 b1 = d;
        if (b1 != null) {
            ((u0) ((C1) b1).c).a.stopSelf(i);
        }
    }

    public final void c() {
        B1 b1 = d;
        if (b1 != null) {
            ((C1) b1).onDestroy();
        }
    }

    public final int a(Intent intent, int i, int i2) {
        B1 b1 = d;
        if (b1 == null) {
            return 2;
        }
        ((u0) ((C1) b1).c).a.stopSelf(i2);
        return 2;
    }

    public final IBinder a(Intent intent) {
        B1 b1 = d;
        if (b1 != null) {
            ((C1) b1).a(intent);
        }
        String action = intent.getAction();
        if (action != null && me.l.o(action, "io.appmetrica.analytics.ACTION_SERVICE_WAKELOCK", false, 2, null)) {
            return new Do();
        }
        z1 z1Var = this.c;
        if (z1Var != null) {
            return z1Var;
        }
        kotlin.jvm.internal.k.u("coreBinder");
        return null;
    }

    public final void a(Configuration configuration) {
        if (d != null) {
            oa.I.v().a(configuration);
        }
    }

    public final void b(Intent intent) {
        B1 b1 = d;
        if (b1 != null) {
            ((C1) b1).c(intent);
        }
    }
}
