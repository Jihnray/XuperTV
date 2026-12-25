package m9;

import android.app.Dialog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class h1$d extends kotlin.jvm.internal.l implements ee.a<td.t> {
    final /* synthetic */ h1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    h1$d(h1 h1Var) {
        super(0);
        this.e = h1Var;
    }

    public final void b() {
        Dialog dialogP9 = this.e.p9();
        if (dialogP9 != null) {
            dialogP9.cancel();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        b();
        return td.t.a;
    }
}
