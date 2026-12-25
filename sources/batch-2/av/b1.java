package av;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b1 implements Runnable {
    public final /* synthetic */ Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f214c;

    public b1(Context context, boolean z, boolean z2) {
        this.a = context;
        this.f213b = z;
        this.f214c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            d1.h(this.a);
        } catch (Throwable th) {
            th.getMessage();
        }
        if (d1.o) {
            return;
        }
        if (this.f213b) {
            d1.i(this.a);
        }
        if (this.f214c) {
            d1.n(this.a);
        }
        try {
            s.g(this.a);
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }
}
