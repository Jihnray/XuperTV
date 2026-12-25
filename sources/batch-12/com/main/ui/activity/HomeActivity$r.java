package com.main.ui.activity;

import com.module.event.ShowErrorMsgEvent;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class HomeActivity$r extends l implements ee.l<String, t> {
    final /* synthetic */ HomeActivity e;
    final /* synthetic */ ShowErrorMsgEvent f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeActivity$r(HomeActivity homeActivity, ShowErrorMsgEvent showErrorMsgEvent) {
        super(1);
        this.e = homeActivity;
        this.f = showErrorMsgEvent;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return t.a;
    }

    public final void invoke(String str) {
        k.f(str, "it");
        if (this.e.isFinishing()) {
            return;
        }
        HomeActivity.x6(this.e, this.f);
    }
}
