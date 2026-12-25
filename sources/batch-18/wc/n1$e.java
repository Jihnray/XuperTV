package wc;

import com.module.view.MFInfoBar;
import com.vod.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n1$e implements MFInfoBar.c {
    final /* synthetic */ n1 a;

    n1$e(n1 n1Var) {
        this.a = n1Var;
    }

    public void a() {
        n1.Qa(this.a).g();
        ((MFInfoBar) this.a.sa(R.id.mInfoBar)).setStatus(6);
    }

    public void b() {
        n1.Qa(this.a).g();
        ((MFInfoBar) this.a.sa(R.id.mInfoBar)).setStatus(7);
    }

    public void c(int i) {
        hc.e eVarRa = n1.Ra(this.a);
        hc.e eVar = null;
        if (eVarRa == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVarRa = null;
        }
        long j = i;
        hc.e eVarRa2 = n1.Ra(this.a);
        if (eVarRa2 == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVarRa2 = null;
        }
        eVarRa.w(j >= eVarRa2.getDuration() ? j - ((long) 3000) : j);
        hc.e eVarRa3 = n1.Ra(this.a);
        if (eVarRa3 == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVarRa3 = null;
        }
        if (!eVarRa3.s()) {
            hc.e eVarRa4 = n1.Ra(this.a);
            if (eVarRa4 == null) {
                kotlin.jvm.internal.k.u("mVideoView");
                eVarRa4 = null;
            }
            eVarRa4.v();
            n1 n1Var = this.a;
            int i2 = R.id.mInfoBar;
            ((MFInfoBar) n1Var.sa(i2)).setStatus(3);
            if (n1.Za(this.a)) {
                ((MFInfoBar) this.a.sa(i2)).X();
                n1.vb(this.a, false);
            }
        }
        n1 n1Var2 = this.a;
        hc.e eVarRa5 = n1.Ra(n1Var2);
        if (eVarRa5 == null) {
            kotlin.jvm.internal.k.u("mVideoView");
        } else {
            eVar = eVarRa5;
        }
        if (j >= eVar.getDuration()) {
            i -= 3000;
        }
        n1.Cb(n1Var2, i);
    }
}
