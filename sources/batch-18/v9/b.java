package v9;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import ee.p;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class b extends RecyclerView.f0 {
    public abstract void a(boolean z);

    public abstract void b(u9.b bVar);

    public abstract void c(p<? super Integer, ? super Integer, t> pVar);

    public abstract void d(boolean z);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View view) {
        super(view);
        kotlin.jvm.internal.k.f(view, "itemView");
        bd.b.e(view);
    }
}
