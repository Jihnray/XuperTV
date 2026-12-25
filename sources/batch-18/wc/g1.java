package wc;

import core.request.bean.SubTitleItemData;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class g1 implements Runnable {
    public final /* synthetic */ n1 a;
    public final /* synthetic */ SubTitleItemData b;

    public /* synthetic */ g1(n1 n1Var, SubTitleItemData subTitleItemData) {
        this.a = n1Var;
        this.b = subTitleItemData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n1.R9(this.a, this.b);
    }
}
