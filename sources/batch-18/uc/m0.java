package uc;

import android.view.View;
import com.vod.ui.activity.KidsCategoryActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class m0 implements View.OnFocusChangeListener {
    public final /* synthetic */ KidsCategoryActivity a;

    public /* synthetic */ m0(KidsCategoryActivity kidsCategoryActivity) {
        this.a = kidsCategoryActivity;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        KidsCategoryActivity.Z5(this.a, view, z);
    }
}
