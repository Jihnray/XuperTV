package bc;

import com.titan.ranger.bean.Program;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class i0 implements Runnable {
    public final /* synthetic */ m0 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Program d;
    public final /* synthetic */ String e;

    public /* synthetic */ i0(m0 m0Var, int i, String str, Program program, String str2) {
        this.a = m0Var;
        this.b = i;
        this.c = str;
        this.d = program;
        this.e = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m0.f(this.a, this.b, this.c, this.d, this.e);
    }
}
