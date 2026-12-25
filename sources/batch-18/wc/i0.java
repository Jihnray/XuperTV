package wc;

import core.request.result.AssetData;
import core.request.result.SimpleProgramList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class i0 implements Runnable {
    public final /* synthetic */ AssetData a;
    public final /* synthetic */ int b;
    public final /* synthetic */ n1 c;
    public final /* synthetic */ SimpleProgramList d;
    public final /* synthetic */ int e;
    public final /* synthetic */ kotlin.jvm.internal.u f;

    public /* synthetic */ i0(AssetData assetData, int i, n1 n1Var, SimpleProgramList simpleProgramList, int i2, kotlin.jvm.internal.u uVar) {
        this.a = assetData;
        this.b = i;
        this.c = n1Var;
        this.d = simpleProgramList;
        this.e = i2;
        this.f = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n1.ga(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
