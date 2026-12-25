package uc;

import com.vod.ui.activity.KidsCategoryActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class b0 implements Runnable {
    public final /* synthetic */ KidsCategoryActivity a;
    public final /* synthetic */ kotlin.jvm.internal.u b;

    public /* synthetic */ b0(KidsCategoryActivity kidsCategoryActivity, kotlin.jvm.internal.u uVar) {
        this.a = kidsCategoryActivity;
        this.b = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        KidsCategoryActivity.e6(this.a, this.b);
    }
}
