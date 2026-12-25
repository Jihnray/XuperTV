package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u1 extends y {
    public static final u1 c = new u1();

    public boolean i0(wd.g gVar) {
        return false;
    }

    public String toString() {
        return "Dispatchers.Unconfined";
    }

    public void h0(wd.g gVar, Runnable runnable) {
        x1 x1Var = (x1) gVar.a(x1.c);
        if (x1Var == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        x1Var.b = true;
    }

    private u1() {
    }
}
