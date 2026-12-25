package bc;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class g0 implements Runnable {
    public final /* synthetic */ m0 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ int f;

    public /* synthetic */ g0(m0 m0Var, int i, String str, String str2, Context context, int i2) {
        this.a = m0Var;
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = context;
        this.f = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m0.o(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
