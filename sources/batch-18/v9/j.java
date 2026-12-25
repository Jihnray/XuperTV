package v9;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.module.R;
import com.module.view.SelectionView;
import core.request.result.SimpleProgramList;
import ee.p;
import java.util.Locale;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j extends v9.b {
    private final SelectionView a;
    private final TextView b;
    private p<? super Integer, ? super Integer, t> c;

    static final class a extends l implements p<Integer, SimpleProgramList, Boolean> {
        a() {
            super(2);
        }

        public final Boolean b(int i, SimpleProgramList simpleProgramList) {
            kotlin.jvm.internal.k.f(simpleProgramList, "simpleProgramList");
            p pVar = j.this.c;
            if (pVar != null) {
                pVar.invoke(Integer.valueOf(i), 0);
            }
            return Boolean.FALSE;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return b(((Number) obj).intValue(), (SimpleProgramList) obj2);
        }
    }

    static final class b extends l implements ee.a<t> {
        b() {
            super(0);
        }

        public final void b() {
            j.this.i(SelectionView.t.a());
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return t.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(View view) {
        super(view);
        kotlin.jvm.internal.k.f(view, "itemView");
        View viewFindViewById = view.findViewById(R.id.mSelectionView);
        kotlin.jvm.internal.k.e(viewFindViewById, "itemView.findViewById(R.id.mSelectionView)");
        SelectionView selectionView = (SelectionView) viewFindViewById;
        this.a = selectionView;
        View viewFindViewById2 = view.findViewById(R.id.mTvTitle);
        kotlin.jvm.internal.k.e(viewFindViewById2, "itemView.findViewById(R.id.mTvTitle)");
        TextView textView = (TextView) viewFindViewById2;
        this.b = textView;
        view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: v9.i
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                j.f(this.a, view2, z);
            }
        });
        selectionView.setOnItemClickListener(new a());
        String string = view.getContext().getString(R.string.vod_menu_selection);
        kotlin.jvm.internal.k.e(string, "itemView.context.getStri…tring.vod_menu_selection)");
        Locale locale = Locale.US;
        kotlin.jvm.internal.k.e(locale, "US");
        String upperCase = string.toUpperCase(locale);
        kotlin.jvm.internal.k.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
        textView.setText(upperCase);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(j jVar, View view, boolean z) {
        kotlin.jvm.internal.k.f(jVar, "this$0");
        if (z) {
            jVar.a.requestFocus();
        }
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
        this.a.I(((u9.g) bVar).a(), new b());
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

    public final void h() {
        this.a.y();
    }

    public final void i(int i) {
        SelectionView.H(this.a, i, 0, 2, null);
    }
}
