package a4;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static o f172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final p f173c = new p(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p f174a;

    private o() {
    }

    public static synchronized o b() {
        if (f172b == null) {
            f172b = new o();
        }
        return f172b;
    }

    public p a() {
        return this.f174a;
    }

    public final synchronized void c(p pVar) {
        try {
            if (pVar == null) {
                this.f174a = f173c;
                return;
            }
            p pVar2 = this.f174a;
            if (pVar2 == null || pVar2.l() < pVar.l()) {
                this.f174a = pVar;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
