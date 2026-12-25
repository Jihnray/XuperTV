package com.module.ui.activity;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.TextView;
import com.module.R;
import com.module.view.LoadingView;
import com.module.view.MyWebView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import m9.e0;
import me.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CommonWebActivity extends com.module.basemvp.a<r9.a> implements p9.a {
    public static final a G = new a(null);
    public Map<Integer, View> F = new LinkedHashMap();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public static final class b extends WebViewClient {
        b() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str == null || webView == null) {
                return true;
            }
            webView.loadUrl(str);
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0053 */
        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            String title;
            super.onPageFinished(webView, str);
            if (webView != null && (title = webView.getTitle()) != null) {
                CommonWebActivity commonWebActivity = CommonWebActivity.this;
                boolean z = false;
                if (!l.t(title, "koocan.com", false, 2, null)) {
                    String url = webView.getUrl();
                    String str2 = "";
                    if (url != null) {
                        k.e(url, "url");
                        String title2 = webView.getTitle();
                        if (title2 == null) {
                            title2 = "";
                        }
                        k.e(title2, "view.title ?: \"\"");
                        if (l.t(url, title2, false, 2, null)) {
                            z = true;
                        }
                    }
                    if (!z) {
                        TextView textView = (TextView) commonWebActivity.W5(R.id.mTvWebTitle);
                        String title3 = webView.getTitle();
                        if (title3 != null) {
                            str2 = title3;
                        }
                        textView.setText(str2);
                    } else {
                        ((TextView) commonWebActivity.W5(R.id.mTvWebTitle)).setText(" ");
                    }
                } else {
                    ((TextView) commonWebActivity.W5(R.id.mTvWebTitle)).setText(" ");
                }
            }
            ((LoadingView) CommonWebActivity.this.W5(R.id.mLoadingView)).setVisibility(8);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            ((LoadingView) CommonWebActivity.this.W5(R.id.mLoadingView)).setVisibility(0);
        }
    }

    public static final class c extends WebChromeClient {
        c() {
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            String title;
            String url;
            super.onReceivedTitle(webView, str);
            if (str != null) {
                CommonWebActivity commonWebActivity = CommonWebActivity.this;
                boolean z = false;
                String str2 = " ";
                if (!l.t(str, "koocan.com", false, 2, null)) {
                    if (webView != null && (url = webView.getUrl()) != null) {
                        String title2 = webView.getTitle();
                        if (title2 == null) {
                            title2 = "";
                        }
                        k.e(title2, "view.title ?: \"\"");
                        if (!l.t(url, title2, false, 2, null)) {
                            z = true;
                        }
                    }
                    if (z) {
                        TextView textView = (TextView) commonWebActivity.W5(R.id.mTvWebTitle);
                        if (webView != null && (title = webView.getTitle()) != null) {
                            str2 = title;
                        }
                        textView.setText(str2);
                        return;
                    }
                }
                ((TextView) commonWebActivity.W5(R.id.mTvWebTitle)).setText(" ");
            }
        }
    }

    public View W5(int i) {
        Map<Integer, View> map = this.F;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X5(CommonWebActivity commonWebActivity, View view) {
        k.f(commonWebActivity, "this$0");
        commonWebActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y5(CommonWebActivity commonWebActivity, View view, boolean z) {
        k.f(commonWebActivity, "this$0");
        if (z) {
            ((ImageView) commonWebActivity.W5(R.id.mIvClose)).setAlpha(0.5f);
        } else {
            ((ImageView) commonWebActivity.W5(R.id.mIvClose)).setAlpha(1.0f);
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    protected void U4() {
        int i = R.id.mWvCommon;
        ((MyWebView) W5(i)).setFocusable(true);
        WebSettings settings = ((MyWebView) W5(i)).getSettings();
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(true);
        settings.setDomStorageEnabled(true);
        if (Build.VERSION.SDK_INT >= 21) {
            e0.a(settings, 0);
        }
        int i2 = R.id.mIvClose;
        ((ImageView) W5(i2)).setOnClickListener(new ba.a(this));
        ((ImageView) W5(i2)).setOnFocusChangeListener(new ba.b(this));
        ((MyWebView) W5(i)).setWebViewClient(new b());
        ((MyWebView) W5(i)).setWebChromeClient(new c());
        String stringExtra = getIntent().getStringExtra("extra_jump_url");
        if (stringExtra != null) {
            ((MyWebView) W5(i)).loadUrl(stringExtra);
        }
    }

    /* JADX INFO: renamed from: Z5, reason: from bridge method before code generation */
    public r9.a i5() {
        return new r9.a(this, this);
    }

    protected int l5() {
        return R.layout.act_common_web;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        int i = R.id.mWvCommon;
        if (((MyWebView) W5(i)).canGoBack()) {
            ((MyWebView) W5(i)).goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        int i = R.id.mWvCommon;
        if (((MyWebView) W5(i)).getParent() != null) {
            ViewParent parent = ((MyWebView) W5(i)).getParent();
            k.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView((MyWebView) W5(i));
        }
        ((MyWebView) W5(i)).stopLoading();
        ((MyWebView) W5(i)).getSettings().setJavaScriptEnabled(false);
        ((MyWebView) W5(i)).clearHistory();
        ((MyWebView) W5(i)).clearView();
        ((MyWebView) W5(i)).removeAllViews();
        ((MyWebView) W5(i)).destroy();
    }
}
