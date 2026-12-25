package uc;

import com.module.event.ShowErrorMsgEvent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class v1$k extends kotlin.jvm.internal.l implements ee.l<String, td.t> {
    final /* synthetic */ v1 e;
    final /* synthetic */ ShowErrorMsgEvent f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    v1$k(v1 v1Var, ShowErrorMsgEvent showErrorMsgEvent) {
        super(1);
        this.e = v1Var;
        this.f = showErrorMsgEvent;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return td.t.a;
    }

    public final void invoke(String str) {
        kotlin.jvm.internal.k.f(str, "it");
        if (this.e.isFinishing()) {
            return;
        }
        v1.g6(this.e, this.f);
    }
}
