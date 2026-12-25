package t9;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.R;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g extends c9.c<String> {
    private int e;
    private ee.l<? super Integer, t> f;
    private int g;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[yb.b.values().length];
            try {
                iArr[yb.b.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public g(int i) {
        super(R.layout.layout_type_adapter_subtitle, null, 2, null);
        this.e = i;
        this.g = u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(TextView textView, View view, boolean z) {
        kotlin.jvm.internal.k.f(textView, "$mTextTitle");
        textView.setSelected(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(g gVar, c9.g gVar2, View view) {
        kotlin.jvm.internal.k.f(gVar, "this$0");
        kotlin.jvm.internal.k.f(gVar2, "$holder");
        if (gVar.g != gVar2.getPosition()) {
            ee.l<? super Integer, t> lVar = gVar.f;
            if (lVar != null) {
                lVar.invoke(Integer.valueOf(gVar2.getPosition()));
            }
            gVar.g = gVar2.getPosition();
            gVar.notifyDataSetChanged();
        }
    }

    private final int u() {
        return a.a[(this.e == 2 ? gc.b.a.g() : gc.b.a.h()).ordinal()] == 1 ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public void e(final c9.g gVar, String str) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(str, "bean");
        final TextView textView = (TextView) gVar.a(R.id.mTvTitle);
        ImageView imageView = (ImageView) gVar.a(R.id.mIvChoose);
        textView.setText(str);
        imageView.setVisibility(this.g == gVar.getPosition() ? 0 : 8);
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: t9.e
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                g.s(textView, view, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: t9.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.t(this.a, gVar, view);
            }
        });
    }

    public final void v(ee.l<? super Integer, t> lVar) {
        kotlin.jvm.internal.k.f(lVar, "listener");
        this.f = lVar;
    }

    public final void w() {
        this.g = u();
        notifyDataSetChanged();
    }
}
