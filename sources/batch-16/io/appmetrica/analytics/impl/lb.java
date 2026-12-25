package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaConfig;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class lb {
    public final g2 a = new g2();
    public final l6 b = new l6();
    public An c;
    public boolean d;
    public boolean e;

    public final synchronized void a(Context context, AppMetricaConfig appMetricaConfig, Ua ua) {
        if (this.e) {
            return;
        }
        ud.j.p(this.b.a, new Ga[]{this.a.a(context, appMetricaConfig, ua)});
        this.e = true;
    }

    public final synchronized void b() {
        if (this.d) {
            return;
        }
        l6 l6Var = this.b;
        ArrayList arrayList = c4.l().i.a;
        ArrayList arrayList2 = new ArrayList(ud.j.m(arrayList, 10));
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        l6Var.a.addAll(arrayList2);
        this.d = true;
    }

    public final synchronized void c() {
        if (this.c != null) {
            return;
        }
        P1 p1 = new P1(this.b);
        this.c = new An(p1);
        C0284zn c0284zn = new C0284zn();
        c0284zn.a.add(p1);
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != null) {
            c0284zn.a.add(defaultUncaughtExceptionHandler);
        }
        Thread.setDefaultUncaughtExceptionHandler(c0284zn);
    }

    public final synchronized void a() {
        this.b.a.clear();
        this.d = false;
        this.e = false;
    }
}
