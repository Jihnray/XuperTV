package wc;

import com.module.view.MFInfoBar;
import com.titan.ranger.bean.Program;
import com.vod.R;
import com.zhy.autolayout.AutoFrameLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n1$w implements ja.a {
    final /* synthetic */ n1 a;
    final /* synthetic */ Program b;

    n1$w(n1 n1Var, Program program) {
        this.a = n1Var;
        this.b = program;
    }

    @Override // ja.a
    public void a() {
        AutoFrameLayout autoFrameLayout;
        hc.e eVarRa = n1.Ra(this.a);
        if (eVarRa == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVarRa = null;
        }
        eVarRa.setVisibility(0);
        ja.g gVarXa = n1.xa(this.a);
        if (gVarXa != null && (autoFrameLayout = (AutoFrameLayout) this.a.sa(R.id.mFlRoot)) != null) {
            autoFrameLayout.removeView(gVarXa);
        }
        n1.fb(this.a, null);
        if (n1.Ga(this.a)) {
            n1 n1Var = this.a;
            int i = R.id.mInfoBar;
            if (!((MFInfoBar) n1Var.sa(i)).m0()) {
                ((MFInfoBar) this.a.sa(i)).A0();
            }
        }
        if (!n1.Ya(this.a) || n1.Ta(this.a) == null) {
            n1.Cd(this.a, this.b, false, false, 6, null);
            return;
        }
        n1.sb(this.a, false);
        n1 n1Var2 = this.a;
        Program programTa = n1.Ta(n1Var2);
        kotlin.jvm.internal.k.c(programTa);
        n1.Cd(n1Var2, programTa, false, false, 6, null);
    }
}
