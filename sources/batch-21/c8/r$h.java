package c8;

import cb.h0;
import core.request.result.GetColumnContentsResult;
import kotlin.jvm.internal.w;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
final class r$h extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {
    final /* synthetic */ r e;
    final /* synthetic */ w<GetColumnContentsResult> f;
    final /* synthetic */ int g;
    final /* synthetic */ Integer h;
    final /* synthetic */ String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    r$h(r rVar, w<GetColumnContentsResult> wVar, int i, Integer num, String str) {
        super(1);
        this.e = rVar;
        this.f = wVar;
        this.g = i;
        this.h = num;
        this.i = str;
    }

    public final void b(Boolean bool) {
        kotlin.jvm.internal.k.e(bool, "it");
        if (bool.booleanValue()) {
            r rVar = this.e;
            Object obj = this.f.a;
            kotlin.jvm.internal.k.c(obj);
            rVar.v0((GetColumnContentsResult) obj, this.g);
            return;
        }
        r rVar2 = this.e;
        r.j4(rVar2, new h0(rVar2, "ioSchedulers"));
        h0 h0VarC4 = r.c4(this.e);
        if (h0VarC4 == null) {
            kotlin.jvm.internal.k.u("mGetColumnContentsModel");
            h0VarC4 = null;
        }
        h0VarC4.b(this.h, this.i, 1, 1000, null, this.g, r.d4(this.e));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Boolean) obj);
        return td.t.a;
    }
}
