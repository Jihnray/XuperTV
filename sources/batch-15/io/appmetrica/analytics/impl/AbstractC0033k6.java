package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ICrashTransformer;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.k6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class AbstractC0033k6 implements Ga {
    public final j6 a;
    public final ICrashTransformer b;
    public final N9 c;

    @Override // io.appmetrica.analytics.impl.Ga
    public final void a(Throwable th, V v) {
        if (this.a.a(th)) {
            ICrashTransformer iCrashTransformer = this.b;
            if (iCrashTransformer == null || th == null || (th = iCrashTransformer.process(th)) != null) {
                Rn rnA = Un.a(th, v, null, (String) this.c.b.a(), (Boolean) this.c.c.a());
                gc gcVar = (gc) ((Ch) this).d;
                ((Xn) gcVar).a.a().a(gcVar.b).a(rnA);
            }
        }
    }

    public final j6 b() {
        return this.a;
    }

    public AbstractC0033k6(j6 j6Var, ICrashTransformer iCrashTransformer, N9 n9) {
        this.a = j6Var;
        this.b = iCrashTransformer;
        this.c = n9;
    }

    public final ICrashTransformer a() {
        return this.b;
    }
}
