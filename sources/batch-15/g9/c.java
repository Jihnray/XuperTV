package g9;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ com.module.basemvp.a a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Boolean c;

    public /* synthetic */ c(com.module.basemvp.a aVar, String str, Boolean bool) {
        this.a = aVar;
        this.b = str;
        this.c = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.module.basemvp.a.N4(this.a, this.b, this.c);
    }
}
