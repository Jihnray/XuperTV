package com.module.basemvp;

import com.module.event.LoginSuccessRequestDataEvent;
import core.request.result.LoginResult;
import kotlin.jvm.internal.l;
import re.c;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class a$e extends l implements ee.l<LoginResult, t> {
    public static final a$e e = new a$e();

    a$e() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((LoginResult) obj);
        return t.a;
    }

    public final void b(LoginResult loginResult) {
        c.d().m(new LoginSuccessRequestDataEvent(true, false, null, 6, null));
    }
}
