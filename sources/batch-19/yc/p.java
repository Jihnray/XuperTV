package yc;

import android.view.View;
import com.vod.view.NotificationBar;
import com.widget.custom.CustomLinearLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class p implements CustomLinearLayout.OnItemClickListener {
    public final /* synthetic */ NotificationBar a;

    public /* synthetic */ p(NotificationBar notificationBar) {
        this.a = notificationBar;
    }

    public final void onItemClick(View view) {
        NotificationBar.e(this.a, view);
    }
}
