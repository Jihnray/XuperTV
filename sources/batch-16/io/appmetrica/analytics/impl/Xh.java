package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Xh implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ hi c;

    public Xh(hi hiVar, String str, byte[] bArr) {
        this.c = hiVar;
        this.a = str;
        this.b = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi hiVar = this.c;
        hi.a(hiVar.a, hiVar.d, hiVar.e).setSessionExtra(this.a, this.b);
    }
}
