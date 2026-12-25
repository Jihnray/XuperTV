package com.vod.ui.activity;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.text.Html;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import ca.c0;
import ca.o1;
import ca.p1;
import com.module.view.LoadingView;
import com.open.leanback.widget.HorizontalGridView;
import com.open.leanback.widget.VerticalGridView;
import com.open.leanback.widget.j;
import com.vod.R$color;
import com.vod.R$id;
import com.vod.R$layout;
import com.vod.R$string;
import core.request.result.AssetList;
import core.request.result.ChildColumn;
import core.request.result.FilterInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.s;
import mc.g;
import mc.m0;
import mc.y1;
import me.jessyan.autosize.utils.AutoSizeUtils;
import td.t;
import uc.u;
import uc.v;
import uc.w;
import uc.x;
import uc.y;
import uc.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FilterActivity extends com.module.basemvp.a<pc.d> implements pc.e, y1.a {
    private boolean F;
    private y1 G;
    private g H;
    private y1 I;
    private g J;
    private int K;
    private boolean L;
    private boolean W;
    private ValueAnimator X;
    public Map<Integer, View> Z = new LinkedHashMap();
    private final td.f V = td.g.a(d.e);
    private final e Y = new e();

    public static final class a implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            k.f(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            k.f(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            k.f(animator, "animation");
        }

        a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            k.f(animator, "animation");
            FilterActivity.this.X = null;
        }
    }

    public static final class b extends j {
        b() {
        }

        public void a(RecyclerView recyclerView, RecyclerView.f0 f0Var, int i, int i2) {
            super.a(recyclerView, f0Var, i, i2);
            int itemCount = FilterActivity.this.w6().getItemCount();
            if (itemCount < FilterActivity.this.K && !FilterActivity.this.L && i >= itemCount - 12) {
                FilterActivity.this.L = true;
                ((pc.d) FilterActivity.this.h5()).E1();
            }
        }
    }

    static final class c extends l implements ee.l<MotionEvent, t> {
        final /* synthetic */ s e;
        final /* synthetic */ kotlin.jvm.internal.t f;
        final /* synthetic */ FilterActivity g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(s sVar, kotlin.jvm.internal.t tVar, FilterActivity filterActivity) {
            super(1);
            this.e = sVar;
            this.f = tVar;
            this.g = filterActivity;
        }

        public final void b(MotionEvent motionEvent) {
            k.f(motionEvent, "event");
            int action = motionEvent.getAction();
            if (action == 0) {
                this.e.a = false;
                this.f.a = motionEvent.getY();
                return;
            }
            if ((action == 1 || action == 2) && !this.e.a) {
                float y = motionEvent.getY() - this.f.a;
                if (((VerticalGridView) this.g.e6(R$id.mVgvFilterResult)).canScrollVertically(-1)) {
                    return;
                }
                if (y > 0.0f && this.g.W && y > ViewConfiguration.getTouchSlop()) {
                    this.g.N6();
                    this.e.a = true;
                } else {
                    if (y >= 0.0f || this.g.W || (-y) <= ViewConfiguration.getTouchSlop()) {
                        return;
                    }
                    this.g.u6();
                    this.e.a = true;
                }
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((MotionEvent) obj);
            return t.a;
        }
    }

    static final class d extends l implements ee.a<m0> {
        public static final d e = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final m0 invoke() {
            return new m0();
        }
    }

    public static final class e extends RecyclerView.u {
        e() {
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            k.f(recyclerView, "recyclerView");
            if (i == 0) {
                com.bumptech.glide.c.u(FilterActivity.this.H4().getApplicationContext()).q();
            } else if (i == 1 || i == 2) {
                com.bumptech.glide.c.u(FilterActivity.this.H4().getApplicationContext()).p();
            }
        }
    }

    public static final class f implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            k.f(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            k.f(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            k.f(animator, "animation");
        }

        f() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            k.f(animator, "animation");
            FilterActivity.this.X = null;
        }
    }

    @Override // pc.e
    public void a1(boolean z) {
        this.L = false;
        if (z) {
            ((TextView) e6(R$id.mTvNoResult)).setVisibility(0);
        }
    }

    public View e6(int i) {
        Map<Integer, View> map = this.Z;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    private final void A6() {
        if (this.F) {
            return;
        }
        ((ViewStub) e6(R$id.mVsFilterPanel)).inflate();
        TextView textView = (TextView) e6(R$id.mTvMovies);
        k.e(textView, "mTvMovies");
        J6(textView);
        TextView textView2 = (TextView) e6(R$id.mTvSeries);
        k.e(textView2, "mTvSeries");
        J6(textView2);
        TextView textView3 = (TextView) e6(R$id.mTvKids);
        k.e(textView3, "mTvKids");
        J6(textView3);
        TextView textView4 = (TextView) e6(R$id.mTvAnime);
        k.e(textView4, "mTvAnime");
        J6(textView4);
        y1 y1Var = new y1(1);
        this.G = y1Var;
        k.c(y1Var);
        y1Var.t(this);
        int i = R$id.mHgvGenre;
        ((HorizontalGridView) e6(i)).setHasFixedSize(true);
        ((HorizontalGridView) e6(i)).setAdapter(this.G);
        HorizontalGridView horizontalGridView = (HorizontalGridView) e6(i);
        k.c(horizontalGridView);
        horizontalGridView.setOnKeyInterceptListener(new u(this));
        g gVar = new g(2);
        this.H = gVar;
        k.c(gVar);
        gVar.t(this);
        int i2 = R$id.mHgvYear;
        ((HorizontalGridView) e6(i2)).setHasFixedSize(true);
        ((HorizontalGridView) e6(i2)).setAdapter(this.H);
        HorizontalGridView horizontalGridView2 = (HorizontalGridView) e6(i2);
        k.c(horizontalGridView2);
        horizontalGridView2.setOnKeyInterceptListener(new v(this));
        y1 y1Var2 = new y1(3);
        this.I = y1Var2;
        k.c(y1Var2);
        y1Var2.t(this);
        int i3 = R$id.mHgvCountry;
        ((HorizontalGridView) e6(i3)).setHasFixedSize(true);
        ((HorizontalGridView) e6(i3)).setAdapter(this.I);
        HorizontalGridView horizontalGridView3 = (HorizontalGridView) e6(i3);
        k.c(horizontalGridView3);
        horizontalGridView3.setOnKeyInterceptListener(new w(this));
        g gVar2 = new g(4);
        this.J = gVar2;
        k.c(gVar2);
        gVar2.t(this);
        int i4 = R$id.mHgvAudio;
        ((HorizontalGridView) e6(i4)).setHasFixedSize(true);
        ((HorizontalGridView) e6(i4)).setAdapter(this.J);
        HorizontalGridView horizontalGridView4 = (HorizontalGridView) e6(i4);
        k.c(horizontalGridView4);
        horizontalGridView4.setOnKeyInterceptListener(new x(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B6(FilterActivity filterActivity, KeyEvent keyEvent) {
        k.f(filterActivity, "this$0");
        if (keyEvent.getAction() != 0) {
            return false;
        }
        if (keyEvent.getKeyCode() == 20) {
            ((HorizontalGridView) filterActivity.e6(R$id.mHgvYear)).requestFocus();
            return true;
        }
        if (keyEvent.getKeyCode() != 19) {
            return false;
        }
        filterActivity.H6();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C6(FilterActivity filterActivity, KeyEvent keyEvent) {
        k.f(filterActivity, "this$0");
        if (keyEvent.getAction() != 0) {
            return false;
        }
        if (keyEvent.getKeyCode() == 19) {
            ((HorizontalGridView) filterActivity.e6(R$id.mHgvGenre)).requestFocus();
            return true;
        }
        if (keyEvent.getKeyCode() != 20) {
            return false;
        }
        ((HorizontalGridView) filterActivity.e6(R$id.mHgvCountry)).requestFocus();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D6(FilterActivity filterActivity, KeyEvent keyEvent) {
        k.f(filterActivity, "this$0");
        if (keyEvent.getAction() != 0) {
            return false;
        }
        if (keyEvent.getKeyCode() == 19) {
            ((HorizontalGridView) filterActivity.e6(R$id.mHgvYear)).requestFocus();
            return true;
        }
        if (keyEvent.getKeyCode() != 20) {
            return false;
        }
        ((HorizontalGridView) filterActivity.e6(R$id.mHgvAudio)).requestFocus();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean E6(FilterActivity filterActivity, KeyEvent keyEvent) {
        k.f(filterActivity, "this$0");
        if (keyEvent.getAction() != 0) {
            return false;
        }
        if (keyEvent.getKeyCode() != 19) {
            return keyEvent.getKeyCode() == 20 && filterActivity.w6().getItemCount() <= 0;
        }
        ((HorizontalGridView) filterActivity.e6(R$id.mHgvCountry)).requestFocus();
        return true;
    }

    private final void F6() {
        int i = R$id.mVgvFilterResult;
        ((VerticalGridView) e6(i)).setHasFixedSize(true);
        ((VerticalGridView) e6(i)).setAdapter(w6());
        ((VerticalGridView) e6(i)).setItemAnimator(null);
        ((VerticalGridView) e6(i)).addOnScrollListener(this.Y);
        ((VerticalGridView) e6(i)).setOnChildViewHolderSelectedListener(new b());
        ((VerticalGridView) e6(i)).setOnKeyInterceptListener(new uc.t(this));
        s sVar = new s();
        kotlin.jvm.internal.t tVar = new kotlin.jvm.internal.t();
        VerticalGridView verticalGridView = (VerticalGridView) e6(i);
        k.e(verticalGridView, "mVgvFilterResult");
        c0.p(verticalGridView, true, false, new c(sVar, tVar, this), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean G6(FilterActivity filterActivity, KeyEvent keyEvent) {
        k.f(filterActivity, "this$0");
        if (keyEvent.getAction() == 0) {
            if (keyEvent.getKeyCode() != 21) {
                if (keyEvent.getKeyCode() == 19) {
                    if (filterActivity.W) {
                        int selectedPosition = ((VerticalGridView) filterActivity.e6(R$id.mVgvFilterResult)).getSelectedPosition();
                        if (selectedPosition >= 0 && selectedPosition < 12) {
                            filterActivity.N6();
                        }
                    }
                } else if (keyEvent.getKeyCode() == 20 && !filterActivity.W && filterActivity.w6().getItemCount() >= 6) {
                    int selectedPosition2 = ((VerticalGridView) filterActivity.e6(R$id.mVgvFilterResult)).getSelectedPosition();
                    if (selectedPosition2 >= 0 && selectedPosition2 < 6) {
                        filterActivity.u6();
                    }
                }
            } else if (filterActivity.W && ((VerticalGridView) filterActivity.e6(R$id.mVgvFilterResult)).getSelectedPosition() == 6) {
                filterActivity.N6();
            }
            ((pc.d) filterActivity.h5()).t2(keyEvent.getKeyCode(), ((VerticalGridView) filterActivity.e6(R$id.mVgvFilterResult)).getSelectedPosition());
        }
        return false;
    }

    private final void H6() {
        int i = R$id.mTvMovies;
        TextView textView = (TextView) e6(i);
        if (textView != null && textView.isSelected()) {
            ((TextView) e6(i)).requestFocus();
            return;
        }
        int i2 = R$id.mTvSeries;
        TextView textView2 = (TextView) e6(i2);
        if (textView2 != null && textView2.isSelected()) {
            ((TextView) e6(i2)).requestFocus();
            return;
        }
        int i3 = R$id.mTvKids;
        TextView textView3 = (TextView) e6(i3);
        if (textView3 != null && textView3.isSelected()) {
            ((TextView) e6(i3)).requestFocus();
            return;
        }
        int i4 = R$id.mTvAnime;
        TextView textView4 = (TextView) e6(i4);
        if (textView4 != null && textView4.isSelected()) {
            ((TextView) e6(i4)).requestFocus();
        }
    }

    private final void I6(List<String> list, List<FilterInfo> list2, List<String> list3, List<FilterInfo> list4) {
        String string = getString(R$string.filter_vod_title);
        k.e(string, "getString(R.string.filter_vod_title)");
        if (wa.b.g(list)) {
            k.d(list, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
            a0.b(list).add(0, string);
            y1 y1Var = this.G;
            if (y1Var != null) {
                y1Var.n(list);
            }
        } else {
            y1 y1Var2 = this.G;
            if (y1Var2 != null) {
                y1Var2.a(string);
            }
        }
        FilterInfo filterInfo = new FilterInfo("", string);
        if (wa.b.g(list2)) {
            k.d(list2, "null cannot be cast to non-null type kotlin.collections.MutableList<core.request.result.FilterInfo>");
            a0.b(list2).add(0, filterInfo);
            g gVar = this.H;
            if (gVar != null) {
                gVar.n(list2);
            }
        } else {
            g gVar2 = this.H;
            if (gVar2 != null) {
                gVar2.a(filterInfo);
            }
        }
        if (wa.b.g(list3)) {
            k.d(list3, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
            a0.b(list3).add(0, string);
            y1 y1Var3 = this.I;
            if (y1Var3 != null) {
                y1Var3.n(list3);
            }
        } else {
            y1 y1Var4 = this.I;
            if (y1Var4 != null) {
                y1Var4.a(string);
            }
        }
        FilterInfo filterInfo2 = new FilterInfo("", string);
        if (!wa.b.g(list4)) {
            g gVar3 = this.J;
            if (gVar3 != null) {
                gVar3.a(filterInfo2);
                return;
            }
            return;
        }
        k.d(list4, "null cannot be cast to non-null type kotlin.collections.MutableList<core.request.result.FilterInfo>");
        a0.b(list4).add(0, filterInfo2);
        g gVar4 = this.J;
        if (gVar4 != null) {
            gVar4.n(list4);
        }
    }

    private final void J6(View view) {
        view.setOnClickListener(new z(this));
        view.setOnTouchListener(new uc.a0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K6(FilterActivity filterActivity, View view) {
        k.f(filterActivity, "this$0");
        k.e(view, "it");
        filterActivity.z6(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean L6(FilterActivity filterActivity, View view, MotionEvent motionEvent) {
        k.f(filterActivity, "this$0");
        if (motionEvent.getAction() == 1) {
            view.requestFocus();
            k.e(view, "v");
            filterActivity.z6(view);
        }
        return true;
    }

    private final void M6() {
        String key;
        int iS;
        int iS2;
        int iS3;
        y1 y1Var = this.G;
        String key2 = "";
        Object obj = (y1Var == null || (iS3 = y1Var.s()) <= 0 || iS3 >= y1Var.getItemCount()) ? "" : y1Var.g().get(iS3);
        g gVar = this.H;
        if (gVar != null) {
            int iS4 = gVar.s();
            key = (iS4 <= 0 || iS4 >= gVar.getItemCount()) ? "" : ((FilterInfo) gVar.g().get(iS4)).getKey();
        } else {
            key = "";
        }
        y1 y1Var2 = this.I;
        Object obj2 = (y1Var2 == null || (iS2 = y1Var2.s()) <= 0 || iS2 >= y1Var2.getItemCount()) ? "" : y1Var2.g().get(iS2);
        g gVar2 = this.J;
        if (gVar2 != null && (iS = gVar2.s()) > 0 && iS < gVar2.getItemCount()) {
            key2 = ((FilterInfo) gVar2.g().get(iS)).getKey();
        }
        int iY6 = y6();
        this.L = false;
        ((TextView) e6(R$id.mTvNoResult)).setVisibility(8);
        w6().D(0);
        w6().d();
        w6().C("filter", iY6);
        ((pc.d) h5()).O0(iY6, (String) obj, key, (String) obj2, key2, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N6() {
        ValueAnimator valueAnimator = this.X;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(-AutoSizeUtils.dp2px(this, 281.0f), 0);
        this.X = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.addUpdateListener(new uc.s(this));
        }
        ValueAnimator valueAnimator2 = this.X;
        if (valueAnimator2 != null) {
            valueAnimator2.addListener(new f());
        }
        ValueAnimator valueAnimator3 = this.X;
        if (valueAnimator3 != null) {
            valueAnimator3.setDuration(150L);
        }
        ValueAnimator valueAnimator4 = this.X;
        if (valueAnimator4 != null) {
            valueAnimator4.setInterpolator(new LinearInterpolator());
        }
        ValueAnimator valueAnimator5 = this.X;
        if (valueAnimator5 != null) {
            valueAnimator5.start();
        }
        this.W = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O6(FilterActivity filterActivity, ValueAnimator valueAnimator) {
        k.f(filterActivity, "this$0");
        k.f(valueAnimator, "it");
        int i = R$id.mAllFilterPanel;
        if (((LinearLayout) filterActivity.e6(i)) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = ((LinearLayout) filterActivity.e6(i)).getLayoutParams();
        k.d(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        Object animatedValue = valueAnimator.getAnimatedValue();
        k.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams2.topMargin = ((Integer) animatedValue).intValue();
        ((LinearLayout) filterActivity.e6(i)).setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u6() {
        ValueAnimator valueAnimator = this.X;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, -AutoSizeUtils.dp2px(this, 281.0f));
        this.X = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.addUpdateListener(new y(this));
        }
        ValueAnimator valueAnimator2 = this.X;
        if (valueAnimator2 != null) {
            valueAnimator2.addListener(new a());
        }
        ValueAnimator valueAnimator3 = this.X;
        if (valueAnimator3 != null) {
            valueAnimator3.setDuration(150L);
        }
        ValueAnimator valueAnimator4 = this.X;
        if (valueAnimator4 != null) {
            valueAnimator4.setInterpolator(new LinearInterpolator());
        }
        ValueAnimator valueAnimator5 = this.X;
        if (valueAnimator5 != null) {
            valueAnimator5.start();
        }
        this.W = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v6(FilterActivity filterActivity, ValueAnimator valueAnimator) {
        k.f(filterActivity, "this$0");
        k.f(valueAnimator, "it");
        int i = R$id.mAllFilterPanel;
        if (((LinearLayout) filterActivity.e6(i)) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = ((LinearLayout) filterActivity.e6(i)).getLayoutParams();
        k.d(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        Object animatedValue = valueAnimator.getAnimatedValue();
        k.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams2.topMargin = ((Integer) animatedValue).intValue();
        ((LinearLayout) filterActivity.e6(i)).setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m0 w6() {
        return (m0) this.V.getValue();
    }

    private final int y6() {
        String strB;
        if (((TextView) e6(R$id.mTvMovies)).isSelected()) {
            strB = k9.d.a.j();
        } else if (((TextView) e6(R$id.mTvSeries)).isSelected()) {
            strB = k9.d.a.k();
        } else if (((TextView) e6(R$id.mTvKids)).isSelected()) {
            strB = k9.d.a.g();
        } else {
            strB = ((TextView) e6(R$id.mTvAnime)).isSelected() ? k9.d.a.b() : "";
        }
        if (wa.b.c(strB)) {
            return 0;
        }
        Object objA = o9.a.a.a(strB);
        ChildColumn childColumn = objA instanceof ChildColumn ? (ChildColumn) objA : null;
        if (childColumn != null) {
            return childColumn.getId();
        }
        return 0;
    }

    @Override // pc.e
    public void G2(List<AssetList> list, int i) {
        k.f(list, "datas");
        this.L = false;
        this.K = i;
        w6().D(i);
        w6().l(list);
    }

    protected void U4() {
        ((LinearLayout) e6(R$id.mRootView)).setBackgroundDrawable(v2.c.a(this, R$color.color_0b0b0b));
        F6();
    }

    @Override // pc.e
    public void W1(String str) {
        k.f(str, "errCode");
        this.L = false;
        com.module.basemvp.a.F5(this, str, false, null, null, null, null, null, 126, null);
    }

    @Override // pc.e
    public void a() {
        ((LoadingView) e6(R$id.mLvLoading)).setVisibility(0);
    }

    @Override // pc.e
    public void b() {
        ((LoadingView) e6(R$id.mLvLoading)).setVisibility(8);
    }

    @Override // pc.e
    public void f3(List<AssetList> list) {
        k.f(list, "datas");
        this.L = false;
        w6().b(list);
    }

    protected int l5() {
        return R$layout.activity_filter;
    }

    @Override // mc.y1.a
    public void m3(int i, int i2) {
        p1 p1Var = p1.a;
        p1Var.j(i);
        p1Var.k(i);
        M6();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (!this.W) {
            super.onBackPressed();
            return;
        }
        ((VerticalGridView) e6(R$id.mVgvFilterResult)).scrollToPosition(0);
        N6();
        H6();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        ((VerticalGridView) e6(R$id.mVgvFilterResult)).removeOnScrollListener(this.Y);
        ValueAnimator valueAnimator = this.X;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.X = null;
        super.onDestroy();
    }

    @Override // pc.e
    public void q1(String str) {
        k.f(str, "errCode");
        com.module.basemvp.a.F5(this, str, false, null, null, null, null, null, 126, null);
    }

    @Override // pc.e
    public void x3() {
        o1 o1Var = o1.a;
        Spanned spannedFromHtml = Html.fromHtml(getString(R$string.filter_back_key_hint));
        k.e(spannedFromHtml, "fromHtml(getString(R.string.filter_back_key_hint))");
        o1.c(o1Var, this, spannedFromHtml, 1, 0, 8, null);
    }

    /* JADX INFO: renamed from: x6, reason: from bridge method before code generation */
    public pc.d i5() {
        return new rc.k(this, this);
    }

    private final void z6(View view) {
        if (view.isSelected()) {
            return;
        }
        int i = R$id.mTvMovies;
        ((TextView) e6(i)).setSelected(k.a(view, (TextView) e6(i)));
        int i2 = R$id.mTvSeries;
        ((TextView) e6(i2)).setSelected(k.a(view, (TextView) e6(i2)));
        int i3 = R$id.mTvKids;
        ((TextView) e6(i3)).setSelected(k.a(view, (TextView) e6(i3)));
        int i4 = R$id.mTvAnime;
        ((TextView) e6(i4)).setSelected(k.a(view, (TextView) e6(i4)));
        M6();
    }

    @Override // pc.e
    public void b3(List<String> list, List<FilterInfo> list2, List<String> list3, List<FilterInfo> list4) {
        A6();
        I6(list, list2, list3, list4);
        int i = R$id.mTvMovies;
        ((TextView) e6(i)).setSelected(true);
        ((TextView) e6(i)).requestFocus();
        M6();
    }
}
