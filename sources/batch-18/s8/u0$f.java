package s8;

import core.request.result.PackageInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class u0$f extends kotlin.jvm.internal.l implements ee.l<PackageInfo, td.t> {
    final /* synthetic */ u0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    u0$f(u0 u0Var) {
        super(1);
        this.e = u0Var;
    }

    public final void b(PackageInfo packageInfo) {
        kotlin.jvm.internal.k.f(packageInfo, "it");
        u0.fa(this.e, packageInfo);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((PackageInfo) obj);
        return td.t.a;
    }
}
