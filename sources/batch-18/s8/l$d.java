package s8;

import com.mine.R;
import com.zhy.autolayout.AutoRelativeLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class l$d extends kotlin.jvm.internal.l implements ee.a<td.t> {
    final /* synthetic */ l e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    l$d(l lVar) {
        super(0);
        this.e = lVar;
    }

    public final void b() {
        l.V9(this.e, false);
        ((AutoRelativeLayout) this.e.U9(R.id.mEditLayout)).requestFocus();
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        b();
        return td.t.a;
    }
}
