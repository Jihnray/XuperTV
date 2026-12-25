package s8;

import core.request.result.SubscribeData;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class e1$d extends kotlin.jvm.internal.l implements ee.p<Boolean, SubscribeData, td.t> {
    final /* synthetic */ e1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e1$d(e1 e1Var) {
        super(2);
        this.e = e1Var;
    }

    public final void b(boolean z, SubscribeData subscribeData) {
        kotlin.jvm.internal.k.f(subscribeData, "bean");
        if (!z) {
            this.e.Y9(subscribeData);
        } else {
            if (ca.j.a.a()) {
                return;
            }
            this.e.X9(subscribeData);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        b(((Boolean) obj).booleanValue(), (SubscribeData) obj2);
        return td.t.a;
    }
}
