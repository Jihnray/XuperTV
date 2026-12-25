package com.live.ui.activity;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.o;
import ca.o1;
import ca.y;
import com.live.R$drawable;
import com.live.R$id;
import com.live.R$layout;
import com.live.R$string;
import com.live.view.MatchNavBar;
import com.live.view.e;
import com.live.view.u;
import com.live.view.v;
import com.module.view.LoadingView;
import com.widget.custom.CustomViewPager;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.Match;
import f7.r;
import i7.i;
import i7.j;
import i7.k;
import ia.l1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.z;
import n7.f;
import n7.h;
import p7.c2;
import p7.f2;
import p7.g2;
import p7.j2;
import p7.m2;
import p7.p2;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class MatchDetailActivity extends com.module.basemvp.a<j> implements k, i, View.OnFocusChangeListener, View.OnClickListener, View.OnKeyListener, v {
    public static final a d0 = new a(null);
    private boolean I;
    private boolean J;
    private View K;
    private View L;
    private e V;
    private int Y;
    public Map<Integer, View> Z = new LinkedHashMap();
    private int F = bd.b.j(30);
    private int G = bd.b.j(580);
    private boolean H = true;
    private String W = "MatchDetailActivity";

    @SuppressLint({"HandlerLeak"})
    private c X = new c();

    public static final class a {

        /* JADX INFO: renamed from: com.live.ui.activity.MatchDetailActivity$a$a, reason: collision with other inner class name */
        static final class C0002a extends l implements ee.l<Intent, Intent> {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f370e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f371f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0002a(String str, String str2) {
                super(1);
                this.f370e = str;
                this.f371f = str2;
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public final Intent invoke(Intent intent) {
                kotlin.jvm.internal.k.f(intent, "intent");
                intent.putExtra("extra_game_id", this.f370e);
                Intent intentPutExtra = intent.putExtra("extra_date", this.f371f);
                kotlin.jvm.internal.k.e(intentPutExtra, "intent.putExtra(EXTRA_GAME_DATE, date)");
                return intentPutExtra;
            }
        }

        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final void a(Context context, String str, String str2) {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(str, "gameId");
            kotlin.jvm.internal.k.f(str2, "date");
            y.d(y.a, context, MatchDetailActivity.class, null, new C0002a(str, str2), 2, null);
        }
    }

    public static final class b implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            kotlin.jvm.internal.k.f(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            kotlin.jvm.internal.k.f(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            kotlin.jvm.internal.k.f(animator, "animation");
        }

        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            kotlin.jvm.internal.k.f(animator, "animation");
            ((AutoLinearLayout) MatchDetailActivity.this.d6(R$id.mNavigationPanel)).setTag(null);
        }
    }

    public static final class c extends Handler {
        c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            kotlin.jvm.internal.k.f(message, "msg");
            super.handleMessage(message);
            if (message.what == 801) {
                MatchDetailActivity matchDetailActivity = MatchDetailActivity.this;
                Object obj = message.obj;
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.Long");
                matchDetailActivity.o6(((Long) obj).longValue());
            }
        }
    }

    public static final class d implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            kotlin.jvm.internal.k.f(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            kotlin.jvm.internal.k.f(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            kotlin.jvm.internal.k.f(animator, "animation");
        }

        d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            kotlin.jvm.internal.k.f(animator, "animation");
            ((AutoLinearLayout) MatchDetailActivity.this.d6(R$id.mNavigationPanel)).setTag(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A6(View view, int i, KeyEvent keyEvent) {
        return i != 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z6(View view) {
    }

    public View d6(int i) {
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

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        boolean z = true;
        if (keyEvent != null && keyEvent.getAction() == 0) {
            Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
            int i2 = R$id.mPlayerPanel;
            if (numValueOf != null && numValueOf.intValue() == i2) {
                return t6(i);
            }
            int i3 = R$id.mBtnFullscreen;
            if (numValueOf == null || numValueOf.intValue() != i3) {
                int i4 = R$id.mBtnSubscrbe;
                if (numValueOf == null || numValueOf.intValue() != i4) {
                    z = false;
                }
            }
            if (z) {
                return q6(view, i);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B6(MatchDetailActivity matchDetailActivity) {
        kotlin.jvm.internal.k.f(matchDetailActivity, "this$0");
        if (matchDetailActivity.K == null) {
            matchDetailActivity.K = ((ViewStub) matchDetailActivity.d6(R$id.mStubMatchStatus)).inflate();
            t tVar = t.a;
        }
        int i = R$id.mTvStatus;
        ((TextView) matchDetailActivity.d6(i)).setVisibility(0);
        ((AutoLinearLayout) matchDetailActivity.d6(R$id.mCountDownPanel)).setVisibility(8);
        ((TextView) matchDetailActivity.d6(R$id.mTvUntilMatchBegin)).setVisibility(8);
        ((TextView) matchDetailActivity.d6(i)).setText(matchDetailActivity.getResources().getString(R$string.match_hint_recording));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D6(String str, MatchDetailActivity matchDetailActivity) {
        kotlin.jvm.internal.k.f(matchDetailActivity, "this$0");
        c2 c2VarB = c2.P0.b(str);
        matchDetailActivity.V = c2VarB;
        if (c2VarB != null) {
            c2VarB.e6(matchDetailActivity.I);
        }
        matchDetailActivity.a4().m().q(R$id.mPlayerPanel, c2VarB).h();
    }

    private final void E6() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.F, this.G);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.setDuration(500L);
        valueAnimatorOfInt.addUpdateListener(new h(this));
        valueAnimatorOfInt.addListener(new d());
        valueAnimatorOfInt.start();
        ((AutoLinearLayout) d6(R$id.mNavigationPanel)).setTag(valueAnimatorOfInt);
        this.J = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F6(MatchDetailActivity matchDetailActivity, ValueAnimator valueAnimator) {
        kotlin.jvm.internal.k.f(matchDetailActivity, "this$0");
        kotlin.jvm.internal.k.f(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.k.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        AutoFrameLayout.a aVar = new AutoFrameLayout.a(-1, -1);
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.k.d(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
        ((FrameLayout.LayoutParams) aVar).topMargin = ((Integer) animatedValue2).intValue();
        ((AutoLinearLayout) matchDetailActivity.d6(R$id.mNavigationPanel)).setLayoutParams(aVar);
        int i = matchDetailActivity.F;
        float f4 = ((iIntValue - i) * 1.0f) / (matchDetailActivity.G - i);
        ((AutoLinearLayout) matchDetailActivity.d6(R$id.mMatchInfoPanel)).setAlpha(f4);
        ((AutoLinearLayout) matchDetailActivity.d6(R$id.mMatchMenuPanel)).setAlpha(f4);
        ((AutoFrameLayout) matchDetailActivity.d6(R$id.mPlayerPanel)).setAlpha(f4);
    }

    private final i7.h g6() {
        int i = R$id.mVpNav;
        int currentItem = ((CustomViewPager) d6(i)).getCurrentItem();
        androidx.viewpager.widget.a adapter = ((CustomViewPager) d6(i)).getAdapter();
        kotlin.jvm.internal.k.d(adapter, "null cannot be cast to non-null type com.live.adapter.MatchDetailNavAdapter");
        Object obj = ((r) adapter).d().get(currentItem);
        kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type com.live.mvp.contract.act.MatchDetailContract.InnerMatchView");
        return (i7.h) obj;
    }

    private final void h6() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.G, this.F);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.setDuration(500L);
        valueAnimatorOfInt.addUpdateListener(new n7.e(this));
        valueAnimatorOfInt.addListener(new b());
        valueAnimatorOfInt.start();
        ((AutoLinearLayout) d6(R$id.mNavigationPanel)).setTag(valueAnimatorOfInt);
        this.J = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l6(MatchDetailActivity matchDetailActivity, ValueAnimator valueAnimator) {
        kotlin.jvm.internal.k.f(matchDetailActivity, "this$0");
        kotlin.jvm.internal.k.f(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.k.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        AutoFrameLayout.a aVar = new AutoFrameLayout.a(-1, -1);
        ((FrameLayout.LayoutParams) aVar).topMargin = iIntValue;
        ((AutoLinearLayout) matchDetailActivity.d6(R$id.mNavigationPanel)).setLayoutParams(aVar);
        int i = matchDetailActivity.F;
        float f4 = ((iIntValue - i) * 1.0f) / (matchDetailActivity.G - i);
        ((AutoLinearLayout) matchDetailActivity.d6(R$id.mMatchInfoPanel)).setAlpha(f4);
        ((AutoLinearLayout) matchDetailActivity.d6(R$id.mMatchMenuPanel)).setAlpha(f4);
        ((AutoFrameLayout) matchDetailActivity.d6(R$id.mPlayerPanel)).setAlpha(f4);
    }

    private final void m6() {
        AutoFrameLayout.a aVar = new AutoFrameLayout.a(-1, -1);
        ((FrameLayout.LayoutParams) aVar).leftMargin = 0;
        ((FrameLayout.LayoutParams) aVar).topMargin = 0;
        int i = R$id.mPlayerPanel;
        ((AutoFrameLayout) d6(i)).setLayoutParams(aVar);
        this.I = true;
        d6(R$id.mPlayerFocusView).setVisibility(8);
        ((AutoLinearLayout) d6(R$id.mNavigationPanel)).setVisibility(8);
        e eVar = this.V;
        if (eVar == null) {
            ((AutoFrameLayout) d6(i)).requestFocus();
        } else if (eVar != null) {
            eVar.e6(true);
        }
    }

    private final boolean q6(View view, int i) {
        if (i != 19) {
            if (i != 20) {
                if (i != 22) {
                    return false;
                }
                int id = view.getId();
                int i2 = R$id.mBtnSubscrbe;
                if (id == i2) {
                    return true;
                }
                return view.getId() == R$id.mBtnFullscreen && ((AutoLinearLayout) d6(i2)).getVisibility() == 8;
            }
            ((MatchNavBar) d6(R$id.mMatchNavBar)).h();
            h6();
        }
        return true;
    }

    private final boolean t6(int i) {
        boolean z = this.I;
        if (z && i == 4) {
            C6();
            return true;
        }
        if (i == 66 || i == 23) {
            m6();
            return true;
        }
        if (i == 21) {
            return true;
        }
        if (i == 22) {
            if (!z) {
                ((AutoLinearLayout) d6(R$id.mBtnFullscreen)).requestFocus();
            }
            return true;
        }
        if (i != 20) {
            return false;
        }
        if (!z) {
            ((MatchNavBar) d6(R$id.mMatchNavBar)).h();
            h6();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u6(MatchDetailActivity matchDetailActivity) {
        kotlin.jvm.internal.k.f(matchDetailActivity, "this$0");
        View view = matchDetailActivity.L;
        if (view != null) {
            view.setVisibility(8);
        }
        LoadingView loadingView = (LoadingView) matchDetailActivity.d6(R$id.loading);
        if (loadingView == null) {
            return;
        }
        loadingView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v6(MatchDetailActivity matchDetailActivity) {
        kotlin.jvm.internal.k.f(matchDetailActivity, "this$0");
        matchDetailActivity.h5().W1();
        return false;
    }

    private final void w6(k7.l lVar) {
        q7.b bVar = q7.b.a;
        ImageView imageView = (ImageView) d6(R$id.mIvVisitTeam);
        kotlin.jvm.internal.k.e(imageView, "mIvVisitTeam");
        bVar.c(this, imageView, lVar.g());
        ((TextView) d6(R$id.mTvVisitTeam)).setText(lVar.h());
        ImageView imageView2 = (ImageView) d6(R$id.mIvHomeTeam);
        kotlin.jvm.internal.k.e(imageView2, "mIvHomeTeam");
        bVar.c(this, imageView2, lVar.a());
        ((TextView) d6(R$id.mTvHomeTeam)).setText(lVar.b());
        ((TextView) d6(R$id.mTvMatchName)).setText(lVar.d());
        ((TextView) d6(R$id.mTvScore)).setText(lVar.e());
        ((TextView) d6(R$id.mTvDate)).setText(lVar.c());
        if (lVar.i()) {
            int i = R$id.mTvFinished;
            ((TextView) d6(i)).setVisibility(0);
            ((TextView) d6(i)).setText(getString(R$string.match_finished));
        } else if (lVar.j()) {
            int i2 = R$id.mTvFinished;
            ((TextView) d6(i2)).setVisibility(0);
            ((TextView) d6(i2)).setText(getString(R$string.match_processing));
        } else {
            ((TextView) d6(R$id.mTvFinished)).setVisibility(4);
        }
        ((AutoLinearLayout) d6(R$id.mMatchInfoPanel)).setVisibility(0);
    }

    private final void x6(k7.l lVar) {
        int i = R$id.mBtnFullscreen;
        int i2 = 0;
        ((AutoLinearLayout) d6(i)).setVisibility(0);
        ((AutoLinearLayout) d6(i)).requestFocus();
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) d6(R$id.mBtnSubscrbe);
        if (lVar.f()) {
            ((ImageView) d6(R$id.mIvSubscribe)).setImageResource(lVar.k() ? R$drawable.ic_match_reverse_selected : R$drawable.ic_detail_subscribe);
        } else {
            i2 = 8;
        }
        autoLinearLayout.setVisibility(i2);
    }

    private final void y6(k7.l lVar) {
        int i = R$id.mPlayerPanel;
        ((AutoFrameLayout) d6(i)).setBackgroundResource(0);
        ((AutoFrameLayout) d6(i)).setFocusable(true);
        ((AutoFrameLayout) d6(i)).setFocusableInTouchMode(true);
    }

    public final void C6() {
        AutoFrameLayout.a aVar = new AutoFrameLayout.a(bd.b.j(800), bd.b.j(450));
        ((FrameLayout.LayoutParams) aVar).leftMargin = bd.b.j(90);
        ((FrameLayout.LayoutParams) aVar).topMargin = bd.b.j(80);
        int i = R$id.mPlayerPanel;
        ((AutoFrameLayout) d6(i)).setLayoutParams(aVar);
        this.I = false;
        d6(R$id.mPlayerFocusView).setVisibility(0);
        ((AutoFrameLayout) d6(i)).requestFocus();
        e eVar = this.V;
        if (eVar != null) {
            eVar.e6(false);
        }
        ((AutoLinearLayout) d6(R$id.mNavigationPanel)).setVisibility(0);
    }

    @Override // i7.k
    public void E2(long j) {
        if (this.K == null) {
            this.K = ((ViewStub) d6(R$id.mStubMatchStatus)).inflate();
            t tVar = t.a;
        }
        ((TextView) d6(R$id.mTvStatus)).setVisibility(8);
        ((AutoLinearLayout) d6(R$id.mCountDownPanel)).setVisibility(0);
        ((TextView) d6(R$id.mTvUntilMatchBegin)).setVisibility(0);
        o6(j);
    }

    @Override // i7.k
    public void H3() {
        if (this.K == null) {
            this.K = ((ViewStub) d6(R$id.mStubMatchStatus)).inflate();
            t tVar = t.a;
        }
        int i = R$id.mTvStatus;
        ((TextView) d6(i)).setVisibility(0);
        ((AutoLinearLayout) d6(R$id.mCountDownPanel)).setVisibility(8);
        ((TextView) d6(R$id.mTvUntilMatchBegin)).setVisibility(8);
        ((TextView) d6(i)).setText(getResources().getString(R$string.match_hint_user_goto_channel));
    }

    @Override // i7.i
    public void J() {
        ((MatchNavBar) d6(R$id.mMatchNavBar)).h();
    }

    @Override // i7.k
    public void L3() {
        View view = this.L;
        if (view == null) {
            ViewStub viewStub = (ViewStub) d6(R$id.mStubMatchLoading);
            this.L = viewStub != null ? viewStub.inflate() : null;
            ((LoadingView) d6(R$id.loading)).setVisibility(0);
        } else {
            if (view != null) {
                view.setVisibility(0);
            }
            ((LoadingView) d6(R$id.loading)).setVisibility(0);
        }
    }

    @Override // i7.k
    public void T1(k7.l lVar) {
        kotlin.jvm.internal.k.f(lVar, "matchDetail");
        w6(lVar);
        x6(lVar);
        y6(lVar);
    }

    @Override // com.module.basemvp.a
    protected void U4() {
        int i = R$id.mPlayerPanel;
        ((AutoFrameLayout) d6(i)).setOnKeyListener(this);
        ((AutoFrameLayout) d6(i)).setOnFocusChangeListener(this);
        int i2 = R$id.mBtnFullscreen;
        ((AutoLinearLayout) d6(i2)).setOnKeyListener(this);
        ((AutoLinearLayout) d6(i2)).setOnClickListener(this);
        ((AutoLinearLayout) d6(i2)).setOnFocusChangeListener(this);
        int i3 = R$id.mBtnSubscrbe;
        ((AutoLinearLayout) d6(i3)).setOnKeyListener(this);
        ((AutoLinearLayout) d6(i3)).setOnClickListener(this);
        ((AutoLinearLayout) d6(i3)).setOnFocusChangeListener(this);
    }

    @Override // com.live.view.v
    public void W(int i) {
        ((CustomViewPager) d6(R$id.mVpNav)).setCurrentItem(i);
    }

    @Override // i7.k
    public void X0(boolean z) {
        ((ImageView) d6(R$id.mIvSubscribe)).setImageResource(z ? R$drawable.ic_match_reverse_selected : R$drawable.ic_detail_subscribe);
    }

    @Override // i7.k
    public void a3() {
        o1 o1Var = o1.a;
        String string = getResources().getString(R$string.system_busy);
        kotlin.jvm.internal.k.e(string, "resources.getString(R.string.system_busy)");
        o1.f(o1Var, this, string, 1, 0, 8, null);
    }

    @Override // i7.k
    public void c() {
        LoadingView loadingView = new LoadingView(this);
        loadingView.setId(R$id.match_loading);
        loadingView.setFocusable(true);
        loadingView.setFocusableInTouchMode(true);
        loadingView.setOnClickListener(new f());
        loadingView.setOnKeyListener(new n7.g());
        loadingView.setVisibility(0);
        ((AutoFrameLayout) d6(R$id.mRootView)).addView(loadingView, -1, -1);
        loadingView.requestFocus();
    }

    @Override // com.module.basemvp.a, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (keyEvent.isLongPress()) {
            this.Y = keyEvent.getKeyCode();
        }
        if (keyEvent.getKeyCode() != this.Y && keyEvent.getAction() == 0) {
            this.Y = keyEvent.getKeyCode();
            gc.d.c(String.valueOf(keyEvent.getKeyCode()), "start");
        } else if (keyEvent.getAction() == 1) {
            this.Y = 0;
            gc.d.c(String.valueOf(keyEvent.getKeyCode()), "stop");
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // i7.k
    public void e3(boolean z, boolean z2) {
        int i;
        if (z) {
            i = z2 ? R$string.match_subscribed_simple : R$string.match_subscribed;
        } else {
            i = R$string.match_unsubscribed;
        }
        l1.a aVar = l1.H0;
        String string = getString(i);
        kotlin.jvm.internal.k.e(string, "getString(toastMsgResId)");
        aVar.a(this, string, 5000L);
    }

    @Override // i7.k
    public void f1() {
        int i = R$id.mRootView;
        LoadingView loadingView = (LoadingView) ((AutoFrameLayout) d6(i)).findViewById(R$id.match_loading);
        if (loadingView != null) {
            ((AutoFrameLayout) d6(i)).removeView(loadingView);
        }
    }

    @Override // i7.k
    public void h3() {
        runOnUiThread(new n7.j(this));
    }

    @Override // com.module.basemvp.a
    protected int l5() {
        return R$layout.act_match_detail;
    }

    @Override // com.module.basemvp.a
    /* JADX INFO: renamed from: n6, reason: from bridge method before code generation */
    public j i5() {
        return new k7.y(this, this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R$id.mBtnFullscreen;
        if (numValueOf != null && numValueOf.intValue() == i) {
            m6();
            return;
        }
        int i2 = R$id.mBtnSubscrbe;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            h5().G0();
        }
    }

    @Override // com.module.basemvp.a, android.app.Activity
    protected void onDestroy() {
        this.X.removeMessages(801);
        int i = R$id.mNavigationPanel;
        AutoLinearLayout autoLinearLayout = (AutoLinearLayout) d6(i);
        Object tag = autoLinearLayout != null ? autoLinearLayout.getTag() : null;
        ValueAnimator valueAnimator = tag instanceof ValueAnimator ? (ValueAnimator) tag : null;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        AutoLinearLayout autoLinearLayout2 = (AutoLinearLayout) d6(i);
        if (autoLinearLayout2 != null) {
            autoLinearLayout2.setTag(null);
        }
        super.onDestroy();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019 */
    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        boolean z2;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R$id.mBtnFullscreen;
        if (numValueOf != null && numValueOf.intValue() == i) {
            z2 = true;
        } else {
            int i2 = R$id.mBtnSubscrbe;
            if (numValueOf != null && numValueOf.intValue() == i2) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (z2) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup != null) {
                viewGroup.setClipChildren(!z);
                viewGroup.setClipToPadding(!z);
                return;
            }
            return;
        }
        int i3 = R$id.mPlayerPanel;
        if (numValueOf != null && numValueOf.intValue() == i3) {
            if (!z || this.I) {
                d6(R$id.mPlayerFocusView).setVisibility(8);
            } else {
                d6(R$id.mPlayerFocusView).setVisibility(0);
            }
        }
    }

    @Override // i7.k
    public void t0(k7.l lVar, Match match) {
        kotlin.jvm.internal.k.f(lVar, "matchDetail");
        kotlin.jvm.internal.k.f(match, "match");
        ((ViewStub) d6(R$id.mStubMatchNavigation)).inflate();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new u(R$string.match_event));
        arrayList.add(new u(R$string.match_line_up));
        arrayList.add(new u(R$string.match_statistics));
        arrayList.add(new u(R$string.match_rank));
        int i = R$id.mMatchNavBar;
        ((MatchNavBar) d6(i)).setNavData(arrayList);
        ((MatchNavBar) d6(i)).setOnMatchNavListener(this);
        int i2 = R$id.mVpNav;
        ((CustomViewPager) d6(i2)).setScrollable(false);
        ((CustomViewPager) d6(i2)).setOffscreenPageLimit(2);
        f2 f2VarA = f2.D0.a(lVar, match);
        f2VarA.L9(this);
        g2 g2VarA = g2.D0.a(lVar, match);
        g2VarA.H9(this);
        p2 p2VarA = p2.F0.a(lVar, match);
        p2VarA.L9(this);
        m2 m2VarA = m2.D0.a(lVar, match);
        m2VarA.L9(this);
        CustomViewPager customViewPager = (CustomViewPager) d6(i2);
        o oVarA4 = a4();
        kotlin.jvm.internal.k.e(oVarA4, "supportFragmentManager");
        customViewPager.setAdapter(new r(oVarA4, ud.j.h(new Object[]{f2VarA, g2VarA, p2VarA, m2VarA})));
    }

    @Override // i7.k
    public void t2(String str) {
        kotlin.jvm.internal.k.f(str, "channelCode");
        j2 j2VarA = j2.K0.a(str);
        this.V = j2VarA;
        if (j2VarA != null) {
            j2VarA.e6(this.I);
        }
        a4().m().q(R$id.mPlayerPanel, j2VarA).h();
    }

    @Override // i7.k
    public void t3() {
        if (this.K == null) {
            this.K = ((ViewStub) d6(R$id.mStubMatchStatus)).inflate();
            t tVar = t.a;
        }
        int i = R$id.mTvStatus;
        ((TextView) d6(i)).setVisibility(0);
        ((AutoLinearLayout) d6(R$id.mCountDownPanel)).setVisibility(8);
        ((TextView) d6(R$id.mTvUntilMatchBegin)).setVisibility(8);
        ((TextView) d6(i)).setText(getResources().getString(R$string.play_not_vip));
    }

    @Override // i7.k
    public void w1() {
        runOnUiThread(new n7.i(this));
    }

    @Override // com.live.view.v
    public boolean w2(int i) {
        ((AutoLinearLayout) d6(R$id.mBtnFullscreen)).requestFocus();
        if (!this.J) {
            return true;
        }
        E6();
        return true;
    }

    @Override // i7.k
    public void z3() {
        if (this.K == null) {
            this.K = ((ViewStub) d6(R$id.mStubMatchStatus)).inflate();
            t tVar = t.a;
        }
        int i = R$id.mTvStatus;
        ((TextView) d6(i)).setVisibility(0);
        ((AutoLinearLayout) d6(R$id.mCountDownPanel)).setVisibility(8);
        ((TextView) d6(R$id.mTvUntilMatchBegin)).setVisibility(8);
        ((TextView) d6(i)).setText(getResources().getString(R$string.match_hint_content_unavailable));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o6(long j) {
        long jCurrentTimeMillis = j - (System.currentTimeMillis() / 1000);
        z zVar = z.a;
        String str = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(jCurrentTimeMillis / 86400)}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf((jCurrentTimeMillis % 86400) / 3600)}, 1));
        kotlin.jvm.internal.k.e(str2, "format(format, *args)");
        String str3 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf((jCurrentTimeMillis % 3600) / 60)}, 1));
        kotlin.jvm.internal.k.e(str3, "format(format, *args)");
        if (kotlin.jvm.internal.k.a(str, "00") && kotlin.jvm.internal.k.a(str2, "00") && kotlin.jvm.internal.k.a(str3, "00")) {
            View view = this.K;
            if (view != null) {
                view.setVisibility(8);
            }
            h5().b1();
            return;
        }
        ((TextView) d6(R$id.mTvDayFirst)).setText(String.valueOf(str.charAt(0)));
        ((TextView) d6(R$id.mTvDaySecond)).setText(String.valueOf(str.charAt(1)));
        ((TextView) d6(R$id.mTvHourFirst)).setText(String.valueOf(str2.charAt(0)));
        ((TextView) d6(R$id.mTvHourSecond)).setText(String.valueOf(str2.charAt(1)));
        ((TextView) d6(R$id.mTvMinuteFirst)).setText(String.valueOf(str3.charAt(0)));
        ((TextView) d6(R$id.mTvMinuteSecond)).setText(String.valueOf(str3.charAt(1)));
        Message messageObtainMessage = this.X.obtainMessage(801);
        kotlin.jvm.internal.k.e(messageObtainMessage, "mHandler.obtainMessage(MSG_COUNT_DOWN)");
        messageObtainMessage.obj = Long.valueOf(j);
        this.X.sendMessageDelayed(messageObtainMessage, 60000L);
    }

    @Override // i7.k
    public void B3(String str) {
        w1();
        runOnUiThread(new n7.k(str, this));
    }

    @Override // com.live.view.v
    public boolean R(int i) {
        g6().j2();
        return true;
    }

    @Override // com.module.basemvp.a, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.H) {
            Looper.myQueue().addIdleHandler(new n7.d(this));
            this.H = false;
        }
    }
}
