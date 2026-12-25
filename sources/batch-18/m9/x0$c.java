package m9;

import com.module.event.LoginSuccessRequestDataEvent;
import core.request.result.LoginResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class x0$c extends kotlin.jvm.internal.l implements ee.l<LoginResult, td.t> {
    public static final x0$c e = new x0$c();

    x0$c() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((LoginResult) obj);
        return td.t.a;
    }

    public final void b(LoginResult loginResult) {
        re.c.d().m(new LoginSuccessRequestDataEvent(true, false, null, 6, null));
    }
}
