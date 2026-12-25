package av;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f implements Runnable {
    public final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f226c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ j f;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ zb.a j;

    public f(String str, String str2, String str3, String str4, String str5, j jVar, String str6, String str7, boolean z, zb.a aVar) {
        this.a = str;
        this.f225b = str2;
        this.f226c = str3;
        this.d = str4;
        this.e = str5;
        this.f = jVar;
        this.g = str6;
        this.h = str7;
        this.i = z;
        this.j = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable th;
        zb.a aVar;
        zb.a aVar2 = this.j;
        try {
            String str = this.a;
            aVar = aVar2;
            try {
                String str2 = this.f225b;
                String str3 = this.f226c;
                String str4 = this.d;
                String str5 = this.e;
                j jVar = this.f;
                k.a(str, str2, str3, str4, str5, jVar != null ? jVar.f237b : "", jVar != null ? jVar.f238c : "", jVar != null ? jVar.a : null, this.g, this.h, this.i, aVar);
            } catch (Throwable th2) {
                th = th2;
                th.getMessage();
                try {
                    aVar.c(this.a, 62, 0, "", null, "");
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th3) {
            th = th3;
            aVar = aVar2;
        }
    }
}
