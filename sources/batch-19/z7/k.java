package z7;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.main.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k extends RecyclerView.f0 {
    private ImageView a;
    private TextView b;
    private com.open.leanback.widget.a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(View view) {
        super(view);
        kotlin.jvm.internal.k.f(view, "itemView");
        View viewFindViewById = view.findViewById(R.id.mImageIcon);
        kotlin.jvm.internal.k.d(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        this.a = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.mTitleText);
        kotlin.jvm.internal.k.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.b = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.mRvFreeList);
        kotlin.jvm.internal.k.d(viewFindViewById3, "null cannot be cast to non-null type com.open.leanback.widget.BaseGridView");
        this.c = (com.open.leanback.widget.a) viewFindViewById3;
    }

    public final ImageView a() {
        return this.a;
    }

    public final com.open.leanback.widget.a b() {
        return this.c;
    }

    public final TextView c() {
        return this.b;
    }
}
