package uc;

import com.open.leanback.widget.HorizontalGridView;
import com.vod.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class v1$g extends kotlin.jvm.internal.l implements ee.a<td.t> {
    final /* synthetic */ v1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    v1$g(v1 v1Var) {
        super(0);
        this.e = v1Var;
    }

    public final void b() {
        c9.y yVarC6 = v1.c6(this.e);
        if (yVarC6 != null) {
            yVarC6.n(false);
        }
        v1 v1Var = this.e;
        int i = R.id.mGridTab;
        ((HorizontalGridView) v1Var.Z5(i)).requestFocus();
        ((HorizontalGridView) this.e.Z5(i)).setSelectedPositionSmooth(v1.b6(this.e));
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        b();
        return td.t.a;
    }
}
