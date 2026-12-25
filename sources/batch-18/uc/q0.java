package uc;

import android.view.KeyEvent;
import android.view.View;
import com.vod.ui.activity.RestrictLevelSearchActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class q0 implements View.OnKeyListener {
    public final /* synthetic */ RestrictLevelSearchActivity a;

    public /* synthetic */ q0(RestrictLevelSearchActivity restrictLevelSearchActivity) {
        this.a = restrictLevelSearchActivity;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        return RestrictLevelSearchActivity.P5(this.a, view, i, keyEvent);
    }
}
