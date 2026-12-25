package yc;

import android.view.View;
import com.vod.view.VodDetailLeftPanel;
import core.request.result.AssetData;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class b0 implements View.OnClickListener {
    public final /* synthetic */ VodDetailLeftPanel a;
    public final /* synthetic */ AssetData b;

    public /* synthetic */ b0(VodDetailLeftPanel vodDetailLeftPanel, AssetData assetData) {
        this.a = vodDetailLeftPanel;
        this.b = assetData;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VodDetailLeftPanel.d(this.a, this.b, view);
    }
}
