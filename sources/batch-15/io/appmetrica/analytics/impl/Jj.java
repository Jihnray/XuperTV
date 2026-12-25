package io.appmetrica.analytics.impl;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Jj implements Ra {
    public final /* synthetic */ Map a;

    public Jj(Map map) {
        this.a = map;
    }

    @Override // io.appmetrica.analytics.impl.Ra
    public final void a(Sa sa) {
        sa.reportAnr(this.a);
    }
}
