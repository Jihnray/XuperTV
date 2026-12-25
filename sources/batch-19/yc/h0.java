package yc;

import com.vod.view.VodDetailLeftPanel;
import core.request.result.AssetData;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class h0 implements Runnable {
    public final /* synthetic */ VodDetailLeftPanel a;
    public final /* synthetic */ AssetData b;

    public /* synthetic */ h0(VodDetailLeftPanel vodDetailLeftPanel, AssetData assetData) {
        this.a = vodDetailLeftPanel;
        this.b = assetData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VodDetailLeftPanel.f(this.a, this.b);
    }
}
