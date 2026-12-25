package c9;

import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h {
    private final View a;
    private final SparseArray<View> b;
    private int c;

    public h(View view) {
        kotlin.jvm.internal.k.f(view, "itemView");
        this.a = view;
        this.b = new SparseArray<>();
        bd.b.a(view);
    }

    public final View a() {
        return this.a;
    }

    public final int b() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T c(int i) {
        T t = (T) ((View) this.b.get(i));
        if (t != null) {
            return t;
        }
        T t2 = (T) this.a.findViewById(i);
        this.b.put(i, (View) t2);
        return t2;
    }

    public final void d(int i) {
        this.c = i;
    }

    public final h e(int i, String str) {
        TextView textView = (TextView) c(i);
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        return this;
    }

    public final h f(int i, boolean z) {
        int i2;
        View view = (View) c(i);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        view.setVisibility(i2);
        return this;
    }
}
