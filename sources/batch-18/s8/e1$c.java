package s8;

import com.mine.R;
import com.zhy.autolayout.AutoRelativeLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class e1$c extends kotlin.jvm.internal.l implements ee.a<td.t> {
    final /* synthetic */ e1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e1$c(e1 e1Var) {
        super(0);
        this.e = e1Var;
    }

    public final void b() {
        e1.V9(this.e, false);
        ((AutoRelativeLayout) this.e.U9(R.id.mEditLayout)).requestFocus();
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        b();
        return td.t.a;
    }
}
