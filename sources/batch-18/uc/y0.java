package uc;

import com.vod.ui.activity.VodCategoryActivity;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class y0 implements Callable {
    public final /* synthetic */ List a;
    public final /* synthetic */ VodCategoryActivity b;

    public /* synthetic */ y0(List list, VodCategoryActivity vodCategoryActivity) {
        this.a = list;
        this.b = vodCategoryActivity;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return VodCategoryActivity.Y5(this.a, this.b);
    }
}
