package com.adimage.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.adimage.R$id;
import com.adimage.R$layout;
import com.adimage.R$string;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import n0.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class LaunchAdView extends FrameLayout {
    public static final a f = new a(null);
    private long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private n0.a f389c;
    private Runnable d;
    public Map<Integer, View> e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LaunchAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        k.f(context, "context");
    }

    public View b(int i) {
        Map<Integer, View> map = this.e;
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
    public LaunchAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        k.f(context, "context");
        this.e = new LinkedHashMap();
        this.a = 5L;
        this.f388b = new Handler(Looper.getMainLooper());
        this.d = new b(this);
        LayoutInflater.from(context).inflate(R$layout.view_launch_ad, (ViewGroup) this, true);
    }

    private final void c() {
        this.f388b.postDelayed(this.d, 1000L);
    }

    private final void d() {
        n0.a aVar = this.f389c;
        if (aVar != null) {
            TraceAdImageView traceAdImageView = (TraceAdImageView) b(R$id.mIvAd);
            k.e(traceAdImageView, "mIvAd");
            aVar.b(traceAdImageView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(LaunchAdView launchAdView) {
        k.f(launchAdView, "this$0");
        launchAdView.a--;
        launchAdView.j();
        if (launchAdView.a != 0) {
            launchAdView.c();
            return;
        }
        n0.a aVar = launchAdView.f389c;
        if (aVar != null) {
            aVar.a();
        }
    }

    public static /* synthetic */ void h(LaunchAdView launchAdView, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 5;
        }
        launchAdView.g(j);
    }

    private final void i(long j) {
        this.a = j;
        j();
        c();
    }

    private final void j() {
        if (this.a < 1) {
            return;
        }
        ((TextView) b(R$id.mTvCountDown)).setText(getResources().getString(R$string.ad_count_down, Long.valueOf(this.a)));
    }

    public final void f(n0.a aVar) {
        k.f(aVar, "listener");
        this.f389c = aVar;
        d();
    }

    public final void g(long j) {
        int i = R$id.mTvVersion;
        ((TextView) b(i)).setVisibility(0);
        ((TextView) b(R$id.mTvCountDown)).setVisibility(0);
        TextView textView = (TextView) b(i);
        n0.a aVar = this.f389c;
        textView.setText(aVar != null ? aVar.getVersion() : null);
        i(j);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f388b.removeCallbacks(this.d);
    }

    public /* synthetic */ LaunchAdView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
