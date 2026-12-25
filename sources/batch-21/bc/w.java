package bc;

import com.titan.ranger.bean.Env;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class w implements Runnable {
    public final /* synthetic */ Env a;
    public final /* synthetic */ m0 b;

    public /* synthetic */ w(Env env, m0 m0Var) {
        this.a = env;
        this.b = m0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m0.b(this.a, this.b);
    }
}
