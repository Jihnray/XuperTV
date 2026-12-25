package yc;

import android.view.View;
import com.vod.view.VodDetailLeftPanel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class g0 implements View.OnFocusChangeListener {
    public final /* synthetic */ VodDetailLeftPanel a;

    public /* synthetic */ g0(VodDetailLeftPanel vodDetailLeftPanel) {
        this.a = vodDetailLeftPanel;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        VodDetailLeftPanel.h(this.a, view, z);
    }
}
