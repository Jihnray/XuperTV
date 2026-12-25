package com.interactive.brasiliptv.ui.activity;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import av.n;
import av.x0;
import com.adimage.view.LaunchAdView;
import com.advertlib.bean.AdInfo;
import com.common.utils.mark.TraceRecycledImageView;
import com.fczx.xuper.R;
import com.interactive.brasiliptv.R$id;
import com.module.event.EnterHomeAct;
import eb.e0;
import eb.u;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import o0.o;
import o0.s;
import r6.r;
import re.m;
import t6.g;
import t6.h;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class WelcomeActivity extends com.module.basemvp.a<r> implements q6.c {
    private p6.b G;
    private boolean H;
    public Map<Integer, View> J = new LinkedHashMap();
    private long F = 1000L;
    private final String I = "WelcomeActivity";

    public static final class a implements k.a.e {
        a() {
        }

        @Override // k.a.e
        public void a(View view, int i, ViewGroup viewGroup) {
            k.f(view, "view");
            if (WelcomeActivity.this.isFinishing()) {
                return;
            }
            WelcomeActivity.this.setContentView(view);
            WelcomeActivity.this.r5();
        }
    }

    static final class b extends l implements ee.l<Boolean, t> {
        b() {
            super(1);
        }

        public final void b(Boolean bool) {
            WelcomeActivity.this.h5().N4();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return t.a;
        }
    }

    static final class c extends l implements ee.l<Throwable, t> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f336e = new c();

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

    static final class d extends l implements ee.l<Boolean, t> {

        static final class a extends l implements ee.a<t> {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ WelcomeActivity f338e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(WelcomeActivity welcomeActivity) {
                super(0);
                this.f338e = welcomeActivity;
            }

            public final void b() {
                this.f338e.H = true;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                b();
                return t.a;
            }
        }

        d() {
            super(1);
        }

        public final void b(Boolean bool) {
            k.e(bool, "granted");
            if (bool.booleanValue()) {
                WelcomeActivity.this.H = false;
                p6.b bVar = WelcomeActivity.this.G;
                if (bVar != null) {
                    bVar.dismiss();
                }
                WelcomeActivity.this.q6();
                return;
            }
            if (WelcomeActivity.this.G != null) {
                p6.b bVar2 = WelcomeActivity.this.G;
                k.c(bVar2);
                if (bVar2.isShowing()) {
                    return;
                }
            }
            WelcomeActivity.this.G = new p6.b(WelcomeActivity.this.c5(), new a(WelcomeActivity.this));
            p6.b bVar3 = WelcomeActivity.this.G;
            if (bVar3 != null) {
                bVar3.show();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return t.a;
        }
    }

    static final class e extends l implements ee.l<Throwable, t> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final e f339e = new e();

        e() {
            super(1);
        }

        public final void invoke(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }
    }

    public static final class f implements n0.a {
        final /* synthetic */ AdInfo b;

        static final class a extends l implements ee.l<Boolean, t> {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ WelcomeActivity f340e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ AdInfo f341f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(WelcomeActivity welcomeActivity, AdInfo adInfo) {
                super(1);
                this.f340e = welcomeActivity;
                this.f341f = adInfo;
            }

            public final void b(boolean z) {
                b9.a aVar = b9.a.a;
                aVar.d("reportAdShowEvent");
                if (z) {
                    s.a.i(this.f340e.H4(), e0.a.y(), m0.a.a.g(), this.f341f);
                    aVar.d("lavLaunchAd");
                    LaunchAdView launchAdView = (LaunchAdView) this.f340e.c6(R$id.launchAd);
                    k.e(launchAdView, "launchAd");
                    LaunchAdView.h(launchAdView, 0L, 1, null);
                    aVar.b("lavLaunchAd");
                } else {
                    this.f340e.h5().F4();
                }
                aVar.b("reportAdShowEvent");
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b(((Boolean) obj).booleanValue());
                return t.a;
            }
        }

        f(AdInfo adInfo) {
            this.b = adInfo;
        }

        @Override // n0.a
        public void a() {
            q6.b.a.a(WelcomeActivity.this.h5(), false, 1, null);
        }

        @Override // n0.a
        public void b(ImageView imageView) {
            k.f(imageView, "view");
            b9.a aVar = b9.a.a;
            b9.a.e(aVar, null, 1, null);
            if (WelcomeActivity.this.isDestroyed()) {
                return;
            }
            o oVar = o.a;
            WelcomeActivity welcomeActivity = WelcomeActivity.this;
            String strG = m0.a.a.g();
            AdInfo adInfo = this.b;
            o.p0(oVar, welcomeActivity, imageView, strG, adInfo, null, new a(WelcomeActivity.this, adInfo), null, false, 0, 464, null);
            b9.a.c(aVar, null, 1, null);
        }

        @Override // n0.a
        public String getVersion() {
            String string = WelcomeActivity.this.getResources().getString(R.string.launch_version, "5.2.0");
            k.e(string, "resources.getString(R.st…BuildConfig.VERSION_NAME)");
            return string;
        }
    }

    public View c6(int i) {
        Map<Integer, View> map = this.J;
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

    @Override // com.module.basemvp.a
    protected int l5() {
        return R.layout.activity_welcome;
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        x0.e(this, intent);
    }

    @Override // com.module.basemvp.a
    public boolean q5() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A6(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B6(WelcomeActivity welcomeActivity, String str) {
        k.f(welcomeActivity, "this$0");
        k.f(str, "$areaFlag");
        int i = R$id.mTextAreaFlag;
        ((TextView) welcomeActivity.c6(i)).setText(str);
        ((TextView) welcomeActivity.c6(i)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n6(WelcomeActivity welcomeActivity) {
        k.f(welcomeActivity, "this$0");
        welcomeActivity.t6();
    }

    private final void t6() {
        b9.a aVar = b9.a.a;
        aVar.d("onAppStart");
        aVar.b("onAppStart");
    }

    private final void u6() {
        Observable.create(new t6.e(this)).compose(v2.f.b()).subscribe(new t6.f(new b()), new g(c.f336e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v6(WelcomeActivity welcomeActivity, ObservableEmitter observableEmitter) {
        k.f(welcomeActivity, "this$0");
        k.f(observableEmitter, "it");
        u.a.D(welcomeActivity.H4());
        observableEmitter.onNext(Boolean.TRUE);
        observableEmitter.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w6(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x6(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void y6() {
        String[] strArr = Build.VERSION.SDK_INT >= 33 ? new String[]{"android.permission.READ_MEDIA_AUDIO"} : new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
        new nb.b(this).n((String[]) Arrays.copyOf(strArr, strArr.length)).subscribe(new t6.b(new d()), new t6.c(e.f339e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z6(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @Override // q6.c
    public void D2(AdInfo adInfo) {
        k.f(adInfo, "adInfo");
        if (isFinishing()) {
            return;
        }
        v2.e.b("b");
        int i = R$id.launchAd;
        ((LaunchAdView) c6(i)).setVisibility(0);
        ((LaunchAdView) c6(i)).f(new f(adInfo));
    }

    @Override // q6.c
    public void K2(r6.e eVar) {
        k.f(eVar, "config");
        if (!eVar.c() || eVar.b() == null) {
            ((TraceRecycledImageView) c6(R$id.mImgLoading)).setVisibility(8);
            this.F = 2000L;
        } else {
            ((TraceRecycledImageView) c6(R$id.mImgLoading)).setImageDrawable(eVar.b());
            this.F = eVar.a();
            eVar.b().start();
        }
        h5().W3(this.F);
    }

    @Override // com.module.basemvp.a
    protected void U4() {
        v2.e.b("a");
        if (Build.VERSION.SDK_INT > 19) {
            com.interactive.brasiliptv.utils.a.a(this);
        }
        TextView textView = (TextView) c6(R$id.mTextVersion);
        if (textView != null) {
            textView.setText(getResources().getString(R.string.version_format, n.q()));
        }
        y6();
        v2.g.c("onAppStart", new t6.d(this), false);
    }

    @m
    public final void enterHomeAct(EnterHomeAct enterHomeAct) {
        k.f(enterHomeAct, "event");
        h5().W3(this.F - ((long) 1000));
    }

    @Override // q6.c
    public void f(String str) {
        k.f(str, "areaFlag");
        runOnUiThread(new h(this, str));
    }

    @Override // com.module.basemvp.a
    /* JADX INFO: renamed from: o6, reason: from bridge method before code generation */
    public r i5() {
        return new r(this, this);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        v2.e.a("w");
        com.module.basemvp.a.a5(this, false, 1, null);
        finish();
        super.onBackPressed();
    }

    @Override // com.module.basemvp.a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        b9.a aVar = b9.a.a;
        b9.a.e(aVar, null, 1, null);
        ad.a.d().i();
        super.onCreate(bundle);
        x0.e(this, getIntent());
        b9.a.c(aVar, null, 1, null);
    }

    @Override // com.module.basemvp.a, android.app.Activity
    protected void onResume() {
        b9.a aVar = b9.a.a;
        b9.a.e(aVar, null, 1, null);
        super.onResume();
        if (this.H && (Build.VERSION.SDK_INT < 23 || androidx.core.content.a.a(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0 || androidx.core.content.a.a(this, "android.permission.READ_MEDIA_AUDIO") == 0)) {
            y6();
        }
        aVar.b("appLauncher");
        b9.a.c(aVar, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q6() {
        u6();
    }

    @Override // com.module.basemvp.a
    protected void b4() {
        B5(i5());
        eb.a.a.a(this);
        new k.a(H4()).a(R.layout.activity_welcome, null, new a());
    }

    @Override // com.module.basemvp.a, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }
}
