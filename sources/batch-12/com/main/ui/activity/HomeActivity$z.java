package com.main.ui.activity;

import androidx.fragment.app.o;
import com.module.event.CloseForceBindEvent;
import com.module.event.LoginSuccessRequestDataEvent;
import core.request.result.LoginResult;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import ob.i;
import re.c;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class HomeActivity$z extends l implements ee.a<t> {
    final /* synthetic */ HomeActivity e;

    static final class a extends l implements ee.l<LoginResult, t> {
        public static final a e = new a();

        a() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((LoginResult) obj);
            return t.a;
        }

        public final void b(LoginResult loginResult) {
            c.d().m(new CloseForceBindEvent());
            c.d().m(new LoginSuccessRequestDataEvent(true, false, null, 6, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeActivity$z(HomeActivity homeActivity) {
        super(0);
        this.e = homeActivity;
    }

    public final void b() {
        aa.a aVar = (aa.a) i.e(aa.a.class, new Object[0]);
        if (aVar != null) {
            o oVarA4 = this.e.a4();
            k.e(oVarA4, "supportFragmentManager");
            aa.a.a.a(aVar, oVarA4, true, null, a.e, 4, null);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        b();
        return t.a;
    }
}
