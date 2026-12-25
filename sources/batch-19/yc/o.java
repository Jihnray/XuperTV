package yc;

import com.vod.view.NotificationBar;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class o implements Runnable {
    public final /* synthetic */ NotificationBar a;

    public /* synthetic */ o(NotificationBar notificationBar) {
        this.a = notificationBar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NotificationBar.d(this.a);
    }
}
