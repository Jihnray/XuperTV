package sb;

import android.content.Context;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class c$b extends l implements ee.a<t> {
    final /* synthetic */ c e;
    final /* synthetic */ Context f;
    final /* synthetic */ Fragment g;
    final /* synthetic */ int h;
    final /* synthetic */ wb.b i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    c$b(c cVar, Context context, Fragment fragment, int i, wb.b bVar) {
        super(0);
        this.e = cVar;
        this.f = context;
        this.g = fragment;
        this.h = i;
        this.i = bVar;
    }

    public final void b() {
        c.e(this.e, false);
        this.e.m(this.f, this.g, this.h, this.i);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        b();
        return t.a;
    }
}
