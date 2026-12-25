package wc;

import com.module.view.MFInfoBar;
import com.vod.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class n1$z extends kotlin.jvm.internal.l implements ee.l<Integer, td.t> {
    final /* synthetic */ mc.i1 e;
    final /* synthetic */ n1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    n1$z(mc.i1 i1Var, n1 n1Var) {
        super(1);
        this.e = i1Var;
        this.f = n1Var;
    }

    public final void b(int i) {
        if (this.e.s() != i) {
            vc.d dVarJa = n1.Ja(this.f);
            if (dVarJa != null) {
                dVarJa.m9();
            }
            ((MFInfoBar) this.f.sa(R.id.mInfoBar)).setStatus(0);
            n1 n1Var = this.f;
            n1.Db(n1Var, n1.Ka(n1Var), i);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b(((Number) obj).intValue());
        return td.t.a;
    }
}
