package m9;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h1$b extends RecyclerView.u {
    final /* synthetic */ h1 a;

    h1$b(h1 h1Var) {
        this.a = h1Var;
    }

    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Context contextG6;
        kotlin.jvm.internal.k.f(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            Context contextG7 = this.a.G6();
            if (contextG7 == null || m0.e.a(contextG7)) {
                return;
            }
            com.bumptech.glide.c.u(contextG7).q();
            return;
        }
        if ((i != 1 && i != 2) || (contextG6 = this.a.G6()) == null || m0.e.a(contextG6)) {
            return;
        }
        com.bumptech.glide.c.u(contextG6).p();
    }
}
