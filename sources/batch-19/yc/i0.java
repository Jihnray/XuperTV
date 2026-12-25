package yc;

import com.vod.view.VodDetailMenuPanel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class i0 implements Runnable {
    public final /* synthetic */ VodDetailMenuPanel a;
    public final /* synthetic */ ia.l b;

    public /* synthetic */ i0(VodDetailMenuPanel vodDetailMenuPanel, ia.l lVar) {
        this.a = vodDetailMenuPanel;
        this.b = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VodDetailMenuPanel.e(this.a, this.b);
    }
}
