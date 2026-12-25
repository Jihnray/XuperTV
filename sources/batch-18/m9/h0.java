package m9;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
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

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h0 extends e9.e {
    public static final a G0 = new a(null);
    public Map<Integer, View> F0 = new LinkedHashMap();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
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

        /* JADX WARN: Code duplicated, block: B:25:0x0056 */
        /* JADX WARN: Code duplicated, block: B:28:0x0061 */
        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            String title;
            TextView textView;
            super.onPageFinished(webView, str);
            if (webView != null && (title = webView.getTitle()) != null) {
                h0 h0Var = h0.this;
                boolean z = false;
                if (!me.l.t(title, "koocan.com", false, 2, null)) {
                    String url = webView.getUrl();
                    String str2 = "";
                    if (url != null) {
                        kotlin.jvm.internal.k.e(url, "url");
                        String title2 = webView.getTitle();
                        if (title2 == null) {
                            title2 = "";
                        }
                        kotlin.jvm.internal.k.e(title2, "view.title ?: \"\"");
                        if (me.l.t(url, title2, false, 2, null)) {
                            z = true;
                        }
                    }
                    if (!z) {
                        TextView textView2 = (TextView) h0Var.G9(R.id.mTvWebTitle);
                        if (textView2 != null) {
                            String title3 = webView.getTitle();
                            if (title3 != null) {
                                str2 = title3;
                            }
                            textView2.setText(str2);
                        }
                    } else {
                        textView = (TextView) h0Var.G9(R.id.mTvWebTitle);
                        if (textView != null) {
                            textView.setText(" ");
                        }
                    }
                } else {
                    textView = (TextView) h0Var.G9(R.id.mTvWebTitle);
                    if (textView != null) {
                        textView.setText(" ");
                    }
                }
            }
            LoadingView loadingView = (LoadingView) h0.this.G9(R.id.mLoadingView);
            if (loadingView != null) {
                loadingView.setVisibility(8);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            LoadingView loadingView = (LoadingView) h0.this.G9(R.id.mLoadingView);
            if (loadingView != null) {
                loadingView.setVisibility(0);
            }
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
                h0 h0Var = h0.this;
                boolean z = false;
                String str2 = " ";
                if (!me.l.t(str, "koocan.com", false, 2, null)) {
                    if (webView != null && (url = webView.getUrl()) != null) {
                        String title2 = webView.getTitle();
                        if (title2 == null) {
                            title2 = "";
                        }
                        kotlin.jvm.internal.k.e(title2, "view.title ?: \"\"");
                        if (!me.l.t(url, title2, false, 2, null)) {
                            z = true;
                        }
                    }
                    if (z) {
                        TextView textView = (TextView) h0Var.G9(R.id.mTvWebTitle);
                        if (textView != null) {
                            if (webView != null && (title = webView.getTitle()) != null) {
                                str2 = title;
                            }
                            textView.setText(str2);
                            return;
                        }
                        return;
                    }
                }
                TextView textView2 = (TextView) h0Var.G9(R.id.mTvWebTitle);
                if (textView2 != null) {
                    textView2.setText(" ");
                }
            }
        }
    }

    public void C9() {
        this.F0.clear();
    }

    public View G9(int i) {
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

    public /* synthetic */ void Q7() {
        super.Q7();
        C9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I9(h0 h0Var, View view) {
        kotlin.jvm.internal.k.f(h0Var, "this$0");
        h0Var.m9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J9(h0 h0Var, View view, boolean z) {
        kotlin.jvm.internal.k.f(h0Var, "this$0");
        if (z) {
            ((ImageView) h0Var.G9(R.id.mIvClose)).setAlpha(0.5f);
        } else {
            ((ImageView) h0Var.G9(R.id.mIvClose)).setAlpha(1.0f);
        }
    }

    public View N7(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.dialog_float_web, viewGroup, false);
    }

    public void i8(View view, Bundle bundle) {
        kotlin.jvm.internal.k.f(view, "view");
        super.i8(view, bundle);
        H9();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        kotlin.jvm.internal.k.f(dialogInterface, "dialog");
        super.onCancel(dialogInterface);
        int i = R.id.mWvCommon;
        if (((MyWebView) G9(i)).getParent() != null) {
            ViewParent parent = ((MyWebView) G9(i)).getParent();
            kotlin.jvm.internal.k.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView((MyWebView) G9(i));
        }
        ((MyWebView) G9(i)).stopLoading();
        ((MyWebView) G9(i)).getSettings().setJavaScriptEnabled(false);
        ((MyWebView) G9(i)).clearHistory();
        ((MyWebView) G9(i)).clearView();
        ((MyWebView) G9(i)).removeAllViews();
        ((MyWebView) G9(i)).destroy();
    }

    private final void H9() {
        String string;
        Dialog dialogP9 = p9();
        if (dialogP9 != null) {
            dialogP9.setCancelable(true);
        }
        int i = R.id.mWvCommon;
        ((MyWebView) G9(i)).setFocusable(true);
        WebSettings settings = ((MyWebView) G9(i)).getSettings();
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(true);
        settings.setDomStorageEnabled(true);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
        int i2 = R.id.mIvClose;
        ((ImageView) G9(i2)).setOnClickListener(new View.OnClickListener() { // from class: m9.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h0.I9(this.a, view);
            }
        });
        ((ImageView) G9(i2)).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: m9.g0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                h0.J9(this.a, view, z);
            }
        });
        ((MyWebView) G9(i)).setWebViewClient(new b());
        ((MyWebView) G9(i)).setWebChromeClient(new c());
        MyWebView myWebView = (MyWebView) G9(i);
        Bundle bundleE6 = E6();
        if (bundleE6 == null || (string = bundleE6.getString("extra_visit_link")) == null) {
            string = "";
        }
        myWebView.loadUrl(string);
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        y9(1, R.style.VoiceAssistDialog);
    }

    public void e8() {
        Object systemService;
        Window window;
        Window window2;
        Window window3;
        super.e8();
        Dialog dialogP9 = p9();
        if (dialogP9 != null && (window3 = dialogP9.getWindow()) != null) {
            window3.setGravity(17);
        }
        Context contextG6 = G6();
        if (contextG6 != null) {
            systemService = contextG6.getSystemService("window");
        } else {
            systemService = null;
        }
        kotlin.jvm.internal.k.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        int width = windowManager.getDefaultDisplay().getWidth();
        int height = windowManager.getDefaultDisplay().getHeight();
        Dialog dialogP10 = p9();
        if (dialogP10 != null && (window2 = dialogP10.getWindow()) != null) {
            window2.setLayout(width, height);
        }
        Dialog dialogP11 = p9();
        if (dialogP11 != null && (window = dialogP11.getWindow()) != null) {
            window.setWindowAnimations(R.style.DialogBottomAnim);
        }
    }
}
