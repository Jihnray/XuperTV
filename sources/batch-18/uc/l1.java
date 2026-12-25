package uc;

import android.view.View;
import com.vod.ui.activity.VodDetailsActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class l1 implements View.OnFocusChangeListener {
    public final /* synthetic */ VodDetailsActivity a;

    public /* synthetic */ l1(VodDetailsActivity vodDetailsActivity) {
        this.a = vodDetailsActivity;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        VodDetailsActivity.P5(this.a, view, z);
    }
}
