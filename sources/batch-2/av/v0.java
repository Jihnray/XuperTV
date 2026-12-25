package av;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v0 implements Runnable {
    public final /* synthetic */ Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f281c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ w0 f;
    public final /* synthetic */ String g;
    public final /* synthetic */ float h;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;
    public final /* synthetic */ String k;
    public final /* synthetic */ int l;
    public final /* synthetic */ String m;
    public final /* synthetic */ int n;

    public v0(Context context, String str, String str2, String str3, boolean z, w0 w0Var, String str4, float f, int i, int i2, String str5, int i3, String str6, int i4) {
        this.a = context;
        this.f280b = str;
        this.f281c = str2;
        this.d = str3;
        this.e = z;
        this.f = w0Var;
        this.g = str4;
        this.h = f;
        this.i = i;
        this.j = i2;
        this.k = str5;
        this.l = i3;
        this.m = str6;
        this.n = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            x0.b(this.a, this.f280b, this.f281c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n);
        } catch (Throwable unused) {
        }
    }
}
