package com.main.ui.activity;

import com.main.R$id;
import com.vod.view.NotificationBar;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class HomeActivity$f extends l implements ee.l<Integer, t> {
    final /* synthetic */ HomeActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeActivity$f(HomeActivity homeActivity) {
        super(1);
        this.e = homeActivity;
    }

    public final void b(Integer num) {
        NotificationBar notificationBar = (NotificationBar) this.e.g6(R$id.mNotificationBar);
        k.e(num, "it");
        notificationBar.setMsgNumber(num.intValue());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Integer) obj);
        return t.a;
    }
}
