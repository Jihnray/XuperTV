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
public final class g extends v9.b {
    private final RecyclerView a;
    private final HorizontalGridView b;
    private final TextView c;
    private p<? super Integer, ? super Integer, t> d;
    private t9.i e;
    private b f;

    static final class a extends l implements ee.l<Integer, t> {
        a() {
            super(1);
        }

        public final void b(int i) {
            p pVar = g.this.d;
            if (pVar != null) {
                pVar.invoke(Integer.valueOf(i), 3);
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
                g.this.i(this.b);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(View view, RecyclerView recyclerView) {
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
        String string = ua.c.b.a().getString(R.string.resolution);
        kotlin.jvm.internal.k.e(string, "BaseApp.context.getString(R.string.resolution)");
        Locale locale = Locale.US;
        kotlin.jvm.internal.k.e(locale, "US");
        String upperCase = string.toUpperCase(locale);
        kotlin.jvm.internal.k.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
        textView.setText(upperCase);
        t9.i iVar = new t9.i();
        this.e = iVar;
        horizontalGridView.setAdapter(iVar);
        this.e.t(new a());
        if (ia.l.P0.b(ia.l.c.o)) {
            return;
        }
        recyclerView.addOnScrollListener(this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(final View view) {
        ia.l.a aVar = ia.l.P0;
        if (aVar.a() || aVar.b(ia.l.c.o)) {
            return;
        }
        view.postDelayed(new Runnable() { // from class: v9.f
            @Override // java.lang.Runnable
            public final void run() {
                g.j(this.a, view);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(g gVar, View view) {
        kotlin.jvm.internal.k.f(gVar, "this$0");
        kotlin.jvm.internal.k.f(view, "$securityView");
        if (((RecyclerView.f0) gVar).itemView.hasFocus()) {
            ia.l lVar = new ia.l();
            lVar.ba(view);
            lVar.Z9(ia.l.b.d);
            lVar.Y9(bd.b.j(70), bd.b.g(20));
            lVar.X9(R.layout.layout_guide_vod_play_quality_land);
            String string = view.getContext().getString(R.string.dialog_guide_ok);
            kotlin.jvm.internal.k.e(string, "securityView.context.get…R.string.dialog_guide_ok)");
            lVar.V9(string);
            Context context = view.getContext();
            kotlin.jvm.internal.k.d(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            o oVarA4 = ((androidx.fragment.app.e) context).a4();
            kotlin.jvm.internal.k.e(oVarA4, "securityView.context as …y).supportFragmentManager");
            lVar.B9(oVarA4, "GuideDialog");
            ia.l.a aVar = ia.l.P0;
            aVar.c(true);
            aVar.d(ia.l.c.o, true);
        }
    }

    @Override // v9.b
    public void a(boolean z) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (z) {
            this.c.setTextSize(0, bd.b.g(40));
            this.c.setTextColor(d9.b.d.a().getResources().getColor(R.color.color_ffffff));
        } else {
            this.c.setTextSize(0, bd.b.g(32));
            this.c.setTextColor(d9.b.d.a().getResources().getColor(R.color.color_858d94));
        }
        this.c.setLayoutParams(layoutParams);
    }

    @Override // v9.b
    public void b(u9.b bVar) {
        kotlin.jvm.internal.k.f(bVar, "itemData");
        this.e.l(((u9.e) bVar).a());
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

    public final void h(int i) {
        this.e.u(i);
    }
}
