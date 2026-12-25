package uc;

import com.vod.ui.activity.VodCategoryActivity;
import io.reactivex.functions.Action;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class e1 implements Action {
    public final /* synthetic */ VodCategoryActivity a;
    public final /* synthetic */ List b;

    public /* synthetic */ e1(VodCategoryActivity vodCategoryActivity, List list) {
        this.a = vodCategoryActivity;
        this.b = list;
    }

    public final void run() {
        VodCategoryActivity.q6(this.a, this.b);
    }
}
