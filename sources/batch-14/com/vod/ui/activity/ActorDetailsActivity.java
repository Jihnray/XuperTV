package com.vod.ui.activity;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import ca.i1;
import ca.m1;
import ca.q0;
import com.module.childlock.view.MarqueTextView;
import com.module.view.LoadingView;
import com.open.leanback.widget.VerticalGridView;
import com.titans.entity.CdnType;
import com.vod.R$color;
import com.vod.R$drawable;
import com.vod.R$id;
import com.vod.R$layout;
import com.vod.R$string;
import com.widget.custom.MemoryListView;
import com.zhy.autolayout.AutoLinearLayout;
import com.zhy.autolayout.AutoRelativeLayout;
import core.request.result.PersonDetailInfo;
import core.request.result.PersonWorksData;
import core.request.result.PersonWorksInfo;
import ee.p;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.a0;
import td.t;
import uc.m;
import uc.n;
import uc.o;
import uc.q;
import uc.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ActorDetailsActivity extends com.module.basemvp.a<pc.a> implements pc.b {
    public static final a j0 = new a(null);
    private int K;
    private int L;
    private boolean X;
    private String Y;
    private String Z;
    private PersonDetailInfo d0;
    private mc.a e0;
    private mc.e f0;
    public Map<Integer, View> i0 = new LinkedHashMap();
    private final String F = "ActorDetailsActivity";
    private String G = "";
    private String H = "";
    private String I = "";
    private int J = 1;
    private int V = 1;
    private final int W = 20;
    private final td.f g0 = td.g.a(h.e);
    private final i h0 = new i();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Long, Integer> {
        b() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Integer invoke(Long l) {
            int iB;
            kotlin.jvm.internal.k.f(l, "it");
            mc.a aVar = null;
            if (kotlin.jvm.internal.k.a("cast_type_director", ActorDetailsActivity.this.Y)) {
                mc.a aVar2 = ActorDetailsActivity.this.e0;
                if (aVar2 == null) {
                    kotlin.jvm.internal.k.u("mActorAdapter");
                } else {
                    aVar = aVar2;
                }
                iB = aVar.c();
            } else {
                mc.a aVar3 = ActorDetailsActivity.this.e0;
                if (aVar3 == null) {
                    kotlin.jvm.internal.k.u("mActorAdapter");
                } else {
                    aVar = aVar3;
                }
                iB = aVar.b();
            }
            return Integer.valueOf(iB);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Integer, t> {
        c() {
            super(1);
        }

        public final void b(Integer num) {
            i2.b.b(ActorDetailsActivity.this.F, "position:" + num, new Object[0]);
            ActorDetailsActivity actorDetailsActivity = ActorDetailsActivity.this;
            int i = R$id.mGridActorList;
            ((MemoryListView) actorDetailsActivity.u6(i)).requestFocus();
            MemoryListView memoryListView = (MemoryListView) ActorDetailsActivity.this.u6(i);
            kotlin.jvm.internal.k.e(num, "it");
            memoryListView.setSelectionTriggerItemSelect(num.intValue());
            AdapterView.OnItemClickListener onItemClickListener = ((MemoryListView) ActorDetailsActivity.this.u6(i)).getOnItemClickListener();
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick((MemoryListView) ActorDetailsActivity.this.u6(i), ((MemoryListView) ActorDetailsActivity.this.u6(i)).getSelectedView(), num.intValue(), num.intValue());
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Integer) obj);
            return t.a;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        public static final d e = new d();

        d() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<Disposable, t> {
        e() {
            super(1);
        }

        public final void b(Disposable disposable) {
            ActorDetailsActivity.this.c();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Disposable) obj);
            return t.a;
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.l<Long, t> {
        f() {
            super(1);
        }

        public final void b(Long l) {
            ActorDetailsActivity.this.i7(true);
            ActorDetailsActivity actorDetailsActivity = ActorDetailsActivity.this;
            PersonDetailInfo personDetailInfo = actorDetailsActivity.d0;
            kotlin.jvm.internal.k.c(personDetailInfo);
            actorDetailsActivity.X6(personDetailInfo);
            ActorDetailsActivity.this.Z = null;
            ActorDetailsActivity.this.Y6();
            ((Button) ActorDetailsActivity.this.u6(R$id.mButtonMovie)).requestFocus();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Long) obj);
            return t.a;
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        public static final g e = new g();

        g() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.a<vc.a> {
        public static final h e = new h();

        h() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final vc.a invoke() {
            return new vc.a();
        }
    }

    public static final class i extends com.open.leanback.widget.j {
        i() {
        }

        public void a(RecyclerView recyclerView, RecyclerView.f0 f0Var, int i, int i2) {
            ((TextView) ActorDetailsActivity.this.u6(R$id.mTextPageIndicator)).setText(ActorDetailsActivity.this.P6(i + 1));
        }
    }

    public static final class j implements AdapterView.OnItemSelectedListener {
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }

        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            kotlin.jvm.internal.k.f(view, "view");
            ActorDetailsActivity.this.f7(view, i);
        }
    }

    public static final class k extends com.open.leanback.widget.a.f {
        public void b() {
        }

        k() {
        }

        public void a() {
            if (m0.e.a(ActorDetailsActivity.this.H4())) {
                return;
            }
            com.bumptech.glide.c.u(ActorDetailsActivity.this.H4().getApplicationContext()).q();
        }

        public void c() {
            if (m0.e.a(ActorDetailsActivity.this.H4())) {
                return;
            }
            com.bumptech.glide.c.u(ActorDetailsActivity.this.H4().getApplicationContext()).p();
        }
    }

    static final class l extends kotlin.jvm.internal.l implements p<View, Boolean, t> {
        l() {
            super(2);
        }

        public final void b(View view, boolean z) {
            kotlin.jvm.internal.k.f(view, "view");
            if (z) {
                if (kotlin.jvm.internal.k.a(ActorDetailsActivity.this.Z, "works_type_movie")) {
                    ((Button) ActorDetailsActivity.this.u6(R$id.mButtonMovie)).setSelected(true);
                } else if (kotlin.jvm.internal.k.a(ActorDetailsActivity.this.Z, "works_type_series")) {
                    ((Button) ActorDetailsActivity.this.u6(R$id.mButtonSeries)).setSelected(true);
                }
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((View) obj, ((Boolean) obj2).booleanValue());
            return t.a;
        }
    }

    private final void C7(TextView textView, String str, int i2, String str2) {
        String strSubstring = str.substring(0, i2);
        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        textView.setText(strSubstring + "..." + str2);
        Layout layout = textView.getLayout();
        int lineCount = layout.getLineCount();
        if (layout.getEllipsisCount(lineCount - 1) > 0) {
            C7(textView, str, i2 - 2, str2);
            return;
        }
        textView.setText(strSubstring + "...");
        if (textView.getLayout().getLineCount() != lineCount) {
            StringBuilder sb = new StringBuilder();
            String strSubstring2 = strSubstring.substring(0, strSubstring.length() - 5);
            kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(strSubstring2);
            sb.append("...");
            textView.setText(sb.toString());
        }
    }

    public View u6(int i2) {
        Map<Integer, View> map = this.i0;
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

    private final vc.a K6() {
        return (vc.a) this.g0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String P6(int i2) {
        int iX;
        int iX2;
        mc.e eVar = this.f0;
        mc.e eVar2 = null;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mActorWorksAdapter");
            eVar = null;
        }
        if (i2 % eVar.x() == 0) {
            mc.e eVar3 = this.f0;
            if (eVar3 == null) {
                kotlin.jvm.internal.k.u("mActorWorksAdapter");
                eVar3 = null;
            }
            iX = i2 / eVar3.x();
        } else {
            mc.e eVar4 = this.f0;
            if (eVar4 == null) {
                kotlin.jvm.internal.k.u("mActorWorksAdapter");
                eVar4 = null;
            }
            iX = (i2 / eVar4.x()) + 1;
        }
        int iN6 = N6();
        mc.e eVar5 = this.f0;
        if (eVar5 == null) {
            kotlin.jvm.internal.k.u("mActorWorksAdapter");
            eVar5 = null;
        }
        if (iN6 % eVar5.x() == 0) {
            int iN7 = N6();
            mc.e eVar6 = this.f0;
            if (eVar6 == null) {
                kotlin.jvm.internal.k.u("mActorWorksAdapter");
            } else {
                eVar2 = eVar6;
            }
            iX2 = iN7 / eVar2.x();
        } else {
            int iN8 = N6();
            mc.e eVar7 = this.f0;
            if (eVar7 == null) {
                kotlin.jvm.internal.k.u("mActorWorksAdapter");
            } else {
                eVar2 = eVar7;
            }
            iX2 = (iN8 / eVar2.x()) + 1;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(iX);
        sb.append('/');
        sb.append(iX2);
        return sb.toString();
    }

    private final int Q6(int i2) {
        int i3 = this.W;
        return i2 % i3 == 0 ? i2 / i3 : (i2 / i3) + 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer R6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (Integer) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T6(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void W6() {
        this.f0 = new mc.e();
        int i2 = R$id.mGridWorksList;
        i1.a((VerticalGridView) u6(i2));
        VerticalGridView verticalGridView = (VerticalGridView) u6(i2);
        mc.e eVar = this.f0;
        mc.e eVar2 = null;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mActorWorksAdapter");
            eVar = null;
        }
        verticalGridView.setAdapter(eVar);
        if (this.X) {
            ((AutoLinearLayout) u6(R$id.mActorListLayout)).setVisibility(8);
            ((AutoLinearLayout) u6(R$id.mEmptyLeftLayout)).setVisibility(0);
            ((VerticalGridView) u6(i2)).setNumColumns(6);
            mc.e eVar3 = this.f0;
            if (eVar3 == null) {
                kotlin.jvm.internal.k.u("mActorWorksAdapter");
            } else {
                eVar2 = eVar3;
            }
            eVar2.z(6);
            int i3 = R$id.mImageUpArrow;
            ViewGroup.LayoutParams layoutParams = ((ImageView) u6(i3)).getLayoutParams();
            kotlin.jvm.internal.k.d(layoutParams, "null cannot be cast to non-null type com.zhy.autolayout.AutoLinearLayout.LayoutParams");
            AutoLinearLayout.a aVar = (AutoLinearLayout.a) layoutParams;
            ((LinearLayout.LayoutParams) aVar).rightMargin = bd.b.j(100);
            ((ImageView) u6(i3)).setLayoutParams(aVar);
            int i4 = R$id.mInfoLayout;
            ViewGroup.LayoutParams layoutParams2 = ((AutoLinearLayout) u6(i4)).getLayoutParams();
            kotlin.jvm.internal.k.d(layoutParams2, "null cannot be cast to non-null type com.zhy.autolayout.AutoRelativeLayout.LayoutParams");
            AutoRelativeLayout.a aVar2 = (AutoRelativeLayout.a) layoutParams2;
            ((RelativeLayout.LayoutParams) aVar2).rightMargin = bd.b.j(130);
            ((AutoLinearLayout) u6(i4)).setLayoutParams(aVar2);
            return;
        }
        ((AutoLinearLayout) u6(R$id.mEmptyLeftLayout)).setVisibility(8);
        ((AutoLinearLayout) u6(R$id.mActorListLayout)).setVisibility(0);
        Context contextH4 = H4();
        int i5 = R$id.mGridActorList;
        MemoryListView memoryListView = (MemoryListView) u6(i5);
        kotlin.jvm.internal.k.e(memoryListView, "mGridActorList");
        this.e0 = new mc.a(contextH4, memoryListView);
        MemoryListView memoryListView2 = (MemoryListView) u6(i5);
        mc.a aVar3 = this.e0;
        if (aVar3 == null) {
            kotlin.jvm.internal.k.u("mActorAdapter");
            aVar3 = null;
        }
        memoryListView2.setAdapter((ListAdapter) aVar3);
        ((VerticalGridView) u6(i2)).setNumColumns(5);
        mc.e eVar4 = this.f0;
        if (eVar4 == null) {
            kotlin.jvm.internal.k.u("mActorWorksAdapter");
        } else {
            eVar2 = eVar4;
        }
        eVar2.z(5);
        int i6 = R$id.mImageUpArrow;
        ViewGroup.LayoutParams layoutParams3 = ((ImageView) u6(i6)).getLayoutParams();
        kotlin.jvm.internal.k.d(layoutParams3, "null cannot be cast to non-null type com.zhy.autolayout.AutoLinearLayout.LayoutParams");
        AutoLinearLayout.a aVar4 = (AutoLinearLayout.a) layoutParams3;
        ((LinearLayout.LayoutParams) aVar4).rightMargin = bd.b.j(26);
        ((ImageView) u6(i6)).setLayoutParams(aVar4);
        int i7 = R$id.mInfoLayout;
        ViewGroup.LayoutParams layoutParams4 = ((AutoLinearLayout) u6(i7)).getLayoutParams();
        kotlin.jvm.internal.k.d(layoutParams4, "null cannot be cast to non-null type com.zhy.autolayout.AutoRelativeLayout.LayoutParams");
        AutoRelativeLayout.a aVar5 = (AutoRelativeLayout.a) layoutParams4;
        ((RelativeLayout.LayoutParams) aVar5).rightMargin = bd.b.j(60);
        ((AutoLinearLayout) u6(i7)).setLayoutParams(aVar5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X6(PersonDetailInfo personDetailInfo) {
        this.d0 = personDetailInfo;
        String strA = m1.a.a(personDetailInfo.getIcon());
        Drawable drawableA = v2.c.a(c5(), R$drawable.bg_placehoder);
        q0 q0Var = q0.a;
        ImageView imageView = (ImageView) u6(R$id.mImgHeader);
        kotlin.jvm.internal.k.e(imageView, "mImgHeader");
        Context contextC5 = c5();
        kotlin.jvm.internal.k.e(drawableA, "placeholder");
        q0.m(q0Var, strA, imageView, contextC5, drawableA, 0, null, 48, null);
        ((MarqueTextView) u6(R$id.tvName)).setText(H6(personDetailInfo.getName()));
        ((MarqueTextView) u6(R$id.tvBorn)).setText(H6(personDetailInfo.getBirthPlace()));
        g7(personDetailInfo.getAwards());
        k7(personDetailInfo.getIntroduction());
        ((Button) u6(R$id.mButtonMovie)).setSelected(false);
        ((Button) u6(R$id.mButtonSeries)).setSelected(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y6() {
        if (kotlin.jvm.internal.k.a(this.Z, "works_type_movie")) {
            return;
        }
        this.Z = "works_type_movie";
        mc.e eVar = this.f0;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mActorWorksAdapter");
            eVar = null;
        }
        eVar.d();
        ((TextView) u6(R$id.mTextPageIndicator)).setVisibility(8);
        x7(1);
        A7(1);
        z7(0);
        y7(0);
        PersonDetailInfo personDetailInfo = this.d0;
        if (!wa.b.f(personDetailInfo != null ? personDetailInfo.getPuId() : null)) {
            ((VerticalGridView) u6(R$id.mGridWorksList)).setVisibility(8);
            ((TextView) u6(R$id.mTextNoWorksTip)).setVisibility(0);
            return;
        }
        ((TextView) u6(R$id.mTextNoWorksTip)).setVisibility(8);
        ((VerticalGridView) u6(R$id.mGridWorksList)).setVisibility(0);
        pc.a aVar = (pc.a) h5();
        PersonDetailInfo personDetailInfo2 = this.d0;
        kotlin.jvm.internal.k.c(personDetailInfo2);
        String puId = personDetailInfo2.getPuId();
        kotlin.jvm.internal.k.c(puId);
        aVar.Q1(puId, CdnType.DIGITAL_TYPE_ICDN, L6(), this.W);
    }

    private final void Z6() {
        if (kotlin.jvm.internal.k.a(this.Z, "works_type_series")) {
            return;
        }
        this.Z = "works_type_series";
        mc.e eVar = this.f0;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mActorWorksAdapter");
            eVar = null;
        }
        eVar.d();
        ((TextView) u6(R$id.mTextPageIndicator)).setVisibility(8);
        x7(1);
        A7(1);
        z7(0);
        y7(0);
        PersonDetailInfo personDetailInfo = this.d0;
        if (!wa.b.f(personDetailInfo != null ? personDetailInfo.getPuId() : null)) {
            ((VerticalGridView) u6(R$id.mGridWorksList)).setVisibility(8);
            ((TextView) u6(R$id.mTextNoWorksTip)).setVisibility(0);
            return;
        }
        ((TextView) u6(R$id.mTextNoWorksTip)).setVisibility(8);
        ((VerticalGridView) u6(R$id.mGridWorksList)).setVisibility(0);
        pc.a aVar = (pc.a) h5();
        PersonDetailInfo personDetailInfo2 = this.d0;
        kotlin.jvm.internal.k.c(personDetailInfo2);
        String puId = personDetailInfo2.getPuId();
        kotlin.jvm.internal.k.c(puId);
        aVar.Q1(puId, "0", L6(), this.W);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a7(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b7(ActorDetailsActivity actorDetailsActivity) {
        kotlin.jvm.internal.k.f(actorDetailsActivity, "this$0");
        actorDetailsActivity.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c7(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d7(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void e7() {
        boolean z = false;
        i2.b.b(this.F, "pageDown mPageIndex: " + L6() + ", mRequestPageIndex: " + M6() + ", mTotalPage: " + O6(), new Object[0]);
        int iM6 = M6();
        int iO6 = O6();
        int iL6 = L6();
        if (iM6 <= iL6 && iL6 < iO6) {
            z = true;
        }
        if (z) {
            y7(L6() + 1);
            pc.a aVar = (pc.a) h5();
            PersonDetailInfo personDetailInfo = this.d0;
            kotlin.jvm.internal.k.c(personDetailInfo);
            String puId = personDetailInfo.getPuId();
            kotlin.jvm.internal.k.c(puId);
            aVar.Q1(puId, J1(), M6(), this.W);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f7(View view, int i2) {
        int i3 = R$id.mGridActorList;
        int firstVisiblePosition = ((MemoryListView) u6(i3)).getFirstVisiblePosition();
        int lastVisiblePosition = ((MemoryListView) u6(i3)).getLastVisiblePosition();
        mc.a aVar = this.e0;
        mc.a aVar2 = null;
        if (aVar == null) {
            kotlin.jvm.internal.k.u("mActorAdapter");
            aVar = null;
        }
        int iE = aVar.e();
        if (!(firstVisiblePosition <= iE && iE <= lastVisiblePosition)) {
            ((ImageView) u6(R$id.mActorListIndicator)).setVisibility(8);
            return;
        }
        mc.a aVar3 = this.e0;
        if (aVar3 == null) {
            kotlin.jvm.internal.k.u("mActorAdapter");
        } else {
            aVar2 = aVar3;
        }
        View viewF = aVar2.f();
        if (viewF != null) {
            int[] iArr = new int[2];
            viewF.getLocationOnScreen(iArr);
            if (iArr[1] + bd.b.g(75) <= bd.b.g(80)) {
                ((ImageView) u6(R$id.mActorListIndicator)).setVisibility(8);
                return;
            }
            int i4 = R$id.mActorListIndicator;
            ViewGroup.LayoutParams layoutParams = ((ImageView) u6(i4)).getLayoutParams();
            kotlin.jvm.internal.k.d(layoutParams, "null cannot be cast to non-null type com.zhy.autolayout.AutoLinearLayout.LayoutParams");
            AutoLinearLayout.a aVar4 = (AutoLinearLayout.a) layoutParams;
            ((LinearLayout.LayoutParams) aVar4).topMargin = iArr[1] + bd.b.g(75);
            ((ImageView) u6(i4)).setLayoutParams(aVar4);
            ((ImageView) u6(i4)).setVisibility(0);
        }
    }

    @SuppressLint({"CheckResult"})
    private final void g() {
        if (!this.X) {
            ((pc.a) h5()).d(G6(), I6(), V6());
        } else if (this.d0 != null) {
            Observable.timer(300L, TimeUnit.MILLISECONDS).compose(v2.f.a()).compose(N3()).doOnSubscribe(new uc.a(new e())).doFinally(new uc.j(this)).subscribe(new uc.k(new f()), new uc.l(g.e));
        }
    }

    private final void g7(String str) {
        String str2 = "\t\t\t\t\t\t\t" + H6(str);
        int i2 = R$id.mTextAwards;
        ((TextView) u6(i2)).setText(str2);
        Layout layout = ((TextView) u6(i2)).getLayout();
        int ellipsisCount = layout.getEllipsisCount(layout.getLineCount() - 1);
        if (layout.getLineCount() <= 0 || ellipsisCount <= 0) {
            ((TextView) u6(i2)).setFocusable(true);
            ((TextView) u6(R$id.tvAwardsMore)).setVisibility(4);
            return;
        }
        ((TextView) u6(i2)).setFocusable(false);
        int i3 = R$id.tvAwardsMore;
        ((TextView) u6(i3)).setVisibility(0);
        int lineVisibleEnd = layout.getLineVisibleEnd(layout.getLineCount() - 1);
        boolean z = this.X;
        if (z && lineVisibleEnd > 169) {
            lineVisibleEnd = 169;
        } else if (!z && lineVisibleEnd > 120) {
            lineVisibleEnd = 120;
        }
        TextView textView = (TextView) u6(i2);
        kotlin.jvm.internal.k.e(textView, "mTextAwards");
        C7(textView, str2, lineVisibleEnd - 8, ((TextView) u6(i3)).getText().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i7(boolean z) {
        if (z) {
            if (((TextView) u6(R$id.tvAwardsMore)).getVisibility() == 4) {
                ((TextView) u6(R$id.mTextAwards)).setFocusable(z);
            }
            int i2 = R$id.tvIntroductionMore;
            if (((TextView) u6(i2)).getVisibility() == 4) {
                ((TextView) u6(i2)).setFocusable(z);
            }
        }
        ((Button) u6(R$id.mButtonMovie)).setFocusable(z);
        ((Button) u6(R$id.mButtonSeries)).setFocusable(z);
    }

    private final void k7(String str) {
        String str2 = "\t\t\t\t\t\t\t\t\t" + H6(str);
        int i2 = R$id.mTextIntroduction;
        ((TextView) u6(i2)).setText(str2);
        Layout layout = ((TextView) u6(i2)).getLayout();
        if ((layout != null ? layout.getLineCount() : 0) <= 0 || layout.getEllipsisCount(layout.getLineCount() - 1) <= 0) {
            ((TextView) u6(i2)).setFocusable(true);
            ((TextView) u6(R$id.tvIntroductionMore)).setVisibility(4);
            return;
        }
        ((TextView) u6(i2)).setFocusable(false);
        int i3 = R$id.tvIntroductionMore;
        ((TextView) u6(i3)).setVisibility(0);
        int lineVisibleEnd = layout.getLineVisibleEnd(layout.getLineCount() - 1);
        boolean z = this.X;
        if (z && lineVisibleEnd > 169) {
            lineVisibleEnd = 169;
        } else if (!z && lineVisibleEnd > 120) {
            lineVisibleEnd = 120;
        }
        TextView textView = (TextView) u6(i2);
        kotlin.jvm.internal.k.e(textView, "mTextIntroduction");
        C7(textView, str2, lineVisibleEnd - 8, ((TextView) u6(i3)).getText().toString());
    }

    private final void l7() {
        int i2 = R$id.mGridActorList;
        ((MemoryListView) u6(i2)).setOnItemSelectedListener(new j());
        ((MemoryListView) u6(i2)).setOnItemClickListener(new m(this));
        ((MemoryListView) u6(i2)).setOnKeyListener(new o(this));
        int i3 = R$id.mButtonMovie;
        ((Button) u6(i3)).setFocusableInTouchMode(true);
        ((Button) u6(i3)).setOnFocusChangeListener(new uc.p(this));
        int i4 = R$id.mButtonSeries;
        ((Button) u6(i4)).setFocusableInTouchMode(true);
        ((Button) u6(i4)).setOnFocusChangeListener(new q(this));
        int i5 = R$id.mGridWorksList;
        ((VerticalGridView) u6(i5)).setOnLoadMoreListener(new r(this));
        ((VerticalGridView) u6(i5)).setOnChildViewHolderSelectedListener(this.h0);
        ((VerticalGridView) u6(i5)).setOnScrollChangeListener(new k());
        mc.e eVar = this.f0;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mActorWorksAdapter");
            eVar = null;
        }
        eVar.A(new l());
        int i6 = R$id.mTextAwards;
        ((TextView) u6(i6)).setOnClickListener(new uc.b(this));
        ((TextView) u6(R$id.tvAwardsMore)).setOnClickListener(new uc.c(this));
        ((TextView) u6(i6)).setOnFocusChangeListener(new uc.d(this));
        int i7 = R$id.mTextIntroduction;
        ((TextView) u6(i7)).setOnClickListener(new uc.e(this));
        ((TextView) u6(R$id.tvIntroductionMore)).setOnClickListener(new uc.f(this));
        ((TextView) u6(i7)).setOnFocusChangeListener(new n(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m7(ActorDetailsActivity actorDetailsActivity, AdapterView adapterView, View view, int i2, long j2) {
        kotlin.jvm.internal.k.f(actorDetailsActivity, "this$0");
        mc.a aVar = actorDetailsActivity.e0;
        if (aVar == null) {
            kotlin.jvm.internal.k.u("mActorAdapter");
            aVar = null;
        }
        aVar.g(i2, view);
        actorDetailsActivity.f7(view, i2);
        mc.a aVar2 = actorDetailsActivity.e0;
        if (aVar2 == null) {
            kotlin.jvm.internal.k.u("mActorAdapter");
            aVar2 = null;
        }
        actorDetailsActivity.X6(aVar2.d(i2));
        actorDetailsActivity.Z = null;
        actorDetailsActivity.Y6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n7(ActorDetailsActivity actorDetailsActivity, View view, int i2, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(actorDetailsActivity, "this$0");
        if (keyEvent.getAction() == 0 && i2 == 20) {
            int i3 = R$id.mGridActorList;
            if (((MemoryListView) actorDetailsActivity.u6(i3)).getCount() > 1 && ((MemoryListView) actorDetailsActivity.u6(i3)).getSelectedItemPosition() == ((MemoryListView) actorDetailsActivity.u6(i3)).getCount() - 1) {
                ((MemoryListView) actorDetailsActivity.u6(i3)).setSelectionTriggerItemSelect(0);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o7(ActorDetailsActivity actorDetailsActivity, View view, boolean z) {
        kotlin.jvm.internal.k.f(actorDetailsActivity, "this$0");
        ((TextView) actorDetailsActivity.u6(R$id.tvIntroductionDes)).setSelected(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p7(ActorDetailsActivity actorDetailsActivity, View view, boolean z) {
        kotlin.jvm.internal.k.f(actorDetailsActivity, "this$0");
        view.setSelected(false);
        if (z) {
            actorDetailsActivity.Y6();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q7(ActorDetailsActivity actorDetailsActivity, View view, boolean z) {
        kotlin.jvm.internal.k.f(actorDetailsActivity, "this$0");
        view.setSelected(false);
        if (z) {
            actorDetailsActivity.Z6();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r7(ActorDetailsActivity actorDetailsActivity) {
        kotlin.jvm.internal.k.f(actorDetailsActivity, "this$0");
        actorDetailsActivity.e7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s7(ActorDetailsActivity actorDetailsActivity, View view) {
        kotlin.jvm.internal.k.f(actorDetailsActivity, "this$0");
        Dialog dialogP9 = actorDetailsActivity.K6().p9();
        boolean z = false;
        if (dialogP9 != null && dialogP9.isShowing()) {
            z = true;
        }
        if (z) {
            return;
        }
        vc.a aVarK6 = actorDetailsActivity.K6();
        PersonDetailInfo personDetailInfo = actorDetailsActivity.d0;
        aVarK6.F9("awards", personDetailInfo != null ? personDetailInfo.getAwards() : null);
        actorDetailsActivity.K6().B9(actorDetailsActivity.a4(), "ActorDetailExplainDialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t7(ActorDetailsActivity actorDetailsActivity, View view) {
        kotlin.jvm.internal.k.f(actorDetailsActivity, "this$0");
        Dialog dialogP9 = actorDetailsActivity.K6().p9();
        boolean z = false;
        if (dialogP9 != null && dialogP9.isShowing()) {
            z = true;
        }
        if (z) {
            return;
        }
        vc.a aVarK6 = actorDetailsActivity.K6();
        PersonDetailInfo personDetailInfo = actorDetailsActivity.d0;
        aVarK6.F9("awards", personDetailInfo != null ? personDetailInfo.getAwards() : null);
        actorDetailsActivity.K6().B9(actorDetailsActivity.a4(), "ActorDetailExplainDialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u7(ActorDetailsActivity actorDetailsActivity, View view, boolean z) {
        kotlin.jvm.internal.k.f(actorDetailsActivity, "this$0");
        ((TextView) actorDetailsActivity.u6(R$id.tvAwardsDes)).setSelected(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v7(ActorDetailsActivity actorDetailsActivity, View view) {
        kotlin.jvm.internal.k.f(actorDetailsActivity, "this$0");
        Dialog dialogP9 = actorDetailsActivity.K6().p9();
        boolean z = false;
        if (dialogP9 != null && dialogP9.isShowing()) {
            z = true;
        }
        if (z) {
            return;
        }
        vc.a aVarK6 = actorDetailsActivity.K6();
        PersonDetailInfo personDetailInfo = actorDetailsActivity.d0;
        aVarK6.F9("introduction", personDetailInfo != null ? personDetailInfo.getIntroduction() : null);
        actorDetailsActivity.K6().B9(actorDetailsActivity.a4(), "DETAIL_TYPE_INTRODUCTION");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w7(ActorDetailsActivity actorDetailsActivity, View view) {
        kotlin.jvm.internal.k.f(actorDetailsActivity, "this$0");
        Dialog dialogP9 = actorDetailsActivity.K6().p9();
        boolean z = false;
        if (dialogP9 != null && dialogP9.isShowing()) {
            z = true;
        }
        if (z) {
            return;
        }
        vc.a aVarK6 = actorDetailsActivity.K6();
        PersonDetailInfo personDetailInfo = actorDetailsActivity.d0;
        aVarK6.F9("introduction", personDetailInfo != null ? personDetailInfo.getIntroduction() : null);
        actorDetailsActivity.K6().B9(actorDetailsActivity.a4(), "DETAIL_TYPE_INTRODUCTION");
    }

    public void A7(int i2) {
        this.K = i2;
    }

    public void B7(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        this.I = str;
    }

    @Override // pc.b
    public void F0() {
        ((AutoRelativeLayout) u6(R$id.mPersonLayout)).setVisibility(8);
        ((AutoLinearLayout) u6(R$id.mTextNotPerson)).setVisibility(0);
    }

    public String G6() {
        return this.G;
    }

    public String I6() {
        return this.H;
    }

    @Override // pc.b
    public String J1() {
        return kotlin.jvm.internal.k.a(this.Z, "works_type_movie") ? CdnType.DIGITAL_TYPE_ICDN : "0";
    }

    public int L6() {
        return this.J;
    }

    @Override // pc.b
    @SuppressLint({"CheckResult"})
    public void M1(List<PersonDetailInfo> list) {
        kotlin.jvm.internal.k.f(list, "data");
        ((AutoLinearLayout) u6(R$id.mTextNotPerson)).setVisibility(8);
        ((AutoRelativeLayout) u6(R$id.mPersonLayout)).setVisibility(0);
        i7(true);
        mc.a aVar = this.e0;
        if (aVar == null) {
            kotlin.jvm.internal.k.u("mActorAdapter");
            aVar = null;
        }
        aVar.a(list);
        Observable.timer(400L, TimeUnit.MILLISECONDS).compose(v2.f.a()).compose(N3()).map(new uc.g(new b())).subscribe(new uc.h(new c()), new uc.i(d.e));
    }

    public int M6() {
        return this.V;
    }

    public int N6() {
        return this.L;
    }

    @Override // pc.b
    public void O1(String str, PersonWorksData personWorksData) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(personWorksData, "data");
        mc.e eVar = null;
        if (wa.b.g(personWorksData.getItemList())) {
            ((TextView) u6(R$id.mTextNoWorksTip)).setVisibility(8);
            ((VerticalGridView) u6(R$id.mGridWorksList)).setVisibility(0);
            mc.e eVar2 = this.f0;
            if (eVar2 == null) {
                kotlin.jvm.internal.k.u("mActorWorksAdapter");
                eVar2 = null;
            }
            if (wa.b.d(eVar2.g())) {
                mc.e eVar3 = this.f0;
                if (eVar3 == null) {
                    kotlin.jvm.internal.k.u("mActorWorksAdapter");
                    eVar3 = null;
                }
                List<PersonWorksInfo> itemList = personWorksData.getItemList();
                kotlin.jvm.internal.k.c(itemList);
                eVar3.l(a0.b(itemList));
                ((TextView) u6(R$id.mTextPageIndicator)).setText(P6(1));
            } else {
                mc.e eVar4 = this.f0;
                if (eVar4 == null) {
                    kotlin.jvm.internal.k.u("mActorWorksAdapter");
                    eVar4 = null;
                }
                List<PersonWorksInfo> itemList2 = personWorksData.getItemList();
                kotlin.jvm.internal.k.c(itemList2);
                eVar4.b(a0.b(itemList2));
                mc.e eVar5 = this.f0;
                if (eVar5 == null) {
                    kotlin.jvm.internal.k.u("mActorWorksAdapter");
                    eVar5 = null;
                }
                mc.e eVar6 = this.f0;
                if (eVar6 == null) {
                    kotlin.jvm.internal.k.u("mActorWorksAdapter");
                    eVar6 = null;
                }
                int size = eVar6.g().size();
                List<PersonWorksInfo> itemList3 = personWorksData.getItemList();
                kotlin.jvm.internal.k.c(itemList3);
                int size2 = (size - itemList3.size()) - 1;
                mc.e eVar7 = this.f0;
                if (eVar7 == null) {
                    kotlin.jvm.internal.k.u("mActorWorksAdapter");
                    eVar7 = null;
                }
                eVar5.notifyItemRangeChanged(size2, eVar7.g().size());
            }
            A7(Q6(personWorksData.getTotalSize()));
            z7(personWorksData.getTotalSize());
            mc.e eVar8 = this.f0;
            if (eVar8 == null) {
                kotlin.jvm.internal.k.u("mActorWorksAdapter");
                eVar8 = null;
            }
            x7(Q6(eVar8.g().size()));
            y7(L6());
        } else {
            mc.e eVar9 = this.f0;
            if (eVar9 == null) {
                kotlin.jvm.internal.k.u("mActorWorksAdapter");
                eVar9 = null;
            }
            if (wa.b.d(eVar9.g())) {
                mc.e eVar10 = this.f0;
                if (eVar10 == null) {
                    kotlin.jvm.internal.k.u("mActorWorksAdapter");
                    eVar10 = null;
                }
                eVar10.d();
                x7(1);
                y7(1);
                A7(0);
                z7(0);
                ((VerticalGridView) u6(R$id.mGridWorksList)).setVisibility(8);
                ((TextView) u6(R$id.mTextNoWorksTip)).setVisibility(0);
            } else {
                mc.e eVar11 = this.f0;
                if (eVar11 == null) {
                    kotlin.jvm.internal.k.u("mActorWorksAdapter");
                    eVar11 = null;
                }
                x7(Q6(eVar11.g().size()));
                y7(L6());
                ((TextView) u6(R$id.mTextNoWorksTip)).setVisibility(8);
                ((VerticalGridView) u6(R$id.mGridWorksList)).setVisibility(0);
            }
        }
        TextView textView = (TextView) u6(R$id.mTextPageIndicator);
        mc.e eVar12 = this.f0;
        if (eVar12 == null) {
            kotlin.jvm.internal.k.u("mActorWorksAdapter");
        } else {
            eVar = eVar12;
        }
        textView.setVisibility(eVar.g().size() > 0 ? 0 : 8);
    }

    public int O6() {
        return this.K;
    }

    protected void U4() {
        ((AutoRelativeLayout) u6(R$id.mRootView)).setBackgroundDrawable(v2.c.a(this, R$color.color_0b0b0b));
        i7(false);
        if (J6()) {
            W6();
            l7();
            g();
        }
    }

    /* JADX INFO: renamed from: U6, reason: from bridge method before code generation */
    public pc.a i5() {
        return new rc.d(this, this);
    }

    public String V6() {
        return this.I;
    }

    @Override // pc.b
    public void c() {
        ((LoadingView) u6(R$id.mLoadingView)).setVisibility(0);
    }

    @Override // pc.b
    public void d() {
        ((LoadingView) u6(R$id.mLoadingView)).setVisibility(8);
    }

    public void h7(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        this.G = str;
    }

    public void j7(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        this.H = str;
    }

    @Override // pc.b
    public void k2(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        ((AutoRelativeLayout) u6(R$id.mPersonLayout)).setVisibility(8);
        ((AutoLinearLayout) u6(R$id.mTextNotPerson)).setVisibility(8);
        i7(true);
        com.module.basemvp.a.F5(this, str, true, null, null, null, null, null, 124, null);
    }

    protected int l5() {
        return R$layout.activity_actor_details;
    }

    @Override // pc.b
    public void m0(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "errCode");
        mc.e eVar = this.f0;
        mc.e eVar2 = null;
        if (eVar == null) {
            kotlin.jvm.internal.k.u("mActorWorksAdapter");
            eVar = null;
        }
        if (eVar.g().size() == 0) {
            ((VerticalGridView) u6(R$id.mGridWorksList)).setVisibility(8);
            ((TextView) u6(R$id.mTextNoWorksTip)).setVisibility(0);
            ((TextView) u6(R$id.mTextPageIndicator)).setVisibility(8);
        } else {
            mc.e eVar3 = this.f0;
            if (eVar3 == null) {
                kotlin.jvm.internal.k.u("mActorWorksAdapter");
            } else {
                eVar2 = eVar3;
            }
            x7(Q6(eVar2.g().size()));
            y7(L6());
        }
        com.module.basemvp.a.F5(this, str2, true, null, null, null, null, null, 124, null);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (keyEvent.getKeyCode() == 20) {
            if (((TextView) u6(R$id.mTextIntroduction)).hasFocus()) {
                if (kotlin.jvm.internal.k.a(this.Z, "works_type_movie")) {
                    ((Button) u6(R$id.mButtonMovie)).requestFocus();
                    return true;
                }
                if (kotlin.jvm.internal.k.a(this.Z, "works_type_series")) {
                    ((Button) u6(R$id.mButtonSeries)).requestFocus();
                    return true;
                }
            } else if (((Button) u6(R$id.mButtonMovie)).hasFocus() || ((Button) u6(R$id.mButtonSeries)).hasFocus()) {
                int i3 = R$id.mGridWorksList;
                if (((VerticalGridView) u6(i3)).getVisibility() == 8 || ((VerticalGridView) u6(i3)).getChildCount() == 0) {
                    return true;
                }
            }
        }
        return super.onKeyDown(i2, keyEvent);
    }

    public void x7(int i2) {
        this.J = i2;
    }

    public void y7(int i2) {
        this.V = i2;
    }

    public void z7(int i2) {
        this.L = i2;
    }

    private final String H6(String str) {
        String strM;
        if (wa.b.f(str)) {
            if (str == null || (strM = me.l.m(str, "\n", "", false, 4, null)) == null) {
                String string = getString(R$string.unknown);
                kotlin.jvm.internal.k.e(string, "getString(R.string.unknown)");
                return string;
            }
            return strM;
        }
        String string2 = getString(R$string.unknown);
        kotlin.jvm.internal.k.e(string2, "{\n            getString(…string.unknown)\n        }");
        return string2;
    }

    private final boolean J6() {
        boolean booleanExtra = getIntent().getBooleanExtra("extra_has_detail", false);
        this.X = booleanExtra;
        if (booleanExtra) {
            this.d0 = (PersonDetailInfo) getIntent().getSerializableExtra("extra_detail");
        } else {
            this.Y = getIntent().getStringExtra("cast_type");
            String stringExtra = getIntent().getStringExtra("extra_content_id");
            String str = "";
            if (stringExtra == null) {
                stringExtra = "";
            }
            h7(stringExtra);
            String stringExtra2 = getIntent().getStringExtra("extra_imdb");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            j7(stringExtra2);
            String stringExtra3 = getIntent().getStringExtra("extra_type");
            if (stringExtra3 != null) {
                str = stringExtra3;
            }
            B7(str);
        }
        if (this.X) {
            ((LoadingView) u6(R$id.mLoadingView)).setVisibility(8);
            ((AutoLinearLayout) u6(R$id.mTextNotPerson)).setVisibility(8);
            ((AutoRelativeLayout) u6(R$id.mPersonLayout)).setVisibility(0);
            return true;
        }
        if (TextUtils.isEmpty(I6())) {
            ((LoadingView) u6(R$id.mLoadingView)).setVisibility(8);
            ((AutoRelativeLayout) u6(R$id.mPersonLayout)).setVisibility(8);
            ((AutoLinearLayout) u6(R$id.mTextNotPerson)).setVisibility(0);
            return false;
        }
        ((AutoLinearLayout) u6(R$id.mTextNotPerson)).setVisibility(8);
        ((AutoRelativeLayout) u6(R$id.mPersonLayout)).setVisibility(8);
        ((LoadingView) u6(R$id.mLoadingView)).setVisibility(0);
        return true;
    }
}
