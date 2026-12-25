package c8;

import ca.l1;
import cb.j2;
import core.request.result.UserInfo;
import eb.e0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class r$j extends kotlin.jvm.internal.l implements ee.l<String, String> {
    final /* synthetic */ r e;
    final /* synthetic */ boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    r$j(r rVar, boolean z) {
        super(1);
        this.e = rVar;
        this.f = z;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final String invoke(String str) {
        kotlin.jvm.internal.k.f(str, "it");
        eb.p.a.b(0);
        ab.a.a.k((String) l1.b.c().f("key_device_tag", ""));
        r.f4(this.e).k();
        e0 e0Var = e0.a;
        UserInfo userInfoX = e0Var.x();
        String hasPay = userInfoX != null ? userInfoX.getHasPay() : null;
        UserInfo userInfoX2 = e0Var.x();
        j2.i(r.f4(this.e), "merge", k2.a.a.a().k(), new String[]{k9.d.a.h()}, hasPay, userInfoX2 != null ? userInfoX2.getUserIdentity() : null, this.f, false, 64, null);
        return str;
    }
}
