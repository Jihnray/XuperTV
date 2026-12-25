package uc;

import com.vod.R;
import com.vod.view.NotificationBar;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class v1$c extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
    final /* synthetic */ v1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    v1$c(v1 v1Var) {
        super(1);
        this.e = v1Var;
    }

    public final void b(Integer num) {
        NotificationBar notificationBar = (NotificationBar) this.e.Z5(R.id.mNotificationBar);
        kotlin.jvm.internal.k.e(num, "it");
        notificationBar.setMsgNumber(num.intValue());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Integer) obj);
        return td.t.a;
    }
}
