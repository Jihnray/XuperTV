package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.ArgumentsMerger;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class p5 implements InterfaceC0022ej {
    public BaseRequestConfig a;
    public final BaseRequestConfig.RequestConfigLoader b;
    public M5 c;

    public final synchronized void a(M5 m5) {
        this.c = m5;
    }

    public final synchronized ArgumentsMerger<Object, Object> b() {
        return (ArgumentsMerger) this.c.componentArguments;
    }

    public final synchronized gm c() {
        return this.c.a;
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }

    public final synchronized void e() {
        this.a = null;
    }

    public synchronized void a(Object obj) {
        if (!((ArgumentsMerger) this.c.componentArguments).compareWithOtherArguments(obj)) {
            a(new M5(c(), oa.I.v(), oa.I.s(), (ArgumentsMerger) ((ArgumentsMerger) this.c.componentArguments).mergeFrom(obj)));
            e();
        }
    }

    public p5(BaseRequestConfig.RequestConfigLoader<Object, M5> requestConfigLoader, gm gmVar, ArgumentsMerger<Object, Object> argumentsMerger) {
        this.b = requestConfigLoader;
        oa.k().v().a(this);
        a(new M5(gmVar, oa.k().v(), oa.k().s(), argumentsMerger));
    }

    public final synchronized void a(gm gmVar) {
        a(new M5(gmVar, oa.I.v(), oa.I.s(), b()));
        e();
    }

    public final synchronized BaseRequestConfig a() {
        if (this.a == null) {
            this.a = this.b.load(this.c);
        }
        return this.a;
    }
}
