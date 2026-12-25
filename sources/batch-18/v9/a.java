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
public final class a extends v9.b {
    private final HorizontalGridView a;
    private final TextView b;
    private p<? super Integer, ? super Integer, t> c;
    private final td.f d;

    /* JADX INFO: renamed from: v9.a$a, reason: collision with other inner class name */
    static final class C0031a extends l implements ee.l<Integer, t> {
        C0031a() {
            super(1);
        }

        public final void b(int i) {
            p pVar = a.this.c;
            if (pVar != null) {
                pVar.invoke(Integer.valueOf(i), 6);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Number) obj).intValue());
            return t.a;
        }
    }

    static final class b extends l implements ee.a<t9.l> {
        public static final b e = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final t9.l invoke() {
            return new t9.l(6);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View view) {
        super(view);
        kotlin.jvm.internal.k.f(view, "itemView");
        View viewFindViewById = view.findViewById(R.id.mGridView);
        kotlin.jvm.internal.k.e(viewFindViewById, "itemView.findViewById(R.id.mGridView)");
        HorizontalGridView horizontalGridView = (HorizontalGridView) viewFindViewById;
        this.a = horizontalGridView;
        View viewFindViewById2 = view.findViewById(R.id.mTvTitle);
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
        f().u(new C0031a());
        String string = view.getContext().getString(R.string.vod_menu_feedback);
        kotlin.jvm.internal.k.e(string, "itemView.context.getStri…string.vod_menu_feedback)");
        Locale locale = Locale.US;
        kotlin.jvm.internal.k.e(locale, "US");
        String upperCase = string.toUpperCase(locale);
        kotlin.jvm.internal.k.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
        textView.setText(upperCase);
    }

    private final t9.l f() {
        return (t9.l) this.d.getValue();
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
        f().n(((u9.a) bVar).a());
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
}
