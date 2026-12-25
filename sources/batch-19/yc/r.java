package yc;

import android.view.KeyEvent;
import android.view.View;
import com.vod.view.NotificationBar;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class r implements View.OnKeyListener {
    public final /* synthetic */ NotificationBar a;

    public /* synthetic */ r(NotificationBar notificationBar) {
        this.a = notificationBar;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        return NotificationBar.h(this.a, view, i, keyEvent);
    }
}
