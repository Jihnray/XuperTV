package io.appmetrica.analytics.impl;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ef implements R7 {
    public final C0097rf a;
    public final List<df> b;

    @Override // io.appmetrica.analytics.impl.R7
    public final List<df> a() {
        return this.b;
    }

    @Override // io.appmetrica.analytics.impl.R7
    public final Object b() {
        return this.a;
    }

    public final C0097rf c() {
        return this.a;
    }

    public final String toString() {
        return "PreloadInfoData{chosenPreloadInfo=" + this.a + ", candidates=" + this.b + '}';
    }

    public ef(C0097rf c0097rf, List<df> list) {
        this.a = c0097rf;
        this.b = list;
    }
}
