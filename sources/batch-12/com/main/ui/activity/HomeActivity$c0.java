package com.main.ui.activity;

import com.module.event.LoginSuccessRequestDataEvent;
import core.request.result.LoginResult;
import kotlin.jvm.internal.l;
import re.c;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class HomeActivity$c0 extends l implements ee.l<LoginResult, t> {
    final /* synthetic */ boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeActivity$c0(boolean z) {
        super(1);
        this.e = z;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((LoginResult) obj);
        return t.a;
    }

    public final void b(LoginResult loginResult) {
        c.d().m(new LoginSuccessRequestDataEvent(this.e, true, loginResult));
    }
}
