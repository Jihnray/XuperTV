package pa;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ d c;
    public final /* synthetic */ String d;

    public /* synthetic */ c(String str, String str2, d dVar, String str3) {
        this.a = str;
        this.b = str2;
        this.c = dVar;
        this.d = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d.a(this.a, this.b, this.c, this.d);
    }
}
