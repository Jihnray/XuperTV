package wc;

import com.module.view.MFInfoBar;
import com.titan.ranger.bean.Program;
import com.vod.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class n1$c0 extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
    final /* synthetic */ n1 e;
    final /* synthetic */ boolean f;
    final /* synthetic */ boolean g;
    final /* synthetic */ Program h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    n1$c0(n1 n1Var, boolean z, boolean z2, Program program) {
        super(1);
        this.e = n1Var;
        this.f = z;
        this.g = z2;
        this.h = program;
    }

    public final void b(Boolean bool) {
        kotlin.jvm.internal.k.e(bool, "hasCache");
        if (bool.booleanValue()) {
            n1.ya(this.e);
            return;
        }
        n1.ub(this.e, false);
        n1.yb(this.e, false);
        if (!this.f && !this.g) {
            ((MFInfoBar) this.e.sa(R.id.mInfoBar)).J0();
        }
        if (this.g) {
            ((MFInfoBar) this.e.sa(R.id.mInfoBar)).setStatus(0);
        }
        hc.e eVarRa = n1.Ra(this.e);
        if (eVarRa == null) {
            kotlin.jvm.internal.k.u("mVideoView");
            eVarRa = null;
        }
        Program program = this.h;
        eVarRa.A(program, program.getName(), this.h.getBuss());
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Boolean) obj);
        return td.t.a;
    }
}
