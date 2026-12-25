package yc;

import android.view.View;
import com.vod.view.VodDetailMenuPanel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class m0 implements View.OnClickListener {
    public final /* synthetic */ VodDetailMenuPanel a;

    public /* synthetic */ m0(VodDetailMenuPanel vodDetailMenuPanel) {
        this.a = vodDetailMenuPanel;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VodDetailMenuPanel.l(this.a, view);
    }
}
