package com.mine.ui.activity;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import ca.s1;
import com.mine.R$color;
import com.mine.R$id;
import com.mine.R$layout;
import com.module.view.LoadingView;
import com.module.view.MyWebView;
import com.zhy.autolayout.AutoLinearLayout;
import com.zhy.autolayout.AutoRelativeLayout;
import eb.e0;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.z;
import l8.c;
import l8.d;
import m2.i;
import n8.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class EventCenterActivity extends com.module.basemvp.a<c> implements d {
    private boolean H;
    public Map<Integer, View> I = new LinkedHashMap();
    private final String F = "http://%1$s/#/brasiltv-activity?lang=%2$s&uid=%3$s&appId=%4$s&tk=%5$s&loginType=%6$s&timeStamp=%7$s&portalCode=%8$s&theme=dark";
    private final String G = "EventCenterActivity";

    public final class a {
        public a() {
        }

        @JavascriptInterface
        public final void showDialog(boolean z) {
            EventCenterActivity.this.H = z;
        }

        @JavascriptInterface
        public final void showInput(boolean z) {
            if (Build.VERSION.SDK_INT <= 19) {
                Object systemService = EventCenterActivity.this.getSystemService("input_method");
                k.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                if (z) {
                    inputMethodManager.showSoftInput((MyWebView) EventCenterActivity.this.U5(R$id.mWebView), 0);
                } else {
                    inputMethodManager.hideSoftInputFromWindow(((MyWebView) EventCenterActivity.this.U5(R$id.mWebView)).getWindowToken(), 2);
                }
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
            ((LoadingView) EventCenterActivity.this.U5(R$id.mLoadingView)).setVisibility(8);
            if (this.b.a) {
                ((AutoLinearLayout) EventCenterActivity.this.U5(R$id.mLayoutFail)).setVisibility(0);
                webView.setVisibility(8);
            } else {
                webView.setVisibility(0);
                ((AutoLinearLayout) EventCenterActivity.this.U5(R$id.mLayoutFail)).setVisibility(8);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            k.f(webView, "view");
            k.f(webResourceRequest, "request");
            k.f(webResourceError, "error");
            this.b.a = true;
            ((LoadingView) EventCenterActivity.this.U5(R$id.mLoadingView)).setVisibility(8);
            ((AutoLinearLayout) EventCenterActivity.this.U5(R$id.mLayoutFail)).setVisibility(0);
            webView.setVisibility(8);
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
            String strA = c3.d.a(str2, c3.d.a);
            k.e(strA, "encryption(request?.url?…\"\", DESUtils.MAC_DES_KEY)");
            if (webResourceResponse != null) {
                iA = q8.c.a(webResourceResponse);
            } else {
                iA = -1;
            }
            z0.c.e(cVar, jElapsedRealtime, jElapsedRealtime, str, strA, iA, e0.a.n(), null, true, null, 0, 832, null);
        }
    }

    public View U5(int i) {
        Map<Integer, View> map = this.I;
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
    public static final boolean Z5(EventCenterActivity eventCenterActivity, View view, int i, KeyEvent keyEvent) {
        k.f(eventCenterActivity, "this$0");
        if (keyEvent.getAction() == 0 && i == 4) {
            if (eventCenterActivity.H) {
                return true;
            }
            int i2 = R$id.mWebView;
            if (((MyWebView) eventCenterActivity.U5(i2)).canGoBack()) {
                ((MyWebView) eventCenterActivity.U5(i2)).goBack();
                return true;
            }
        }
        return false;
    }

    protected void U4() {
        ((AutoRelativeLayout) U5(R$id.mRootView)).setBackgroundDrawable(v2.c.a(this, R$color.color_0b0b0b));
        Y5();
    }

    /* JADX INFO: renamed from: X5, reason: from bridge method before code generation */
    public c i5() {
        return new g(this, this);
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface"})
    public final void Y5() {
        int i = R$id.mWebView;
        ((MyWebView) U5(i)).requestFocus(130);
        ((MyWebView) U5(i)).setVisibility(4);
        boolean zE = s1.e(this);
        ((MyWebView) U5(i)).setFocusable(true);
        ((MyWebView) U5(i)).setBackgroundColor(0);
        if (!zE) {
            ((AutoLinearLayout) U5(R$id.mLayoutFail)).setVisibility(0);
            ((MyWebView) U5(i)).setVisibility(0);
            return;
        }
        z zVar = z.a;
        String str = this.F;
        e0 e0Var = e0.a;
        String str2 = String.format(str, Arrays.copyOf(new Object[]{k9.d.a.o(), i.b(), e0Var.o(), k2.a.a.a().j(H4()), e0Var.p(), "1", Long.valueOf(new Date().getTime()), e0Var.s()}, 8));
        k.e(str2, "format(format, *args)");
        ((MyWebView) U5(i)).loadUrl(str2);
        ((LoadingView) U5(R$id.mLoadingView)).setVisibility(0);
        ((MyWebView) U5(i)).setWebViewClient(new b(new s()));
        WebSettings settings = ((MyWebView) U5(i)).getSettings();
        k.e(settings, "mWebView.settings");
        settings.setJavaScriptEnabled(true);
        ((MyWebView) U5(i)).setLayerType(1, null);
        ((MyWebView) U5(i)).addJavascriptInterface(new a(), "android");
        ((MyWebView) U5(i)).setOnKeyListener(new q8.a(this));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        k.f(keyEvent, "event");
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 19) {
                if (keyCode == 20 && this.H) {
                    return true;
                }
            } else if (this.H) {
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    protected int l5() {
        return R$layout.activity_eventcenter;
    }
}
