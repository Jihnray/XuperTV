package yc;

import android.view.KeyEvent;
import android.view.View;
import com.vod.view.VodDetailBottomScrollView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class x implements View.OnKeyListener {
    public final /* synthetic */ VodDetailBottomScrollView a;

    public /* synthetic */ x(VodDetailBottomScrollView vodDetailBottomScrollView) {
        this.a = vodDetailBottomScrollView;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        return VodDetailBottomScrollView.W(this.a, view, i, keyEvent);
    }
}
