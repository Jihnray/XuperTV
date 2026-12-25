package s8;

import android.content.Context;
import com.advertlib.bean.AdInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class u0$g extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
    final /* synthetic */ u0 e;
    final /* synthetic */ AdInfo f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    u0$g(u0 u0Var, AdInfo adInfo) {
        super(1);
        this.e = u0Var;
        this.f = adInfo;
    }

    public final void b(boolean z) {
        if (z) {
            o0.s sVar = o0.s.a;
            Context contextK8 = this.e.K8();
            kotlin.jvm.internal.k.e(contextK8, "this.requireContext()");
            sVar.i(contextK8, eb.e0.a.y(), m0.a.a.a(), this.f);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b(((Boolean) obj).booleanValue());
        return td.t.a;
    }
}
