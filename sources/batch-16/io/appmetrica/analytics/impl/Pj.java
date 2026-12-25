package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Pj implements Ra {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;

    public Pj(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final void a(Sa sa) {
        sa.reportEvent(this.a, this.b);
    }
}
