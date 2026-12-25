package com.main.ui.activity;

import android.content.Context;
import androidx.fragment.app.o;
import c8.r;
import ca.d1;
import com.module.R$string;
import com.module.event.LoginSuccessRequestDataEvent;
import core.request.result.LoginResult;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import m9.t0;
import m9.v;
import ob.i;
import re.c;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class HomeActivity$v implements v.b {
    final /* synthetic */ HomeActivity a;
    final /* synthetic */ v b;

    public static final class a implements t0.a {
        final /* synthetic */ HomeActivity a;

        @Override // m9.t0.a
        public void b(t0 t0Var) {
            k.f(t0Var, "dialog");
        }

        a(HomeActivity homeActivity) {
            this.a = homeActivity;
        }

        @Override // m9.t0.a
        public void a(t0 t0Var) {
            k.f(t0Var, "dialog");
            ((r) this.a.h5()).x0();
        }
    }

    public static final class b implements t0.a {
        final /* synthetic */ HomeActivity a;
        final /* synthetic */ v b;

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

        b(HomeActivity homeActivity, v vVar) {
            this.a = homeActivity;
            this.b = vVar;
        }

        @Override // m9.t0.a
        public void a(t0 t0Var) {
            k.f(t0Var, "dialog");
            v vVarM6 = HomeActivity.m6(this.a);
            if (vVarM6 != null) {
                vVarM6.n9();
            }
            aa.a aVar = (aa.a) i.e(aa.a.class, new Object[0]);
            if (aVar != null) {
                o oVarO6 = this.b.O6();
                k.c(oVarO6);
                aa.a.a.a(aVar, oVarO6, true, null, a.e, 4, null);
            }
        }
    }

    HomeActivity$v(HomeActivity homeActivity, v vVar) {
        this.a = homeActivity;
        this.b = vVar;
    }

    @Override // m9.v.b
    public void Z() {
        v vVarM6 = HomeActivity.m6(this.a);
        if (vVarM6 != null) {
            vVarM6.n9();
        }
        ((r) this.a.h5()).k();
    }

    @Override // m9.v.b
    public void a0() {
        String string;
        String string2;
        d1 d1Var = d1.a;
        o oVarL8 = this.b.L8();
        k.e(oVarL8, "requireFragmentManager()");
        Context contextG6 = this.b.G6();
        if (contextG6 == null || (string = contextG6.getString(R$string.operation_failed_tips)) == null) {
            string = "";
        }
        Context contextG7 = this.b.G6();
        if (contextG7 == null || (string2 = contextG7.getString(R$string.commmon_confirm_text)) == null) {
            string2 = "";
        }
        d1Var.i(oVarL8, string, "", string2, true, new a(this.a), (384 & 64) != 0, (384 & 128) != 0 ? "" : null, (384 & 256) != 0);
    }

    @Override // m9.v.b
    public void b0() {
        String string;
        String string2;
        d1 d1Var = d1.a;
        o oVarL8 = this.b.L8();
        k.e(oVarL8, "requireFragmentManager()");
        Context contextG6 = this.b.G6();
        if (contextG6 == null || (string = contextG6.getString(R$string.login_invaild_text)) == null) {
            string = "";
        }
        Context contextG7 = this.b.G6();
        if (contextG7 == null || (string2 = contextG7.getString(R$string.commmon_refresh_text)) == null) {
            string2 = "";
        }
        d1Var.i(oVarL8, string, "", string2, true, new b(this.a, this.b), (384 & 64) != 0, (384 & 128) != 0 ? "" : null, (384 & 256) != 0);
    }
}
