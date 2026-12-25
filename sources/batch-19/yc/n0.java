package yc;

import android.view.View;
import com.vod.view.VodDetailMenuPanel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class n0 implements View.OnFocusChangeListener {
    public final /* synthetic */ VodDetailMenuPanel a;

    public /* synthetic */ n0(VodDetailMenuPanel vodDetailMenuPanel) {
        this.a = vodDetailMenuPanel;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        VodDetailMenuPanel.g(this.a, view, z);
    }
}
