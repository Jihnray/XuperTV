package wc;

import android.content.Context;
import android.view.KeyEvent;
import com.vod.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n1$d implements ca.z0.a {
    final /* synthetic */ n1 a;

    public void a(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
    }

    n1$d(n1 n1Var) {
        this.a = n1Var;
    }

    public void b(boolean z, boolean z2, String str) {
        ia.w0 w0VarIa;
        kotlin.jvm.internal.k.f(str, "errCode");
        if (z2) {
            return;
        }
        hc.e eVarRa = n1.Ra(this.a);
        if (eVarRa == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVarRa = null;
        }
        if (!eVarRa.s()) {
            if (z) {
                Context contextG6 = this.a.G6();
                if (contextG6 != null) {
                    ca.o1 o1Var = ca.o1.a;
                    String string = contextG6.getString(R.string.nd_stable_connect);
                    kotlin.jvm.internal.k.e(string, "it.getString(R.string.nd_stable_connect)");
                    ca.o1.f(o1Var, contextG6, string, 1, 0, 8, null);
                    return;
                }
                return;
            }
            boolean z3 = gc.b.a.f() == 2;
            if (n1.Ia(this.a) == null) {
                n1 n1Var = this.a;
                Context contextG7 = this.a.G6();
                kotlin.jvm.internal.k.c(contextG7);
                n1.nb(n1Var, new ia.w0(contextG7, z3));
            }
            ia.w0 w0VarIa2 = n1.Ia(this.a);
            if (!((w0VarIa2 == null || w0VarIa2.isShowing()) ? false : true) || (w0VarIa = n1.Ia(this.a)) == null) {
                return;
            }
            w0VarIa.show();
        }
    }
}
