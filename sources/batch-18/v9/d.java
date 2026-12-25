package v9;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.o;
import androidx.recyclerview.widget.RecyclerView;
import com.module.R;
import com.open.leanback.widget.HorizontalGridView;
import ee.p;
import java.util.Locale;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d extends v9.b {
    private final RecyclerView a;
    private final HorizontalGridView b;
    private final TextView c;
    private p<? super Integer, ? super Integer, t> d;
    private t9.c e;
    private b f;

    static final class a extends l implements ee.l<Integer, t> {
        a() {
            super(1);
        }

        public final void b(int i) {
            p pVar = d.this.d;
            if (pVar != null) {
                pVar.invoke(Integer.valueOf(i), 2);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Number) obj).intValue());
            return t.a;
        }
    }

    public static final class b extends RecyclerView.u {
        final /* synthetic */ View b;

        b(View view) {
            this.b = view;
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            kotlin.jvm.internal.k.f(recyclerView, "recyclerView");
            if (i == 0) {
                d.this.h(this.b);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(View view, RecyclerView recyclerView) {
        super(view);
        kotlin.jvm.internal.k.f(view, "itemView");
        kotlin.jvm.internal.k.f(recyclerView, "parent");
        this.a = recyclerView;
        View viewFindViewById = view.findViewById(R.id.mGridView);
        kotlin.jvm.internal.k.e(viewFindViewById, "itemView.findViewById(R.id.mGridView)");
        HorizontalGridView horizontalGridView = (HorizontalGridView) viewFindViewById;
        this.b = horizontalGridView;
        View viewFindViewById2 = view.findViewById(R.id.mTvTitle);
        kotlin.jvm.internal.k.e(viewFindViewById2, "itemView.findViewById(R.id.mTvTitle)");
        TextView textView = (TextView) viewFindViewById2;
        this.c = textView;
        this.f = new b(view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.height = bd.b.g(72);
        layoutParams.topMargin = bd.b.g(20);
        horizontalGridView.setLayoutParams(layoutParams);
        horizontalGridView.setClipChildren(false);
        horizontalGridView.setClipToPadding(false);
        horizontalGridView.setHorizontalSpacing(bd.b.j(6));
        String string = view.getContext().getString(R.string.vod_menu_audio);
        kotlin.jvm.internal.k.e(string, "itemView.context.getStri…(R.string.vod_menu_audio)");
        Locale locale = Locale.US;
        kotlin.jvm.internal.k.e(locale, "US");
        String upperCase = string.toUpperCase(locale);
        kotlin.jvm.internal.k.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
        textView.setText(upperCase);
        t9.c cVar = new t9.c();
        this.e = cVar;
        horizontalGridView.setAdapter(cVar);
        this.e.u(new a());
        if (ia.l.P0.b(ia.l.c.n)) {
            return;
        }
        recyclerView.addOnScrollListener(this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(final View view) {
        ia.l.a aVar = ia.l.P0;
        if (aVar.a() || aVar.b(ia.l.c.n)) {
            return;
        }
        aVar.c(true);
        view.postDelayed(new Runnable() { // from class: v9.c
            @Override // java.lang.Runnable
            public final void run() {
                d.i(this.a, view);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(d dVar, View view) {
        kotlin.jvm.internal.k.f(dVar, "this$0");
        kotlin.jvm.internal.k.f(view, "$securityView");
        if (((RecyclerView.f0) dVar).itemView.hasFocus()) {
            ia.l lVar = new ia.l();
            lVar.ba(view);
            lVar.Z9(ia.l.b.d);
            lVar.Y9(bd.b.j(20), bd.b.g(20));
            lVar.X9(R.layout.layout_guide_vod_play_subtitle);
            String string = view.getContext().getString(R.string.dialog_guide_ok);
            kotlin.jvm.internal.k.e(string, "securityView.context.get…R.string.dialog_guide_ok)");
            lVar.V9(string);
            Context context = view.getContext();
            kotlin.jvm.internal.k.d(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            o oVarA4 = ((androidx.fragment.app.e) context).a4();
            kotlin.jvm.internal.k.e(oVarA4, "securityView.context as …y).supportFragmentManager");
            lVar.B9(oVarA4, "GuideDialog");
            ia.l.P0.d(ia.l.c.n, true);
        }
    }

    @Override // v9.b
    public void a(boolean z) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (z) {
            if (!ia.l.P0.b(ia.l.c.n)) {
                this.a.smoothScrollBy(0, 10);
            }
            this.c.setTextSize(0, bd.b.g(40));
            this.c.setTextColor(((RecyclerView.f0) this).itemView.getContext().getResources().getColor(R.color.color_ffffff));
        } else {
            this.c.setTextSize(0, bd.b.g(32));
            this.c.setTextColor(((RecyclerView.f0) this).itemView.getContext().getResources().getColor(R.color.color_858d94));
        }
        this.c.setLayoutParams(layoutParams);
    }

    @Override // v9.b
    public void b(u9.b bVar) {
        kotlin.jvm.internal.k.f(bVar, "itemData");
        this.e.l(((u9.c) bVar).a());
    }

    @Override // v9.b
    public void c(p<? super Integer, ? super Integer, t> pVar) {
        kotlin.jvm.internal.k.f(pVar, "listener");
        this.d = pVar;
    }

    @Override // v9.b
    public void d(boolean z) {
        this.b.setVisibility(z ? 0 : 8);
        a(z);
    }
}
