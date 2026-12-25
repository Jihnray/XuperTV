package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class H4 extends p5 {
    @Override // io.appmetrica.analytics.impl.p5
    public final void a(Object obj) {
        p4 p4Var = (p4) obj;
        synchronized (this) {
            super.a((Object) p4Var);
        }
    }

    public H4(BaseRequestConfig.ComponentLoader<Object, Object, M5> componentLoader, gm gmVar, BaseRequestConfig.BaseRequestArguments<p4, Object> baseRequestArguments) {
        super(componentLoader, gmVar, baseRequestArguments);
    }

    public final synchronized void a(p4 p4Var) {
        super.a((Object) p4Var);
    }
}
