package com.vod.ui.activity;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import ca.c0;
import ca.i1;
import ca.p1;
import ca.q0;
import ca.s1;
import ca.y;
import com.common.utils.mark.vod.category.VodCategoryRootView;
import com.module.view.LoadingView;
import com.open.leanback.widget.VerticalGridView;
import com.vod.R$color;
import com.vod.R$id;
import com.vod.R$layout;
import com.vod.R$string;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.AssetList;
import core.request.result.ChildColumn;
import core.request.result.GetShelveResult;
import core.request.result.PosterList;
import core.request.result.RecommendColumnContentDataBean;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.z;
import mc.m2;
import mc.w1;
import pc.m;
import rc.u;
import td.t;
import uc.a1;
import uc.b1;
import uc.c1;
import uc.d1;
import uc.e1;
import uc.f1;
import uc.g1;
import uc.h1;
import uc.j1;
import uc.k1;
import uc.u0;
import uc.v0;
import uc.w0;
import uc.x0;
import uc.y0;
import uc.z0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class VodCategoryActivity extends com.module.basemvp.a<u> implements m {
    public static final a D0 = new a(null);
    private int I;
    private boolean J;
    private int X;
    private int Z;
    private boolean e0;
    private w1 f0;
    private ChildColumn j0;
    public boolean k0;
    private boolean l0;
    public int n0;
    private boolean q0;
    private String s0;
    private List<PosterList> t0;
    private Disposable w0;
    public Map<Integer, View> C0 = new LinkedHashMap();
    private final String F = VodCategoryActivity.class.getSimpleName();
    private int G = 1;
    private int H = 1;
    public int K = -1;
    public String L = "";
    public String V = "";
    private int W = 1;
    private int Y = 1;
    private int d0 = -1;
    private m2 g0 = new m2();
    private ArrayList<ChildColumn> h0 = new ArrayList<>();
    private ArrayList<AssetList> i0 = new ArrayList<>();
    private boolean m0 = true;
    public String o0 = "";
    public String p0 = "";
    public String r0 = "";
    public int u0 = -1;
    private HashMap<Integer, ia.f> v0 = new HashMap<>();
    private final d x0 = new d(Looper.getMainLooper());
    private final View.OnKeyListener y0 = new j1(this);
    private final com.open.leanback.widget.a.c z0 = new k1(this);
    private final f A0 = new f();
    private final e B0 = new e();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<t, t> {
        b() {
            super(1);
        }

        public final void b(t tVar) {
            w1 w1Var = VodCategoryActivity.this.f0;
            if (w1Var == null) {
                kotlin.jvm.internal.k.u("mCategoryAdapter");
                w1Var = null;
            }
            w1Var.u(VodCategoryActivity.this.v0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((t) obj);
            return t.a;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        public static final c e = new c();

        c() {
            super(1);
        }

        public final void invoke(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }
    }

    public static final class d extends Handler {
        d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            kotlin.jvm.internal.k.f(message, "msg");
            int i = message.what;
            if (i == 10001) {
                ChildColumn childColumn = VodCategoryActivity.this.j0;
                if ((childColumn != null ? Integer.valueOf(childColumn.getId()) : null) != null) {
                    VodCategoryActivity.this.I = 0;
                    u uVar = (u) VodCategoryActivity.this.h5();
                    ChildColumn childColumn2 = VodCategoryActivity.this.j0;
                    kotlin.jvm.internal.k.c(childColumn2);
                    uVar.L3(childColumn2.getId(), 12, 1, 24);
                    return;
                }
                return;
            }
            if (i == 10002) {
                if (VodCategoryActivity.this.Z <= 0 || VodCategoryActivity.this.Z > VodCategoryActivity.this.X) {
                    s1.h(VodCategoryActivity.this.H4(), VodCategoryActivity.this.getString(R$string.tip_invalid_pro_number), new int[0]);
                } else {
                    VodCategoryActivity vodCategoryActivity = VodCategoryActivity.this;
                    vodCategoryActivity.Q6(vodCategoryActivity.Z);
                }
                VodCategoryActivity.this.Z = 0;
                VodCategoryActivity vodCategoryActivity2 = VodCategoryActivity.this;
                int i2 = R$id.mTextInputNumber;
                ((TextView) vodCategoryActivity2.t6(i2)).setText("");
                ((TextView) VodCategoryActivity.this.t6(i2)).setVisibility(8);
            }
        }
    }

    public static final class e implements com.open.leanback.widget.i {
        e() {
        }

        public void a(ViewGroup viewGroup, View view, int i, long j) {
            VodCategoryActivity.this.g7(i);
        }
    }

    public static final class f extends com.open.leanback.widget.j {
        f() {
        }

        public void a(RecyclerView recyclerView, RecyclerView.f0 f0Var, int i, int i2) {
            int iM6 = VodCategoryActivity.this.M6(i + 1);
            TextView textView = (TextView) VodCategoryActivity.this.t6(R$id.mTextPage);
            StringBuilder sb = new StringBuilder();
            sb.append(iM6);
            sb.append('/');
            sb.append(VodCategoryActivity.this.X);
            textView.setText(sb.toString());
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.l<Integer, t> {
        g() {
            super(1);
        }

        public final void b(int i) {
            ((VerticalGridView) VodCategoryActivity.this.t6(R$id.mGridCategory)).setSelectedPosition(i);
            VodCategoryActivity.this.g7(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Number) obj).intValue());
            return t.a;
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<Integer, t> {
        h() {
            super(1);
        }

        public final void b(int i) {
            ((VerticalGridView) VodCategoryActivity.this.t6(R$id.mGridCategory)).setSelectedPosition(i);
            VodCategoryActivity.this.g7(i);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Number) obj).intValue());
            return t.a;
        }
    }

    static final class i extends kotlin.jvm.internal.l implements ee.l<ChildColumn, Boolean> {
        public static final i e = new i();

        i() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(ChildColumn childColumn) {
            kotlin.jvm.internal.k.f(childColumn, "it");
            boolean z = true;
            if (!me.l.h("Todos", childColumn.getName(), true) && !kotlin.jvm.internal.k.a("All", childColumn.getAlias())) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.l<ChildColumn, t> {
        j() {
            super(1);
        }

        public final void b(ChildColumn childColumn) {
            VodCategoryActivity.this.d0 = childColumn.getId();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ChildColumn) obj);
            return t.a;
        }
    }

    static final class k extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        public static final k e = new k();

        k() {
            super(1);
        }

        public final void invoke(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }
    }

    static final class l extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        public static final l e = new l();

        l() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            kotlin.jvm.internal.k.f(intent, "it");
            Intent intentPutExtra = intent.putExtra("vod_type", "");
            kotlin.jvm.internal.k.e(intentPutExtra, "it.putExtra(VodSearchActivity.KEY_VOD_TYPE, \"\")");
            return intentPutExtra;
        }
    }

    private final void h7() {
        this.W = 1;
        this.Y = 1;
        this.G = 1;
        this.I = 0;
        this.X = 0;
        ((TextView) t6(R$id.mTextTotal)).setText("");
        ((TextView) t6(R$id.mTextPage)).setText("");
        this.g0.E(0);
    }

    protected void U4() {
        v2.e.d(6, "g");
        L6();
        ((VodCategoryRootView) t6(R$id.rlContent)).setBackgroundDrawable(v2.c.a(this, R$color.color_0b0b0b));
        if (this.k0) {
            ((ViewStub) t6(R$id.mVsBlSearch)).inflate();
            ((TextView) t6(R$id.mTvAdultTips)).setVisibility(0);
        } else {
            ((ViewStub) t6(R$id.mVsNormalSearch)).inflate();
            ((TextView) t6(R$id.mTvAdultTips)).setVisibility(8);
        }
        int i2 = R$id.mLlSearch;
        ((AutoLinearLayout) t6(i2)).setOnKeyListener(this.y0);
        int i3 = R$id.mGridCategory;
        VerticalGridView verticalGridView = (VerticalGridView) t6(i3);
        kotlin.jvm.internal.k.e(verticalGridView, "mGridCategory");
        c0.p(verticalGridView, true, false, null, 6, null);
        int i4 = R$id.mGridProgram;
        VerticalGridView verticalGridView2 = (VerticalGridView) t6(i4);
        kotlin.jvm.internal.k.e(verticalGridView2, "mGridProgram");
        c0.p(verticalGridView2, true, false, null, 6, null);
        ((VerticalGridView) t6(i3)).setOnKeyInterceptListener(this.z0);
        ((VerticalGridView) t6(i4)).setOnChildViewHolderSelectedListener(this.A0);
        ((VerticalGridView) t6(i3)).setOnChildSelectedListener(this.B0);
        i1.a((VerticalGridView) t6(i4));
        ((VerticalGridView) t6(i4)).setOnKeyInterceptListener(new f1(this));
        ((VerticalGridView) t6(i4)).setAdapter(this.g0);
        ((VerticalGridView) t6(i4)).setWindowAlignmentOffsetPercent(25.0f);
        this.g0.I(this.p0);
        this.g0.D(this.l0);
        this.g0.F(this.k0);
        ((VerticalGridView) t6(i4)).setOnLoadMoreListener(new g1(this));
        ((AutoLinearLayout) t6(i2)).setOnClickListener(new h1(this));
        if (!this.k0) {
            int i5 = R$id.mLlFilter;
            ((AutoLinearLayout) t6(i5)).setOnKeyListener(this.y0);
            ((AutoLinearLayout) t6(i5)).setOnClickListener(new uc.i1(this));
        }
        v2.e.d(7, "h");
    }

    @Override // android.app.Activity
    public void setContentView(int i2) {
        v2.e.d(5, "f");
        super.setContentView(i2);
    }

    public View t6(int i2) {
        Map<Integer, View> map = this.C0;
        View view = map.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i2);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i2), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F6(VodCategoryActivity vodCategoryActivity, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(vodCategoryActivity, "this$0");
        if (keyEvent.getKeyCode() == 19 && ((VerticalGridView) vodCategoryActivity.t6(R$id.mGridProgram)).getSelectedPosition() < 6 && vodCategoryActivity.G != 1) {
            if (keyEvent.getAction() == 0 && !vodCategoryActivity.J) {
                vodCategoryActivity.J = true;
                vodCategoryActivity.f7();
                return true;
            }
            if (keyEvent.getAction() == 1) {
                vodCategoryActivity.J = false;
            }
        }
        if (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 21 || (vodCategoryActivity.g0.getItemCount() != 0 && ((VerticalGridView) vodCategoryActivity.t6(R$id.mGridProgram)).getSelectedPosition() % 6 != 0)) {
            return false;
        }
        ((ImageView) vodCategoryActivity.t6(R$id.mIvArrow)).setVisibility(8);
        int i2 = R$id.mVInterval;
        vodCategoryActivity.t6(i2).setVisibility(0);
        i2.b.b(vodCategoryActivity.F, "isFilter  " + vodCategoryActivity.q0, new Object[0]);
        if (vodCategoryActivity.k0 || !vodCategoryActivity.q0) {
            vodCategoryActivity.t6(i2).post(new v0(vodCategoryActivity));
            ((VerticalGridView) vodCategoryActivity.t6(R$id.mGridCategory)).requestFocus();
        } else {
            ((AutoLinearLayout) vodCategoryActivity.t6(R$id.mLlFilter)).requestFocus();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G6(VodCategoryActivity vodCategoryActivity) {
        kotlin.jvm.internal.k.f(vodCategoryActivity, "this$0");
        ((HorizontalScrollView) vodCategoryActivity.t6(R$id.mScrollView)).scrollTo(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H6(VodCategoryActivity vodCategoryActivity) {
        kotlin.jvm.internal.k.f(vodCategoryActivity, "this$0");
        vodCategoryActivity.e7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I6(VodCategoryActivity vodCategoryActivity, View view) {
        kotlin.jvm.internal.k.f(vodCategoryActivity, "this$0");
        if (vodCategoryActivity.m0) {
            vodCategoryActivity.i7();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J6(VodCategoryActivity vodCategoryActivity, View view) {
        kotlin.jvm.internal.k.f(vodCategoryActivity, "this$0");
        p1 p1Var = p1.a;
        p1Var.n(9);
        p1Var.i();
        p1Var.A();
        y.a.b(vodCategoryActivity.H4(), FilterActivity.class);
    }

    private final String K6(ChildColumn childColumn) {
        String alias;
        if (wa.b.c(childColumn != null ? childColumn.getAlias() : null)) {
            if (childColumn == null || (alias = childColumn.getName()) == null) {
                return "";
            }
        } else if (childColumn == null || (alias = childColumn.getAlias()) == null) {
            return "";
        }
        return alias;
    }

    private final void L6() {
        if (!((com.module.basemvp.a) this).B) {
            this.u0 = getIntent().getIntExtra("extra_parent_column_id", -1);
            this.K = getIntent().getIntExtra("extra_column_id", -1);
            String stringExtra = getIntent().getStringExtra("extra_column_code");
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.L = stringExtra;
            String stringExtra2 = getIntent().getStringExtra("extra_column_name");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            this.V = stringExtra2;
            this.k0 = getIntent().getBooleanExtra("extra_restrict", false);
            String stringExtra3 = getIntent().getStringExtra("extra_category_type");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            this.p0 = stringExtra3;
            this.n0 = getIntent().getIntExtra("extra_category_index", 0);
            String stringExtra4 = getIntent().getStringExtra("extra_play_entrance");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            this.o0 = stringExtra4;
            String stringExtra5 = getIntent().getStringExtra("extra_category_selected_alias");
            this.r0 = stringExtra5 != null ? stringExtra5 : "";
        }
        this.l0 = kotlin.jvm.internal.k.a(this.p0, k9.d.a.r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int M6(int i2) {
        int i3 = i2 % 12;
        int i4 = i2 / 12;
        if (i3 != 0) {
            i4++;
        }
        return i4 + (this.G - 1);
    }

    private final int O6(int i2) {
        int i3 = i2 % 12;
        int i4 = i2 / 12;
        return i3 == 0 ? i4 : i4 + 1;
    }

    private final String P6(ChildColumn childColumn) {
        String alias;
        if (wa.b.c(this.o0)) {
            return (childColumn == null || (alias = childColumn.getAlias()) == null) ? "" : alias;
        }
        return this.o0 + '/' + K6(childColumn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q6(int i2) {
        if (i2 >= this.G && this.i0.size() > (i2 - this.G) * 12) {
            int i3 = R$id.mGridProgram;
            ((VerticalGridView) t6(i3)).scrollToPosition((i2 - this.G) * 12);
            ((VerticalGridView) t6(i3)).setSelectedPositionSmooth((i2 - this.G) * 12);
            return;
        }
        this.I = 1;
        this.H = i2;
        if (this.j0 != null) {
            this.e0 = true;
            u uVar = (u) h5();
            ChildColumn childColumn = this.j0;
            kotlin.jvm.internal.k.c(childColumn);
            uVar.L3(childColumn.getId(), 12, this.H, 24);
        }
    }

    private final void R6(List<ChildColumn> list) {
        Disposable disposable = this.w0;
        if (disposable != null) {
            disposable.dispose();
        }
        this.w0 = Observable.fromCallable(new y0(list, this)).compose(v2.f.b()).subscribe(new z0(new b()), new a1(c.e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t S6(List list, VodCategoryActivity vodCategoryActivity) {
        kotlin.jvm.internal.k.f(list, "$list");
        kotlin.jvm.internal.k.f(vodCategoryActivity, "this$0");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ChildColumn childColumn = (ChildColumn) it.next();
            ca.l lVar = ca.l.a;
            String strE = lVar.e(childColumn.getPosterList(), q0.a.b.e());
            String strE2 = lVar.e(childColumn.getPosterList(), q0.a.d.e());
            if (strE != null && strE2 != null) {
                Drawable drawableC = lVar.c(strE);
                Drawable drawableC2 = lVar.c(strE2);
                if (drawableC != null && drawableC2 != null) {
                    vodCategoryActivity.v0.put(Integer.valueOf(childColumn.getId()), new ia.f(drawableC, drawableC2, drawableC2));
                }
            }
        }
        return t.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean V6(VodCategoryActivity vodCategoryActivity, KeyEvent keyEvent) {
        boolean z;
        kotlin.jvm.internal.k.f(vodCategoryActivity, "this$0");
        if (keyEvent.getAction() != 0) {
            return false;
        }
        if (keyEvent.getKeyCode() == 19 && ((VerticalGridView) vodCategoryActivity.t6(R$id.mGridCategory)).getSelectedPosition() == 0) {
            if (vodCategoryActivity.k0) {
                ((AutoLinearLayout) vodCategoryActivity.t6(R$id.mLlSearch)).requestFocus();
            } else {
                ((AutoLinearLayout) vodCategoryActivity.t6(R$id.mLlFilter)).requestFocus();
            }
            z = true;
        } else {
            z = false;
        }
        if (keyEvent.getKeyCode() == 22) {
            int i2 = R$id.mIvArrow;
            ((ImageView) vodCategoryActivity.t6(i2)).setVisibility(0);
            vodCategoryActivity.t6(R$id.mVInterval).setVisibility(8);
            ((ImageView) vodCategoryActivity.t6(i2)).post(new b1(vodCategoryActivity));
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W6(VodCategoryActivity vodCategoryActivity) {
        kotlin.jvm.internal.k.f(vodCategoryActivity, "this$0");
        int i2 = R$id.mScrollView;
        ((HorizontalScrollView) vodCategoryActivity.t6(i2)).smoothScrollTo(((HorizontalScrollView) vodCategoryActivity.t6(i2)).getWidth(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean X6(VodCategoryActivity vodCategoryActivity, View view, int i2, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(vodCategoryActivity, "this$0");
        if (keyEvent.getAction() == 0) {
            if (i2 != 19) {
                if (i2 != 20) {
                    if (i2 == 22) {
                        int i3 = R$id.mIvArrow;
                        ((ImageView) vodCategoryActivity.t6(i3)).setVisibility(0);
                        vodCategoryActivity.t6(R$id.mVInterval).setVisibility(8);
                        if (!vodCategoryActivity.k0 && view.getId() == R$id.mLlFilter) {
                            vodCategoryActivity.q0 = true;
                            i2.b.b(vodCategoryActivity.F, "isFilter  " + vodCategoryActivity.q0 + "   mSearchFilterKeyListener ", new Object[0]);
                        }
                        ((ImageView) vodCategoryActivity.t6(i3)).post(new x0(vodCategoryActivity));
                    }
                } else if (!vodCategoryActivity.k0 && view.getId() == R$id.mLlFilter) {
                    vodCategoryActivity.q0 = false;
                    vodCategoryActivity.g7(0);
                } else if (vodCategoryActivity.k0 && view.getId() == R$id.mLlSearch) {
                    vodCategoryActivity.g7(0);
                }
            } else if (!vodCategoryActivity.k0 && view.getId() == R$id.mLlFilter) {
                vodCategoryActivity.q0 = false;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y6(VodCategoryActivity vodCategoryActivity) {
        kotlin.jvm.internal.k.f(vodCategoryActivity, "this$0");
        int i2 = R$id.mScrollView;
        ((HorizontalScrollView) vodCategoryActivity.t6(i2)).smoothScrollTo(((HorizontalScrollView) vodCategoryActivity.t6(i2)).getWidth(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Z6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a7(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b7(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c7(VodCategoryActivity vodCategoryActivity, List list) {
        kotlin.jvm.internal.k.f(vodCategoryActivity, "this$0");
        if (vodCategoryActivity.d0 == -1) {
            vodCategoryActivity.d0 = ((ChildColumn) ((ArrayList) list).get(0)).getId();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d7(VodCategoryActivity vodCategoryActivity) {
        kotlin.jvm.internal.k.f(vodCategoryActivity, "this$0");
        int i2 = R$id.mGridProgram;
        int selectedPosition = ((VerticalGridView) vodCategoryActivity.t6(i2)).getSelectedPosition();
        if (selectedPosition < 6) {
            return false;
        }
        ((VerticalGridView) vodCategoryActivity.t6(i2)).setSelectedPositionSmooth(selectedPosition - 6);
        return false;
    }

    private final void e7() {
        int iM6 = M6(this.i0.size());
        this.W = iM6;
        int i2 = this.Y;
        int i3 = this.X - 1;
        boolean z = false;
        if (i2 <= iM6 && iM6 <= i3) {
            z = true;
        }
        if (z) {
            this.I = 2;
            this.Y = iM6 + 1;
            if (this.j0 != null) {
                u uVar = (u) h5();
                ChildColumn childColumn = this.j0;
                kotlin.jvm.internal.k.c(childColumn);
                uVar.L3(childColumn.getId(), 12, this.Y, 24);
            }
        }
    }

    private final void f7() {
        int i2 = this.G;
        int i3 = i2 - 2;
        this.H = i3;
        if (i3 < 1) {
            this.H = 1;
        }
        int i4 = (i2 - this.H) * 12;
        this.I = 3;
        if (this.j0 != null) {
            u uVar = (u) h5();
            ChildColumn childColumn = this.j0;
            kotlin.jvm.internal.k.c(childColumn);
            uVar.L3(childColumn.getId(), 12, this.H, Integer.valueOf(i4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g7(int i2) {
        if (i2 >= this.h0.size()) {
            return;
        }
        this.j0 = this.h0.get(i2);
        TextView textView = (TextView) t6(R$id.mTextTitle);
        StringBuilder sb = new StringBuilder();
        sb.append(this.s0);
        sb.append(" > ");
        ChildColumn childColumn = this.j0;
        String name = childColumn != null ? childColumn.getName() : null;
        ChildColumn childColumn2 = this.j0;
        sb.append(m2.i.c(name, childColumn2 != null ? childColumn2.getAlias() : null));
        textView.setText(sb.toString());
        q0 q0Var = q0.a;
        ChildColumn childColumn3 = this.j0;
        List<PosterList> posterList = childColumn3 != null ? childColumn3.getPosterList() : null;
        q0.a aVar = q0.a.h;
        String strI = q0Var.i(posterList, aVar);
        String strI2 = TextUtils.isEmpty(strI) ? q0Var.i(this.t0, aVar) : strI;
        VodCategoryRootView vodCategoryRootView = (VodCategoryRootView) t6(R$id.rlContent);
        kotlin.jvm.internal.k.e(vodCategoryRootView, "rlContent");
        q0.K(q0Var, this, strI2, vodCategoryRootView, v2.c.a(this, R$color.color_0b0b0b), null, null, 0, 112, null);
        this.i0.clear();
        this.g0.d();
        this.g0.C(P6(this.h0.get(i2)), this.h0.get(i2).getId());
        h7();
        if (this.m0) {
            ((u) h5()).A3();
            this.x0.removeMessages(10001);
            this.x0.sendEmptyMessageDelayed(10001, 100L);
        }
    }

    private final void i7() {
        p1 p1Var = p1.a;
        p1Var.n(10);
        if (this.k0) {
            y.a.b(H4(), RestrictLevelSearchActivity.class);
        } else {
            p1Var.n(7);
            y.d(y.a, H4(), VodSearchActivity.class, null, l.e, 2, null);
        }
    }

    @Override // pc.m
    public void B() {
        ((LoadingView) t6(R$id.mLoadingView)).setVisibility(0);
    }

    @Override // pc.m
    public void F() {
        ((LoadingView) t6(R$id.mLoadingView)).setVisibility(8);
    }

    @Override // pc.m
    public void G() {
        Disposable disposable = this.w0;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX INFO: renamed from: N6, reason: from bridge method before code generation */
    public u i5() {
        return new u(this, this);
    }

    @Override // pc.m
    public void O(String str, int i2) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.e0 = false;
        this.Y = this.W;
        com.module.basemvp.a.F5(this, str, true, null, null, null, null, null, 124, null);
    }

    @Override // pc.m
    public void Q(GetShelveResult getShelveResult, int i2) {
        kotlin.jvm.internal.k.f(getShelveResult, "getShelveDataResult");
        if (wa.b.d(getShelveResult.getData().getAssetList())) {
            if (this.i0.size() == 0) {
                this.i0.clear();
                this.g0.d();
                this.g0.E(0);
                h7();
            }
            int iM6 = M6(this.i0.size());
            this.W = iM6;
            this.Y = iM6;
            return;
        }
        int i3 = this.I;
        if (i3 == 1) {
            this.G = this.H;
            this.i0.clear();
            ArrayList<AssetList> arrayList = this.i0;
            List<AssetList> assetList = getShelveResult.getData().getAssetList();
            kotlin.jvm.internal.k.d(assetList, "null cannot be cast to non-null type java.util.ArrayList<core.request.result.AssetList>");
            arrayList.addAll((ArrayList) assetList);
            this.g0.notifyDataSetChanged();
            TextView textView = (TextView) t6(R$id.mTextPage);
            StringBuilder sb = new StringBuilder();
            sb.append(this.G);
            sb.append('/');
            sb.append(this.X);
            textView.setText(sb.toString());
            int i4 = R$id.mGridProgram;
            ((VerticalGridView) t6(i4)).scrollToPosition(0);
            ((VerticalGridView) t6(i4)).setSelectedPositionSmooth(0);
        } else if (i3 == 2) {
            ArrayList<AssetList> arrayList2 = this.i0;
            List<AssetList> assetList2 = getShelveResult.getData().getAssetList();
            kotlin.jvm.internal.k.d(assetList2, "null cannot be cast to non-null type java.util.ArrayList<core.request.result.AssetList>");
            arrayList2.addAll((ArrayList) assetList2);
            m2 m2Var = this.g0;
            int size = this.i0.size();
            List<AssetList> assetList3 = getShelveResult.getData().getAssetList();
            kotlin.jvm.internal.k.c(assetList3);
            m2Var.notifyItemRangeChanged((size - assetList3.size()) - 1, this.i0.size());
        } else if (i3 != 3) {
            this.G = 1;
            List<AssetList> assetList4 = getShelveResult.getData().getAssetList();
            kotlin.jvm.internal.k.c(assetList4);
            ArrayList<AssetList> arrayList3 = (ArrayList) assetList4;
            this.i0 = arrayList3;
            this.g0.n(arrayList3);
            int assetListTotalSize = getShelveResult.getData().getAssetListTotalSize();
            this.g0.E(assetListTotalSize);
            this.X = O6(assetListTotalSize);
            TextView textView2 = (TextView) t6(R$id.mTextTotal);
            z zVar = z.a;
            String string = getString(R$string.total, Integer.valueOf(assetListTotalSize));
            kotlin.jvm.internal.k.e(string, "getString(R.string.total, totalSize)");
            String str = String.format(string, Arrays.copyOf(new Object[0], 0));
            kotlin.jvm.internal.k.e(str, "format(format, *args)");
            textView2.setText(str);
            TextView textView3 = (TextView) t6(R$id.mTextPage);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.W);
            sb2.append('/');
            sb2.append(this.X);
            textView3.setText(sb2.toString());
        } else {
            this.J = false;
            this.G = this.H;
            ArrayList<AssetList> arrayList4 = this.i0;
            List<AssetList> assetList5 = getShelveResult.getData().getAssetList();
            kotlin.jvm.internal.k.d(assetList5, "null cannot be cast to non-null type java.util.ArrayList<core.request.result.AssetList>");
            arrayList4.addAll(0, (ArrayList) assetList5);
            m2 m2Var2 = this.g0;
            List<AssetList> assetList6 = getShelveResult.getData().getAssetList();
            kotlin.jvm.internal.k.c(assetList6);
            m2Var2.notifyItemRangeInserted(0, assetList6.size());
            Looper.myQueue().addIdleHandler(new w0(this));
        }
        int iM7 = M6(this.i0.size());
        this.W = iM7;
        this.Y = iM7;
    }

    @Override // pc.m
    public void V(String str, boolean z) {
        kotlin.jvm.internal.k.f(str, "errCode");
        if (!z) {
            com.module.basemvp.a.F5(this, str, true, null, null, null, null, null, 124, null);
            return;
        }
        ChildColumn childColumn = new ChildColumn();
        childColumn.setId(this.K);
        childColumn.setName(this.V);
        childColumn.setAlias(this.V);
        this.h0 = ud.j.c(new ChildColumn[]{childColumn});
        w1 w1Var = new w1();
        this.f0 = w1Var;
        w1Var.n(this.h0);
        w1 w1Var2 = this.f0;
        w1 w1Var3 = null;
        if (w1Var2 == null) {
            kotlin.jvm.internal.k.u("mCategoryAdapter");
            w1Var2 = null;
        }
        w1Var2.v(new g());
        int i2 = R$id.mGridCategory;
        VerticalGridView verticalGridView = (VerticalGridView) t6(i2);
        w1 w1Var4 = this.f0;
        if (w1Var4 == null) {
            kotlin.jvm.internal.k.u("mCategoryAdapter");
        } else {
            w1Var3 = w1Var4;
        }
        verticalGridView.setAdapter(w1Var3);
        ((VerticalGridView) t6(i2)).requestFocus();
        this.d0 = this.K;
    }

    @Override // pc.m
    public void W0(int i2) {
        this.K = i2;
    }

    @Override // pc.m
    public void b0(RecommendColumnContentDataBean recommendColumnContentDataBean) {
        kotlin.jvm.internal.k.f(recommendColumnContentDataBean, "bean");
        this.s0 = recommendColumnContentDataBean.getFirstLevelColumnName();
        this.t0 = recommendColumnContentDataBean.getParentPosterList();
        List<ChildColumn> columnList = recommendColumnContentDataBean.getColumnList();
        kotlin.jvm.internal.k.d(columnList, "null cannot be cast to non-null type java.util.ArrayList<core.request.result.ChildColumn>{ kotlin.collections.TypeAliasesKt.ArrayList<core.request.result.ChildColumn> }");
        this.h0 = (ArrayList) columnList;
        int i2 = 0;
        int i3 = 0;
        for (Object obj : columnList) {
            int i4 = i2 + 1;
            if (i2 < 0) {
                ud.j.l();
            }
            if (kotlin.jvm.internal.k.a(((ChildColumn) obj).getAlias(), this.r0)) {
                i3 = i2;
            }
            i2 = i4;
        }
        w1 w1Var = new w1();
        this.f0 = w1Var;
        w1Var.l(a0.b(columnList));
        w1 w1Var2 = this.f0;
        w1 w1Var3 = null;
        if (w1Var2 == null) {
            kotlin.jvm.internal.k.u("mCategoryAdapter");
            w1Var2 = null;
        }
        w1Var2.v(new h());
        int i5 = R$id.mGridCategory;
        VerticalGridView verticalGridView = (VerticalGridView) t6(i5);
        w1 w1Var4 = this.f0;
        if (w1Var4 == null) {
            kotlin.jvm.internal.k.u("mCategoryAdapter");
        } else {
            w1Var3 = w1Var4;
        }
        verticalGridView.setAdapter(w1Var3);
        if (i3 != 0) {
            ((VerticalGridView) t6(i5)).setSelectedPosition(i3);
        }
        ((VerticalGridView) t6(i5)).requestFocus();
        Observable.fromIterable(columnList).filter(new u0(i.e)).take(1L).compose(v2.f.a()).subscribe(new c1(new j()), new d1(k.e), new e1(this, columnList));
        R6(columnList);
    }

    @Override // pc.m
    public void g() {
        if (this.K > 0) {
            ((u) h5()).C3(Integer.valueOf(this.K), null, 1);
        } else {
            ((u) h5()).J3(Integer.valueOf(this.u0), null, 1, this.L);
        }
    }

    protected int l5() {
        return R$layout.activity_vodcategory;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        StringBuilder sb = new StringBuilder();
        sb.append('d');
        sb.append(i2);
        v2.e.d(3, sb.toString());
        if (((VerticalGridView) t6(R$id.mGridProgram)).getFocusedChild() != null) {
            switch (i2) {
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                    this.Z = (this.Z * 10) + (i2 - 7);
                    int i3 = R$id.mTextInputNumber;
                    ((TextView) t6(i3)).setVisibility(0);
                    ((TextView) t6(i3)).setText(String.valueOf(this.Z));
                    this.x0.removeMessages(10002);
                    this.x0.sendEmptyMessageDelayed(10002, 3000L);
                    break;
            }
        }
        return super.onKeyDown(i2, keyEvent);
    }
}
