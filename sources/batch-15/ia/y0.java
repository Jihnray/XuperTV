package ia;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.module.R;
import core.request.result.SameSeasonSeriesBean;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y0 extends PopupWindow {
    private RecyclerView a;
    private final td.f b;

    static final class a extends kotlin.jvm.internal.l implements ee.a<c9.q> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final c9.q invoke() {
            return new c9.q();
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.p<SameSeasonSeriesBean, Boolean, td.t> {
        final /* synthetic */ ee.l<SameSeasonSeriesBean, td.t> f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(ee.l<? super SameSeasonSeriesBean, td.t> lVar) {
            super(2);
            this.f = lVar;
        }

        public final void b(SameSeasonSeriesBean sameSeasonSeriesBean, boolean z) {
            ee.l<SameSeasonSeriesBean, td.t> lVar;
            kotlin.jvm.internal.k.f(sameSeasonSeriesBean, "item");
            y0.this.dismiss();
            if (z || (lVar = this.f) == null) {
                return;
            }
            lVar.invoke(sameSeasonSeriesBean);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((SameSeasonSeriesBean) obj, ((Boolean) obj2).booleanValue());
            return td.t.a;
        }
    }

    public y0(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        this.b = td.g.a(a.e);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.pop_select_season, (ViewGroup) null);
        setContentView(viewInflate);
        setFocusable(true);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.mVgSelectList);
        this.a = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
        }
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(b());
        }
        setBackgroundDrawable(new ColorDrawable(0));
    }

    public final c9.q b() {
        return (c9.q) this.b.getValue();
    }

    public final void c(View view, List<SameSeasonSeriesBean> list, int i, View view2, ee.l<? super SameSeasonSeriesBean, td.t> lVar) {
        kotlin.jvm.internal.k.f(view, "view");
        kotlin.jvm.internal.k.f(view2, "arrow");
        if (list == null) {
            return;
        }
        setWidth(view.getMeasuredWidth());
        setHeight(-2);
        b().v(i);
        final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "Rotation", 0.0f, 180.0f);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.start();
        setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: ia.x0
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                y0.d(objectAnimatorOfFloat);
            }
        });
        b().l(list);
        b().u(new b(lVar));
        showAsDropDown(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(ObjectAnimator objectAnimator) {
        objectAnimator.reverse();
    }
}
