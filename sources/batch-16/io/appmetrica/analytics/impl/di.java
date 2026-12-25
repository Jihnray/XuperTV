package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class di implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ hi c;

    public di(hi hiVar, String str, String str2) {
        this.c = hiVar;
        this.a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.c;
        hi.a(hiVar.a, hiVar.d, hiVar.e).putAppEnvironmentValue(this.a, this.b);
    }
}
