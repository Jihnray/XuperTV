package m9;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.module.R;
import com.module.view.LoadingView;
import com.module.view.MyWebView;
import com.zhy.autolayout.AutoLinearLayout;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z0 extends androidx.fragment.app.d {
    public static final a G0 = new a(null);
    private View D0;
    public Map<Integer, View> F0 = new LinkedHashMap();
    private final String C0 = z0.class.getSimpleName();
    private WebViewClient E0 = new WebViewClient();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public static final class b extends WebViewClient {
        final /* synthetic */ kotlin.jvm.internal.s b;

        b(kotlin.jvm.internal.s sVar) {
            this.b = sVar;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            kotlin.jvm.internal.k.f(webView, "view");
            kotlin.jvm.internal.k.f(str, "url");
            i2.b.b(z0.this.C0, "onPageFinished()", new Object[0]);
            ((LoadingView) z0.this.D9(R.id.mLoadingView)).setVisibility(8);
            if (this.b.a) {
                ((AutoLinearLayout) z0.this.D9(R.id.mLayoutFail)).setVisibility(0);
                webView.setVisibility(8);
            } else {
                webView.setVisibility(0);
                ((AutoLinearLayout) z0.this.D9(R.id.mLayoutFail)).setVisibility(8);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            kotlin.jvm.internal.k.f(webView, "view");
            kotlin.jvm.internal.k.f(webResourceRequest, "request");
            kotlin.jvm.internal.k.f(webResourceError, "error");
            i2.b.b(z0.this.C0, "onReceivedError()", new Object[0]);
            this.b.a = true;
            ((LoadingView) z0.this.D9(R.id.mLoadingView)).setVisibility(8);
            ((AutoLinearLayout) z0.this.D9(R.id.mLayoutFail)).setVisibility(0);
            webView.setVisibility(8);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            String str;
            int statusCode;
            Uri url;
            String host;
            Uri url2;
            String path;
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            z0.c cVar = z0.c.a;
            String str2 = "";
            if (webResourceRequest == null || (url2 = webResourceRequest.getUrl()) == null || (path = url2.getPath()) == null) {
                str = "";
            } else {
                str = path;
            }
            if (webResourceRequest != null && (url = webResourceRequest.getUrl()) != null && (host = url.getHost()) != null) {
                str2 = host;
            }
            String strA = c3.d.a(str2, c3.d.a);
            kotlin.jvm.internal.k.e(strA, "encryption(request?.url?…\"\", DESUtils.MAC_DES_KEY)");
            if (webResourceResponse != null) {
                statusCode = webResourceResponse.getStatusCode();
            } else {
                statusCode = -1;
            }
            z0.c.e(cVar, jElapsedRealtime, jElapsedRealtime, str, strA, statusCode, eb.e0.a.n(), null, true, null, 0, 832, null);
        }
    }

    public void C9() {
        this.F0.clear();
    }

    public View D9(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this.F0;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewL7 = l7();
        if (viewL7 == null || (viewFindViewById = viewL7.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public final void F9() {
        int i = R.id.mWebView;
        ((MyWebView) D9(i)).setVisibility(4);
        boolean zB = m2.l.b(G6());
        ((MyWebView) D9(i)).setFocusable(true);
        ((MyWebView) D9(i)).setBackgroundColor(0);
        if (!zB) {
            ((AutoLinearLayout) D9(R.id.mLayoutFail)).setVisibility(0);
            ((MyWebView) D9(i)).setVisibility(0);
            return;
        }
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        k2.b bVarA = k2.a.a.a();
        Context contextG6 = G6();
        kotlin.jvm.internal.k.c(contextG6);
        String str = String.format("http://%1$s/#/tv-privacy-policy?lang=%2$s&appId=%3$s&timeStamp=%4$s", Arrays.copyOf(new Object[]{na.a.j(), m2.i.b(), bVarA.j(contextG6), Long.valueOf(new Date().getTime())}, 4));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        ((MyWebView) D9(i)).loadUrl(str);
        i2.b.b(this.C0, "mWebView.url = " + str, new Object[0]);
        ((LoadingView) D9(R.id.mLoadingView)).setVisibility(0);
        ((MyWebView) D9(i)).setWebViewClient(new b(new kotlin.jvm.internal.s()));
        WebSettings settings = ((MyWebView) D9(i)).getSettings();
        kotlin.jvm.internal.k.e(settings, "mWebView.settings");
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(-1);
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.dialog_privacy_policy, viewGroup, false);
        this.D0 = viewInflate;
        if (viewInflate != null) {
            viewInflate.setBackgroundDrawable(v2.c.a(G6(), R.color.color_0b0b0b));
        }
        return this.D0;
    }

    public void Q7() {
        ((MyWebView) D9(R.id.mWebView)).setWebViewClient(this.E0);
        super.Q7();
        C9();
    }

    public void i8(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.k.f(view, "view");
        F9();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setSoftInputMode(2);
        }
        super.i8(view, bundle);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        super.onCancel(dialogInterface);
        ((MyWebView) D9(R.id.mWebView)).setWebViewClient(this.E0);
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.InputPasswordDialog);
    }

    public void e8() {
        Window window;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window = dialogP9.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
    }
}
