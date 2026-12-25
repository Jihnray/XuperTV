package c9;

import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g extends RecyclerView.f0 {
    private final SparseArray<View> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(View view, boolean z) {
        super(view);
        kotlin.jvm.internal.k.f(view, "itemView");
        this.a = new SparseArray<>();
        if (z) {
            bd.b.a(view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T a(int i) {
        T t = (T) ((View) this.a.get(i));
        if (t != null) {
            return t;
        }
        T t2 = (T) ((RecyclerView.f0) this).itemView.findViewById(i);
        this.a.put(i, (View) t2);
        return t2;
    }

    public final g b(int i, View.OnClickListener onClickListener) {
        kotlin.jvm.internal.k.f(onClickListener, "clickListener");
        ((View) a(i)).setOnClickListener(onClickListener);
        return this;
    }

    public final g c(int i, String str) {
        TextView textView = (TextView) a(i);
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        return this;
    }

    public final g d(int i, int i2) {
        ((View) a(i)).setVisibility(i2);
        return this;
    }

    public final g e(int i, boolean z) {
        int i2;
        View view = (View) a(i);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        view.setVisibility(i2);
        return this;
    }
}
