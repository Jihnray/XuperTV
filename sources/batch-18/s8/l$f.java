package s8;

import android.content.Context;
import com.mine.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l$f implements i9.e.a {
    final /* synthetic */ l a;
    final /* synthetic */ boolean b;

    public void a3() {
    }

    public void f2() {
    }

    l$f(l lVar, boolean z) {
        this.a = lVar;
        this.b = z;
    }

    public void s2() {
        j9.d.b bVar = j9.d.d;
        Context contextG6 = this.a.G6();
        kotlin.jvm.internal.k.c(contextG6);
        Context contextG7 = this.a.G6();
        kotlin.jvm.internal.k.c(contextG7);
        String string = contextG7.getString(R.string.pwd_set_suc);
        kotlin.jvm.internal.k.e(string, "context!!.getString(R.string.pwd_set_suc)");
        j9.d.b.f(bVar, contextG6, string, false, 4, null);
        l.W9(this.a, this.b);
    }

    public void m0() {
        i9.e.a.a.a(this);
    }
}
