package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Fc implements G8 {
    public final ve a;
    public final ee.a b;

    @Override // io.appmetrica.analytics.impl.G8
    public final boolean b() {
        return ((ue) this.a).b.get() >= ((long) ((Number) this.b.invoke()).intValue());
    }

    public Fc(ve veVar, ee.a<Integer> aVar) {
        this.a = veVar;
        this.b = aVar;
    }
}
