package g8;

import core.request.result.ChildColumn;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class c$c extends l implements ee.l<ChildColumn, t> {
    final /* synthetic */ c e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    c$c(c cVar) {
        super(1);
        this.e = cVar;
    }

    public final void b(ChildColumn childColumn) {
        b8.a aVar = (b8.a) this.e.u9();
        int id2 = childColumn.getId();
        c$a c_a = c.N0;
        aVar.K2(id2, "2", c_a.b(), 1, Integer.valueOf(c_a.b()), 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((ChildColumn) obj);
        return t.a;
    }
}
