package uc;

import android.view.KeyEvent;
import android.view.View;
import com.vod.ui.activity.VodCategoryActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class j1 implements View.OnKeyListener {
    public final /* synthetic */ VodCategoryActivity a;

    public /* synthetic */ j1(VodCategoryActivity vodCategoryActivity) {
        this.a = vodCategoryActivity;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        return VodCategoryActivity.U5(this.a, view, i, keyEvent);
    }
}
