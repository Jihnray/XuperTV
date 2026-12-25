package s7;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import ca.g1;
import ca.l1;
import com.live.R;
import com.live.bean.InfoBarBean;
import com.live.view.AccelerationSeekBar;
import com.module.view.net.NetSpeedTextView;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoLinearLayout;
import core.request.result.EpgProgram;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import m9.c0;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q extends AutoFrameLayout implements View.OnClickListener, com.live.view.j.a, View.OnFocusChangeListener, r {
    private final String a;
    private String b;
    private a c;
    private ca.b d;
    private com.live.view.j e;
    private Disposable f;
    public Map<Integer, View> g;

    public interface a {
        void N();

        void a();

        void c0(int i);
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Long, t> {
        b() {
            super(1);
        }

        public final void b(Long l) {
            ((TextView) q.this.g(R.id.mTvTime)).setText(new SimpleDateFormat("HH:mm", Locale.ENGLISH).format(new Date()));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Long) obj);
            return t.a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q(Context context) {
        this(context, null);
        kotlin.jvm.internal.k.f(context, "context");
    }

    @Override // s7.r
    public void e(boolean z) {
    }

    public View g(int i) {
        Map<Integer, View> map = this.g;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.k.f(context, "context");
        this.g = new LinkedHashMap();
        this.a = q.class.getSimpleName();
        this.b = "";
        this.d = new ca.b();
        LayoutInflater.from(context).inflate(R.layout.layout_match_live_infobar_bottom, (ViewGroup) this, true);
        l();
    }

    private final void h() {
        fa.d dVar = fa.d.a;
        NetSpeedTextView netSpeedTextView = (NetSpeedTextView) g(R.id.mTvDownSpeed);
        kotlin.jvm.internal.k.e(netSpeedTextView, "mTvDownSpeed");
        dVar.e(netSpeedTextView);
    }

    private final void i() {
        setChannelName("");
        q(new ArrayList<>(), 0);
        com.live.view.j jVar = this.e;
        if (jVar != null) {
            jVar.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(q qVar) {
        kotlin.jvm.internal.k.f(qVar, "this$0");
        qVar.e = null;
    }

    private final void l() {
        int i = R.id.mBtnRatio;
        ((Button) g(i)).setOnClickListener(this);
        int i2 = R.id.mBtnFeedBack;
        ((Button) g(i2)).setOnClickListener(this);
        ((Button) g(i)).setOnFocusChangeListener(this);
        ((Button) g(i2)).setOnFocusChangeListener(this);
    }

    private final void m() {
        int i = R.id.mTvDownSpeed;
        if (((NetSpeedTextView) g(i)) == null) {
            return;
        }
        fa.d dVar = fa.d.a;
        NetSpeedTextView netSpeedTextView = (NetSpeedTextView) g(i);
        kotlin.jvm.internal.k.e(netSpeedTextView, "mTvDownSpeed");
        dVar.n(netSpeedTextView);
    }

    private final void r(View view, boolean z) {
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(4);
        }
    }

    private final void s() {
        String string = ((TextView) g(R.id.mChannelName)).getText().toString();
        if (wa.b.c(string)) {
            return;
        }
        Context context = getContext();
        kotlin.jvm.internal.k.d(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        androidx.fragment.app.o oVarA4 = ((androidx.appcompat.app.c) context).a4();
        kotlin.jvm.internal.k.e(oVarA4, "context as AppCompatActi…y).supportFragmentManager");
        c0.M0.b("live", string).B9(oVarA4, "FeedbackDialog");
    }

    private final void t() {
        if (this.e != null) {
            this.e = null;
        }
        int iIntValue = ((Number) l1.b.d().f("play_ratio", 0)).intValue();
        com.live.view.j jVarJ = j();
        this.e = jVarJ;
        if (jVarJ != null) {
            jVarJ.e(iIntValue);
        }
        com.live.view.j jVar = this.e;
        if (jVar != null) {
            int i = R.id.mBtnRatio;
            Button button = (Button) g(i);
            int width = ((Button) g(i)).getWidth() / 2;
            com.live.view.j jVar2 = this.e;
            kotlin.jvm.internal.k.c(jVar2);
            int width2 = width - (jVar2.getWidth() / 2);
            int i2 = -((Button) g(i)).getHeight();
            com.live.view.j jVar3 = this.e;
            kotlin.jvm.internal.k.c(jVar3);
            jVar.showAsDropDown(button, width2, i2 - jVar3.getHeight());
        }
    }

    private final void u() {
        Disposable disposable = this.f;
        if (disposable != null) {
            kotlin.jvm.internal.k.c(disposable);
            if (!disposable.isDisposed()) {
                return;
            }
        }
        Observable observableObserveOn = Observable.interval(2L, TimeUnit.SECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread());
        final b bVar = new b();
        this.f = observableObserveOn.subscribe(new Consumer() { // from class: s7.p
            public final void accept(Object obj) {
                q.v(bVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void w() {
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // s7.r
    public void d(InfoBarBean infoBarBean) {
        kotlin.jvm.internal.k.f(infoBarBean, "bean");
        setChannelName(infoBarBean.getName());
        setChannelPost(infoBarBean.getPostUrl());
        q(infoBarBean.getInfoBarEpgs(), infoBarBean.getProcess());
        ((TextView) g(R.id.mQualityText)).setText(infoBarBean.getVideoQuality());
        p();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        a aVar;
        kotlin.jvm.internal.k.f(keyEvent, "event");
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 4 && keyCode != 82) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() != 0 || (aVar = this.c) == null) {
            return true;
        }
        aVar.a();
        return true;
    }

    public void f(int i, String str) {
        kotlin.jvm.internal.k.f(str, "ratio");
        ((TextView) g(R.id.mScaleText)).setText(str);
        l1.b.d().h("play_ratio", Integer.valueOf(i));
        a aVar = this.c;
        if (aVar != null) {
            aVar.c0(g1.a.c(i));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.mBtnRatio;
        if (numValueOf != null && numValueOf.intValue() == i) {
            t();
            return;
        }
        int i2 = R.id.mBtnFeedBack;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            s();
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        a aVar;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.mBtnFeedBack;
        if (numValueOf != null && numValueOf.intValue() == i) {
            TextView textView = (TextView) g(R.id.mTextFeedBack);
            kotlin.jvm.internal.k.e(textView, "mTextFeedBack");
            r(textView, z);
            AutoLinearLayout autoLinearLayout = (AutoLinearLayout) g(R.id.mUserFeedbackLayout);
            kotlin.jvm.internal.k.e(autoLinearLayout, "mUserFeedbackLayout");
            n(autoLinearLayout, z);
        } else {
            int i2 = R.id.mBtnRatio;
            if (numValueOf != null && numValueOf.intValue() == i2) {
                TextView textView2 = (TextView) g(R.id.mTextScreen);
                kotlin.jvm.internal.k.e(textView2, "mTextScreen");
                r(textView2, z);
                AutoLinearLayout autoLinearLayout2 = (AutoLinearLayout) g(R.id.mScreenLayout);
                kotlin.jvm.internal.k.e(autoLinearLayout2, "mScreenLayout");
                n(autoLinearLayout2, z);
            }
        }
        if (!z || (aVar = this.c) == null) {
            return;
        }
        aVar.N();
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return (i == 21 || i == 22) ? o() : super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        kotlin.jvm.internal.k.f(view, "changedView");
        super.onVisibilityChanged(view, i);
        if (kotlin.jvm.internal.k.a(view, this)) {
            if (i == 0) {
                setFocusable(true);
                requestFocus();
                h();
                u();
                return;
            }
            setFocusable(false);
            i();
            m();
            w();
        }
    }

    public final void setOnBottomMenuListener(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.c = aVar;
    }

    private final com.live.view.j j() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.layout_live_subtitle_pop, (ViewGroup) null);
        Context context = getContext();
        kotlin.jvm.internal.k.e(context, "context");
        kotlin.jvm.internal.k.e(viewInflate, "rootView");
        com.live.view.j jVar = new com.live.view.j(context, viewInflate);
        String[] stringArray = getResources().getStringArray(R.array.play_setting_playratio);
        kotlin.jvm.internal.k.e(stringArray, "resources.getStringArray…y.play_setting_playratio)");
        jVar.c(new ArrayList(Arrays.asList(Arrays.copyOf(stringArray, stringArray.length))));
        jVar.d(this);
        jVar.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: s7.o
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                q.k(this.a);
            }
        });
        return jVar;
    }

    private final void n(View view, boolean z) {
        if (z) {
            this.d.c(view, 1.1f);
        } else {
            this.d.f(view, 1.1f);
        }
    }

    private final boolean o() {
        if (getFocusedChild() != null) {
            return false;
        }
        int i = R.id.mBtnRatio;
        ((Button) g(i)).setFocusable(true);
        ((Button) g(i)).requestFocus();
        return true;
    }

    private final void p() {
        String[] stringArray = getResources().getStringArray(R.array.play_setting_playratio);
        kotlin.jvm.internal.k.e(stringArray, "resources.getStringArray…y.play_setting_playratio)");
        ((TextView) g(R.id.mScaleText)).setText(stringArray[((Number) l1.b.d().f("play_ratio", 0)).intValue()]);
    }

    private final void q(ArrayList<EpgProgram> arrayList, int i) {
        if (wa.b.d(arrayList)) {
            AccelerationSeekBar accelerationSeekBar = (AccelerationSeekBar) g(R.id.mSeekBar);
            if (accelerationSeekBar != null) {
                accelerationSeekBar.setProgress(0);
            }
            TextView textView = (TextView) g(R.id.mStartTimeText);
            if (textView != null) {
                textView.setText("00:00");
            }
            TextView textView2 = (TextView) g(R.id.mEndTimeText);
            if (textView2 != null) {
                textView2.setText("23:59");
                return;
            }
            return;
        }
        EpgProgram epgProgram = arrayList.get(0);
        kotlin.jvm.internal.k.e(epgProgram, "infobarEpgs[0]");
        EpgProgram epgProgram2 = epgProgram;
        AccelerationSeekBar accelerationSeekBar2 = (AccelerationSeekBar) g(R.id.mSeekBar);
        if (accelerationSeekBar2 != null) {
            accelerationSeekBar2.setProgress(i);
        }
        TextView textView3 = (TextView) g(R.id.mStartTimeText);
        if (textView3 != null) {
            textView3.setText(epgProgram2.getStart());
        }
        TextView textView4 = (TextView) g(R.id.mEndTimeText);
        if (textView4 != null) {
            textView4.setText(epgProgram2.getStop());
        }
    }

    private final void setChannelName(String str) {
        if (wa.b.f(str)) {
            TextView textView = (TextView) g(R.id.mChannelName);
            if (textView != null) {
                textView.setText(str);
            }
            if (k2.a.a.a().t(str)) {
                ImageView imageView = (ImageView) g(R.id.mImageUHD);
                if (imageView != null) {
                    imageView.setVisibility(0);
                    return;
                }
                return;
            }
            ImageView imageView2 = (ImageView) g(R.id.mImageUHD);
            if (imageView2 != null) {
                imageView2.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView2 = (TextView) g(R.id.mChannelName);
        if (textView2 != null) {
            textView2.setText("");
        }
        ((ImageView) g(R.id.mImageUHD)).setVisibility(8);
    }

    private final void setChannelPost(String str) {
        String str2;
        if (wa.b.f(str) && kotlin.jvm.internal.k.a(str, this.b)) {
            return;
        }
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.b = str2;
        Drawable drawableA = v2.c.a(getContext(), R.drawable.live_channel_default_icon);
        com.bumptech.glide.l lVarU = com.bumptech.glide.c.u(getContext().getApplicationContext());
        kotlin.jvm.internal.k.e(lVarU, "with(context.applicationContext)");
        ((com.bumptech.glide.k) ((com.bumptech.glide.k) ((com.bumptech.glide.k) ((com.bumptech.glide.k) ca.c0.l(lVarU, str, false, 2, null).d0(drawableA)).j(drawableA)).k()).g()).E0((ImageView) g(R.id.mLiveLogo));
    }

    @Override // s7.r
    public void b() {
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        m();
        w();
        super.onDetachedFromWindow();
    }
}
