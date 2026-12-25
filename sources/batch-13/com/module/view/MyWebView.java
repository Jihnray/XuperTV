package com.module.view;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;
import me.jessyan.autosize.AutoSizeCompat;
import me.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MyWebView extends WebView {
    public static final a b = new a(null);
    private static final String c = "MyWebView";
    private static boolean d;
    public Map<Integer, View> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Context b(Context context) {
            int i = Build.VERSION.SDK_INT;
            if (i < 21 || i >= 23) {
                return context;
            }
            Context contextCreateConfigurationContext = context.createConfigurationContext(new Configuration());
            k.e(contextCreateConfigurationContext, "context.createConfigurat…nContext(Configuration())");
            return contextCreateConfigurationContext;
        }

        public final boolean c() {
            return MyWebView.d;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MyWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        k.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyWebView(Context context, AttributeSet attributeSet, int i) {
        super(b.b(context), attributeSet, i);
        k.f(context, "context");
        this.a = new LinkedHashMap();
    }

    @Override // android.webkit.WebView, android.view.View
    public void setOverScrollMode(int i) {
        try {
            super.setOverScrollMode(i);
            Log.w(c, "setOverScrollMode not found WebView component. Please make human judgment and deal with it");
        } catch (Throwable th) {
            String stackTraceString = Log.getStackTraceString(th);
            k.e(stackTraceString, "getStackTraceString(e)");
            if (!l.t(stackTraceString, "android.content.pm.PackageManager$NameNotFoundException", false, 2, null) && !l.t(stackTraceString, "java.lang.RuntimeException: Cannot load WebView", false, 2, null) && !l.t(stackTraceString, "android.webkit.WebViewFactory$MissingWebViewPackageException: Failed to load WebView provider: No WebView installed", false, 2, null)) {
                throw th;
            }
            th.printStackTrace();
            d = true;
            Log.w(c, "not found WebView component. Please make human judgment and deal with it");
        }
        AutoSizeCompat.autoConvertDensityOfGlobal(getResources());
    }

    public /* synthetic */ MyWebView(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
