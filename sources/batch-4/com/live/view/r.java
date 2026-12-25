package com.live.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import ca.c0;
import ca.l1;
import ca.p1;
import ca.q0;
import com.adimage.view.PauseAdView;
import com.advertlib.bean.AdInfo;
import com.live.R$array;
import com.live.R$drawable;
import com.live.R$id;
import com.live.R$layout;
import com.live.R$string;
import com.module.R;
import com.module.playsetting.view.PlaySettingView;
import com.module.view.AutoFocusedTextView;
import com.module.view.NumberSeekBar;
import com.module.view.net.NetSpeedTextView;
import com.raizlabs.android.dbflow.annotation.IndexGroup;
import core.request.result.UserInfo;
import eb.e0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import me.jessyan.autosize.utils.AutoSizeUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r extends RelativeLayout implements SeekBar.OnSeekBarChangeListener {
    private final String a;
    private final int b;
    private final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ObjectAnimator f417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f419f;
    private boolean g;
    private a h;
    private ee.a<td.t> i;
    private b j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String[] f420k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f421l;
    private AdInfo m;
    private PauseAdView n;
    private String o;
    private final td.f p;
    private final Runnable q;
    private final c r;
    private final e s;
    public Map<Integer, View> t = new LinkedHashMap();

    public interface a {
        void a();

        void b();

        void c(int i);
    }

    public interface b {
        void W(int i);

        void j0(int i);

        void t0(int i);
    }

    public static final class c extends Handler {
        final /* synthetic */ r a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Looper looper, r rVar) {
            super(looper);
            this.a = rVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            kotlin.jvm.internal.k.f(message, "msg");
            if (message.what != this.a.b || ia.l.P0.a() || this.a.f421l) {
                return;
            }
            this.a.t();
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.a<ObjectAnimator> {
        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ObjectAnimator invoke() {
            return ObjectAnimator.ofFloat((RelativeLayout) r.this.g(R$id.mRlInfoBar), "translationY", AutoSizeUtils.dp2px(r.this.getContext(), 160.0f), 0.0f);
        }
    }

    public static final class e implements PlaySettingView.b {
        public void F3(int i) {
        }

        public void d6(int i) {
        }

        public void l5(int i) {
        }

        public void q4(int i) {
        }

        e() {
        }

        public void W(int i) {
            b bVar = r.this.j;
            if (bVar != null) {
                bVar.W(i);
            }
            TextView textView = (TextView) r.this.g(R$id.mTvRatio);
            String[] strArr = r.this.f420k;
            if (strArr == null) {
                kotlin.jvm.internal.k.u("mRatioArray");
                strArr = null;
            }
            textView.setText(strArr[i]);
        }

        public void j0(int i) {
            b bVar = r.this.j;
            if (bVar != null) {
                bVar.j0(i);
            }
        }

        public void t0(int i) {
            b bVar = r.this.j;
            if (bVar != null) {
                bVar.t0(i);
            }
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.a<td.t> {
        f() {
            super(0);
        }

        public final void b() {
            r.this.J();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.a<td.t> {
        g() {
            super(0);
        }

        public final void b() {
            r.this.N();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return td.t.a;
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<Boolean, td.t> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ AdInfo f426f;

        public static final class a implements Animator.AnimatorListener {
            final /* synthetic */ r a;

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                kotlin.jvm.internal.k.f(animator, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                kotlin.jvm.internal.k.f(animator, "animation");
            }

            a(r rVar) {
                this.a = rVar;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                kotlin.jvm.internal.k.f(animator, "animation");
                if (this.a.B()) {
                    return;
                }
                r rVar = this.a;
                int i = R$id.mIvPlayStatus;
                if (((ImageView) rVar.g(i)).getTranslationX() == 0.0f) {
                    return;
                }
                ((ImageView) this.a.g(i)).setTranslationX(0.0f);
                ((ImageView) this.a.g(i)).setTranslationY(0.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                kotlin.jvm.internal.k.f(animator, "animation");
                if (this.a.B()) {
                    return;
                }
                r rVar = this.a;
                int i = R$id.mIvPlayStatus;
                if (((ImageView) rVar.g(i)).getTranslationX() == 0.0f) {
                    return;
                }
                ((ImageView) this.a.g(i)).setTranslationX(0.0f);
                ((ImageView) this.a.g(i)).setTranslationY(0.0f);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(AdInfo adInfo) {
            super(1);
            this.f426f = adInfo;
        }

        public final void b(boolean z) {
            PauseAdView pauseAdView;
            if (!z || (pauseAdView = r.this.n) == null) {
                return;
            }
            r rVar = r.this;
            AdInfo adInfo = this.f426f;
            pauseAdView.setVisibility(0);
            o0.s sVar = o0.s.a;
            Context context = rVar.getContext();
            kotlin.jvm.internal.k.e(context, "context");
            sVar.i(context, e0.a.y(), m0.a.a.c(), adInfo);
            p1.a.a(p1.a.a.a(), rVar.getProgramTitle());
            String strA = u0.b.a(adInfo);
            if (!wa.b.c(strA)) {
                Bitmap bitmapA = m2.m.a(strA, AutoSizeUtils.dp2px(rVar.getContext(), 110.0f));
                kotlin.jvm.internal.k.e(bitmapA, "qRCodeBitmap");
                PauseAdView.h(pauseAdView, bitmapA, null, 2, null);
            }
            int i = R$id.mIvPlayStatus;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((ImageView) rVar.g(i), "translationX", 0.0f, AutoSizeUtils.dp2px(rVar.getContext(), 300.0f));
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat((ImageView) rVar.g(i), "translationY", 0.0f, AutoSizeUtils.dp2px(rVar.getContext(), 160.0f));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(500L);
            animatorSet.addListener(new a(rVar));
            animatorSet.start();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Boolean) obj).booleanValue());
            return td.t.a;
        }
    }

    public final void K() {
        this.g = true;
    }

    public View g(int i) {
        Map<Integer, View> map = this.t;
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

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    public r(Context context) {
        super(context);
        this.a = r.class.getSimpleName();
        this.b = 10001;
        LayoutInflater.from(getContext()).inflate(R$layout.layout_mf_back_infobar, (ViewGroup) this, true);
        z();
        y();
        n();
        this.c = "00:00:00";
        this.f418e = 10000L;
        this.o = m0.a.a.c();
        this.p = td.g.a(new d());
        this.q = new Runnable() { // from class: com.live.view.p
            @Override // java.lang.Runnable
            public final void run() {
                r.G(this.a);
            }
        };
        Looper looperMyLooper = Looper.myLooper();
        this.r = looperMyLooper != null ? new c(looperMyLooper, this) : null;
        this.s = new e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A(r rVar, View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        if (i == 21 || i == 22) {
            if (keyEvent.getAction() == 0) {
                rVar.f421l = true;
                if (i == 21) {
                    a aVar = rVar.h;
                    if (aVar != null) {
                        aVar.a();
                    }
                } else {
                    a aVar2 = rVar.h;
                    if (aVar2 != null) {
                        aVar2.b();
                    }
                }
            } else if (keyEvent.getAction() == 1) {
                rVar.f421l = false;
                rVar.J();
                a aVar3 = rVar.h;
                if (aVar3 != null) {
                    aVar3.c(((NumberSeekBar) rVar.g(R$id.mSeekBar)).getProgress());
                }
            }
        }
        return false;
    }

    private final AdInfo F() {
        String userIdentity;
        String hasPay;
        o0.o oVar = o0.o.a;
        Context context = getContext();
        kotlin.jvm.internal.k.e(context, "context");
        String str = this.o;
        e0 e0Var = e0.a;
        UserInfo userInfoX = e0Var.x();
        String str2 = "1";
        if (userInfoX == null || (userIdentity = userInfoX.getUserIdentity()) == null) {
            userIdentity = "1";
        }
        UserInfo userInfoX2 = e0Var.x();
        if (userInfoX2 != null && (hasPay = userInfoX2.getHasPay()) != null) {
            str2 = hasPay;
        }
        List<AdInfo> listK = o0.o.K(oVar, context, str, "picture", userIdentity, false, str2, 16, null);
        if (!wa.b.g(listK)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String str3 = (String) l2.a.a.a(d9.b.f469d.a(), m2.h.a.l(), "");
        if (kotlin.jvm.internal.k.a(str3, "2")) {
            kotlin.jvm.internal.k.c(listK);
            for (AdInfo adInfo : listK) {
                if (kotlin.jvm.internal.k.a("no", adInfo.is_dealer()) || kotlin.jvm.internal.k.a("default", adInfo.is_dealer())) {
                    arrayList.add(adInfo);
                }
            }
        } else if (kotlin.jvm.internal.k.a(str3, "0")) {
            kotlin.jvm.internal.k.c(listK);
            for (AdInfo adInfo2 : listK) {
                if (kotlin.jvm.internal.k.a("yes", adInfo2.is_dealer()) || kotlin.jvm.internal.k.a("default", adInfo2.is_dealer())) {
                    arrayList.add(adInfo2);
                }
            }
        }
        if (!(!arrayList.isEmpty())) {
            return null;
        }
        AdInfo adInfo3 = (AdInfo) arrayList.get(new Random().nextInt(arrayList.size()));
        o0.o.a.Y(adInfo3);
        return adInfo3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(r rVar) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        if (ia.l.P0.b(ia.l.c.g) || !rVar.D()) {
            return;
        }
        rVar.Q();
    }

    private final void H() {
        fa.d dVar = fa.d.a;
        NetSpeedTextView netSpeedTextView = (NetSpeedTextView) g(R$id.mTvNetSpeed);
        kotlin.jvm.internal.k.e(netSpeedTextView, "mTvNetSpeed");
        dVar.n(netSpeedTextView);
        NetSpeedTextView netSpeedTextView2 = (NetSpeedTextView) g(R$id.mTvLoadingSpeed);
        kotlin.jvm.internal.k.e(netSpeedTextView2, "mTvLoadingSpeed");
        dVar.n(netSpeedTextView2);
    }

    private final void I() {
        int i = R$id.mIvArrowDown;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((ImageView) g(i), "translationY", -5.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat((ImageView) g(i), "alpha", 1.0f, 0.5f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(1200L);
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N() {
        ia.l lVar = new ia.l();
        ImageView imageView = (ImageView) g(R$id.mIvArrowDown);
        kotlin.jvm.internal.k.e(imageView, "mIvArrowDown");
        lVar.ba(imageView);
        lVar.Z9(ia.l.b.d);
        lVar.X9(R$layout.layout_guide_back_infobar_down);
        lVar.Y9(-AutoSizeUtils.dp2px(getContext(), 30.0f), AutoSizeUtils.dp2px(getContext(), 13.0f));
        lVar.aa(new f());
        Context context = getContext();
        kotlin.jvm.internal.k.d(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        androidx.fragment.app.o oVarA4 = ((androidx.fragment.app.e) context).a4();
        kotlin.jvm.internal.k.e(oVarA4, "context as FragmentActiv…y).supportFragmentManager");
        lVar.B9(oVarA4, "GuideDialog");
    }

    private final void Q() {
        c cVar = this.r;
        if (cVar != null) {
            cVar.removeMessages(this.b);
        }
        ia.l lVar = new ia.l();
        ImageView imageView = (ImageView) g(R$id.mIvMenu);
        kotlin.jvm.internal.k.e(imageView, "mIvMenu");
        lVar.ba(imageView);
        lVar.Z9(ia.l.b.d);
        lVar.X9(R$layout.layout_guide_back_infobar_menu);
        lVar.Y9(-AutoSizeUtils.dp2px(getContext(), 30.0f), AutoSizeUtils.dp2px(getContext(), 13.0f));
        lVar.aa(new g());
        Context context = getContext();
        kotlin.jvm.internal.k.d(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        androidx.fragment.app.o oVarA4 = ((androidx.fragment.app.e) context).a4();
        kotlin.jvm.internal.k.e(oVarA4, "context as FragmentActiv…y).supportFragmentManager");
        lVar.B9(oVarA4, "GuideDialog");
        ia.l.P0.d(ia.l.c.g, true);
    }

    private final void R(final AdInfo adInfo) {
        o0.o oVar = o0.o.a;
        Context context = getContext();
        kotlin.jvm.internal.k.e(context, "context");
        m0.a aVar = m0.a.a;
        oVar.l0(context, aVar.c(), adInfo.getAd_id());
        Context context2 = getContext();
        kotlin.jvm.internal.k.e(context2, "context");
        PauseAdView pauseAdView = this.n;
        ImageView adView = pauseAdView != null ? pauseAdView.getAdView() : null;
        kotlin.jvm.internal.k.c(adView);
        o0.o.p0(oVar, context2, adView, aVar.c(), adInfo, null, new h(adInfo), Integer.MIN_VALUE, false, 0, 400, null);
        PauseAdView pauseAdView2 = this.n;
        if (pauseAdView2 != null) {
            pauseAdView2.setOnClickListener(new View.OnClickListener() { // from class: com.live.view.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    r.S(adInfo, this, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(AdInfo adInfo, r rVar, View view) {
        kotlin.jvm.internal.k.f(adInfo, "$adInfo");
        kotlin.jvm.internal.k.f(rVar, "this$0");
        String strA = u0.b.a(adInfo);
        Context context = rVar.getContext();
        kotlin.jvm.internal.k.e(context, "context");
        if (c0.h(strA, context)) {
            o0.s sVar = o0.s.a;
            Context context2 = rVar.getContext();
            kotlin.jvm.internal.k.e(context2, "context");
            sVar.h(context2, e0.a.y(), m0.a.a.c(), adInfo);
        }
    }

    private final void T() {
        if (this.f417d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((ImageView) g(R$id.mIvLoading), "rotation", 0.0f, 360.0f);
            objectAnimatorOfFloat.setDuration(1500L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setRepeatMode(1);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            this.f417d = objectAnimatorOfFloat;
        }
        ObjectAnimator objectAnimator = this.f417d;
        kotlin.jvm.internal.k.c(objectAnimator);
        if (objectAnimator.isRunning()) {
            return;
        }
        ObjectAnimator objectAnimator2 = this.f417d;
        kotlin.jvm.internal.k.c(objectAnimator2);
        objectAnimator2.start();
    }

    private final ObjectAnimator getMInfoBarAnimator() {
        return (ObjectAnimator) this.p.getValue();
    }

    private final void n() {
        fa.d dVar = fa.d.a;
        NetSpeedTextView netSpeedTextView = (NetSpeedTextView) g(R$id.mTvNetSpeed);
        kotlin.jvm.internal.k.e(netSpeedTextView, "mTvNetSpeed");
        dVar.e(netSpeedTextView);
        NetSpeedTextView netSpeedTextView2 = (NetSpeedTextView) g(R$id.mTvLoadingSpeed);
        kotlin.jvm.internal.k.e(netSpeedTextView2, "mTvLoadingSpeed");
        dVar.e(netSpeedTextView2);
    }

    private final void o() {
        ObjectAnimator objectAnimator = this.f417d;
        if (objectAnimator == null) {
            return;
        }
        kotlin.jvm.internal.k.c(objectAnimator);
        if (objectAnimator.isRunning()) {
            ObjectAnimator objectAnimator2 = this.f417d;
            kotlin.jvm.internal.k.c(objectAnimator2);
            objectAnimator2.cancel();
        }
        this.f417d = null;
    }

    private final void q() {
        if (this.n != null) {
            return;
        }
        Context context = getContext();
        kotlin.jvm.internal.k.e(context, "context");
        PauseAdView pauseAdView = new PauseAdView(context, null, 0, 6, null);
        this.n = pauseAdView;
        pauseAdView.c();
        PauseAdView pauseAdView2 = this.n;
        if (pauseAdView2 != null) {
            pauseAdView2.setFocusable(false);
        }
        PauseAdView pauseAdView3 = this.n;
        if (pauseAdView3 != null) {
            pauseAdView3.setVisibility(8);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(AutoSizeUtils.dp2px(getContext(), 467.0f), AutoSizeUtils.dp2px(getContext(), 400.0f));
        layoutParams.addRule(13);
        addView(this.n, 0, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSettingFocus$lambda$3(r rVar) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        ((PlaySettingView) rVar.g(R$id.mPlaySettingView)).requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSettingVisibility$lambda$2(r rVar) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        ((PlaySettingView) rVar.g(R$id.mPlaySettingView)).requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setStatus$lambda$4(r rVar) {
        kotlin.jvm.internal.k.f(rVar, "this$0");
        ((TextView) rVar.g(R$id.mTvSwitchPlayerStatus)).setVisibility(8);
    }

    private final void z() {
        int i = R$id.mSeekBar;
        ((NumberSeekBar) g(i)).setOnSeekBarChangeListener(this);
        ((NumberSeekBar) g(i)).setOnKeyListener(new View.OnKeyListener() { // from class: com.live.view.q
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return r.A(this.a, view, i2, keyEvent);
            }
        });
        ((PlaySettingView) g(R$id.mPlaySettingView)).setPageType(2);
        n();
    }

    public final boolean B() {
        PauseAdView pauseAdView = this.n;
        return pauseAdView != null && pauseAdView.getVisibility() == 0;
    }

    public final boolean D() {
        return ((RelativeLayout) g(R$id.mRlInfoBar)).getVisibility() == 0;
    }

    public final boolean E() {
        return ((PlaySettingView) g(R$id.mPlaySettingView)).getVisibility() == 0;
    }

    public final void J() {
        c cVar = this.r;
        if (cVar != null) {
            cVar.removeMessages(this.b);
        }
        c cVar2 = this.r;
        if (cVar2 != null) {
            cVar2.sendEmptyMessageDelayed(this.b, this.f418e);
        }
    }

    public final void L() {
        ((PlaySettingView) g(R$id.mPlaySettingView)).post(new Runnable() { // from class: com.live.view.l
            @Override // java.lang.Runnable
            public final void run() {
                r.setSettingFocus$lambda$3(this.a);
            }
        });
    }

    public final void M(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "currentStream");
        kotlin.jvm.internal.k.f(str2, "nextStream");
        AutoFocusedTextView autoFocusedTextView = (AutoFocusedTextView) g(R$id.mNowPlayInfo);
        if (autoFocusedTextView != null) {
            autoFocusedTextView.setText(getContext().getString(R$string.now_play) + str);
        }
        AutoFocusedTextView autoFocusedTextView2 = (AutoFocusedTextView) g(R$id.mNextPlayInfo);
        if (autoFocusedTextView2 == null) {
            return;
        }
        autoFocusedTextView2.setText(getContext().getString(R$string.next_play) + str2);
    }

    public final void O() {
        ((RelativeLayout) g(R$id.mRlInfoBar)).setVisibility(0);
        ((LinearLayout) g(R$id.mLlNetStatus)).setVisibility(0);
        ((NumberSeekBar) g(R$id.mSeekBar)).requestFocus();
        removeCallbacks(this.q);
        postDelayed(this.q, 500L);
        I();
        J();
    }

    public final void P() {
        int i = R$id.mTvPlayStatus;
        ((TextView) g(i)).setVisibility(8);
        ((TextView) g(i)).setText("");
        ((ImageView) g(R$id.mIvLoading)).setVisibility(0);
        ((NetSpeedTextView) g(R$id.mTvLoadingSpeed)).setVisibility(0);
        T();
    }

    public final void U(int i) {
        int i2 = this.f419f;
        if (i2 == 7 || i2 == 6 || i < 0) {
            return;
        }
        ((NumberSeekBar) g(R$id.mSeekBar)).setProgress(i);
        ((TextView) g(R$id.mTvCurrentTime)).setText(m2.d.m(((long) i) / ((long) 1000)));
    }

    public final String getProgramTitle() {
        return ((TextView) g(R$id.mTvName)).getText().toString();
    }

    public final int getState() {
        return this.f419f;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        c cVar = this.r;
        if (cVar != null) {
            cVar.removeMessages(this.b);
        }
        H();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        ((TextView) g(R$id.mTvCurrentTime)).setText(m2.d.m(((long) i) / 1000));
    }

    public final void p() {
        PauseAdView pauseAdView = this.n;
        if (pauseAdView != null) {
            pauseAdView.performClick();
        }
    }

    public final void r() {
        ((ImageView) g(R$id.mIvBackState)).setVisibility(8);
        ((TextView) g(R$id.mTvBackTag)).setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = AutoSizeUtils.dp2px(getContext(), 40.0f);
        layoutParams.rightMargin = AutoSizeUtils.dp2px(getContext(), 66.0f);
        layoutParams.addRule(11);
        ((LinearLayout) g(R$id.mLlNetStatus)).setLayoutParams(layoutParams);
    }

    public final void s() {
        ((RelativeLayout) g(R$id.mRlInfoBar)).setVisibility(8);
        ((LinearLayout) g(R$id.mLlNetStatus)).setVisibility(8);
        ((NumberSeekBar) g(R$id.mSeekBar)).clearFocus();
        removeCallbacks(this.q);
        ((ImageView) g(R$id.mIvArrowDown)).clearAnimation();
        c cVar = this.r;
        if (cVar != null) {
            cVar.removeMessages(this.b);
        }
    }

    public final void setAdVisible(boolean z) {
        if (!z) {
            if (this.n != null) {
                w();
                return;
            }
            return;
        }
        AdInfo adInfoF = F();
        if (adInfoF != null) {
            q();
            PauseAdView pauseAdView = this.n;
            boolean z2 = false;
            if (pauseAdView != null && pauseAdView.getVisibility() == 0) {
                z2 = true;
            }
            if (z2) {
                return;
            }
            this.m = adInfoF;
            R(adInfoF);
        }
    }

    public final void setAutoHideListener(ee.a<td.t> aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.i = aVar;
    }

    public final void setChannelIndex(String str) {
        kotlin.jvm.internal.k.f(str, "index");
        ((TextView) g(R$id.mTvIndex)).setText(str);
    }

    public final void setChannelName(String str) {
        TextView textView = (TextView) g(R$id.mTvName);
        if (str == null) {
            str = "";
        }
        textView.setText(str);
    }

    public final void setOnSeekBarSeekListener(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.h = aVar;
    }

    public final void setOnSettingFunctionListener(b bVar) {
        kotlin.jvm.internal.k.f(bVar, "listener");
        this.j = bVar;
        ((PlaySettingView) g(R$id.mPlaySettingView)).setSettingFunctionListener(this.s);
    }

    public final void setPauseAdType(String str) {
        kotlin.jvm.internal.k.f(str, "adType");
        this.o = str;
    }

    public final void setPlayNotice(String str) {
        kotlin.jvm.internal.k.f(str, "text");
        u();
        if (str.length() > 0) {
            ((TextView) g(R$id.mTvPlayNotice)).setVisibility(0);
        } else {
            ((TextView) g(R$id.mTvPlayNotice)).setVisibility(8);
        }
        ((TextView) g(R$id.mTvPlayNotice)).setText(str);
    }

    public final void setQuality(String str) {
        kotlin.jvm.internal.k.f(str, "quality");
        ((TextView) g(R$id.mTvQuality)).setText(str);
    }

    public final void setScreenRatio(String str) {
        kotlin.jvm.internal.k.f(str, "ratio");
        ((TextView) g(R$id.mTvRatio)).setText(str);
    }

    public final void setSecondaryProgress(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(" - ");
        int i2 = R$id.mSeekBar;
        sb.append(((NumberSeekBar) g(i2)).getProgress());
        sb.append(" - ");
        sb.append(((NumberSeekBar) g(i2)).getMax());
        i2.b.b("ThumbnailSeekBar", sb.toString(), new Object[0]);
        ((NumberSeekBar) g(i2)).setSecondaryProgress(i);
    }

    public final void setSettingVisibility(boolean z) {
        if (!z) {
            int i = R$id.mPlaySettingView;
            ((PlaySettingView) g(i)).setVisibility(8);
            ((PlaySettingView) g(i)).clearFocus();
        } else {
            s();
            int i2 = R$id.mPlaySettingView;
            ((PlaySettingView) g(i2)).setVisibility(0);
            ((PlaySettingView) g(i2)).postDelayed(new Runnable() { // from class: com.live.view.n
                @Override // java.lang.Runnable
                public final void run() {
                    r.setSettingVisibility$lambda$2(this.a);
                }
            }, 150L);
            J();
        }
    }

    public final void setStatus(int i) {
        Context context;
        int i2;
        this.f419f = i;
        switch (i) {
            case -2:
                u();
                ((ImageView) g(R$id.mIvPlayStatus)).setVisibility(8);
                int i3 = R$id.mTvPlayStatus;
                ((TextView) g(i3)).setVisibility(0);
                ((TextView) g(i3)).setText(getContext().getString(R.string.loading_bad_error));
                break;
            case IndexGroup.GENERIC /* -1 */:
                u();
                ((ImageView) g(R$id.mIvPlayStatus)).setVisibility(8);
                int i4 = R$id.mTvPlayStatus;
                ((TextView) g(i4)).setVisibility(0);
                ((TextView) g(i4)).setText(getContext().getString(R.string.loading_error));
                break;
            case 0:
                u();
                int i5 = R$id.mTvPlayStatus;
                ((TextView) g(i5)).setVisibility(0);
                ((ImageView) g(R$id.mIvPlayStatus)).setVisibility(8);
                TextView textView = (TextView) g(i5);
                if (this.g) {
                    context = getContext();
                    i2 = R.string.next_epg;
                } else {
                    context = getContext();
                    i2 = R.string.loading;
                }
                textView.setText(context.getString(i2));
                this.g = false;
                ((NumberSeekBar) g(R$id.mSeekBar)).setEnabled(false);
                break;
            case 1:
                ((ImageView) g(R$id.mIvPlayStatus)).setVisibility(8);
                P();
                break;
            case 2:
                u();
                int i6 = R$id.mIvPlayStatus;
                ((ImageView) g(i6)).setImageResource(R.mipmap.icon_status_pause);
                ((ImageView) g(i6)).setVisibility(0);
                setAdVisible(true);
                break;
            case 3:
                ((TextView) g(R$id.mTvPlayStatus)).setVisibility(8);
                ((ImageView) g(R$id.mIvPlayStatus)).setVisibility(8);
                u();
                setAdVisible(false);
                int i8 = R$id.mSeekBar;
                if (!((NumberSeekBar) g(i8)).isEnabled()) {
                    ((NumberSeekBar) g(i8)).setEnabled(true);
                    if (D()) {
                        ((NumberSeekBar) g(i8)).requestFocus();
                    }
                }
                break;
            case 4:
                u();
                ((ImageView) g(R$id.mIvPlayStatus)).setVisibility(8);
                int i9 = R$id.mTvPlayStatus;
                ((TextView) g(i9)).setVisibility(0);
                ((TextView) g(i9)).setText(getContext().getString(R.string.load_complete));
                int i10 = R$id.mSeekBar;
                ((NumberSeekBar) g(i10)).setEnabled(true);
                if (D()) {
                    ((NumberSeekBar) g(i10)).requestFocus();
                }
                this.g = false;
                int i11 = R$id.mTvSwitchPlayerStatus;
                if (((TextView) g(i11)).getVisibility() == 0) {
                    ((TextView) g(i11)).setText(getContext().getString(R.string.vod_menu_switch_player_success));
                    ((TextView) g(i11)).postDelayed(new Runnable() { // from class: com.live.view.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            r.setStatus$lambda$4(this.a);
                        }
                    }, 3000L);
                }
                break;
            case 6:
                u();
                int i12 = R$id.mIvPlayStatus;
                ((ImageView) g(i12)).setImageResource(R.mipmap.icon_status_backward);
                ((ImageView) g(i12)).setVisibility(0);
                break;
            case 7:
                u();
                int i13 = R$id.mIvPlayStatus;
                ((ImageView) g(i13)).setImageResource(R.mipmap.icon_status_forward);
                ((ImageView) g(i13)).setVisibility(0);
                break;
            case 8:
                u();
                int i14 = R$id.mTvPlayStatus;
                ((TextView) g(i14)).setVisibility(0);
                ((TextView) g(i14)).setText(getContext().getString(R.string.loading));
                break;
            case 9:
                int i15 = R$id.mTvPlayStatus;
                ((TextView) g(i15)).setVisibility(8);
                ((TextView) g(i15)).setText("");
                break;
            case 10:
                P();
                ((NetSpeedTextView) g(R$id.mTvLoadingSpeed)).setVisibility(8);
                int i16 = R$id.mTvSwitchPlayerStatus;
                ((TextView) g(i16)).setVisibility(0);
                ((TextView) g(i16)).setText(getContext().getString(R.string.vod_menu_switching_player));
                ((NumberSeekBar) g(R$id.mSeekBar)).setEnabled(false);
                break;
        }
    }

    public final void setTimeRange(String str) {
        kotlin.jvm.internal.k.f(str, "timeRange");
        ((TextView) g(R$id.mTvTotalTime)).setText(str);
    }

    public final void setTotalTime(int i) {
        if (i > 0) {
            ((NumberSeekBar) g(R$id.mSeekBar)).setMax(i);
        } else {
            ((TextView) g(R$id.mTvTotalTime)).setText(this.c);
        }
    }

    public final void t() {
        ee.a<td.t> aVar = this.i;
        if (aVar != null) {
            aVar.invoke();
        }
        s();
        setSettingVisibility(false);
    }

    public final void u() {
        int i = R$id.mTvPlayStatus;
        ((TextView) g(i)).setVisibility(8);
        ((TextView) g(i)).setText("");
        ((ImageView) g(R$id.mIvLoading)).setVisibility(8);
        ((NetSpeedTextView) g(R$id.mTvLoadingSpeed)).setVisibility(8);
        o();
    }

    public final void v() {
        ((ImageView) g(R$id.mIvMenu)).setVisibility(8);
        ((TextView) g(R$id.tvChannelList)).setVisibility(8);
        ((ImageView) g(R$id.ivLive)).setVisibility(8);
        ((TextView) g(R$id.tvLive)).setVisibility(8);
    }

    public final void w() {
        if (this.m != null) {
            p1.a.a(p1.a.a.b(), getProgramTitle());
        }
        PauseAdView pauseAdView = this.n;
        if (pauseAdView != null) {
            pauseAdView.setVisibility(8);
        }
        PauseAdView pauseAdView2 = this.n;
        if (pauseAdView2 != null && pauseAdView2.getParent() != null) {
            removeView(this.n);
        }
        this.n = null;
        this.m = null;
        int i = R$id.mIvPlayStatus;
        ((ImageView) g(i)).setTranslationX(0.0f);
        ((ImageView) g(i)).setTranslationY(0.0f);
    }

    public final void x() {
        AutoFocusedTextView autoFocusedTextView = (AutoFocusedTextView) g(R$id.mNowPlayInfo);
        if (autoFocusedTextView != null) {
            autoFocusedTextView.setVisibility(4);
        }
        AutoFocusedTextView autoFocusedTextView2 = (AutoFocusedTextView) g(R$id.mNextPlayInfo);
        if (autoFocusedTextView2 == null) {
            return;
        }
        autoFocusedTextView2.setVisibility(4);
    }

    private final void y() {
        String[] stringArray = getContext().getResources().getStringArray(R$array.play_setting_play_ratio);
        kotlin.jvm.internal.k.e(stringArray, "context.resources.getStr….play_setting_play_ratio)");
        this.f420k = stringArray;
        int iIntValue = ((Number) l1.b.d().f("play_ratio", 0)).intValue();
        TextView textView = (TextView) g(R$id.mTvRatio);
        String[] strArr = this.f420k;
        if (strArr == null) {
            kotlin.jvm.internal.k.u("mRatioArray");
            strArr = null;
        }
        textView.setText(strArr[iIntValue]);
    }

    public final boolean C() {
        if (getFocusedChild() != null) {
            return true;
        }
        return false;
    }

    public final void setChannelIcon(String str) {
        Drawable drawableA = v2.c.a(getContext(), R$drawable.live_channel_default_icon);
        if (wa.b.f(str)) {
            q0 q0Var = q0.a;
            kotlin.jvm.internal.k.c(str);
            ImageView imageView = (ImageView) g(R$id.mIvPoster);
            kotlin.jvm.internal.k.e(imageView, "mIvPoster");
            Context context = getContext();
            kotlin.jvm.internal.k.e(context, "context");
            kotlin.jvm.internal.k.e(drawableA, "placeholder");
            q0.m(q0Var, str, imageView, context, drawableA, 0, null, 48, null);
            return;
        }
        ((ImageView) g(R$id.mIvPoster)).setImageDrawable(drawableA);
    }
}
