package io.appmetrica.analytics.impl;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Qj implements Ra {
    public final /* synthetic */ String a;
    public final /* synthetic */ Map b;

    public Qj(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public final void a(Sa sa) {
        sa.reportEvent(this.a, this.b);
    }
}
