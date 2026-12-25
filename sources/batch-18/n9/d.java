package n9;

import android.view.View;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d extends e<x1.c> {
    private final int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(View view, int i) {
        super(view);
        k.f(view, "view");
        this.i = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n9.e
    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public void g(x1.c cVar) {
        int i = this.i;
        if (i >= 0 && cVar != null) {
            cVar.n(i);
        }
        ((c2.k) this).a.setBackground(cVar);
    }
}
