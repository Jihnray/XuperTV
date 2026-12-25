package yc;

import android.view.View;
import com.vod.view.VodDetailLeftPanel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class d0 implements View.OnClickListener {
    public final /* synthetic */ VodDetailLeftPanel a;

    public /* synthetic */ d0(VodDetailLeftPanel vodDetailLeftPanel) {
        this.a = vodDetailLeftPanel;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VodDetailLeftPanel.j(this.a, view);
    }
}
