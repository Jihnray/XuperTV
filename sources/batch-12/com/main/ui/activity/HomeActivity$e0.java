package com.main.ui.activity;

import androidx.fragment.app.o;
import com.module.event.LoginSuccessRequestDataEvent;
import core.request.result.LoginResult;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import m9.t0;
import ob.i;
import re.c;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class HomeActivity$e0 implements t0.a {
    final /* synthetic */ HomeActivity a;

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
            c.d().m(new LoginSuccessRequestDataEvent(true, false, null, 6, null));
        }
    }

    @Override // m9.t0.a
    public void b(t0 t0Var) {
        k.f(t0Var, "dialog");
    }

    HomeActivity$e0(HomeActivity homeActivity) {
        this.a = homeActivity;
    }

    @Override // m9.t0.a
    public void a(t0 t0Var) {
        k.f(t0Var, "dialog");
        aa.a aVar = (aa.a) i.e(aa.a.class, new Object[0]);
        if (aVar != null) {
            o oVarA4 = this.a.a4();
            k.e(oVarA4, "supportFragmentManager");
            aa.a.a.a(aVar, oVarA4, false, null, a.e, 4, null);
        }
    }
}
