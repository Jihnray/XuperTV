package t9;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.R;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c extends c9.c<String> {
    private ee.l<? super Integer, t> e;

    public c() {
        super(R.layout.layout_type_adapter_subtitle, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(TextView textView, View view, boolean z) {
        kotlin.jvm.internal.k.f(textView, "$mTextTitle");
        textView.setSelected(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(c cVar, c9.g gVar, View view) {
        kotlin.jvm.internal.k.f(cVar, "this$0");
        kotlin.jvm.internal.k.f(gVar, "$holder");
        ee.l<? super Integer, t> lVar = cVar.e;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(gVar.getPosition()));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: r, reason: from bridge method before code generation */
    public void e(final c9.g gVar, String str) {
        kotlin.jvm.internal.k.f(gVar, "holder");
        kotlin.jvm.internal.k.f(str, "bean");
        final TextView textView = (TextView) gVar.a(R.id.mTvTitle);
        textView.setText(str);
        ((RecyclerView.f0) gVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: t9.a
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                c.s(textView, view, z);
            }
        });
        ((RecyclerView.f0) gVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: t9.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.t(this.a, gVar, view);
            }
        });
    }

    public final void u(ee.l<? super Integer, t> lVar) {
        kotlin.jvm.internal.k.f(lVar, "listener");
        this.e = lVar;
    }
}
