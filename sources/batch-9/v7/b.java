package v7;

import android.app.Dialog;
import android.content.DialogInterface;
import androidx.fragment.app.o;
import com.module.db.UmengPush;
import core.request.result.LoginResult;
import e9.e;
import ee.l;
import kotlin.jvm.internal.k;
import td.t;
import w7.d1;
import w7.k1;
import w7.l0;
import w7.l1;
import w7.n0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b {

    public static final class a implements aa.a {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(DialogInterface dialogInterface) {
            x7.a.a.f(null);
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

        public void b(o oVar, boolean z) {
            k.f(oVar, "fragmentManager");
            if (k2.a.a.a().P()) {
                l1 l1Var = new l1();
                l1Var.F9(z);
                l1Var.B9(oVar, "SelectRetrieveMethodDialog");
            } else {
                k1 k1Var = new k1();
                k1Var.P9(z);
                k1Var.B9(oVar, "RetrievePasswordDialog");
            }
        }

        public void c(o oVar, boolean z, String str, l<? super LoginResult, t> lVar) {
            Dialog dialogP9;
            e eVarB;
            k.f(oVar, "fragmentManager");
            k.f(str, "errorCode");
            x7.a aVar = x7.a.a;
            e eVarB2 = aVar.b();
            if ((eVarB2 != null ? eVarB2.O6() : null) != null && (eVarB = aVar.b()) != null) {
                eVarB.n9();
            }
            if (k2.a.a.a().P()) {
                n0 n0Var = new n0();
                n0Var.O9(lVar);
                n0Var.P9(z);
                n0Var.Q9(str);
                n0Var.B9(oVar, "LoginDialog");
                aVar.f(n0Var);
            } else {
                l0 l0Var = new l0();
                l0Var.M9(lVar);
                l0Var.N9(z);
                l0Var.O9(str);
                l0Var.B9(oVar, "LoginDialog");
                aVar.f(l0Var);
            }
            e eVarB3 = aVar.b();
            if (eVarB3 == null || (dialogP9 = eVarB3.p9()) == null) {
                return;
            }
            dialogP9.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: v7.a
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    b.a.e(dialogInterface);
                }
            });
        }
    }

    public static final aa.a a() {
        return new a();
    }
}
