package bc;

import android.view.Surface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class e0 implements Runnable {
    public final /* synthetic */ m0 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Surface c;
    public final /* synthetic */ String d;

    public /* synthetic */ e0(m0 m0Var, int i, Surface surface, String str) {
        this.a = m0Var;
        this.b = i;
        this.c = surface;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m0.p(this.a, this.b, this.c, this.d);
    }
}
