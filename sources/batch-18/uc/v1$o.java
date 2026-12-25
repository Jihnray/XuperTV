package uc;

import com.module.event.LoginSuccessRequestDataEvent;
import core.request.result.LoginResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class v1$o extends kotlin.jvm.internal.l implements ee.l<LoginResult, td.t> {
    public static final v1$o e = new v1$o();

    v1$o() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((LoginResult) obj);
        return td.t.a;
    }

    public final void b(LoginResult loginResult) {
        re.c.d().m(new LoginSuccessRequestDataEvent(false, true, loginResult));
    }
}
