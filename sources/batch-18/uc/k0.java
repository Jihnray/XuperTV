package uc;

import com.vod.ui.activity.KidsCategoryActivity;
import io.reactivex.functions.Action;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class k0 implements Action {
    public final /* synthetic */ KidsCategoryActivity a;
    public final /* synthetic */ List b;

    public /* synthetic */ k0(KidsCategoryActivity kidsCategoryActivity, List list) {
        this.a = kidsCategoryActivity;
        this.b = list;
    }

    public final void run() {
        KidsCategoryActivity.W5(this.a, this.b);
    }
}
