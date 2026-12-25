package ja;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.advertlib.bean.AdInfo;
import com.advertlib.bean.AdInfoWrapper;
import com.module.R;
import com.zhy.autolayout.AutoFrameLayout;
import eb.e0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import o0.o;
import o0.s;
import td.t;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.widget.IjkVideoView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g extends AutoFrameLayout {
    public static final a k = new a(null);
    private final AdInfoWrapper a;
    private long b;
    private long c;
    private Handler d;
    private ja.a e;
    private boolean f;
    private IjkVideoView g;
    private boolean h;
    private Runnable i;
    public Map<Integer, View> j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    static final class b extends l implements ee.l<Boolean, t> {
        b() {
            super(1);
        }

        public final void b(boolean z) {
            if (z) {
                g.this.r();
                return;
            }
            ja.a aVar = g.this.e;
            if (aVar != null) {
                aVar.a();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b(((Boolean) obj).booleanValue());
            return t.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, AdInfoWrapper adInfoWrapper, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        k.f(context, "context");
        k.f(adInfoWrapper, "mAdInfoWrapper");
        this.j = new LinkedHashMap();
        this.a = adInfoWrapper;
        this.b = 5L;
        this.d = new Handler();
        this.i = new Runnable() { // from class: ja.b
            @Override // java.lang.Runnable
            public final void run() {
                g.o(this.a);
            }
        };
        LayoutInflater.from(context).inflate(R.layout.layout_before_ad, (ViewGroup) this, true);
        AdInfo adInfo = adInfoWrapper.getAdInfo();
        this.f = k.a(adInfo != null ? adInfo.getMedia_type() : null, "video");
    }

    public View j(int i) {
        Map<Integer, View> map = this.j;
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

    private final void A() {
        ((TextView) j(R.id.mTvCountDown)).setText(getResources().getString(R.string.ads_skip, Long.valueOf(this.b)));
    }

    private final void l() {
        AutoFrameLayout.a aVar = new AutoFrameLayout.a(-2, bd.b.g(58));
        ((FrameLayout.LayoutParams) aVar).gravity = 53;
        AutoFrameLayout.a aVar2 = new AutoFrameLayout.a(-2, bd.b.g(58));
        ((FrameLayout.LayoutParams) aVar2).gravity = 83;
        if (this.h) {
            if (k2.a.a.a().H()) {
                int i = R.id.mTvCountDown;
                ((TextView) j(i)).setFocusable(true);
                ((TextView) j(i)).requestFocus();
            }
            ((FrameLayout.LayoutParams) aVar).topMargin = bd.b.g(60);
            ((FrameLayout.LayoutParams) aVar).rightMargin = bd.b.j(80);
            ((FrameLayout.LayoutParams) aVar2).bottomMargin = bd.b.g(80);
            ((FrameLayout.LayoutParams) aVar2).leftMargin = bd.b.j(80);
        } else {
            ((FrameLayout.LayoutParams) aVar).topMargin = bd.b.g(10);
            ((FrameLayout.LayoutParams) aVar).rightMargin = bd.b.j(10);
            ((FrameLayout.LayoutParams) aVar2).bottomMargin = bd.b.g(10);
            ((FrameLayout.LayoutParams) aVar2).leftMargin = bd.b.j(10);
            if (k2.a.a.a().H()) {
                ((TextView) j(R.id.mTvCountDown)).setFocusable(false);
            }
        }
        ((TextView) j(R.id.mTvCountDown)).setLayoutParams(aVar);
        ((TextView) j(R.id.mTvFlag)).setLayoutParams(aVar2);
    }

    private final void m() {
        this.d.postDelayed(this.i, 1000L);
    }

    private final void n() {
        if (this.f) {
            u();
        } else {
            t();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(g gVar) {
        k.f(gVar, "this$0");
        if (gVar.f) {
            long j = gVar.c;
            IjkVideoView ijkVideoView = gVar.g;
            gVar.b = j - ((long) ((ijkVideoView != null ? ijkVideoView.getCurrentPosition() : 0) / 1000));
        } else {
            gVar.b--;
        }
        gVar.A();
        if (gVar.b > 0) {
            gVar.m();
            return;
        }
        ja.a aVar = gVar.e;
        if (aVar != null) {
            aVar.a();
        }
    }

    private final void p() {
        IjkVideoView ijkVideoView = this.g;
        if (ijkVideoView != null) {
            ijkVideoView.release(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(g gVar, View view) {
        k.f(gVar, "this$0");
        ja.a aVar = gVar.e;
        if (aVar != null) {
            aVar.a();
        }
    }

    private final void t() {
        int i = R.id.mIvAd;
        ((ImageView) j(i)).setVisibility(0);
        o oVar = o.a;
        Context context = getContext();
        k.c(context);
        ImageView imageView = (ImageView) j(i);
        k.e(imageView, "mIvAd");
        o.p0(oVar, context, imageView, m0.a.a.h(), this.a.getAdInfo(), null, new b(), null, false, 0, 464, null);
    }

    private final void u() {
        ((ImageView) j(R.id.mIvAd)).setVisibility(8);
        IjkVideoView ijkVideoView = new IjkVideoView(getContext());
        this.g = ijkVideoView;
        ijkVideoView.setPlayMode(true);
        IjkVideoView ijkVideoView2 = this.g;
        if (ijkVideoView2 != null) {
            ijkVideoView2.setAspectRatio(1);
        }
        IjkVideoView ijkVideoView3 = this.g;
        if (ijkVideoView3 != null) {
            ijkVideoView3.setOnPreparedListener(new IMediaPlayer.OnPreparedListener() { // from class: ja.c
                public final void onPrepared(IMediaPlayer iMediaPlayer) {
                    g.v(this.a, iMediaPlayer);
                }
            });
        }
        IjkVideoView ijkVideoView4 = this.g;
        if (ijkVideoView4 != null) {
            ijkVideoView4.setOnCompletionListener(new IMediaPlayer.OnCompletionListener() { // from class: ja.d
                public final void onCompletion(IMediaPlayer iMediaPlayer) {
                    g.w(this.a, iMediaPlayer);
                }
            });
        }
        IjkVideoView ijkVideoView5 = this.g;
        if (ijkVideoView5 != null) {
            ijkVideoView5.setOnErrorListener(new IMediaPlayer.OnErrorListener() { // from class: ja.e
                public final boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
                    return g.x(this.a, iMediaPlayer, i, i2);
                }
            });
        }
        addView(this.g, 0, new AutoFrameLayout.a(-1, -1));
        IjkVideoView ijkVideoView6 = this.g;
        if (ijkVideoView6 != null) {
            ijkVideoView6.setVideoPath(this.a.getCachePath());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(g gVar, IMediaPlayer iMediaPlayer) {
        k.f(gVar, "this$0");
        gVar.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(g gVar, IMediaPlayer iMediaPlayer) {
        k.f(gVar, "this$0");
        ja.a aVar = gVar.e;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(g gVar, IMediaPlayer iMediaPlayer, int i, int i2) {
        k.f(gVar, "this$0");
        ja.a aVar = gVar.e;
        if (aVar == null) {
            return false;
        }
        aVar.a();
        return false;
    }

    private final void z() {
        if (this.f) {
            IjkVideoView ijkVideoView = this.g;
            long duration = (ijkVideoView != null ? ijkVideoView.getDuration() : 0L) / ((long) 1000);
            this.c = duration;
            if (duration > 60) {
                this.c = 60L;
            }
            this.b = this.c;
        } else {
            this.b = 5L;
        }
        A();
        m();
    }

    public final AdInfoWrapper getMAdInfoWrapper() {
        return this.a;
    }

    public final void q(ja.a aVar) {
        k.f(aVar, "listener");
        this.e = aVar;
        n();
    }

    public final void r() {
        if (k2.a.a.a().H()) {
            ((TextView) j(R.id.mTvCountDown)).setVisibility(0);
        }
        o oVar = o.a;
        Context context = getContext();
        k.c(context);
        m0.a aVar = m0.a.a;
        String strH = aVar.h();
        AdInfo adInfo = this.a.getAdInfo();
        k.c(adInfo);
        oVar.l0(context, strH, adInfo.getAd_id());
        s sVar = s.a;
        Context context2 = getContext();
        k.c(context2);
        String strY = e0.a.y();
        String strH2 = aVar.h();
        AdInfo adInfo2 = this.a.getAdInfo();
        k.c(adInfo2);
        sVar.i(context2, strY, strH2, adInfo2);
        ((TextView) j(R.id.mTvFlag)).setVisibility(0);
        l();
        ((TextView) j(R.id.mTvCountDown)).setOnClickListener(new View.OnClickListener() { // from class: ja.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.s(this.a, view);
            }
        });
        z();
    }

    public final void setFullScreen(boolean z) {
        this.h = z;
        l();
    }

    public final void y() {
        IjkVideoView ijkVideoView = this.g;
        if (ijkVideoView != null) {
            ijkVideoView.start();
        }
        this.d.post(this.i);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IjkVideoView ijkVideoView = this.g;
        if (ijkVideoView != null) {
            removeView(ijkVideoView);
        }
        p();
        this.d.removeCallbacks(this.i);
    }

    public /* synthetic */ g(Context context, AdInfoWrapper adInfoWrapper, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this(context, adInfoWrapper, (i2 & 4) != 0 ? null : attributeSet, (i2 & 8) != 0 ? 0 : i);
    }
}
