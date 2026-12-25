package com.module.ui.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import c3.d;
import ca.c0;
import ca.l1;
import ca.y;
import com.module.R;
import com.module.view.LoadingView;
import com.module.view.MyWebView;
import com.zhy.autolayout.AutoLinearLayout;
import com.zhy.autolayout.AutoRelativeLayout;
import eb.e0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.s;
import ob.i;
import sb.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class WebActivity extends com.module.basemvp.a<r9.b> implements p9.b {
    public static final a I = new a(null);
    private boolean G;
    public Map<Integer, View> H = new LinkedHashMap();
    private final String F = "WebActivity";

    public static final class a {

        /* JADX INFO: renamed from: com.module.ui.activity.WebActivity$a$a, reason: collision with other inner class name */
        static final class C0001a extends l implements ee.l<Intent, Intent> {
            final /* synthetic */ String e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0001a(String str) {
                super(1);
                this.e = str;
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public final Intent invoke(Intent intent) {
                k.f(intent, "it");
                Intent intentPutExtra = intent.putExtra("extra_url", this.e);
                k.e(intentPutExtra, "it.putExtra(WebActivity.EXTRA_URL, url)");
                return intentPutExtra;
            }
        }

        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final void a(Context context, String str) {
            k.f(context, "context");
            k.f(str, "url");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (me.l.t(str, "toInviteFriends", false, 2, null)) {
                c.q(i.d("http://module_mine/InviteFriendsActivity").t(262144), context, null, 2, null);
            } else if (c0.g(context)) {
                y.d(y.a, context, WebActivity.class, null, new C0001a(str), 2, null);
            }
        }
    }

    public static final class b extends WebViewClient {
        final /* synthetic */ s b;

        b(s sVar) {
            this.b = sVar;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            k.f(webView, "view");
            k.f(str, "url");
            ((LoadingView) WebActivity.this.P5(R.id.mLoadingView)).setVisibility(8);
            if (this.b.a) {
                ((AutoLinearLayout) WebActivity.this.P5(R.id.llHelpCenterNetFailed)).setVisibility(0);
                webView.setVisibility(8);
            } else {
                webView.setVisibility(0);
                ((AutoLinearLayout) WebActivity.this.P5(R.id.llHelpCenterNetFailed)).setVisibility(8);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            k.f(webView, "view");
            k.f(webResourceRequest, "request");
            k.f(webResourceError, "error");
            this.b.a = true;
            ((LoadingView) WebActivity.this.P5(R.id.mLoadingView)).setVisibility(8);
            ((AutoLinearLayout) WebActivity.this.P5(R.id.llHelpCenterNetFailed)).setVisibility(0);
            webView.setVisibility(8);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            if (WebActivity.this.G) {
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            String str;
            int iA;
            Uri uriA;
            String host;
            Uri uriA2;
            String path;
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            z0.c cVar = z0.c.a;
            String str2 = "";
            if (webResourceRequest == null || (uriA2 = q8.b.a(webResourceRequest)) == null || (path = uriA2.getPath()) == null) {
                str = "";
            } else {
                str = path;
            }
            if (webResourceRequest != null && (uriA = q8.b.a(webResourceRequest)) != null && (host = uriA.getHost()) != null) {
                str2 = host;
            }
            String strA = d.a(str2, d.a);
            k.e(strA, "encryption(request?.url?…\"\", DESUtils.MAC_DES_KEY)");
            if (webResourceResponse != null) {
                iA = q8.c.a(webResourceResponse);
            } else {
                iA = -1;
            }
            z0.c.e(cVar, jElapsedRealtime, jElapsedRealtime, str, strA, iA, e0.a.n(), null, true, null, 0, 832, null);
        }
    }

    public View P5(int i) {
        Map<Integer, View> map = this.H;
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

    @SuppressLint({"SetJavaScriptEnabled"})
    protected void U4() {
        boolean zH = c3.k.a.h(this);
        W5();
        int i = R.id.mWebView;
        ((MyWebView) P5(i)).setFocusable(true);
        if (!zH) {
            ((AutoLinearLayout) P5(R.id.llHelpCenterNetFailed)).setVisibility(0);
            ((MyWebView) P5(i)).setVisibility(8);
            return;
        }
        String stringExtra = getIntent().getStringExtra("extra_url");
        this.G = getIntent().getBooleanExtra("extra_pg", false);
        if (stringExtra != null && me.l.t(stringExtra, "#/tv-help", false, 2, null)) {
            ((AutoRelativeLayout) P5(R.id.mLayoutTitle)).setVisibility(0);
        } else {
            ((AutoRelativeLayout) P5(R.id.mLayoutTitle)).setVisibility(8);
        }
        WebSettings settings = ((MyWebView) P5(i)).getSettings();
        k.e(settings, "mWebView.settings");
        settings.setCacheMode(-1);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setLoadWithOverviewMode(true);
        MyWebView myWebView = (MyWebView) P5(i);
        if (stringExtra == null) {
            stringExtra = "";
        }
        myWebView.loadUrl(stringExtra);
        ((LoadingView) P5(R.id.mLoadingView)).setVisibility(0);
        ((MyWebView) P5(i)).setWebViewClient(new b(new s()));
    }

    /* JADX INFO: renamed from: X5, reason: from bridge method before code generation */
    public r9.b i5() {
        return new r9.b(this, this);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        if (Build.VERSION.SDK_INT == 23) {
            AssetManager assets = getResources().getAssets();
            k.e(assets, "resources.assets");
            return assets;
        }
        AssetManager assets2 = super.getAssets();
        k.e(assets2, "super.getAssets()");
        return assets2;
    }

    protected int l5() {
        return R.layout.activity_web;
    }

    private final void W5() {
        int iL = m2.c.l(H4());
        l1.f fVar = l1.b;
        if (((Number) fVar.c().f("clear_webview_cache_version", 0)).intValue() != iL) {
            ((MyWebView) P5(R.id.mWebView)).clearCache(true);
            fVar.c().h("clear_webview_cache_version", Integer.valueOf(iL));
        }
    }
}
