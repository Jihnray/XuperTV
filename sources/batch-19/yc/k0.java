package yc;

import com.vod.view.VodDetailMenuPanel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class k0 implements Runnable {
    public final /* synthetic */ ia.l a;
    public final /* synthetic */ VodDetailMenuPanel b;

    public /* synthetic */ k0(ia.l lVar, VodDetailMenuPanel vodDetailMenuPanel) {
        this.a = lVar;
        this.b = vodDetailMenuPanel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VodDetailMenuPanel.k(this.a, this.b);
    }
}
