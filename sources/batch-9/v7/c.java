package v7;

import androidx.fragment.app.o;
import com.module.db.UmengPush;
import core.request.result.LoginResult;
import e9.e;
import ee.l;
import kotlin.jvm.internal.k;
import td.t;
import w7.c1;
import w7.d1;
import w7.g;
import w7.h0;
import w7.n0;
import w7.n1;
import w7.o0;
import w7.q;
import w7.u0;
import w7.x1;
import w7.y;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c {

    public static final class a implements n2.c {
        a() {
        }

        public void a(o oVar, UmengPush umengPush) {
            e eVarC;
            e eVarB;
            k.f(oVar, "fragmentManager");
            x7.a aVar = x7.a.a;
            e eVarB2 = aVar.b();
            if ((eVarB2 != null ? eVarB2.O6() : null) != null && (eVarB = aVar.b()) != null) {
                eVarB.n9();
            }
            if (aVar.c() instanceof d1) {
                e eVarC2 = aVar.c();
                boolean z = false;
                if (eVarC2 != null && eVarC2.B7()) {
                    z = true;
                }
                if (z && (eVarC = aVar.c()) != null) {
                    eVarC.n9();
                }
            }
            d1 d1Var = new d1();
            d1Var.J9(umengPush);
            d1Var.B9(oVar, "RemoteLoginDialog");
            aVar.g(d1Var);
        }

        public void b() {
            x7.a.a.d().clear();
        }

        public void c(o oVar, boolean z, l<? super LoginResult, t> lVar) {
            e eVarB;
            k.f(oVar, "fragmentManager");
            x7.a aVar = x7.a.a;
            e eVarB2 = aVar.b();
            if ((eVarB2 != null ? eVarB2.O6() : null) != null && (eVarB = aVar.b()) != null) {
                eVarB.n9();
            }
            if (k2.a.a.a().P()) {
                n0 n0Var = new n0();
                n0Var.O9(lVar);
                n0Var.P9(z);
                n0Var.B9(oVar, "LoginDialog");
                aVar.f(n0Var);
            }
        }

        public void d(o oVar, boolean z, l<? super LoginResult, t> lVar) {
            k.f(oVar, "fragmentManager");
            x1 x1Var = new x1();
            x1Var.Z9(lVar);
            x1Var.aa(z);
            x1Var.B9(oVar, "SmsLoginDialog");
        }

        public void e(o oVar, boolean z, l<? super LoginResult, t> lVar) {
            k.f(oVar, "fragmentManager");
            u0 u0Var = new u0();
            u0Var.U9(lVar);
            u0Var.V9(z);
            u0Var.B9(oVar, "SmsLoginDialog");
        }

        public void f(o oVar) {
            k.f(oVar, "fragmentManager");
            new y().B9(oVar, "ChangeEmailDialog");
        }

        public void g(o oVar) {
            k.f(oVar, "fragmentManager");
            o0 o0Var = new o0();
            o0Var.B9(oVar, "PasswordModifyDialog");
            o0Var.L9(o0.a.EnumC0013a.MODIFY);
        }

        public void h(o oVar, boolean z, ee.a<t> aVar) {
            k.f(oVar, "fragmentManager");
            q qVar = new q();
            qVar.ga(z);
            qVar.X9(aVar);
            qVar.B9(oVar, "BindPhoneDialog");
        }

        public void i(o oVar, String str, String str2, String str3, ee.a<t> aVar) {
            k.f(oVar, "fragmentManager");
            k.f(str, "realPhone");
            k.f(str2, "mNationCode");
            k.f(str3, "verificationCode");
            n1 n1Var = new n1();
            n1Var.N9(str, str2, str3);
            n1Var.O9(aVar);
            n1Var.B9(oVar, "SetLoginPwdOnVisitorDialog");
        }

        public void j(o oVar) {
            k.f(oVar, "fragmentManager");
            new h0().B9(oVar, "ChangePhoneDialog");
        }

        public void k(o oVar, ee.a<t> aVar, boolean z) {
            k.f(oVar, "fragmentManager");
            k.f(aVar, "callback");
            g gVar = new g();
            gVar.V9(aVar);
            gVar.ba(z);
            gVar.B9(oVar, "BindEmailDialog");
        }

        public void l(o oVar, ee.a<t> aVar) {
            k.f(oVar, "fragmentManager");
            k.f(aVar, "callback");
            c1 c1Var = new c1();
            c1Var.F9(aVar);
            c1Var.w9(false);
            c1Var.B9(oVar, "ReLoginDialog");
        }
    }

    public static final n2.c a() {
        return new a();
    }
}
