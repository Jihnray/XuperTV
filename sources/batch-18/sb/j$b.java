package sb;

import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class j$b extends l implements ee.a<t> {
    final /* synthetic */ Exception e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j$b(Exception exc) {
        super(0);
        this.e = exc;
    }

    public final void b() {
        this.e.printStackTrace();
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        b();
        return t.a;
    }
}
