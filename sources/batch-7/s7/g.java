package s7;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import ca.g1;
import ca.l1;
import ca.p1;
import com.live.R;
import com.live.bean.InfoBarBean;
import com.live.view.AccelerationSeekBar;
import com.module.view.AutoFocusedTextView;
import core.request.result.Channel;
import core.request.result.EpgProgram;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import m9.c0;
import me.jessyan.autosize.utils.AutoSizeUtils;
import p7.s1;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g extends RelativeLayout implements View.OnClickListener, View.OnKeyListener, com.live.view.j.a, com.live.view.g.a, View.OnFocusChangeListener, r, com.live.view.h.a, com.live.view.i.a {
    private final String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private ArrayList<String> g;
    private a h;
    private ca.b i;
    private com.live.view.g j;
    private com.live.view.j k;
    private com.live.view.i l;
    private com.live.view.h m;
    private boolean n;
    private boolean o;
    private s1.b p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f9q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f10r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f11s;

    public interface a {
        void B5();

        void J1(int i, String str);

        void N();

        boolean O1(int i);

        void Q3(int i);

        void S3();

        void W3(int i, String str);

        void c0(int i);

        void l6();

        void p5();

        void w2();
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[yb.b.values().length];
            try {
                iArr[yb.b.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<t> {
        c() {
            super(0);
        }

        public final void b() {
            s1.b bVar = g.this.p;
            if (bVar != null) {
                bVar.sendEmptyMessageDelayed(1, 10000L);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return t.a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g(Context context) {
        this(context, null);
        kotlin.jvm.internal.k.f(context, "context");
    }

    public View n(int i) {
        Map<Integer, View> map = this.f11s;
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
    public g(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.k.f(context, "context");
        this.f11s = new LinkedHashMap();
        this.a = g.class.getSimpleName();
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "HD";
        this.g = new ArrayList<>();
        this.i = new ca.b();
        this.n = true;
        k2.a aVar = k2.a.a;
        this.f9q = !aVar.a().I();
        LayoutInflater.from(context).inflate(R.layout.layout_live_infobar, (ViewGroup) this, true);
        setBackgroundColor(getResources().getColor(R.color.color_e60c0d0f));
        setClipChildren(false);
        z();
        this.n = aVar.a().T();
        this.o = aVar.a().Q() && this.f9q;
        ((TextView) n(R.id.mBtnHD)).setVisibility(this.n ? 0 : 8);
        ((TextView) n(R.id.mBtnPip)).setVisibility(this.o ? 0 : 8);
        ((TextView) n(R.id.mQualityText)).setVisibility(aVar.a().B() ? 0 : 4);
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(g gVar) {
        kotlin.jvm.internal.k.f(gVar, "this$0");
        gVar.P();
    }

    private final boolean D() {
        TextView textView;
        if (this.o) {
            textView = (TextView) n(R.id.mBtnPip);
        } else {
            textView = this.n ? (TextView) n(R.id.mBtnHD) : (TextView) n(R.id.mBtnPre);
        }
        if (textView.isSelected()) {
            return false;
        }
        textView.setSelected(true);
        textView.setFocusable(true);
        textView.requestFocus();
        return true;
    }

    private final void E() {
        int size = this.g.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (kotlin.jvm.internal.k.a(this.f, this.g.get(i))) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            ((TextView) n(R.id.mQualityText)).setText("");
        } else {
            ((TextView) n(R.id.mQualityText)).setText(this.g.get(i));
        }
    }

    private final void G() {
        TextView textView = (TextView) n(R.id.mTvDate);
        if (textView == null) {
            return;
        }
        textView.setText(m2.d.h("yyyy-MM-dd"));
    }

    private final void H(TextView textView, boolean z, int i) {
        if (z) {
            textView.setText(getContext().getString(i));
        } else {
            textView.setText("");
        }
    }

    private final void J() {
        int i = R.id.mBtnPip;
        TextView textView = (TextView) n(i);
        ViewGroup.LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i2 = R.id.mBtnHD;
        TextView textView2 = (TextView) n(i2);
        ViewGroup.LayoutParams layoutParams2 = textView2 != null ? textView2.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        int i3 = R.id.mBtnPre;
        TextView textView3 = (TextView) n(i3);
        ViewGroup.LayoutParams layoutParams3 = textView3 != null ? textView3.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        int i4 = R.id.mBtnRatio;
        TextView textView4 = (TextView) n(i4);
        ViewGroup.LayoutParams layoutParams4 = textView4 != null ? textView4.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        int i5 = R.id.mBtnFav;
        TextView textView5 = (TextView) n(i5);
        ViewGroup.LayoutParams layoutParams5 = textView5 != null ? textView5.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
        if (Build.VERSION.SDK_INT < 28 || TextUtils.isEmpty(m2.n.a.a())) {
            ((TextView) n(R.id.mBtnSwitchPlayer)).setVisibility(0);
            if (!this.n && this.o) {
                this.f10r = true;
                K(marginLayoutParams, 56.0f);
            }
        } else {
            ((TextView) n(R.id.mBtnSwitchPlayer)).setVisibility(8);
            K(marginLayoutParams5, 56.0f);
            K(marginLayoutParams4, 56.0f);
            K(marginLayoutParams3, 56.0f);
            if (this.n) {
                K(marginLayoutParams2, 56.0f);
                if (this.o) {
                    this.f10r = true;
                    K(marginLayoutParams, 56.0f);
                }
            } else if (this.o) {
                this.f10r = true;
                K(marginLayoutParams, 113.0f);
            }
        }
        TextView textView6 = (TextView) n(i);
        if (textView6 != null) {
            textView6.setLayoutParams(marginLayoutParams);
        }
        TextView textView7 = (TextView) n(i2);
        if (textView7 != null) {
            textView7.setLayoutParams(marginLayoutParams2);
        }
        TextView textView8 = (TextView) n(i3);
        if (textView8 != null) {
            textView8.setLayoutParams(marginLayoutParams3);
        }
        TextView textView9 = (TextView) n(i4);
        if (textView9 != null) {
            textView9.setLayoutParams(marginLayoutParams4);
        }
        TextView textView10 = (TextView) n(i5);
        if (textView10 == null) {
            return;
        }
        textView10.setLayoutParams(marginLayoutParams5);
    }

    private final void K(ViewGroup.MarginLayoutParams marginLayoutParams, float f) {
        Integer numValueOf = marginLayoutParams != null ? Integer.valueOf(marginLayoutParams.rightMargin) : null;
        if (numValueOf != null) {
            marginLayoutParams.rightMargin = numValueOf.intValue() - AutoSizeUtils.dp2px(getContext(), f);
        }
    }

    private final void L() {
        String string = ((TextView) n(R.id.mChannelName)).getText().toString();
        if (wa.b.c(string)) {
            return;
        }
        Context context = getContext();
        kotlin.jvm.internal.k.d(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        androidx.fragment.app.o oVarA4 = ((androidx.appcompat.app.c) context).a4();
        kotlin.jvm.internal.k.e(oVarA4, "context as AppCompatActi…y).supportFragmentManager");
        c0.M0.b("live", string).B9(oVarA4, "FeedbackDialog");
    }

    private final void M() {
        int i;
        String string = me.l.f0(((TextView) n(R.id.mTextChannelIndex)).getText().toString()).toString();
        if (string == null || string.length() == 0) {
            i = 1;
        } else {
            try {
                i = Integer.parseInt(string);
            } catch (NumberFormatException e) {
                e.printStackTrace();
                i = 1;
            }
        }
        int i2 = i - 1;
        a aVar = this.h;
        if (kotlin.jvm.internal.k.a(aVar != null ? Boolean.valueOf(aVar.O1(i2)) : null, Boolean.TRUE)) {
            ((TextView) n(R.id.mBtnLock)).setSelected(true);
        }
    }

    private final void N() {
        if (this.m != null) {
            this.m = null;
        }
        com.live.view.h hVarS = s();
        this.m = hVarS;
        if (hVarS != null) {
            hVarS.e(0);
        }
        com.live.view.h hVar = this.m;
        if (hVar != null) {
            int i = R.id.mBtnPip;
            TextView textView = (TextView) n(i);
            int width = ((TextView) n(i)).getWidth() / 2;
            com.live.view.h hVar2 = this.m;
            kotlin.jvm.internal.k.c(hVar2);
            int width2 = width - (hVar2.getWidth() / 2);
            int i2 = -((TextView) n(i)).getHeight();
            com.live.view.h hVar3 = this.m;
            kotlin.jvm.internal.k.c(hVar3);
            hVar.showAsDropDown(textView, width2, i2 - hVar3.getHeight());
        }
    }

    private final void O() {
        String channelCode;
        if (this.l != null) {
            this.l = null;
        }
        this.l = u();
        gc.b bVar = gc.b.a;
        Channel channelV = g7.f.a.v();
        if (channelV == null || (channelCode = channelV.getChannelCode()) == null) {
            channelCode = "";
        }
        int i = b.a[bVar.a(channelCode).ordinal()] != 1 ? 0 : 1;
        com.live.view.i iVar = this.l;
        if (iVar != null) {
            iVar.e(i);
        }
        com.live.view.i iVar2 = this.l;
        if (iVar2 != null) {
            int i2 = R.id.mBtnSwitchPlayer;
            TextView textView = (TextView) n(i2);
            int width = ((TextView) n(i2)).getWidth() / 2;
            com.live.view.i iVar3 = this.l;
            kotlin.jvm.internal.k.c(iVar3);
            int width2 = width - (iVar3.getWidth() / 2);
            int i3 = -((TextView) n(i2)).getHeight();
            com.live.view.i iVar4 = this.l;
            kotlin.jvm.internal.k.c(iVar4);
            iVar2.showAsDropDown(textView, width2, i3 - iVar4.getHeight());
        }
    }

    private final void P() {
        ia.l.a aVar = ia.l.P0;
        ia.l.c cVar = ia.l.c.j;
        if (aVar.b(cVar)) {
            return;
        }
        s1.b bVar = this.p;
        if (bVar != null) {
            bVar.removeMessages(1);
        }
        final ia.l lVar = new ia.l();
        TextView textView = (TextView) n(R.id.mBtnPip);
        kotlin.jvm.internal.k.e(textView, "mBtnPip");
        lVar.ba(textView);
        lVar.Z9(ia.l.b.c);
        lVar.X9(R.layout.layout_guide_live_pip);
        lVar.Y9(-AutoSizeUtils.dp2px(getContext(), 25.0f), AutoSizeUtils.dp2px(getContext(), 20.0f));
        lVar.aa(new c());
        s1.b bVar2 = this.p;
        if (bVar2 != null) {
            bVar2.postDelayed(new Runnable() { // from class: s7.f
                @Override // java.lang.Runnable
                public final void run() {
                    g.Q(lVar, this);
                }
            }, 100L);
        }
        aVar.d(cVar, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(ia.l lVar, g gVar) {
        kotlin.jvm.internal.k.f(lVar, "$guideDialog");
        kotlin.jvm.internal.k.f(gVar, "this$0");
        Context context = gVar.getContext();
        kotlin.jvm.internal.k.d(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        androidx.fragment.app.o oVarA4 = ((androidx.fragment.app.e) context).a4();
        kotlin.jvm.internal.k.e(oVarA4, "context as FragmentActiv…y).supportFragmentManager");
        lVar.B9(oVarA4, "PipGuideDialog");
    }

    private final void R() {
        if (this.j != null) {
            this.j = null;
        }
        com.live.view.g gVarQ = q();
        this.j = gVarQ;
        if (gVarQ != null) {
            gVarQ.c(this.g);
        }
        int size = this.g.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            if (this.f.equals(this.g.get(i2))) {
                i = i2;
                break;
            }
        }
        com.live.view.g gVar = this.j;
        if (gVar != null) {
            gVar.e(i);
        }
        com.live.view.g gVar2 = this.j;
        if (gVar2 != null) {
            int i3 = R.id.mBtnHD;
            TextView textView = (TextView) n(i3);
            int width = ((TextView) n(i3)).getWidth() / 2;
            com.live.view.g gVar3 = this.j;
            kotlin.jvm.internal.k.c(gVar3);
            int width2 = width - (gVar3.getWidth() / 2);
            int i4 = -((TextView) n(i3)).getHeight();
            com.live.view.g gVar4 = this.j;
            kotlin.jvm.internal.k.c(gVar4);
            gVar2.showAsDropDown(textView, width2, i4 - gVar4.getHeight());
        }
    }

    private final void S() {
        if (this.k != null) {
            this.k = null;
        }
        int iIntValue = ((Number) l1.b.d().f("play_ratio", 0)).intValue();
        com.live.view.j jVarW = w();
        this.k = jVarW;
        if (jVarW != null) {
            jVarW.e(iIntValue);
        }
        com.live.view.j jVar = this.k;
        if (jVar != null) {
            int i = R.id.mBtnRatio;
            TextView textView = (TextView) n(i);
            int width = ((TextView) n(i)).getWidth() / 2;
            com.live.view.j jVar2 = this.k;
            kotlin.jvm.internal.k.c(jVar2);
            int width2 = width - (jVar2.getWidth() / 2);
            int i2 = -((TextView) n(i)).getHeight();
            com.live.view.j jVar3 = this.k;
            kotlin.jvm.internal.k.c(jVar3);
            jVar.showAsDropDown(textView, width2, i2 - jVar3.getHeight());
        }
    }

    private final String getNextPlayStr() {
        if (wa.b.c(this.d)) {
            String string = getContext().getString(R.string.next_play);
            kotlin.jvm.internal.k.e(string, "context.getString(R.string.next_play)");
            this.d = string;
        }
        return this.d;
    }

    private final String getNowPlayStr() {
        if (wa.b.c(this.c)) {
            String string = getContext().getString(R.string.now_play);
            kotlin.jvm.internal.k.e(string, "context.getString(R.string.now_play)");
            this.c = string;
        }
        return this.c;
    }

    private final void p() {
        setChannelIndex("0");
        setChannelName("");
        setFavStatus(false);
        setLockStatus(false);
        I(new ArrayList<>(), 0);
        com.live.view.g gVar = this.j;
        if (gVar != null) {
            gVar.dismiss();
        }
        com.live.view.j jVar = this.k;
        if (jVar != null) {
            jVar.dismiss();
        }
        com.live.view.h hVar = this.m;
        if (hVar != null) {
            hVar.dismiss();
        }
        com.live.view.i iVar = this.l;
        if (iVar != null) {
            iVar.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(g gVar) {
        kotlin.jvm.internal.k.f(gVar, "this$0");
        gVar.j = null;
    }

    private final void setChannelIndex(String str) {
        TextView textView = (TextView) n(R.id.mTextChannelIndex);
        if (textView == null) {
            return;
        }
        String string = "";
        if (!kotlin.jvm.internal.k.a(str, "0") && !kotlin.jvm.internal.k.a(str, "")) {
            string = str.toString();
        }
        textView.setText(string);
    }

    private final void setChannelPip(String str) {
        k2.a aVar = k2.a.a;
        this.f9q = (aVar.a().I() && kotlin.jvm.internal.k.a(str, "av1")) ? false : true;
        this.o = aVar.a().Q() && this.f9q;
        int i = R.id.mBtnPip;
        ((TextView) n(i)).setVisibility(this.o ? 0 : 8);
        if (!this.f10r && this.o) {
            TextView textView = (TextView) n(i);
            ViewGroup.LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (Build.VERSION.SDK_INT >= 28 && !TextUtils.isEmpty(m2.n.a.a())) {
                this.f10r = true;
                if (this.n) {
                    K(marginLayoutParams, 56.0f);
                } else {
                    K(marginLayoutParams, 113.0f);
                }
            } else if (!this.n) {
                this.f10r = true;
                K(marginLayoutParams, 56.0f);
            }
            TextView textView2 = (TextView) n(i);
            if (textView2 != null) {
                textView2.setLayoutParams(marginLayoutParams);
            }
        }
        if (this.o) {
            if (this.n) {
                ((TextView) n(R.id.mBtnHD)).setFocusable(true);
            } else {
                ((TextView) n(R.id.mBtnPre)).setFocusable(true);
            }
        }
    }

    private final void setFavStatus(boolean z) {
        ImageView imageView = (ImageView) n(R.id.mInfoFav);
        if (imageView != null) {
            imageView.setImageResource(z ? R.drawable.ic_channel_fav : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(g gVar) {
        kotlin.jvm.internal.k.f(gVar, "this$0");
        gVar.m = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(g gVar) {
        kotlin.jvm.internal.k.f(gVar, "this$0");
        gVar.l = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(g gVar) {
        kotlin.jvm.internal.k.f(gVar, "this$0");
        gVar.k = null;
    }

    private final void z() {
        int i = R.id.mMenuInfo;
        ((TextView) n(i)).setOnClickListener(this);
        int i2 = R.id.mBtnHD;
        ((TextView) n(i2)).setOnClickListener(this);
        int i3 = R.id.mBtnPre;
        ((TextView) n(i3)).setOnClickListener(this);
        int i4 = R.id.mBtnRatio;
        ((TextView) n(i4)).setOnClickListener(this);
        int i5 = R.id.mBtnFav;
        ((TextView) n(i5)).setOnClickListener(this);
        int i6 = R.id.mBtnSwitchPlayer;
        ((TextView) n(i6)).setOnClickListener(this);
        int i7 = R.id.mBtnLock;
        ((TextView) n(i7)).setOnClickListener(this);
        int i8 = R.id.mBtnFeedBack;
        ((TextView) n(i8)).setOnClickListener(this);
        int i9 = R.id.mBtnPip;
        ((TextView) n(i9)).setOnClickListener(this);
        ((TextView) n(i)).setOnKeyListener(this);
        ((TextView) n(i2)).setOnKeyListener(this);
        ((TextView) n(i3)).setOnKeyListener(this);
        ((TextView) n(i4)).setOnKeyListener(this);
        ((TextView) n(i5)).setOnKeyListener(this);
        ((TextView) n(i6)).setOnKeyListener(this);
        ((TextView) n(i7)).setOnKeyListener(this);
        ((TextView) n(i8)).setOnKeyListener(this);
        ((TextView) n(i9)).setOnKeyListener(this);
        ((TextView) n(i2)).setOnFocusChangeListener(this);
        ((TextView) n(i3)).setOnFocusChangeListener(this);
        ((TextView) n(i4)).setOnFocusChangeListener(this);
        ((TextView) n(i5)).setOnFocusChangeListener(this);
        ((TextView) n(i6)).setOnFocusChangeListener(this);
        ((TextView) n(i7)).setOnFocusChangeListener(this);
        ((TextView) n(i8)).setOnFocusChangeListener(this);
        ((TextView) n(i9)).setOnFocusChangeListener(this);
    }

    public final void B() {
        int i = R.id.mBtnLock;
        ((TextView) n(i)).setSelected(false);
        ((TextView) n(i)).setFocusable(true);
        ((TextView) n(i)).requestFocus();
    }

    public final void I(ArrayList<EpgProgram> arrayList, int i) {
        kotlin.jvm.internal.k.f(arrayList, "infobarEpgs");
        if (wa.b.d(arrayList)) {
            AutoFocusedTextView autoFocusedTextView = (AutoFocusedTextView) n(R.id.mNowPlayInfo);
            if (autoFocusedTextView != null) {
                autoFocusedTextView.setText(getNowPlayStr());
            }
            AutoFocusedTextView autoFocusedTextView2 = (AutoFocusedTextView) n(R.id.mNextPlayInfo);
            if (autoFocusedTextView2 != null) {
                autoFocusedTextView2.setText(getNextPlayStr());
            }
            AccelerationSeekBar accelerationSeekBar = (AccelerationSeekBar) n(R.id.mSeekBar);
            if (accelerationSeekBar != null) {
                accelerationSeekBar.setProgress(0);
            }
            TextView textView = (TextView) n(R.id.mTimeRanger);
            if (textView == null) {
                return;
            }
            textView.setText("00:00-23:59");
            return;
        }
        EpgProgram epgProgram = arrayList.get(0);
        kotlin.jvm.internal.k.e(epgProgram, "infobarEpgs[0]");
        EpgProgram epgProgram2 = epgProgram;
        AutoFocusedTextView autoFocusedTextView3 = (AutoFocusedTextView) n(R.id.mNowPlayInfo);
        if (autoFocusedTextView3 != null) {
            autoFocusedTextView3.setText(getNowPlayStr() + epgProgram2.getProgramName() + '(' + epgProgram2.getStart() + '-' + epgProgram2.getStop() + ')');
        }
        AccelerationSeekBar accelerationSeekBar2 = (AccelerationSeekBar) n(R.id.mSeekBar);
        if (accelerationSeekBar2 != null) {
            accelerationSeekBar2.setProgress(i);
        }
        TextView textView2 = (TextView) n(R.id.mTimeRanger);
        if (textView2 != null) {
            textView2.setText(epgProgram2.getStart() + '-' + epgProgram2.getStop());
        }
        if (arrayList.size() < 2) {
            AutoFocusedTextView autoFocusedTextView4 = (AutoFocusedTextView) n(R.id.mNextPlayInfo);
            if (autoFocusedTextView4 == null) {
                return;
            }
            autoFocusedTextView4.setText(getNextPlayStr());
            return;
        }
        EpgProgram epgProgram3 = arrayList.get(1);
        kotlin.jvm.internal.k.e(epgProgram3, "infobarEpgs[1]");
        EpgProgram epgProgram4 = epgProgram3;
        AutoFocusedTextView autoFocusedTextView5 = (AutoFocusedTextView) n(R.id.mNextPlayInfo);
        if (autoFocusedTextView5 == null) {
            return;
        }
        autoFocusedTextView5.setText(getNextPlayStr() + epgProgram4.getProgramName() + '(' + epgProgram4.getStart() + '-' + epgProgram4.getStop() + ')');
    }

    public void a(int i, String str) {
        kotlin.jvm.internal.k.f(str, "operate");
        a aVar = this.h;
        if (aVar != null) {
            aVar.J1(i, str);
        }
    }

    public void c(int i) {
        a aVar = this.h;
        if (aVar != null) {
            aVar.Q3(i);
        }
    }

    @Override // s7.r
    public void d(InfoBarBean infoBarBean) {
        kotlin.jvm.internal.k.f(infoBarBean, "bean");
        G();
        setChannelIndex(infoBarBean.getIndex());
        setChannelName(infoBarBean.getName());
        setChannelPost(infoBarBean.getPostUrl());
        setFavStatus(infoBarBean.getFaved());
        setLockStatus(infoBarBean.getLocked());
        I(infoBarBean.getInfoBarEpgs(), infoBarBean.getProcess());
        this.g.clear();
        this.g.addAll(infoBarBean.getDefinitions());
        this.f = infoBarBean.getVideoQuality();
        E();
        F();
        setChannelPip(infoBarBean.getSupportVideoType());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        kotlin.jvm.internal.k.f(canvas, "canvas");
        super.dispatchDraw(canvas);
    }

    public void f(int i, String str) {
        kotlin.jvm.internal.k.f(str, "ratio");
        ((TextView) n(R.id.mScaleText)).setText(str);
        l1.b.d().h("play_ratio", Integer.valueOf(i));
        a aVar = this.h;
        if (aVar != null) {
            aVar.c0(g1.a.c(i));
        }
    }

    public void g(int i) {
        String str = this.g.get(i);
        kotlin.jvm.internal.k.e(str, "mQuality[pos]");
        this.f = str;
        ((TextView) n(R.id.mQualityText)).setText(this.f);
        a aVar = this.h;
        if (aVar != null) {
            aVar.W3(i, this.f);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        a aVar2;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.mMenuInfo;
        if (numValueOf != null && numValueOf.intValue() == i) {
            a aVar3 = this.h;
            if (aVar3 != null) {
                aVar3.l6();
                return;
            }
            return;
        }
        int i2 = R.id.mBtnHD;
        if (numValueOf != null && numValueOf.intValue() == i2) {
            R();
            return;
        }
        int i3 = R.id.mBtnPre;
        if (numValueOf != null && numValueOf.intValue() == i3) {
            a aVar4 = this.h;
            if (aVar4 != null) {
                aVar4.S3();
                return;
            }
            return;
        }
        int i4 = R.id.mBtnRatio;
        if (numValueOf != null && numValueOf.intValue() == i4) {
            S();
            return;
        }
        int i5 = R.id.mBtnFav;
        if (numValueOf != null && numValueOf.intValue() == i5) {
            if (ca.j.a.a() || (aVar2 = this.h) == null) {
                return;
            }
            aVar2.p5();
            return;
        }
        int i6 = R.id.mBtnSwitchPlayer;
        if (numValueOf != null && numValueOf.intValue() == i6) {
            O();
            return;
        }
        int i7 = R.id.mBtnLock;
        if (numValueOf != null && numValueOf.intValue() == i7) {
            M();
            p1.a.r(this.b);
            return;
        }
        int i8 = R.id.mBtnFeedBack;
        if (numValueOf != null && numValueOf.intValue() == i8) {
            L();
            return;
        }
        int i9 = R.id.mBtnPip;
        if (numValueOf != null && numValueOf.intValue() == i9) {
            if (!k9.a.a.c() && (aVar = this.h) != null) {
                aVar.J1(0, "On");
            }
            N();
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        a aVar;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i = R.id.mBtnFeedBack;
        if (numValueOf != null && numValueOf.intValue() == i) {
            TextView textView = (TextView) n(i);
            kotlin.jvm.internal.k.e(textView, "mBtnFeedBack");
            H(textView, z, R.string.info_feedback);
            TextView textView2 = (TextView) n(i);
            kotlin.jvm.internal.k.e(textView2, "mBtnFeedBack");
            C(textView2, z);
        } else {
            int i2 = R.id.mBtnHD;
            if (numValueOf != null && numValueOf.intValue() == i2) {
                TextView textView3 = (TextView) n(i2);
                kotlin.jvm.internal.k.e(textView3, "mBtnHD");
                H(textView3, z, R.string.btn_hd);
                TextView textView4 = (TextView) n(i2);
                kotlin.jvm.internal.k.e(textView4, "mBtnHD");
                C(textView4, z);
            } else {
                int i3 = R.id.mBtnPre;
                if (numValueOf != null && numValueOf.intValue() == i3) {
                    TextView textView5 = (TextView) n(i3);
                    kotlin.jvm.internal.k.e(textView5, "mBtnPre");
                    H(textView5, z, R.string.btn_pre);
                    TextView textView6 = (TextView) n(i3);
                    kotlin.jvm.internal.k.e(textView6, "mBtnPre");
                    C(textView6, z);
                } else {
                    int i4 = R.id.mBtnRatio;
                    if (numValueOf != null && numValueOf.intValue() == i4) {
                        TextView textView7 = (TextView) n(i4);
                        kotlin.jvm.internal.k.e(textView7, "mBtnRatio");
                        H(textView7, z, R.string.btn_screen);
                        TextView textView8 = (TextView) n(i4);
                        kotlin.jvm.internal.k.e(textView8, "mBtnRatio");
                        C(textView8, z);
                    } else {
                        int i5 = R.id.mBtnFav;
                        if (numValueOf != null && numValueOf.intValue() == i5) {
                            TextView textView9 = (TextView) n(i5);
                            kotlin.jvm.internal.k.e(textView9, "mBtnFav");
                            H(textView9, z, R.string.btn_fav);
                            TextView textView10 = (TextView) n(i5);
                            kotlin.jvm.internal.k.e(textView10, "mBtnFav");
                            C(textView10, z);
                        } else {
                            int i6 = R.id.mBtnSwitchPlayer;
                            if (numValueOf != null && numValueOf.intValue() == i6) {
                                TextView textView11 = (TextView) n(i6);
                                kotlin.jvm.internal.k.e(textView11, "mBtnSwitchPlayer");
                                H(textView11, z, R.string.vod_menu_player);
                                TextView textView12 = (TextView) n(i6);
                                kotlin.jvm.internal.k.e(textView12, "mBtnSwitchPlayer");
                                C(textView12, z);
                            } else {
                                int i7 = R.id.mBtnLock;
                                if (numValueOf != null && numValueOf.intValue() == i7) {
                                    TextView textView13 = (TextView) n(i7);
                                    kotlin.jvm.internal.k.e(textView13, "mBtnLock");
                                    H(textView13, z, R.string.btn_lock);
                                    TextView textView14 = (TextView) n(i7);
                                    kotlin.jvm.internal.k.e(textView14, "mBtnLock");
                                    C(textView14, z);
                                } else {
                                    int i8 = R.id.mBtnPip;
                                    if (numValueOf != null && numValueOf.intValue() == i8) {
                                        TextView textView15 = (TextView) n(i8);
                                        kotlin.jvm.internal.k.e(textView15, "mBtnPip");
                                        H(textView15, z, R.string.btn_pip);
                                        TextView textView16 = (TextView) n(i8);
                                        kotlin.jvm.internal.k.e(textView16, "mBtnPip");
                                        C(textView16, z);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!z || (aVar = this.h) == null) {
            return;
        }
        aVar.N();
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(view, "v");
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (i == 19) {
            if (keyEvent.getAction() != 0) {
                return false;
            }
            a aVar = this.h;
            if (aVar != null) {
                aVar.w2();
            }
            return true;
        }
        if (i == 20) {
            if (keyEvent.getAction() != 0) {
                return false;
            }
            a aVar2 = this.h;
            if (aVar2 != null) {
                aVar2.B5();
            }
            return true;
        }
        if (i != 21 || keyEvent.getAction() != 0) {
            if (i != 22 || keyEvent.getAction() != 0) {
                return false;
            }
            if (((TextView) n(R.id.mBtnPip)).hasFocus() && ((TextView) n(R.id.mBtnHD)).getVisibility() == 8) {
                ((TextView) n(R.id.mBtnPre)).requestFocus();
                return true;
            }
            if (!((TextView) n(R.id.mBtnFav)).hasFocus() || ((TextView) n(R.id.mBtnSwitchPlayer)).getVisibility() != 8) {
                return false;
            }
            ((TextView) n(R.id.mBtnLock)).requestFocus();
            return true;
        }
        if (((TextView) n(R.id.mBtnPre)).hasFocus()) {
            int i2 = R.id.mBtnHD;
            if (((TextView) n(i2)).getVisibility() == 0) {
                ((TextView) n(i2)).requestFocus();
            } else {
                int i3 = R.id.mBtnPip;
                if (((TextView) n(i3)).getVisibility() == 0) {
                    ((TextView) n(i3)).requestFocus();
                }
            }
            return true;
        }
        if (((TextView) n(R.id.mBtnHD)).hasFocus() && ((TextView) n(R.id.mBtnPip)).getVisibility() == 8) {
            return true;
        }
        if (!((TextView) n(R.id.mBtnLock)).hasFocus() || ((TextView) n(R.id.mBtnSwitchPlayer)).getVisibility() != 8) {
            return false;
        }
        ((TextView) n(R.id.mBtnFav)).requestFocus();
        return true;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        TextView textView;
        kotlin.jvm.internal.k.f(view, "changedView");
        super.onVisibilityChanged(view, i);
        if (kotlin.jvm.internal.k.a(view, this)) {
            if (i != 8) {
                ((TextView) n(R.id.mMenuInfo)).requestFocus();
                if (this.o) {
                    ((TextView) n(R.id.mBtnPip)).post(new Runnable() { // from class: s7.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            g.A(this.a);
                        }
                    });
                    return;
                }
                return;
            }
            if (this.o) {
                textView = (TextView) n(R.id.mBtnPip);
            } else {
                textView = this.n ? (TextView) n(R.id.mBtnHD) : (TextView) n(R.id.mBtnPre);
            }
            if (textView != null) {
                textView.setSelected(false);
                textView.setFocusable(false);
            }
            p();
        }
    }

    public final void setLiveHandle(s1.b bVar) {
        kotlin.jvm.internal.k.f(bVar, "liveHandler");
        this.p = bVar;
    }

    public final void setLockStatus(boolean z) {
        ImageView imageView = (ImageView) n(R.id.mInfoLock);
        if (imageView != null) {
            imageView.setImageResource(z ? R.drawable.ic_channel_lock : 0);
        }
        ((TextView) n(R.id.mBtnLock)).setSelected(false);
    }

    public final void setOnBottomMenuListener(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "listener");
        this.h = aVar;
    }

    public final void setupBottomMenuIcon(ArrayList<Drawable> arrayList) {
        kotlin.jvm.internal.k.f(arrayList, "menuIcons");
        ((TextView) n(R.id.mMenuInfo)).setCompoundDrawables(arrayList.get(0), null, null, null);
        ((TextView) n(R.id.mTvFuncSelect)).setCompoundDrawables(arrayList.get(1), null, null, null);
        ((TextView) n(R.id.mBtnPip)).setCompoundDrawables(null, arrayList.get(2), null, null);
        ((TextView) n(R.id.mBtnHD)).setCompoundDrawables(null, arrayList.get(3), null, null);
        ((TextView) n(R.id.mBtnPre)).setCompoundDrawables(null, arrayList.get(4), null, null);
        ((TextView) n(R.id.mBtnRatio)).setCompoundDrawables(null, arrayList.get(5), null, null);
        ((TextView) n(R.id.mBtnFav)).setCompoundDrawables(null, arrayList.get(6), null, null);
        ((TextView) n(R.id.mBtnSwitchPlayer)).setCompoundDrawables(null, arrayList.get(7), null, null);
        ((TextView) n(R.id.mBtnLock)).setCompoundDrawables(null, arrayList.get(8), null, null);
        ((TextView) n(R.id.mBtnFeedBack)).setCompoundDrawables(null, arrayList.get(9), null, null);
    }

    public boolean y(int i, KeyEvent keyEvent) {
        kotlin.jvm.internal.k.f(keyEvent, "event");
        if (i == 21 || i == 22) {
            return D();
        }
        return false;
    }

    private final void C(View view, boolean z) {
        if (z) {
            this.i.c(view, 1.1f);
        } else {
            this.i.f(view, 1.1f);
        }
    }

    private final void F() {
        String[] stringArray = getResources().getStringArray(R.array.play_setting_playratio);
        kotlin.jvm.internal.k.e(stringArray, "resources.getStringArray…y.play_setting_playratio)");
        ((TextView) n(R.id.mScaleText)).setText(stringArray[((Number) l1.b.d().f("play_ratio", 0)).intValue()]);
    }

    private final com.live.view.g q() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.layout_pop_pip, (ViewGroup) null);
        Context context = getContext();
        kotlin.jvm.internal.k.e(context, "context");
        kotlin.jvm.internal.k.e(viewInflate, "rootView");
        com.live.view.g gVar = new com.live.view.g(context, viewInflate);
        String[] stringArray = getResources().getStringArray(R.array.play_setting_hd);
        kotlin.jvm.internal.k.e(stringArray, "resources.getStringArray(R.array.play_setting_hd)");
        gVar.c(new ArrayList(Arrays.asList(Arrays.copyOf(stringArray, stringArray.length))));
        gVar.d(this);
        gVar.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: s7.e
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                g.r(this.a);
            }
        });
        return gVar;
    }

    private final com.live.view.h s() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.layout_pop_pip, (ViewGroup) null);
        Context context = getContext();
        kotlin.jvm.internal.k.e(context, "context");
        kotlin.jvm.internal.k.e(viewInflate, "rootView");
        com.live.view.h hVar = new com.live.view.h(context, viewInflate);
        String[] stringArray = getResources().getStringArray(R.array.play_setting_pip);
        kotlin.jvm.internal.k.e(stringArray, "resources.getStringArray(R.array.play_setting_pip)");
        hVar.c(new ArrayList(ud.j.h(Arrays.copyOf(stringArray, stringArray.length))));
        hVar.d(this);
        hVar.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: s7.a
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                g.t(this.a);
            }
        });
        return hVar;
    }

    private final void setChannelName(String str) {
        if (wa.b.f(str)) {
            TextView textView = (TextView) n(R.id.mChannelName);
            if (textView != null) {
                textView.setText(str);
            }
            kotlin.jvm.internal.k.c(str);
            this.b = str;
            if (k2.a.a.a().t(str)) {
                ImageView imageView = (ImageView) n(R.id.mImageUHD);
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.ic_uhd);
                    return;
                }
                return;
            }
            ImageView imageView2 = (ImageView) n(R.id.mImageUHD);
            if (imageView2 != null) {
                imageView2.setImageResource(0);
                return;
            }
            return;
        }
        TextView textView2 = (TextView) n(R.id.mChannelName);
        if (textView2 != null) {
            textView2.setText("");
        }
    }

    private final void setChannelPost(String str) {
        String str2;
        if (wa.b.f(str) && kotlin.jvm.internal.k.a(str, this.e)) {
            return;
        }
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.e = str2;
        Drawable drawableA = v2.c.a(getContext(), R.drawable.live_channel_default_icon);
        com.bumptech.glide.l lVarU = com.bumptech.glide.c.u(getContext().getApplicationContext());
        kotlin.jvm.internal.k.e(lVarU, "with(context.applicationContext)");
        ((com.bumptech.glide.k) ((com.bumptech.glide.k) ((com.bumptech.glide.k) ((com.bumptech.glide.k) ca.c0.l(lVarU, str, false, 2, null).d0(drawableA)).j(drawableA)).k()).g()).E0((ImageView) n(R.id.mLiveLogo));
    }

    private final com.live.view.i u() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.layout_switch_player_pip, (ViewGroup) null);
        Context context = getContext();
        kotlin.jvm.internal.k.e(context, "context");
        kotlin.jvm.internal.k.e(viewInflate, "rootView");
        com.live.view.i iVar = new com.live.view.i(context, viewInflate);
        String[] stringArray = getResources().getStringArray(R.array.play_setting_player_switch);
        kotlin.jvm.internal.k.e(stringArray, "resources.getStringArray…ay_setting_player_switch)");
        iVar.c(new ArrayList(ud.j.h(Arrays.copyOf(stringArray, stringArray.length))));
        iVar.d(this);
        iVar.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: s7.d
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                g.v(this.a);
            }
        });
        return iVar;
    }

    private final com.live.view.j w() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.layout_live_subtitle_pop, (ViewGroup) null);
        Context context = getContext();
        kotlin.jvm.internal.k.e(context, "context");
        kotlin.jvm.internal.k.e(viewInflate, "rootView");
        com.live.view.j jVar = new com.live.view.j(context, viewInflate);
        String[] stringArray = getResources().getStringArray(R.array.play_setting_playratio);
        kotlin.jvm.internal.k.e(stringArray, "resources.getStringArray…y.play_setting_playratio)");
        jVar.c(new ArrayList(Arrays.asList(Arrays.copyOf(stringArray, stringArray.length))));
        jVar.d(this);
        jVar.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: s7.b
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                g.x(this.a);
            }
        });
        return jVar;
    }

    @Override // s7.r
    public void b() {
        p();
    }

    @Override // s7.r
    public void e(boolean z) {
        setFavStatus(z);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }
}
