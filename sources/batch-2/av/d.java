package av;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d implements Runnable {
    public final /* synthetic */ int a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f218c;

    public d(Object obj, int i) {
        this.f218c = obj;
        this.f217b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Object obj = this.f218c;
        int i2 = this.f217b;
        switch (i) {
            case 0:
                try {
                    String json = v2.d.a().toJson(obj);
                    if (json != null && json.length() > 0) {
                        ca.k.a.g(String.valueOf(i2), json);
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                try {
                    g7.f fVar = g7.f.a;
                    if (fVar.o() == i2) {
                        fVar.e0(false);
                    }
                    j7.d dVarQ5 = ((l7.y0) obj).q5();
                    if (dVarQ5 != null) {
                        dVarQ5.N0(i2);
                    }
                } catch (Throwable unused2) {
                    return;
                }
                break;
        }
    }

    public d(int i, l7.y0 y0Var) {
        this.f217b = i;
        this.f218c = y0Var;
    }
}
