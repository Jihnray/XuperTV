package uc;

import com.vod.ui.activity.VodCategoryActivity;
import io.reactivex.functions.Predicate;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class u0 implements Predicate {
    public final /* synthetic */ ee.l a;

    public /* synthetic */ u0(ee.l lVar) {
        this.a = lVar;
    }

    public final boolean test(Object obj) {
        return VodCategoryActivity.m6(this.a, obj);
    }
}
