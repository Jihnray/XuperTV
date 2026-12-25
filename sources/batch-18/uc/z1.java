package uc;

import android.view.KeyEvent;
import android.view.View;
import com.vod.ui.activity.VodSearchActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class z1 implements View.OnKeyListener {
    public final /* synthetic */ VodSearchActivity a;

    public /* synthetic */ z1(VodSearchActivity vodSearchActivity) {
        this.a = vodSearchActivity;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        return VodSearchActivity.P5(this.a, view, i, keyEvent);
    }
}
