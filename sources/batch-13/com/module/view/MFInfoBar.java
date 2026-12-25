package com.module.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import ca.c0;
import ca.l1;
import ca.p1;
import ca.q0;
import ca.w;
import com.adimage.view.PauseAdView;
import com.advertlib.bean.AdInfo;
import com.module.R;
import com.module.bean.VodQualityBean;
import com.module.playsetting.view.PlaySettingView;
import com.module.previewseekbar.PreviewSeekBar;
import com.module.ui.activity.WebActivity;
import com.module.view.net.NetSpeedTextView;
import com.youth.banner.Banner;
import com.youth.banner.Transformer;
import com.youth.banner.loader.ImageLoader;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoLinearLayout;
import com.zhy.autolayout.AutoRelativeLayout;
import core.request.result.AssetData;
import core.request.result.PosterList;
import core.request.result.SimpleProgramList;
import core.request.result.UserInfo;
import eb.e0;
import ia.a0;
import ia.b0;
import ia.d0;
import ia.f0;
import ia.g0;
import ia.h0;
import ia.i0;
import ia.j0;
import ia.k0;
import ia.l0;
import ia.r;
import ia.u;
import ia.v;
import ia.x;
import ia.y;
import ia.z;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import m9.b1;
import o0.o;
import o0.s;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MFInfoBar extends AutoFrameLayout {
    private Disposable A;
    private String B;
    private ArrayList<String> C;
    private Banner D;
    private boolean E;
    private AnimatorSet F;
    private final com.module.view.b G;
    public Map<Integer, View> H = new LinkedHashMap();
    private final String a;
    private final int b;
    private boolean c;
    private String d;
    private boolean e;
    private Boolean f;
    private PlaySettingView.b g;
    private b h;
    private Integer i;
    private CharSequence j;
    private List<Integer> k;
    private final td.f l;
    private Boolean m;
    private int n;
    private List<VodQualityBean> o;
    private int p;
    private ObjectAnimator q;
    private final long r;
    private AssetData s;
    private int t;
    private int u;
    private boolean v;
    private c w;
    private AdInfo x;
    private PauseAdView y;
    private boolean z;

    public static final class a extends ImageLoader {
        @Override // com.youth.banner.loader.ImageLoaderInterface
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void displayImage(Context context, Object obj, ImageView imageView) {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(imageView, "imageView");
            com.bumptech.glide.l lVarU = com.bumptech.glide.c.u(context.getApplicationContext());
            kotlin.jvm.internal.k.e(lVarU, "with(context.applicationContext)");
            com.bumptech.glide.k kVarL = c0.l(lVarU, String.valueOf(obj), false, 2, null);
            int i = R.color.transparent;
            ((com.bumptech.glide.k) ((com.bumptech.glide.k) kVarL.c0(i)).i(i)).E0(imageView);
        }
    }

    public interface b {
        void J3();
    }

    public interface c {
        void a();

        void b();

        void c(int i);
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Integer, t> {
        d() {
            super(1);
        }

        public final void b(Integer num) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Integer) obj);
            return t.a;
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        public static final e e = new e();

        e() {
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

    static final class f extends kotlin.jvm.internal.l implements ee.l<String, Boolean> {
        public static final f e = new f();

        f() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
            return Boolean.valueOf(System.currentTimeMillis() - ((Number) l1.b.b().f(str, 0L)).longValue() >= 604800000);
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.l<Boolean, t> {
        g() {
            super(1);
        }

        public final void b(Boolean bool) {
            MFInfoBar mFInfoBar = MFInfoBar.this;
            kotlin.jvm.internal.k.e(bool, "it");
            mFInfoBar.z = bool.booleanValue();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return t.a;
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        public static final h e = new h();

        h() {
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

    public static final class i implements com.module.previewseekbar.e.a {
        @Override // com.module.previewseekbar.e.a
        public void a(com.module.previewseekbar.e eVar, int i) {
        }

        @Override // com.module.previewseekbar.e.a
        public void d(com.module.previewseekbar.e eVar, int i, boolean z) {
        }

        i() {
        }

        @Override // com.module.previewseekbar.e.a
        public void b(com.module.previewseekbar.e eVar, int i, int i2) {
            if (MFInfoBar.this.x0()) {
                return;
            }
            MFInfoBar.this.s0();
            if (i2 == 21 || i2 == 89) {
                c cVar = MFInfoBar.this.w;
                if (cVar != null) {
                    cVar.a();
                    return;
                }
                return;
            }
            c cVar2 = MFInfoBar.this.w;
            if (cVar2 != null) {
                cVar2.b();
            }
        }

        @Override // com.module.previewseekbar.e.a
        public void c(com.module.previewseekbar.e eVar, int i) {
            MFInfoBar.this.s0();
            c cVar = MFInfoBar.this.w;
            if (cVar != null) {
                cVar.c(((ThumbnailSeekBar) MFInfoBar.this.z(R.id.mSeekBar)).getProgress());
            }
            ((ThumbnailSeekBar) MFInfoBar.this.z(R.id.mSeekBar)).requestFocus();
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.a<t> {
        final /* synthetic */ boolean e;
        final /* synthetic */ MFInfoBar f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(boolean z, MFInfoBar mFInfoBar) {
            super(0);
            this.e = z;
            this.f = mFInfoBar;
        }

        public final void b() {
            if (this.e) {
                this.f.I0();
            } else {
                this.f.K0();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return t.a;
        }
    }

    static final class k extends kotlin.jvm.internal.l implements ee.l<Boolean, t> {
        final /* synthetic */ AdInfo f;

        public static final class a implements Animator.AnimatorListener {
            final /* synthetic */ MFInfoBar a;

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                kotlin.jvm.internal.k.f(animator, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                kotlin.jvm.internal.k.f(animator, "animation");
            }

            a(MFInfoBar mFInfoBar) {
                this.a = mFInfoBar;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                kotlin.jvm.internal.k.f(animator, "animation");
                if (this.a.k0()) {
                    return;
                }
                MFInfoBar mFInfoBar = this.a;
                int i = R.id.mIvPlayStatus;
                if (((ImageView) mFInfoBar.z(i)).getTranslationX() == 0.0f) {
                    return;
                }
                ((ImageView) this.a.z(i)).setTranslationX(0.0f);
                ((ImageView) this.a.z(i)).setTranslationY(0.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                kotlin.jvm.internal.k.f(animator, "animation");
                if (this.a.k0()) {
                    return;
                }
                MFInfoBar mFInfoBar = this.a;
                int i = R.id.mIvPlayStatus;
                if (((ImageView) mFInfoBar.z(i)).getTranslationX() == 0.0f) {
                    return;
                }
                ((ImageView) this.a.z(i)).setTranslationX(0.0f);
                ((ImageView) this.a.z(i)).setTranslationY(0.0f);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(AdInfo adInfo) {
            super(1);
            this.f = adInfo;
        }

        public final void b(boolean z) {
            PauseAdView pauseAdView;
            if (!z || (pauseAdView = MFInfoBar.this.y) == null) {
                return;
            }
            MFInfoBar mFInfoBar = MFInfoBar.this;
            AdInfo adInfo = this.f;
            pauseAdView.setVisibility(0);
            o oVar = o.a;
            Context context = mFInfoBar.getContext();
            kotlin.jvm.internal.k.e(context, "context");
            m0.a aVar = m0.a.a;
            oVar.l0(context, aVar.f(), adInfo.getAd_id());
            s sVar = s.a;
            Context context2 = mFInfoBar.getContext();
            kotlin.jvm.internal.k.e(context2, "context");
            sVar.i(context2, e0.a.y(), aVar.f(), adInfo);
            p1.a.a(p1.a.a.a(), mFInfoBar.getProgramTitle());
            String strA = u0.b.a(adInfo);
            if (!wa.b.c(strA)) {
                kotlin.jvm.internal.k.c(strA);
                mFInfoBar.F0(strA);
            }
            int i = R.id.mIvPlayStatus;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((ImageView) mFInfoBar.z(i), "translationX", 0.0f, bd.b.j(450));
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat((ImageView) mFInfoBar.z(i), "translationY", 0.0f, bd.b.g(240));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(500L);
            animatorSet.addListener(new a(mFInfoBar));
            animatorSet.start();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Boolean) obj).booleanValue());
            return t.a;
        }
    }

    static final class l extends kotlin.jvm.internal.l implements ee.l<Bitmap, t> {
        l() {
            super(1);
        }

        public final void b(Bitmap bitmap) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            int iG = ad.a.d().g();
            int iF = ad.a.d().f();
            layoutParams.gravity = 85;
            int i = iG / 2;
            PauseAdView pauseAdView = MFInfoBar.this.y;
            layoutParams.rightMargin = i + ((pauseAdView != null ? pauseAdView.getMeasuredWidth() : bd.b.j(600)) / 2);
            int i2 = iF / 2;
            PauseAdView pauseAdView2 = MFInfoBar.this.y;
            layoutParams.bottomMargin = i2 - ((pauseAdView2 != null ? pauseAdView2.getMeasuredHeight() : bd.b.j(700)) / 2);
            PauseAdView pauseAdView3 = MFInfoBar.this.y;
            if (pauseAdView3 != null) {
                kotlin.jvm.internal.k.e(bitmap, "it");
                pauseAdView3.g(bitmap, layoutParams);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Bitmap) obj);
            return t.a;
        }
    }

    static final class m extends kotlin.jvm.internal.l implements ee.a<t> {
        m() {
            super(0);
        }

        public final void b() {
            MFInfoBar.this.K0();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return t.a;
        }
    }

    public final void M() {
    }

    public final void setStatus(int i2) {
        Context context;
        int i3;
        if (!this.c) {
            if (this.k == null) {
                this.k = new ArrayList();
            }
            List<Integer> list = this.k;
            if (list != null) {
                list.add(Integer.valueOf(i2));
                return;
            }
            return;
        }
        switch (i2) {
            case -2:
                V();
                ((ImageView) z(R.id.mIvPlayStatus)).setVisibility(8);
                int i4 = R.id.mTvPlayStatus;
                ((TextView) z(i4)).setVisibility(0);
                ((TextView) z(i4)).setText(getContext().getString(R.string.vod_play_no_source_available, w.a.F()) + "\n (" + e0.a.o() + ')');
                break;
            case -1:
                V();
                ((ImageView) z(R.id.mIvPlayStatus)).setVisibility(8);
                ((TextView) z(R.id.mTvPlayStatus)).setVisibility(0);
                break;
            case 0:
                V();
                ((ImageView) z(R.id.mIvPlayStatus)).setVisibility(8);
                int i5 = R.id.mTvPlayStatus;
                ((TextView) z(i5)).setVisibility(0);
                TextView textView = (TextView) z(i5);
                if (this.v) {
                    context = getContext();
                    i3 = R.string.next_epg;
                } else {
                    context = getContext();
                    i3 = R.string.loading;
                }
                textView.setText(context.getString(i3));
                int i6 = R.id.mSeekBar;
                ((ThumbnailSeekBar) z(i6)).e();
                ((ThumbnailSeekBar) z(i6)).setEnabled(false);
                break;
            case 1:
                if (((TextView) z(R.id.mTvPlayNotice)).getVisibility() != 0) {
                    ((ImageView) z(R.id.mIvPlayStatus)).setVisibility(8);
                    C0();
                }
                break;
            case 2:
                V();
                if (this.e) {
                    ((ImageView) z(R.id.mIvPlayStatus)).setImageResource(R.mipmap.icon_status_pause);
                } else {
                    ((ImageView) z(R.id.mIvPlayStatus)).setImageResource(R.mipmap.icon_status_pause_not_fullscreen);
                }
                ((ImageView) z(R.id.mIvPlayStatus)).setVisibility(0);
                int i7 = this.u;
                if (i7 != 2 && i7 != 7 && i7 != 6) {
                    setAdVisible(true);
                    ((ThumbnailSeekBar) z(R.id.mSeekBar)).e();
                }
                break;
            case 3:
                ((TextView) z(R.id.mTvPlayStatus)).setVisibility(8);
                ((ImageView) z(R.id.mIvPlayStatus)).setVisibility(8);
                V();
                setAdVisible(false);
                break;
            case 4:
                V();
                ((ImageView) z(R.id.mIvPlayStatus)).setVisibility(8);
                int i8 = R.id.mTvPlayStatus;
                ((TextView) z(i8)).setVisibility(0);
                ((TextView) z(i8)).setText(getContext().getString(R.string.load_complete));
                int i9 = R.id.mSeekBar;
                ((ThumbnailSeekBar) z(i9)).setEnabled(true);
                if (l0()) {
                    ((ThumbnailSeekBar) z(i9)).requestFocus();
                }
                this.v = false;
                int i10 = R.id.mTvSwitchPlayerStatus;
                if (((TextView) z(i10)).getVisibility() == 0) {
                    int i11 = this.p;
                    if (i11 == 10) {
                        ((TextView) z(i10)).setText(getContext().getString(R.string.vod_menu_switch_player_success));
                    } else if (i11 == 11) {
                        ((TextView) z(i10)).setText(getContext().getString(R.string.vod_switch_quality_success));
                    }
                    ((TextView) z(i10)).postDelayed(new ia.c0(this), 3000L);
                }
                break;
            case 6:
                V();
                int i12 = R.id.mIvPlayStatus;
                ((ImageView) z(i12)).setImageResource(R.mipmap.icon_status_backward);
                ((ImageView) z(i12)).setVisibility(0);
                break;
            case 7:
                V();
                int i13 = R.id.mIvPlayStatus;
                ((ImageView) z(i13)).setImageResource(R.mipmap.icon_status_forward);
                ((ImageView) z(i13)).setVisibility(0);
                break;
            case 8:
                V();
                int i14 = R.id.mTvPlayStatus;
                ((TextView) z(i14)).setVisibility(0);
                ((TextView) z(i14)).setText(getContext().getString(R.string.loading));
                break;
            case 9:
                V();
                int i15 = R.id.mTvPlayStatus;
                ((TextView) z(i15)).setVisibility(8);
                ((TextView) z(i15)).setText("");
                break;
            case 10:
                C0();
                ((NetSpeedTextView) z(R.id.mTvLoadingSpeed)).setVisibility(8);
                int i16 = R.id.mTvSwitchPlayerStatus;
                ((TextView) z(i16)).setVisibility(0);
                ((TextView) z(i16)).setText(getContext().getString(R.string.vod_menu_switching_player));
                ((ThumbnailSeekBar) z(R.id.mSeekBar)).setEnabled(false);
                this.p = 10;
                break;
            case 11:
                C0();
                ((NetSpeedTextView) z(R.id.mTvLoadingSpeed)).setVisibility(8);
                int i17 = R.id.mTvSwitchPlayerStatus;
                ((TextView) z(i17)).setVisibility(0);
                ((TextView) z(i17)).setText(getContext().getString(R.string.vod_tips_switch_quality));
                ((ThumbnailSeekBar) z(R.id.mSeekBar)).setEnabled(false);
                this.p = 11;
                break;
        }
        this.u = i2;
    }

    public final boolean x0() {
        return false;
    }

    public View z(int i2) {
        Map<Integer, View> map = this.H;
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

    public MFInfoBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = MFInfoBar.class.getSimpleName();
        this.b = 10001;
        this.l = td.g.a(new com.module.view.c(this));
        if (isInEditMode()) {
            LayoutInflater.from(getContext()).inflate(R.layout.layout_mf_infobar, (ViewGroup) this, true);
            this.c = true;
            c0();
            Y();
            J();
        } else {
            new k.a(getContext()).a(R.layout.layout_mf_infobar, this, new i0(this));
        }
        this.r = 10000L;
        this.B = "";
        this.C = new ArrayList<>();
        Looper looperMyLooper = Looper.myLooper();
        this.G = looperMyLooper != null ? new com.module.view.b(looperMyLooper, this) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(MFInfoBar mFInfoBar, View view, int i2, ViewGroup viewGroup) {
        kotlin.jvm.internal.k.f(mFInfoBar, "this$0");
        kotlin.jvm.internal.k.f(view, "view");
        ViewGroup viewGroup2 = (ViewGroup) view;
        int childCount = viewGroup2.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup2.getChildAt(0);
            viewGroup2.removeViewAt(0);
            mFInfoBar.addView(childAt);
        }
        mFInfoBar.c = true;
        mFInfoBar.c0();
        mFInfoBar.Y();
        mFInfoBar.J();
        String str = mFInfoBar.d;
        if (str != null) {
            mFInfoBar.setLocalMode(str);
            mFInfoBar.d = null;
        }
        AssetData assetData = mFInfoBar.s;
        if (assetData != null) {
            mFInfoBar.u0(assetData, mFInfoBar.t, mFInfoBar.B, false);
        }
        if (kotlin.jvm.internal.k.a(mFInfoBar.f, Boolean.TRUE)) {
            mFInfoBar.A0();
        }
        PlaySettingView.b bVar = mFInfoBar.g;
        if (bVar != null) {
            mFInfoBar.setSettingFunctionListener(bVar);
        }
        b bVar2 = mFInfoBar.h;
        if (bVar2 != null) {
            mFInfoBar.setOnPlayMenuCallback(bVar2);
        }
        Integer num = mFInfoBar.i;
        if (num != null) {
            mFInfoBar.setTotalTime(num.intValue());
        }
        CharSequence charSequence = mFInfoBar.j;
        if (charSequence != null) {
            mFInfoBar.setPlayNotice(charSequence);
        }
        List<Integer> list = mFInfoBar.k;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                mFInfoBar.setStatus(((Number) it.next()).intValue());
            }
        }
        Boolean bool = mFInfoBar.m;
        if (bool != null) {
            mFInfoBar.setPlayerData(bool.booleanValue());
        }
        if (wa.b.g(mFInfoBar.o)) {
            List<VodQualityBean> list2 = mFInfoBar.o;
            if (list2 != null) {
                mFInfoBar.setQualityData(list2);
            }
            mFInfoBar.setQualitySelection(mFInfoBar.n);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B0(MFInfoBar mFInfoBar) {
        kotlin.jvm.internal.k.f(mFInfoBar, "this$0");
        mFInfoBar.z0();
    }

    private final void C0() {
        int i2 = R.id.mTvPlayStatus;
        ((TextView) z(i2)).setVisibility(8);
        ((TextView) z(i2)).setText("");
        ((ImageView) z(R.id.mIvLoading)).setVisibility(0);
        ((NetSpeedTextView) z(R.id.mTvLoadingSpeed)).setVisibility(0);
        L0();
    }

    private final void D0(AdInfo adInfo) {
        o oVar = o.a;
        Context context = getContext();
        kotlin.jvm.internal.k.e(context, "context");
        PauseAdView pauseAdView = this.y;
        ImageView adView = pauseAdView != null ? pauseAdView.getAdView() : null;
        kotlin.jvm.internal.k.c(adView);
        o.p0(oVar, context, adView, m0.a.a.f(), adInfo, null, new k(adInfo), Integer.MIN_VALUE, false, 0, 400, null);
        PauseAdView pauseAdView2 = this.y;
        if (pauseAdView2 != null) {
            pauseAdView2.setOnClickListener(new j0(adInfo, this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E0(AdInfo adInfo, MFInfoBar mFInfoBar, View view) {
        kotlin.jvm.internal.k.f(adInfo, "$adInfo");
        kotlin.jvm.internal.k.f(mFInfoBar, "this$0");
        String action = adInfo.getAction();
        if (action == null) {
            action = "";
        }
        if (me.l.t(action, "toInviteFriends", false, 2, null)) {
            p1.a.p("3");
            WebActivity.a aVar = WebActivity.I;
            Context context = mFInfoBar.getContext();
            kotlin.jvm.internal.k.e(context, "context");
            aVar.a(context, action);
            return;
        }
        String strA = u0.b.a(adInfo);
        Context context2 = mFInfoBar.getContext();
        kotlin.jvm.internal.k.e(context2, "context");
        if (c0.h(strA, context2)) {
            s sVar = s.a;
            Context context3 = mFInfoBar.getContext();
            kotlin.jvm.internal.k.e(context3, "context");
            sVar.h(context3, e0.a.y(), m0.a.a.f(), adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F0(String str) {
        Observable.fromCallable(new l0(str)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new ia.s(new l()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap G0(String str) {
        kotlin.jvm.internal.k.f(str, "$jumpUrl");
        return m2.m.a(str, bd.b.j(166));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H0(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I0() {
        com.module.view.b bVar = this.G;
        if (bVar != null) {
            bVar.removeMessages(this.b);
        }
        ia.l lVar = new ia.l();
        ImageView imageView = (ImageView) z(R.id.mIvArrowDown);
        kotlin.jvm.internal.k.e(imageView, "mIvArrowDown");
        lVar.ba(imageView);
        lVar.Z9(ia.l.b.c);
        lVar.X9(R.layout.layout_guide_vod_infobar_down);
        String string = getContext().getString(R.string.dialog_guide_vod_player_options);
        kotlin.jvm.internal.k.e(string, "context.getString(R.stri…guide_vod_player_options)");
        lVar.W9(string);
        String string2 = getContext().getString(R.string.dialog_guide_next);
        kotlin.jvm.internal.k.e(string2, "context.getString(R.string.dialog_guide_next)");
        lVar.V9(string2);
        lVar.Y9(bd.b.j(-45), bd.b.g(20));
        lVar.aa(new m());
        Context context = getContext();
        kotlin.jvm.internal.k.d(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        androidx.fragment.app.o oVarA4 = ((androidx.fragment.app.e) context).a4();
        kotlin.jvm.internal.k.e(oVarA4, "context as FragmentActiv…y).supportFragmentManager");
        lVar.B9(oVarA4, "GuideDialog");
        ia.l.P0.d(ia.l.c.f, true);
    }

    private final void J() {
        fa.d dVar = fa.d.a;
        NetSpeedTextView netSpeedTextView = (NetSpeedTextView) z(R.id.mTvNetSpeed);
        kotlin.jvm.internal.k.e(netSpeedTextView, "mTvNetSpeed");
        dVar.e(netSpeedTextView);
        NetSpeedTextView netSpeedTextView2 = (NetSpeedTextView) z(R.id.mTvLoadingSpeed);
        kotlin.jvm.internal.k.e(netSpeedTextView2, "mTvLoadingSpeed");
        dVar.e(netSpeedTextView2);
    }

    private final void K() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.F;
        boolean z = false;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            z = true;
        }
        if (!z || (animatorSet = this.F) == null) {
            return;
        }
        animatorSet.cancel();
    }

    private final void L() {
        ObjectAnimator objectAnimator = this.q;
        if (objectAnimator == null) {
            return;
        }
        kotlin.jvm.internal.k.c(objectAnimator);
        if (objectAnimator.isRunning()) {
            ObjectAnimator objectAnimator2 = this.q;
            kotlin.jvm.internal.k.c(objectAnimator2);
            objectAnimator2.cancel();
        }
        this.q = null;
    }

    private final void L0() {
        if (this.q == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((ImageView) z(R.id.mIvLoading), "rotation", 0.0f, 360.0f);
            objectAnimatorOfFloat.setDuration(1500L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setRepeatMode(1);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            this.q = objectAnimatorOfFloat;
        }
        ObjectAnimator objectAnimator = this.q;
        kotlin.jvm.internal.k.c(objectAnimator);
        if (objectAnimator.isRunning()) {
            return;
        }
        ObjectAnimator objectAnimator2 = this.q;
        kotlin.jvm.internal.k.c(objectAnimator2);
        objectAnimator2.start();
    }

    public static /* synthetic */ void N0(MFInfoBar mFInfoBar, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = true;
        }
        mFInfoBar.M0(i2, z);
    }

    private final void O() {
        if (this.y != null) {
            return;
        }
        Context context = getContext();
        kotlin.jvm.internal.k.e(context, "context");
        PauseAdView pauseAdView = new PauseAdView(context, null, 0, 6, null);
        this.y = pauseAdView;
        pauseAdView.c();
        PauseAdView pauseAdView2 = this.y;
        if (pauseAdView2 != null) {
            pauseAdView2.setFocusable(false);
        }
        PauseAdView pauseAdView3 = this.y;
        if (pauseAdView3 != null) {
            pauseAdView3.setVisibility(8);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(bd.b.j(700), bd.b.j(600));
        layoutParams.gravity = 17;
        addView(this.y, 0, layoutParams);
    }

    private final void Q(AssetData assetData, int i2) {
        Disposable disposable = this.A;
        if (disposable != null) {
            disposable.dispose();
        }
        this.C.clear();
        this.A = Observable.create(new ia.e0(this, assetData, i2)).subscribeOn(Schedulers.computation()).subscribe(new f0(new d()), new g0(e.e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(MFInfoBar mFInfoBar, AssetData assetData, int i2, ObservableEmitter observableEmitter) {
        List<PosterList> posterList;
        SimpleProgramList simpleProgramList;
        List<PosterList> posterList2;
        kotlin.jvm.internal.k.f(mFInfoBar, "this$0");
        kotlin.jvm.internal.k.f(assetData, "$assetData");
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        if (kotlin.jvm.internal.k.a(mFInfoBar.B, "0")) {
            List simpleProgramList2 = assetData.getSimpleProgramList();
            if (simpleProgramList2 != null && (simpleProgramList = (SimpleProgramList) simpleProgramList2.get(i2)) != null && (posterList2 = simpleProgramList.getPosterList()) != null) {
                for (PosterList posterList3 : posterList2) {
                    if (kotlin.jvm.internal.k.a(posterList3.getFileType(), q0.a.j.e())) {
                        if (posterList3.getFileUrl().length() > 0) {
                            mFInfoBar.C.add(posterList3.getFileUrl());
                        }
                    }
                }
            }
            if (mFInfoBar.C.isEmpty() && (posterList = assetData.getPosterList()) != null) {
                for (PosterList posterList4 : posterList) {
                    if (kotlin.jvm.internal.k.a(posterList4.getFileType(), q0.a.j.e())) {
                        if (posterList4.getFileUrl().length() > 0) {
                            mFInfoBar.C.add(posterList4.getFileUrl());
                        }
                    }
                }
            }
        } else {
            List<PosterList> posterList5 = assetData.getPosterList();
            if (posterList5 != null) {
                for (PosterList posterList6 : posterList5) {
                    if (kotlin.jvm.internal.k.a(posterList6.getFileType(), q0.a.j.e())) {
                        if (posterList6.getFileUrl().length() > 0) {
                            mFInfoBar.C.add(posterList6.getFileUrl());
                        }
                    }
                }
            }
        }
        observableEmitter.onNext(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @SuppressLint({"CheckResult"})
    private final void Y() {
        Observable.just("thumbnail_not_support_time").map(new ia.t(f.e)).compose(v2.f.b()).subscribe(new u(new g()), new v(h.e));
        t0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean Z(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void c0() {
        ((ThumbnailSeekBar) z(R.id.mSeekBar)).b(new i());
        M();
        ((PlaySettingView) z(R.id.mPlaySettingView)).setPageType(1);
        ((AutoLinearLayout) z(R.id.mAllKeyExit)).setOnTouchListener(new ia.w(this));
        ((AutoLinearLayout) z(R.id.mAllKeyOk)).setOnTouchListener(new x(this));
        ((AutoLinearLayout) z(R.id.mAllKeyLeft)).setOnTouchListener(new y(this));
        ((AutoLinearLayout) z(R.id.mAllKeyRight)).setOnTouchListener(new z(this));
        ((AutoLinearLayout) z(R.id.mAllKeyInfo)).setOnTouchListener(new a0(this));
        ((AutoRelativeLayout) z(R.id.mRlInfoBar)).setOnTouchListener(new b0(this));
        ((ImageView) z(R.id.mIvArrowDown)).setOnTouchListener(new d0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d0(MFInfoBar mFInfoBar, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(mFInfoBar, "this$0");
        if (motionEvent.getAction() == 1) {
            mFInfoBar.U();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e0(MFInfoBar mFInfoBar, View view, MotionEvent motionEvent) {
        b bVar;
        kotlin.jvm.internal.k.f(mFInfoBar, "this$0");
        if (motionEvent.getAction() == 1 && (bVar = mFInfoBar.h) != null) {
            bVar.J3();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f0(MFInfoBar mFInfoBar, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(mFInfoBar, "this$0");
        if (motionEvent.getAction() == 1) {
            KeyEvent keyEventN0 = mFInfoBar.n0(0, 21);
            int i2 = R.id.mSeekBar;
            ThumbnailSeekBar thumbnailSeekBar = (ThumbnailSeekBar) mFInfoBar.z(i2);
            int i3 = R.id.mPreviewSeekBar;
            ((PreviewSeekBar) thumbnailSeekBar.d(i3)).onKeyDown(21, keyEventN0);
            ((PreviewSeekBar) ((ThumbnailSeekBar) mFInfoBar.z(i2)).d(i3)).onKeyUp(21, mFInfoBar.n0(1, 21));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g0(MFInfoBar mFInfoBar, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(mFInfoBar, "this$0");
        if (motionEvent.getAction() == 1) {
            KeyEvent keyEventN0 = mFInfoBar.n0(0, 22);
            int i2 = R.id.mSeekBar;
            ThumbnailSeekBar thumbnailSeekBar = (ThumbnailSeekBar) mFInfoBar.z(i2);
            int i3 = R.id.mPreviewSeekBar;
            ((PreviewSeekBar) thumbnailSeekBar.d(i3)).onKeyDown(22, keyEventN0);
            ((PreviewSeekBar) ((ThumbnailSeekBar) mFInfoBar.z(i2)).d(i3)).onKeyUp(22, mFInfoBar.n0(1, 22));
        }
        return true;
    }

    private final u9.d getMPlayItem() {
        return (u9.d) this.l.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h0(MFInfoBar mFInfoBar, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(mFInfoBar, "this$0");
        if (motionEvent.getAction() == 1) {
            mFInfoBar.U();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i0(MFInfoBar mFInfoBar, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(mFInfoBar, "this$0");
        if (motionEvent.getAction() == 1) {
            mFInfoBar.U();
            mFInfoBar.setSettingVisibility(false);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j0(MFInfoBar mFInfoBar, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(mFInfoBar, "this$0");
        if (motionEvent.getAction() == 1) {
            mFInfoBar.setSettingVisibility(true);
        }
        return true;
    }

    private final AdInfo o0() {
        String userIdentity;
        String hasPay;
        o oVar = o.a;
        Context context = getContext();
        kotlin.jvm.internal.k.e(context, "context");
        String strF = m0.a.a.f();
        e0 e0Var = e0.a;
        UserInfo userInfoX = e0Var.x();
        String str = "1";
        if (userInfoX == null || (userIdentity = userInfoX.getUserIdentity()) == null) {
            userIdentity = "1";
        }
        UserInfo userInfoX2 = e0Var.x();
        if (userInfoX2 != null && (hasPay = userInfoX2.getHasPay()) != null) {
            str = hasPay;
        }
        List<AdInfo> listK = o.K(oVar, context, strF, "picture", userIdentity, false, str, 16, null);
        if (!wa.b.g(listK)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String str2 = (String) l2.a.a.a(d9.b.d.a(), m2.h.a.l(), "");
        if (kotlin.jvm.internal.k.a(str2, "2")) {
            kotlin.jvm.internal.k.c(listK);
            for (AdInfo adInfo : listK) {
                if (kotlin.jvm.internal.k.a("no", adInfo.is_dealer()) || kotlin.jvm.internal.k.a("default", adInfo.is_dealer())) {
                    arrayList.add(adInfo);
                }
            }
        } else if (kotlin.jvm.internal.k.a(str2, "0")) {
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
        o.a.Y(adInfo3);
        return adInfo3;
    }

    private final void q0() {
        if (this.c) {
            fa.d dVar = fa.d.a;
            NetSpeedTextView netSpeedTextView = (NetSpeedTextView) z(R.id.mTvNetSpeed);
            kotlin.jvm.internal.k.e(netSpeedTextView, "mTvNetSpeed");
            dVar.n(netSpeedTextView);
            NetSpeedTextView netSpeedTextView2 = (NetSpeedTextView) z(R.id.mTvLoadingSpeed);
            kotlin.jvm.internal.k.e(netSpeedTextView2, "mTvLoadingSpeed");
            dVar.n(netSpeedTextView2);
        }
    }

    private final void setSelectionData(ArrayList<SimpleProgramList> arrayList) {
        u9.g gVar = new u9.g();
        gVar.b(arrayList);
        ((PlaySettingView) z(R.id.mPlaySettingView)).o(gVar, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSettingFocus$lambda$25(MFInfoBar mFInfoBar) {
        kotlin.jvm.internal.k.f(mFInfoBar, "this$0");
        ((PlaySettingView) mFInfoBar.z(R.id.mPlaySettingView)).requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSettingVisibility$lambda$24(MFInfoBar mFInfoBar) {
        kotlin.jvm.internal.k.f(mFInfoBar, "this$0");
        ((PlaySettingView) mFInfoBar.z(R.id.mPlaySettingView)).requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setStatus$lambda$26(MFInfoBar mFInfoBar) {
        kotlin.jvm.internal.k.f(mFInfoBar, "this$0");
        ((TextView) mFInfoBar.z(R.id.mTvSwitchPlayerStatus)).setVisibility(8);
    }

    private final void t0() {
        u9.c cVar = new u9.c();
        String string = getContext().getString(R.string.vod_menu_audio_settings);
        kotlin.jvm.internal.k.e(string, "context.getString(R.stri….vod_menu_audio_settings)");
        cVar.b(ud.j.c(new String[]{string}));
        ((PlaySettingView) z(R.id.mPlaySettingView)).o(cVar, 2);
    }

    public static /* synthetic */ void v0(MFInfoBar mFInfoBar, AssetData assetData, int i2, String str, boolean z, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            z = true;
        }
        mFInfoBar.u0(assetData, i2, str, z);
    }

    private final void y0(boolean z) {
        com.module.view.b bVar = this.G;
        if (bVar != null) {
            bVar.removeMessages(this.b);
        }
        ia.l lVar = new ia.l();
        ImageView imageView = (ImageView) z(R.id.mIvArrowDown);
        kotlin.jvm.internal.k.e(imageView, "mIvArrowDown");
        lVar.ba(imageView);
        lVar.Z9(ia.l.b.c);
        lVar.X9(R.layout.layout_guide_vod_infobar_down);
        lVar.Y9(bd.b.j(-45), bd.b.g(20));
        lVar.aa(new j(z, this));
        if (z) {
            String string = getContext().getString(R.string.dialog_guide_vod_more_function_new);
            kotlin.jvm.internal.k.e(string, "context.getString(R.stri…de_vod_more_function_new)");
            lVar.W9(string);
            String string2 = getContext().getString(R.string.dialog_guide_next);
            kotlin.jvm.internal.k.e(string2, "context.getString(R.string.dialog_guide_next)");
            lVar.V9(string2);
        }
        Context context = getContext();
        kotlin.jvm.internal.k.d(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        androidx.fragment.app.o oVarA4 = ((androidx.fragment.app.e) context).a4();
        kotlin.jvm.internal.k.e(oVarA4, "context as FragmentActiv…y).supportFragmentManager");
        lVar.B9(oVarA4, "GuideDialog");
        ia.l.P0.d(ia.l.c.e, true);
    }

    private final void z0() {
        if (this.E) {
            return;
        }
        ia.l.c cVar = ia.l.c.f;
        ia.l.a aVar = ia.l.P0;
        if (!aVar.b(cVar)) {
            if (l0()) {
                y0(true);
            }
        } else {
            if (aVar.b(ia.l.c.k) || !l0()) {
                return;
            }
            K0();
        }
    }

    public final void A0() {
        if (!this.c) {
            this.f = Boolean.TRUE;
            return;
        }
        if (this.e) {
            int i2 = R.id.mRlInfoBar;
            ((AutoRelativeLayout) z(i2)).setVisibility(0);
            ((AutoLinearLayout) z(R.id.mLlNetStatus)).setVisibility(0);
            ((ThumbnailSeekBar) z(R.id.mSeekBar)).requestFocus();
            AutoRelativeLayout autoRelativeLayout = (AutoRelativeLayout) z(i2);
            if (autoRelativeLayout != null) {
                autoRelativeLayout.post(new h0(this));
            }
            r0();
            s0();
        }
    }

    public final void J0() {
        if (this.C.size() > 0) {
            X();
            Banner banner = new Banner(getContext());
            this.D = banner;
            kotlin.jvm.internal.k.c(banner);
            banner.setImages(this.C).setBannerAnimation(Transformer.Accordion).setBannerStyle(0).setImageLoader(new a()).setDelayTime(3000).isAutoPlay(this.C.size() != 1).start();
            Banner banner2 = this.D;
            kotlin.jvm.internal.k.c(banner2);
            banner2.setFocusable(false);
            addView(this.D, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0077 */
    public final void M0(int i2, boolean z) {
        String strC;
        if (z) {
            X();
        }
        this.t = i2;
        if (this.c) {
            int i3 = R.id.mSeekBar;
            ((ThumbnailSeekBar) z(i3)).setProgress(0L);
            ((ThumbnailSeekBar) z(i3)).setMax(0L);
            AssetData assetData = this.s;
            if (assetData != null) {
                Q(assetData, i2);
                List simpleProgramList = assetData.getSimpleProgramList();
                if ((simpleProgramList != null ? simpleProgramList.size() : 0) <= 1) {
                    strC = m2.i.c(assetData.getName(), assetData.getAlias());
                } else {
                    List simpleProgramList2 = assetData.getSimpleProgramList();
                    if (i2 < (simpleProgramList2 != null ? simpleProgramList2.size() : 0)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(m2.i.c(assetData.getName(), assetData.getAlias()));
                        sb.append(' ');
                        List simpleProgramList3 = assetData.getSimpleProgramList();
                        kotlin.jvm.internal.k.c(simpleProgramList3);
                        sb.append(((SimpleProgramList) simpleProgramList3.get(i2)).getSeriesNumber());
                        strC = sb.toString();
                    } else {
                        strC = m2.i.c(assetData.getName(), assetData.getAlias());
                    }
                }
                ((TextView) z(R.id.mTvName)).setText(strC);
            }
            ((PlaySettingView) z(R.id.mPlaySettingView)).setPlaySelection(i2);
        }
    }

    public final void N() {
        PauseAdView pauseAdView = this.y;
        if (pauseAdView != null) {
            pauseAdView.performClick();
        }
    }

    public final void O0(long j2, long j3) {
        if (this.c) {
            int i2 = this.u;
            if (i2 != 7 && i2 != 6 && j2 >= 0) {
                ((ThumbnailSeekBar) z(R.id.mSeekBar)).setProgress(j2);
            }
            int i3 = R.id.mSeekBar;
            if (((ThumbnailSeekBar) z(i3)).getMax() == 0) {
                ((ThumbnailSeekBar) z(i3)).setMax(j3);
            }
        }
    }

    public final void P(boolean z) {
        this.e = z;
        if (this.c) {
            if (this.u == 2) {
                setAdVisible(z);
            }
            if (z) {
                return;
            }
            int i2 = R.id.mTvSwitchPlayerStatus;
            if (((TextView) z(i2)).getVisibility() == 0) {
                ((TextView) z(i2)).setVisibility(8);
            }
        }
    }

    public final void U() {
        if (!this.c) {
            this.f = Boolean.FALSE;
            return;
        }
        int i2 = R.id.mSeekBar;
        ((ThumbnailSeekBar) z(i2)).e();
        ((AutoRelativeLayout) z(R.id.mRlInfoBar)).setVisibility(8);
        ((AutoLinearLayout) z(R.id.mLlNetStatus)).setVisibility(8);
        ((ThumbnailSeekBar) z(i2)).clearFocus();
        K();
        com.module.view.b bVar = this.G;
        if (bVar != null) {
            bVar.removeMessages(this.b);
        }
    }

    public final void V() {
        if (this.c) {
            int i2 = R.id.mTvPlayStatus;
            ((TextView) z(i2)).setVisibility(8);
            ((TextView) z(i2)).setText("");
            ((ImageView) z(R.id.mIvLoading)).setVisibility(8);
            ((NetSpeedTextView) z(R.id.mTvLoadingSpeed)).setVisibility(8);
            L();
        }
    }

    public final void W() {
        if (this.c) {
            if (this.x != null) {
                p1.a.a(p1.a.a.b(), getProgramTitle());
            }
            PauseAdView pauseAdView = this.y;
            if (pauseAdView != null) {
                pauseAdView.setVisibility(8);
            }
            PauseAdView pauseAdView2 = this.y;
            if (pauseAdView2 != null && pauseAdView2.getParent() != null) {
                removeView(this.y);
            }
            this.y = null;
            this.x = null;
            int i2 = R.id.mIvPlayStatus;
            ((ImageView) z(i2)).setTranslationX(0.0f);
            ((ImageView) z(i2)).setTranslationY(0.0f);
        }
    }

    public final void X() {
        Banner banner = this.D;
        if (banner != null) {
            removeView(banner);
        }
    }

    public final String getProgramTitle() {
        CharSequence text;
        String string;
        TextView textView = (TextView) z(R.id.mTvName);
        return (textView == null || (text = textView.getText()) == null || (string = text.toString()) == null) ? "" : string;
    }

    public final int getState() {
        List<Integer> list;
        Integer num;
        if (!this.c && (list = this.k) != null) {
            kotlin.jvm.internal.k.c(list);
            if (list.size() > 0) {
                List<Integer> list2 = this.k;
                if (list2 != null) {
                    kotlin.jvm.internal.k.c(list2);
                    num = list2.get(list2.size() - 1);
                } else {
                    num = null;
                }
                kotlin.jvm.internal.k.c(num);
                return num.intValue();
            }
        }
        return this.u;
    }

    public final boolean k0() {
        PauseAdView pauseAdView = this.y;
        return pauseAdView != null && pauseAdView.getVisibility() == 0;
    }

    public final boolean l0() {
        AutoRelativeLayout autoRelativeLayout = (AutoRelativeLayout) z(R.id.mRlInfoBar);
        return autoRelativeLayout != null && autoRelativeLayout.getVisibility() == 0;
    }

    public final boolean m0() {
        PlaySettingView playSettingView = (PlaySettingView) z(R.id.mPlaySettingView);
        return playSettingView != null && playSettingView.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        com.module.view.b bVar = this.G;
        if (bVar != null) {
            bVar.removeMessages(this.b);
        }
        q0();
        super.onDetachedFromWindow();
    }

    public final boolean p0() {
        TextView textView = (TextView) z(R.id.mTvPlayNotice);
        return textView != null && textView.getVisibility() == 0;
    }

    public final void s0() {
        if (this.c) {
            com.module.view.b bVar = this.G;
            if (bVar != null) {
                bVar.removeMessages(this.b);
            }
            com.module.view.b bVar2 = this.G;
            if (bVar2 != null) {
                bVar2.sendEmptyMessageDelayed(this.b, this.r);
            }
        }
    }

    public final void setAdVisible(boolean z) {
        if (this.c) {
            if (!z || !this.e) {
                if (this.y != null) {
                    W();
                    return;
                }
                return;
            }
            AdInfo adInfoO0 = o0();
            if (adInfoO0 != null) {
                O();
                PauseAdView pauseAdView = this.y;
                boolean z2 = false;
                if (pauseAdView != null && pauseAdView.getVisibility() == 0) {
                    z2 = true;
                }
                if (z2) {
                    return;
                }
                this.x = adInfoO0;
                D0(adInfoO0);
            }
        }
    }

    public final void setHasPreview(Boolean bool) {
        ThumbnailSeekBar thumbnailSeekBar;
        if (bool == null || (thumbnailSeekBar = (ThumbnailSeekBar) z(R.id.mSeekBar)) == null) {
            return;
        }
        thumbnailSeekBar.setHasPreview(bool.booleanValue());
    }

    public final void setLoadingNext(boolean z) {
        this.v = z;
    }

    public final void setLocalMode(String str) {
        kotlin.jvm.internal.k.f(str, "fileName");
        this.E = true;
        if (!this.c) {
            this.d = str;
            return;
        }
        this.e = true;
        ((TextView) z(R.id.mTvName)).setText(str);
        q0();
        ((NetSpeedTextView) z(R.id.mTvNetSpeed)).setText("");
        ((ThumbnailSeekBar) z(R.id.mSeekBar)).setHasPreview(false);
    }

    public final void setOnPlayMenuCallback(b bVar) {
        kotlin.jvm.internal.k.f(bVar, "callback");
        this.h = bVar;
    }

    public final void setOnSeekBarSeekListener(c cVar) {
        kotlin.jvm.internal.k.f(cVar, "listener");
        this.w = cVar;
    }

    public final void setPlayNotice(CharSequence charSequence) {
        kotlin.jvm.internal.k.f(charSequence, "text");
        if (!this.c) {
            this.j = charSequence;
            return;
        }
        V();
        if (charSequence.length() > 0) {
            ((TextView) z(R.id.mTvPlayNotice)).setVisibility(0);
        } else {
            ((TextView) z(R.id.mTvPlayNotice)).setVisibility(8);
        }
        ((TextView) z(R.id.mTvPlayNotice)).setText(charSequence);
    }

    public final void setQualityData(List<VodQualityBean> list) {
        kotlin.jvm.internal.k.f(list, "list");
        u9.e eVar = new u9.e();
        eVar.b(list);
        this.o = list;
        if (this.c) {
            ((PlaySettingView) z(R.id.mPlaySettingView)).o(eVar, 3);
            this.o = null;
        }
    }

    public final void setQualitySelection(int i2) {
        this.n = i2;
        if (this.c) {
            ((PlaySettingView) z(R.id.mPlaySettingView)).setQualitySelection(i2);
        }
    }

    public final void setSecondaryProgress(int i2) {
        if (this.c) {
            ((ThumbnailSeekBar) z(R.id.mSeekBar)).setSecondProgress(i2);
        }
    }

    public final void setSettingFunctionListener(PlaySettingView.b bVar) {
        kotlin.jvm.internal.k.f(bVar, "listener");
        this.g = bVar;
        if (this.c) {
            ((PlaySettingView) z(R.id.mPlaySettingView)).setSettingFunctionListener(bVar);
        }
    }

    public final void setSettingVisibility(boolean z) {
        if (this.c) {
            if (!z) {
                int i2 = R.id.mPlaySettingView;
                ((PlaySettingView) z(i2)).j();
                ((PlaySettingView) z(i2)).setVisibility(8);
                ((PlaySettingView) z(i2)).clearFocus();
                return;
            }
            U();
            int i3 = R.id.mPlaySettingView;
            ((PlaySettingView) z(i3)).i();
            ((PlaySettingView) z(i3)).setVisibility(0);
            ((PlaySettingView) z(i3)).postDelayed(new k0(this), 150L);
            s0();
        }
    }

    public final void setTotalTime(int i2) {
        if (!this.c) {
            this.i = Integer.valueOf(i2);
        } else if (i2 > 0) {
            ((ThumbnailSeekBar) z(R.id.mSeekBar)).setMax(i2);
        } else {
            ((ThumbnailSeekBar) z(R.id.mSeekBar)).setMax(0L);
        }
    }

    public final void u0(AssetData assetData, int i2, String str, boolean z) {
        List simpleProgramList;
        kotlin.jvm.internal.k.f(assetData, "assetData");
        kotlin.jvm.internal.k.f(str, "type");
        this.s = assetData;
        this.t = i2;
        this.B = str;
        SelectionView.t.b(i2);
        M0(i2, z);
        if (this.c) {
            Drawable drawableA = v2.c.a(getContext(), R.drawable.bg_placehoder);
            q0 q0Var = q0.a;
            AssetData assetData2 = this.s;
            kotlin.jvm.internal.k.c(assetData2);
            List posterList = assetData2.getPosterList();
            q0.a aVar = q0.a.d;
            ImageView imageView = (ImageView) z(R.id.mIvPoster);
            Context context = getContext();
            kotlin.jvm.internal.k.e(context, "context");
            kotlin.jvm.internal.k.e(drawableA, "placeholder");
            q0.q(q0Var, posterList, aVar, imageView, context, drawableA, 0, 32, null);
            AssetData assetData3 = this.s;
            if (assetData3 == null || (simpleProgramList = assetData3.getSimpleProgramList()) == null || simpleProgramList.size() <= 1) {
                return;
            }
            setSelectionData((ArrayList) simpleProgramList);
        }
    }

    public final void w0() {
        PlaySettingView playSettingView = (PlaySettingView) z(R.id.mPlaySettingView);
        if (playSettingView != null) {
            playSettingView.post(new r(this));
        }
    }

    public static final /* synthetic */ b1 E(MFInfoBar mFInfoBar) {
        mFInfoBar.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K0() {
        s0();
        int i2 = R.id.mSeekBar;
        ((ThumbnailSeekBar) z(i2)).requestFocus();
        if (!x0()) {
            ((ThumbnailSeekBar) z(i2)).h();
        }
    }

    private final KeyEvent n0(int i2, int i3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return new KeyEvent(jCurrentTimeMillis, jCurrentTimeMillis, i2, i3, 0);
    }

    private final void r0() {
        K();
        int i2 = R.id.mIvArrowDown;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((ImageView) z(i2), "translationY", -10.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat((ImageView) z(i2), "alpha", 1.0f, 0.5f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        AnimatorSet animatorSet = new AnimatorSet();
        this.F = animatorSet;
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        AnimatorSet animatorSet2 = this.F;
        if (animatorSet2 != null) {
            animatorSet2.setDuration(1200L);
        }
        AnimatorSet animatorSet3 = this.F;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
    }

    public final void setPlayerData(boolean z) {
        this.m = Boolean.valueOf(z);
        if (this.c) {
            if (z) {
                ((PlaySettingView) z(R.id.mPlaySettingView)).o(getMPlayItem(), 5);
            } else {
                ((PlaySettingView) z(R.id.mPlaySettingView)).n(5);
            }
            this.m = null;
        }
    }
}
