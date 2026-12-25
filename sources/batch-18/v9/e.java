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
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e extends v9.b {
    private int a;
    private final HorizontalGridView b;
    private final TextView c;
    private final TextView d;
    private p<? super Integer, ? super Integer, t> e;
    private final td.f f;

    static final class a extends l implements ee.l<Integer, t> {
        a() {
            super(1);
        }

        public final void b(int i) {
            p pVar = e.this.e;
            if (pVar != null) {
                pVar.invoke(Integer.valueOf(i), 5);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Number) obj).intValue());
            return t.a;
        }
    }

    static final class b extends l implements ee.a<t9.g> {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final t9.g invoke() {
            return new t9.g(e.this.g());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(View view, int i) {
        super(view);
        kotlin.jvm.internal.k.f(view, "itemView");
        this.a = i;
        View viewFindViewById = view.findViewById(R.id.mGridView);
        kotlin.jvm.internal.k.e(viewFindViewById, "itemView.findViewById(R.id.mGridView)");
        HorizontalGridView horizontalGridView = (HorizontalGridView) viewFindViewById;
        this.b = horizontalGridView;
        View viewFindViewById2 = view.findViewById(R.id.mTvTitle);
        kotlin.jvm.internal.k.e(viewFindViewById2, "itemView.findViewById(R.id.mTvTitle)");
        TextView textView = (TextView) viewFindViewById2;
        this.c = textView;
        View viewFindViewById3 = view.findViewById(R.id.mTvSubTitle);
        kotlin.jvm.internal.k.e(viewFindViewById3, "itemView.findViewById(R.id.mTvSubTitle)");
        this.d = (TextView) viewFindViewById3;
        this.f = td.h.a(new b());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.height = bd.b.g(72);
        layoutParams.topMargin = bd.b.g(20);
        horizontalGridView.setLayoutParams(layoutParams);
        horizontalGridView.setClipChildren(false);
        horizontalGridView.setClipToPadding(false);
        horizontalGridView.setHorizontalSpacing(bd.b.j(6));
        f().setHasStableIds(true);
        horizontalGridView.setAdapter(f());
        f().v(new a());
        String string = view.getContext().getString(R.string.vod_menu_player);
        kotlin.jvm.internal.k.e(string, "itemView.context.getStri…R.string.vod_menu_player)");
        Locale locale = Locale.US;
        kotlin.jvm.internal.k.e(locale, "US");
        String upperCase = string.toUpperCase(locale);
        kotlin.jvm.internal.k.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
        textView.setText(upperCase);
    }

    private final t9.g f() {
        return (t9.g) this.f.getValue();
    }

    @Override // v9.b
    public void a(boolean z) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (z) {
            this.c.setTextSize(0, bd.b.g(40));
            this.c.setTextColor(((RecyclerView.f0) this).itemView.getContext().getResources().getColor(R.color.color_ffffff));
            this.d.setVisibility(0);
        } else {
            this.c.setTextSize(0, bd.b.g(32));
            this.c.setTextColor(((RecyclerView.f0) this).itemView.getContext().getResources().getColor(R.color.color_858d94));
            this.d.setVisibility(8);
        }
        this.c.setLayoutParams(layoutParams);
    }

    @Override // v9.b
    public void b(u9.b bVar) {
        kotlin.jvm.internal.k.f(bVar, "itemData");
        f().n(((u9.d) bVar).a());
    }

    @Override // v9.b
    public void c(p<? super Integer, ? super Integer, t> pVar) {
        kotlin.jvm.internal.k.f(pVar, "listener");
        this.e = pVar;
    }

    public final int g() {
        return this.a;
    }

    @Override // v9.b
    public void d(boolean z) {
        a(z);
        if (z) {
            f().w();
        }
    }
}
