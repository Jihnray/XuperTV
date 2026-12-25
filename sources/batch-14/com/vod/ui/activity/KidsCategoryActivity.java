package com.vod.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import ca.p1;
import ca.q0;
import ca.s1;
import ca.y;
import com.module.view.LoadingView;
import com.open.leanback.widget.VerticalGridView;
import com.vod.R$id;
import com.vod.R$layout;
import com.vod.R$mipmap;
import com.vod.R$string;
import com.widget.recyclerView.LinearLayoutManagerTV;
import com.widget.recyclerView.RecyclerViewTV;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.AssetList;
import core.request.result.ChildColumn;
import core.request.result.GetShelveResult;
import core.request.result.PosterList;
import core.request.result.RecommendColumnContentDataBean;
import ee.q;
import io.reactivex.Observable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import mc.e2;
import mc.i2;
import rc.l;
import td.t;
import uc.b0;
import uc.c0;
import uc.d0;
import uc.e0;
import uc.f0;
import uc.g0;
import uc.h0;
import uc.i0;
import uc.j0;
import uc.k0;
import uc.l0;
import uc.m0;
import uc.n0;
import uc.o0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class KidsCategoryActivity extends com.module.basemvp.a<l> implements pc.f {
    public static final a t0 = new a(null);
    private int I;
    private boolean J;
    private boolean K;
    private ChildColumn Z;
    private View d0;
    private int g0;
    private int i0;
    private boolean j0;
    private ArrayList<PosterList> k0;
    private String m0;
    private List<PosterList> n0;
    public Map<Integer, View> s0 = new LinkedHashMap();
    private final String F = "KidsCategoryActivity";
    private int G = 1;
    private int H = 1;
    private int L = -1;
    private String V = "";
    private String W = "";
    private String X = "";
    private int Y = -1;
    private boolean e0 = true;
    private int f0 = 1;
    private int h0 = 1;
    private String l0 = "";
    private final td.f o0 = td.g.a(new b());
    private final td.f p0 = td.g.a(j.e);
    private final c q0 = new c(Looper.getMainLooper());
    private final d r0 = new d();

    public static final class a {

        /* JADX INFO: renamed from: com.vod.ui.activity.KidsCategoryActivity$a$a, reason: collision with other inner class name */
        static final class C0000a extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
            final /* synthetic */ Intent e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0000a(Intent intent) {
                super(1);
                this.e = intent;
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public final Intent invoke(Intent intent) {
                k.f(intent, "it");
                return this.e;
            }
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a(Context context, int i, String str, String str2, String str3, List<PosterList> list, String str4) {
            k.f(context, "context");
            k.f(str, "columnName");
            k.f(str2, "type");
            k.f(str3, "playEntrance");
            k.f(str4, "columnAlias");
            Intent intent = new Intent(context, (Class<?>) KidsCategoryActivity.class);
            intent.putExtra("extra_column_id", i);
            intent.putExtra("extra_column_name", str);
            intent.putExtra("extra_category_type", str2);
            intent.putExtra("extra_play_entrance", str3);
            intent.putExtra("extra_category_selected_alias", str4);
            if (list != null) {
                intent.putExtra("extra_column_poster", (ArrayList) list);
            }
            intent.setFlags(262144);
            y.d(y.a, context, KidsCategoryActivity.class, null, new C0000a(intent), 2, null);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<e2> {

        static final class a extends kotlin.jvm.internal.l implements ee.l<ChildColumn, t> {
            final /* synthetic */ KidsCategoryActivity e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(KidsCategoryActivity kidsCategoryActivity) {
                super(1);
                this.e = kidsCategoryActivity;
            }

            public final void b(ChildColumn childColumn) {
                k.f(childColumn, "it");
                if (this.e.e0) {
                    this.e.W6(childColumn);
                } else {
                    this.e.e0 = true;
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b((ChildColumn) obj);
                return t.a;
            }
        }

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final e2 invoke() {
            e2 e2Var = new e2();
            e2Var.setHasStableIds(true);
            e2Var.y(new a(KidsCategoryActivity.this));
            return e2Var;
        }
    }

    public static final class c extends Handler {
        c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            k.f(message, "msg");
            int i = message.what;
            if (i == 10001) {
                ChildColumn childColumn = KidsCategoryActivity.this.Z;
                if ((childColumn != null ? Integer.valueOf(childColumn.getId()) : null) != null) {
                    KidsCategoryActivity.this.I = 0;
                    l lVar = (l) KidsCategoryActivity.this.h5();
                    ChildColumn childColumn2 = KidsCategoryActivity.this.Z;
                    k.c(childColumn2);
                    lVar.F3(childColumn2.getId(), 8, 1, 24);
                    return;
                }
                return;
            }
            if (i != 10002) {
                if (i == 10003) {
                    KidsCategoryActivity.this.K = false;
                    return;
                }
                return;
            }
            if (KidsCategoryActivity.this.i0 <= 0 || KidsCategoryActivity.this.i0 > KidsCategoryActivity.this.g0) {
                s1.h(KidsCategoryActivity.this.H4(), KidsCategoryActivity.this.getString(R$string.tip_invalid_pro_number), new int[0]);
            } else {
                KidsCategoryActivity kidsCategoryActivity = KidsCategoryActivity.this;
                kidsCategoryActivity.L6(kidsCategoryActivity.i0);
            }
            KidsCategoryActivity.this.i0 = 0;
            KidsCategoryActivity kidsCategoryActivity2 = KidsCategoryActivity.this;
            int i2 = R$id.mTextInputNumber;
            ((TextView) kidsCategoryActivity2.n6(i2)).setText("");
            ((TextView) KidsCategoryActivity.this.n6(i2)).setVisibility(8);
        }
    }

    public static final class d extends com.open.leanback.widget.j {
        d() {
        }

        public void a(RecyclerView recyclerView, RecyclerView.f0 f0Var, int i, int i2) {
            int iG6 = KidsCategoryActivity.this.G6(i + 1);
            TextView textView = (TextView) KidsCategoryActivity.this.n6(R$id.mTextPage);
            StringBuilder sb = new StringBuilder();
            sb.append('(');
            sb.append(iG6);
            sb.append('/');
            sb.append(KidsCategoryActivity.this.g0);
            sb.append(')');
            textView.setText(sb.toString());
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<ChildColumn, Boolean> {
        public static final e e = new e();

        e() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(ChildColumn childColumn) {
            k.f(childColumn, "it");
            boolean z = true;
            if (!me.l.h("Todos", childColumn.getName(), true) && !k.a("All", childColumn.getAlias())) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.l<ChildColumn, t> {
        f() {
            super(1);
        }

        public final void b(ChildColumn childColumn) {
            KidsCategoryActivity.this.Y = childColumn.getId();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ChildColumn) obj);
            return t.a;
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        public static final g e = new g();

        g() {
            super(1);
        }

        public final void invoke(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }
    }

    static final class h extends kotlin.jvm.internal.l implements q<Integer, ChildColumn, Boolean, t> {
        h() {
            super(3);
        }

        public /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
            b(((Number) obj).intValue(), (ChildColumn) obj2, ((Boolean) obj3).booleanValue());
            return t.a;
        }

        public final void b(int i, ChildColumn childColumn, boolean z) {
            k.f(childColumn, "bean");
            if (z) {
                if (KidsCategoryActivity.this.e0) {
                    KidsCategoryActivity.this.W6(childColumn);
                } else {
                    KidsCategoryActivity.this.e0 = true;
                }
            }
        }
    }

    static final class i extends kotlin.jvm.internal.l implements ee.l<Intent, Intent> {
        public static final i e = new i();

        i() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Intent invoke(Intent intent) {
            k.f(intent, "it");
            Intent intentPutExtra = intent.putExtra("vod_type", "");
            k.e(intentPutExtra, "it.putExtra(VodSearchActivity.KEY_VOD_TYPE, \"\")");
            return intentPutExtra;
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.a<i2> {
        public static final j e = new j();

        j() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final i2 invoke() {
            return new i2();
        }
    }

    private final void X6() {
        this.f0 = 1;
        this.h0 = 1;
        this.G = 1;
        this.I = 0;
        this.g0 = 0;
        ((TextView) n6(R$id.mTextPage)).setText("");
    }

    public View n6(int i2) {
        Map<Integer, View> map = this.s0;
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

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if ((keyEvent != null && keyEvent.getAction() == 0) && i2 == 22) {
            if (((RecyclerViewTV) n6(R$id.mGridCategory)).getFocusedChild() != null) {
                D6().z(true);
                ((VerticalGridView) n6(R$id.mGridProgram)).requestFocus();
                return true;
            }
            int i3 = R$id.mLlFilterFocus;
            if (((AutoLinearLayout) n6(i3)).hasFocus()) {
                ((AutoLinearLayout) n6(i3)).setSelected(true);
                ((VerticalGridView) n6(R$id.mGridProgram)).requestFocus();
                return true;
            }
            int i4 = R$id.mLlSearchFocus;
            if (((AutoLinearLayout) n6(i4)).hasFocus()) {
                ((AutoLinearLayout) n6(i4)).setSelected(true);
                ((TextView) n6(R$id.tvSearch)).setSelected(true);
                ((VerticalGridView) n6(R$id.mGridProgram)).requestFocus();
                return true;
            }
        }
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
                this.i0 = (this.i0 * 10) + (i2 - 7);
                int i5 = R$id.mTextInputNumber;
                ((TextView) n6(i5)).setVisibility(0);
                ((TextView) n6(i5)).setText(String.valueOf(this.i0));
                this.q0.removeMessages(10002);
                this.q0.sendEmptyMessageDelayed(10002, 3000L);
                break;
        }
        return super.onKeyDown(i2, keyEvent);
    }

    private final e2 D6() {
        return (e2) this.o0.getValue();
    }

    private final String E6(ChildColumn childColumn) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final int G6(int i2) {
        int i3 = i2 % 8;
        int i4 = i2 / 8;
        if (i3 != 0) {
            i4++;
        }
        return i4 + (this.G - 1);
    }

    private final int I6(int i2) {
        int i3 = i2 % 8;
        int i4 = i2 / 8;
        return i3 == 0 ? i4 : i4 + 1;
    }

    private final i2 J6() {
        return (i2) this.p0.getValue();
    }

    private final String K6(ChildColumn childColumn) {
        String alias;
        if (wa.b.c(this.X)) {
            return (childColumn == null || (alias = childColumn.getAlias()) == null) ? "" : alias;
        }
        return this.X + '/' + E6(childColumn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L6(int i2) {
        if (i2 >= this.G && J6().f().size() > (i2 - this.G) * 8) {
            int i3 = R$id.mGridProgram;
            ((VerticalGridView) n6(i3)).scrollToPosition((i2 - this.G) * 8);
            ((VerticalGridView) n6(i3)).setSelectedPositionSmooth((i2 - this.G) * 8);
            return;
        }
        this.I = 1;
        this.H = i2;
        if (this.Z != null) {
            this.j0 = true;
            l lVar = (l) h5();
            ChildColumn childColumn = this.Z;
            k.c(childColumn);
            lVar.F3(childColumn.getId(), 8, this.H, 24);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M6(KidsCategoryActivity kidsCategoryActivity) {
        k.f(kidsCategoryActivity, "this$0");
        ((RecyclerViewTV) kidsCategoryActivity.n6(R$id.mGridCategory)).requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N6(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O6(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P6(KidsCategoryActivity kidsCategoryActivity, List list) {
        k.f(kidsCategoryActivity, "this$0");
        if (kidsCategoryActivity.Y == -1) {
            kidsCategoryActivity.Y = ((ChildColumn) list.get(0)).getId();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q6(KidsCategoryActivity kidsCategoryActivity, u uVar) {
        k.f(kidsCategoryActivity, "this$0");
        k.f(uVar, "$needSelectIndex");
        int childCount = ((RecyclerViewTV) kidsCategoryActivity.n6(R$id.mGridCategory)).getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            int i3 = R$id.mGridCategory;
            View childAt = ((RecyclerViewTV) kidsCategoryActivity.n6(i3)).getChildAt(i2);
            if (childAt != null && ((RecyclerViewTV) kidsCategoryActivity.n6(i3)).getChildAdapterPosition(childAt) == uVar.a) {
                childAt.requestFocus();
                ((AutoLinearLayout) kidsCategoryActivity.n6(R$id.llContent)).setFocusable(false);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R6(KidsCategoryActivity kidsCategoryActivity) {
        k.f(kidsCategoryActivity, "this$0");
        ((RecyclerViewTV) kidsCategoryActivity.n6(R$id.mGridCategory)).requestFocus();
        ((AutoLinearLayout) kidsCategoryActivity.n6(R$id.llContent)).setFocusable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean S6(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T6(KidsCategoryActivity kidsCategoryActivity) {
        k.f(kidsCategoryActivity, "this$0");
        int i2 = R$id.mGridProgram;
        int selectedPosition = ((VerticalGridView) kidsCategoryActivity.n6(i2)).getSelectedPosition();
        if (selectedPosition < 4) {
            return false;
        }
        ((VerticalGridView) kidsCategoryActivity.n6(i2)).setSelectedPositionSmooth(selectedPosition - 4);
        return false;
    }

    private final void V6() {
        int i2 = this.G;
        int i3 = i2 - 3;
        this.H = i3;
        if (i3 < 1) {
            this.H = 1;
        }
        int i4 = (i2 - this.H) * 8;
        this.I = 3;
        if (this.Z != null) {
            l lVar = (l) h5();
            ChildColumn childColumn = this.Z;
            k.c(childColumn);
            lVar.F3(childColumn.getId(), 8, this.H, Integer.valueOf(i4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W6(ChildColumn childColumn) {
        this.Z = childColumn;
        q0 q0Var = q0.a;
        List<PosterList> posterList = childColumn.getPosterList();
        q0.a aVar = q0.a.h;
        String strI = q0Var.i(posterList, aVar);
        if (TextUtils.isEmpty(strI)) {
            strI = q0Var.i(this.n0, aVar);
        }
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) n6(R$id.llContent);
        k.e(autoLinearLayout, "llContent");
        q0.L(q0Var, this, strI, autoLinearLayout, Integer.valueOf(R$mipmap.vod_kids_bg), null, null, 0, 112, null);
        X6();
        J6().d();
        J6().A(K6(childColumn), childColumn.getId());
        ((TextView) n6(R$id.mTextTitle)).setText(this.m0 + " > " + m2.i.c(childColumn.getName(), childColumn.getAlias()));
        ((l) h5()).I0();
        this.q0.removeMessages(10001);
        this.q0.sendEmptyMessageDelayed(10001, 100L);
    }

    private final void Y6() {
        int i2 = R$id.mLlSearchFocus;
        ((AutoLinearLayout) n6(i2)).setOnFocusChangeListener(new l0(this));
        int i3 = R$id.mLlFilterFocus;
        ((AutoLinearLayout) n6(i3)).setOnFocusChangeListener(new m0(this));
        int i4 = R$id.mGridProgram;
        ((VerticalGridView) n6(i4)).setOnChildViewHolderSelectedListener(this.r0);
        ((VerticalGridView) n6(i4)).setOnKeyInterceptListener(new n0(this));
        ((AutoLinearLayout) n6(i2)).setOnClickListener(new o0(this));
        ((AutoLinearLayout) n6(i3)).setOnClickListener(new c0(this));
        ((VerticalGridView) n6(i4)).setOnLoadMoreListener(new d0(this));
        D6().x(new h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z6(KidsCategoryActivity kidsCategoryActivity, View view, boolean z) {
        k.f(kidsCategoryActivity, "this$0");
        if (!z || kidsCategoryActivity.K) {
            return;
        }
        ((AutoLinearLayout) kidsCategoryActivity.n6(R$id.mLlSearchFocus)).setSelected(false);
        ((TextView) kidsCategoryActivity.n6(R$id.tvSearch)).setSelected(false);
        kidsCategoryActivity.D6().r();
        kidsCategoryActivity.d0 = view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a7(KidsCategoryActivity kidsCategoryActivity, View view, boolean z) {
        k.f(kidsCategoryActivity, "this$0");
        if (z) {
            ((AutoLinearLayout) kidsCategoryActivity.n6(R$id.mLlFilterFocus)).setSelected(false);
            kidsCategoryActivity.D6().r();
            kidsCategoryActivity.d0 = view;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b7(KidsCategoryActivity kidsCategoryActivity, KeyEvent keyEvent) {
        k.f(kidsCategoryActivity, "this$0");
        if (keyEvent.getKeyCode() == 19 && ((VerticalGridView) kidsCategoryActivity.n6(R$id.mGridProgram)).getSelectedPosition() < 4 && kidsCategoryActivity.G != 1) {
            if (keyEvent.getAction() == 0 && !kidsCategoryActivity.J) {
                kidsCategoryActivity.J = true;
                kidsCategoryActivity.V6();
                return true;
            }
            if (keyEvent.getAction() == 1) {
                kidsCategoryActivity.J = false;
            }
        }
        if (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 21 || (kidsCategoryActivity.J6().getItemCount() != 0 && ((VerticalGridView) kidsCategoryActivity.n6(R$id.mGridProgram)).getSelectedPosition() % 4 != 0)) {
            return false;
        }
        if (kidsCategoryActivity.D6().v()) {
            kidsCategoryActivity.e0 = false;
            kidsCategoryActivity.D6().w();
        } else {
            View view = kidsCategoryActivity.d0;
            if (view == null) {
                return false;
            }
            if (view != null) {
                view.requestFocus();
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c7(KidsCategoryActivity kidsCategoryActivity, View view) {
        k.f(kidsCategoryActivity, "this$0");
        p1.a.n(7);
        kidsCategoryActivity.f7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d7(KidsCategoryActivity kidsCategoryActivity, View view) {
        k.f(kidsCategoryActivity, "this$0");
        p1 p1Var = p1.a;
        p1Var.n(9);
        p1Var.i();
        p1Var.A();
        y.a.b(kidsCategoryActivity.H4(), FilterActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e7(KidsCategoryActivity kidsCategoryActivity) {
        k.f(kidsCategoryActivity, "this$0");
        kidsCategoryActivity.U6();
    }

    private final void f7() {
        y.d(y.a, H4(), VodSearchActivity.class, null, i.e, 2, null);
    }

    @Override // pc.f
    public void B() {
        ((LoadingView) n6(R$id.mLoadingView)).setVisibility(0);
    }

    @Override // pc.f
    public void F() {
        ((LoadingView) n6(R$id.mLoadingView)).setVisibility(8);
    }

    /* JADX INFO: renamed from: H6, reason: from bridge method before code generation */
    public l i5() {
        return new l(this, this);
    }

    @Override // pc.f
    public void O(String str, int i2) {
        k.f(str, "errCode");
        this.j0 = false;
        this.h0 = this.f0;
        com.module.basemvp.a.F5(this, str, true, null, null, null, null, null, 124, null);
    }

    @Override // pc.f
    public void Q(GetShelveResult getShelveResult, int i2) {
        k.f(getShelveResult, "getShelveDataResult");
        if (wa.b.d(getShelveResult.getData().getAssetList())) {
            if (J6().getItemCount() == 0) {
                J6().d();
                X6();
            }
            int iG6 = G6(J6().getItemCount());
            this.f0 = iG6;
            this.h0 = iG6;
            return;
        }
        int i3 = this.I;
        if (i3 == 1) {
            this.G = this.H;
            this.K = true;
            List<AssetList> assetList = getShelveResult.getData().getAssetList();
            k.c(assetList);
            J6().l((ArrayList) assetList);
            TextView textView = (TextView) n6(R$id.mTextPage);
            StringBuilder sb = new StringBuilder();
            sb.append(this.G);
            sb.append('/');
            sb.append(this.g0);
            textView.setText(sb.toString());
            this.q0.removeMessages(10003);
            this.q0.sendEmptyMessage(10003);
            int i4 = R$id.mGridProgram;
            ((VerticalGridView) n6(i4)).scrollToPosition(0);
            ((VerticalGridView) n6(i4)).setSelectedPositionSmooth(0);
        } else if (i3 == 2) {
            i2 i2VarJ6 = J6();
            List<AssetList> assetList2 = getShelveResult.getData().getAssetList();
            k.d(assetList2, "null cannot be cast to non-null type java.util.ArrayList<core.request.result.AssetList>");
            i2VarJ6.b((ArrayList) assetList2);
        } else if (i3 != 3) {
            this.G = 1;
            List<AssetList> assetList3 = getShelveResult.getData().getAssetList();
            k.c(assetList3);
            J6().l((ArrayList) assetList3);
            this.g0 = I6(getShelveResult.getData().getAssetListTotalSize());
            TextView textView2 = (TextView) n6(R$id.mTextPage);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f0);
            sb2.append('/');
            sb2.append(this.g0);
            textView2.setText(sb2.toString());
        } else {
            this.J = false;
            this.G = this.H;
            List listF = J6().f();
            List<AssetList> assetList4 = getShelveResult.getData().getAssetList();
            k.d(assetList4, "null cannot be cast to non-null type java.util.ArrayList<core.request.result.AssetList>");
            listF.addAll(0, (ArrayList) assetList4);
            i2 i2VarJ7 = J6();
            List<AssetList> assetList5 = getShelveResult.getData().getAssetList();
            k.c(assetList5);
            i2VarJ7.notifyItemRangeInserted(0, assetList5.size());
            Looper.myQueue().addIdleHandler(new e0(this));
        }
        int iG7 = G6(J6().f().size());
        this.f0 = iG7;
        this.h0 = iG7;
    }

    @Override // pc.f
    public void V(String str, boolean z) {
        k.f(str, "errCode");
        if (!z) {
            com.module.basemvp.a.F5(this, str, true, null, null, null, null, null, 124, null);
            return;
        }
        ChildColumn childColumn = new ChildColumn();
        childColumn.setId(this.L);
        childColumn.setName(this.V);
        childColumn.setAlias(this.V);
        childColumn.setPosterList(this.k0);
        D6().l(ud.j.i(new ChildColumn[]{childColumn}));
        int i2 = R$id.mGridCategory;
        ((RecyclerViewTV) n6(i2)).setFocusable(true);
        ((RecyclerViewTV) n6(i2)).post(new f0(this));
        this.Y = this.L;
    }

    @Override // pc.f
    public void b0(RecommendColumnContentDataBean recommendColumnContentDataBean) {
        k.f(recommendColumnContentDataBean, "bean");
        this.n0 = recommendColumnContentDataBean.getParentPosterList();
        this.m0 = recommendColumnContentDataBean.getFirstLevelColumnName();
        List<ChildColumn> columnList = recommendColumnContentDataBean.getColumnList();
        e2 e2VarD6 = D6();
        k.d(columnList, "null cannot be cast to non-null type kotlin.collections.MutableList<core.request.result.ChildColumn>");
        e2VarD6.l(a0.b(columnList));
        ((RecyclerViewTV) n6(R$id.mGridCategory)).setFocusable(true);
        u uVar = new u();
        int i2 = 0;
        for (Object obj : columnList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                ud.j.l();
            }
            ChildColumn childColumn = (ChildColumn) obj;
            if ((this.l0.length() > 0) && k.a(childColumn.getAlias(), this.l0)) {
                uVar.a = i2;
            }
            i2 = i3;
        }
        if (uVar.a != 0) {
            int i4 = R$id.mGridCategory;
            ((RecyclerViewTV) n6(i4)).scrollToPosition(uVar.a);
            ((RecyclerViewTV) n6(i4)).postDelayed(new b0(this, uVar), 200L);
        } else {
            ((RecyclerViewTV) n6(R$id.mGridCategory)).post(new g0(this));
        }
        Observable.fromIterable(columnList).filter(new h0(e.e)).take(1L).compose(v2.f.a()).subscribe(new i0(new f()), new j0(g.e), new k0(this, columnList));
    }

    @Override // pc.f
    public void g() {
        if (this.L > 0) {
            ((l) h5()).z3(Integer.valueOf(this.L), null, 1);
        }
    }

    protected int l5() {
        return R$layout.activity_kidscategory;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.q0.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    private final void F6() {
        ArrayList<PosterList> arrayList;
        this.L = getIntent().getIntExtra("extra_column_id", -1);
        String stringExtra = getIntent().getStringExtra("extra_column_name");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.V = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("extra_category_type");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.W = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("extra_play_entrance");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.X = stringExtra3;
        Serializable serializableExtra = getIntent().getSerializableExtra("extra_column_poster");
        if (serializableExtra instanceof ArrayList) {
            arrayList = (ArrayList) serializableExtra;
        } else {
            arrayList = null;
        }
        this.k0 = arrayList;
        String stringExtra4 = getIntent().getStringExtra("extra_category_selected_alias");
        if (stringExtra4 != null) {
            str = stringExtra4;
        }
        this.l0 = str;
    }

    private final void U6() {
        int iG6 = G6(J6().f().size());
        this.f0 = iG6;
        int i2 = this.h0;
        int i3 = this.g0 - 1;
        boolean z = false;
        if (i2 <= iG6 && iG6 <= i3) {
            z = true;
        }
        if (z) {
            this.I = 2;
            this.h0 = iG6 + 1;
            if (this.Z != null) {
                l lVar = (l) h5();
                ChildColumn childColumn = this.Z;
                k.c(childColumn);
                lVar.F3(childColumn.getId(), 8, this.h0, 24);
            }
        }
    }

    protected void U4() {
        F6();
        int i2 = R$id.mGridCategory;
        ((RecyclerViewTV) n6(i2)).setLayoutManager(new LinearLayoutManagerTV(H4()));
        ((RecyclerViewTV) n6(i2)).setAdapter(D6());
        J6().C(this.W);
        int i3 = R$id.mGridProgram;
        ((VerticalGridView) n6(i3)).setAdapter(J6());
        VerticalGridView verticalGridView = (VerticalGridView) n6(i3);
        k.e(verticalGridView, "mGridProgram");
        ca.c0.p(verticalGridView, true, false, null, 6, null);
        ((VerticalGridView) n6(i3)).setWindowAlignmentOffsetPercent(25.0f);
        ((TextView) n6(R$id.tvSearch)).setTypeface(Typeface.createFromAsset(c5().getAssets(), "amazingkids.otf"));
        ((TextView) n6(R$id.tvFilter)).setTypeface(Typeface.createFromAsset(c5().getAssets(), "amazingkids.otf"));
        ((AutoLinearLayout) n6(R$id.llContent)).requestFocus();
        Y6();
    }
}
