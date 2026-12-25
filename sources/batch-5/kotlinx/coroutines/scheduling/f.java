package kotlinx.coroutines.scheduling;

import ne.w0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f extends w0 {
    private final int d;
    private final int e;
    private final long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f226g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f227h = k0();

    private final a k0() {
        return new a(this.d, this.e, this.f, this.f226g);
    }

    @Override // ne.y
    public void h0(wd.g gVar, Runnable runnable) {
        a.j(this.f227h, runnable, null, false, 6, null);
    }

    public final void l0(Runnable runnable, i iVar, boolean z) {
        this.f227h.g(runnable, iVar, z);
    }

    public f(int i8, int i9, long j2, String str) {
        this.d = i8;
        this.e = i9;
        this.f = j2;
        this.f226g = str;
    }
}
