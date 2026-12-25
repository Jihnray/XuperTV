package v9;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.R;
import com.open.leanback.widget.HorizontalGridView;
import ee.p;
import java.util.Locale;
import kotlin.jvm.internal.l;
import t9.n;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k extends v9.b {
    private final HorizontalGridView a;
    private final TextView b;
    private p<? super Integer, ? super Integer, t> c;
    private final td.f d;

    static final class a extends l implements ee.l<Integer, t> {
        a() {
            super(1);
        }

        public final void b(int i) {
            p pVar = k.this.c;
            if (pVar != null) {
                pVar.invoke(Integer.valueOf(i), 1);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Number) obj).intValue());
            return t.a;
        }
    }

    static final class b extends l implements ee.a<n> {
        public static final b e = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final n invoke() {
            return new n();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(View view) {
        super(view);
        kotlin.jvm.internal.k.f(view, "view");
        View viewFindViewById = ((RecyclerView.f0) this).itemView.findViewById(R.id.mGridView);
        kotlin.jvm.internal.k.e(viewFindViewById, "itemView.findViewById(R.id.mGridView)");
        HorizontalGridView horizontalGridView = (HorizontalGridView) viewFindViewById;
        this.a = horizontalGridView;
        View viewFindViewById2 = ((RecyclerView.f0) this).itemView.findViewById(R.id.mTvTitle);
        kotlin.jvm.internal.k.e(viewFindViewById2, "itemView.findViewById(R.id.mTvTitle)");
        TextView textView = (TextView) viewFindViewById2;
        this.b = textView;
        this.d = td.h.a(b.e);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.height = bd.b.g(72);
        layoutParams.topMargin = bd.b.g(20);
        horizontalGridView.setLayoutParams(layoutParams);
        horizontalGridView.setClipChildren(false);
        horizontalGridView.setClipToPadding(false);
        horizontalGridView.setHorizontalSpacing(bd.b.j(6));
        horizontalGridView.setAdapter(f());
        f().t(new a());
        String string = ((RecyclerView.f0) this).itemView.getContext().getString(R.string.vod_menu_subtitle);
        kotlin.jvm.internal.k.e(string, "itemView.context.getStri…string.vod_menu_subtitle)");
        Locale locale = Locale.US;
        kotlin.jvm.internal.k.e(locale, "US");
        String upperCase = string.toUpperCase(locale);
        kotlin.jvm.internal.k.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
        textView.setText(upperCase);
    }

    private final n f() {
        return (n) this.d.getValue();
    }

    @Override // v9.b
    public void a(boolean z) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (z) {
            this.b.setTextSize(0, bd.b.g(40));
            this.b.setTextColor(((RecyclerView.f0) this).itemView.getContext().getResources().getColor(R.color.color_ffffff));
        } else {
            this.b.setTextSize(0, bd.b.g(32));
            this.b.setTextColor(((RecyclerView.f0) this).itemView.getContext().getResources().getColor(R.color.color_858d94));
        }
        this.b.setLayoutParams(layoutParams);
    }

    @Override // v9.b
    public void b(u9.b bVar) {
        kotlin.jvm.internal.k.f(bVar, "itemData");
        f().n(((u9.h) bVar).a());
    }

    @Override // v9.b
    public void c(p<? super Integer, ? super Integer, t> pVar) {
        kotlin.jvm.internal.k.f(pVar, "listener");
        this.c = pVar;
    }

    @Override // v9.b
    public void d(boolean z) {
        this.a.setVisibility(z ? 0 : 8);
        a(z);
    }

    public final void g(int i) {
        f().u(i);
    }
}
