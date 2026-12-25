package io.appmetrica.analytics.impl;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e0 implements Dn {
    public final /* synthetic */ f0 a;

    public e0(f0 f0Var) {
        this.a = f0Var;
    }

    public final Thread a() {
        return this.a.b;
    }

    public final StackTraceElement[] b() {
        f0 f0Var = this.a;
        return (StackTraceElement[]) f0Var.a.get(f0Var.b);
    }

    public final Map<Thread, StackTraceElement[]> c() {
        return this.a.a;
    }
}
