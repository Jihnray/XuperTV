package com.main.ui.activity;

import com.main.R$id;
import com.vod.view.NotificationBar;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class HomeActivity$k extends l implements ee.a<t> {
    final /* synthetic */ HomeActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeActivity$k(HomeActivity homeActivity) {
        super(0);
        this.e = homeActivity;
    }

    public final void b() {
        ((NotificationBar) this.e.g6(R$id.mNotificationBar)).v();
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        b();
        return t.a;
    }
}
