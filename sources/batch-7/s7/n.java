package s7;

import com.live.view.player.LivePlayerController;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class n implements Runnable {
    public final /* synthetic */ LivePlayerController a;

    public /* synthetic */ n(LivePlayerController livePlayerController) {
        this.a = livePlayerController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LivePlayerController.a(this.a);
    }
}
