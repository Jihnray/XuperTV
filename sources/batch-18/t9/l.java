package t9;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import ca.l1;
import com.module.R;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l extends c9.c<String> {
    private int e;
    private ee.l<? super Integer, t> f;
    private int g;

    public l(int i) {
        super(R.layout.layout_type_adapter_subtitle, null, 2, null);
        this.e = i;
        this.g = ((Number) l1.b.d().f("play_ratio", 0)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(TextView textView, View view, boolean z) {
        kotlin.jvm.internal.k.f(textView, "$mTextTitle");
        textView.setSelected(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(l lVar, c9.g gVar, View view) {
        kotlin.jvm.internal.k.f(lVar, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        ee.l<? super Integer, t> lVar2 = lVar.f;
        if (lVar2 != null) {
            lVar2.invoke(Integer.valueOf(gVar.getPosition()));
        }
        if (lVar.e == 4) {
            lVar.g = gVar.getPosition();
            lVar.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public void e(final c9.g gVar, String str) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(str, "bean");
        final TextView textView = (TextView) gVar.a(R.id.mTvTitle);
        ImageView imageView = (ImageView) gVar.a(R.id.mIvChoose);
        textView.setText(str);
        if (this.e == 4) {
            imageView.setVisibility(this.g == gVar.getPosition() ? 0 : 8);
        }
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: t9.j
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                l.s(textView, view, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: t9.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l.t(this.a, gVar, view);
            }
        });
    }

    public final void u(ee.l<? super Integer, t> lVar) {
        kotlin.jvm.internal.k.f(lVar, "listener");
        this.f = lVar;
    }
}
