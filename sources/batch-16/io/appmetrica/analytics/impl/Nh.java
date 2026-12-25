package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Nh implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ hi b;

    public Nh(hi hiVar, String str) {
        this.b = hiVar;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.b;
        hi.a(hiVar.a, hiVar.d, hiVar.e).setUserProfileID(this.a);
    }
}
