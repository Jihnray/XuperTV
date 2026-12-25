package ca;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.module.R$string;
import core.request.result.ConfigData;
import core.request.result.ConfigInfoBean;
import core.request.result.ConfigResult;
import core.request.result.EmailSuffixData;
import core.request.result.GetEmailSuffixResult;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w {
    public static final w a;
    private static final String b;
    private static String c;
    private static String d;
    private static String e;
    private static String f;
    private static ConfigInfoBean g;
    private static Disposable h;
    private static int i;
    private static int j;
    private static int k;
    private static volatile long l;
    private static boolean m;
    private static int n;
    private static boolean o;
    private static String p;
    private static String q;
    private static String r;
    private static String s;
    private static String t;
    private static String u;

    static final class a extends kotlin.jvm.internal.l implements ee.l<ConfigResult, td.t> {
        final /* synthetic */ ee.l<String, td.t> e;
        final /* synthetic */ ee.l<String, td.t> f;
        final /* synthetic */ ee.l<String, td.t> g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(ee.l<? super String, td.t> lVar, ee.l<? super String, td.t> lVar2, ee.l<? super String, td.t> lVar3) {
            super(1);
            this.e = lVar;
            this.f = lVar2;
            this.g = lVar3;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ConfigResult) obj);
            return td.t.a;
        }

        public final void b(ConfigResult configResult) {
            String config;
            ConfigData data = configResult.getData();
            if (data != null) {
                config = data.getConfig();
            } else {
                config = null;
            }
            if (config == null) {
                Log.d(w.b, " .doOnNext {：" + configResult);
                w.L(w.a, w.g, this.e, this.f, this.g, false, 16, null);
                return;
            }
            k kVar = k.a;
            ConfigData data2 = configResult.getData();
            kotlin.jvm.internal.k.c(data2);
            String config2 = data2.getConfig();
            kotlin.jvm.internal.k.c(config2);
            kVar.g("Properties", config2);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<ConfigResult, td.t> {
        final /* synthetic */ ee.l<String, td.t> e;
        final /* synthetic */ ee.l<String, td.t> f;
        final /* synthetic */ ee.l<String, td.t> g;
        final /* synthetic */ w h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(ee.l<? super String, td.t> lVar, ee.l<? super String, td.t> lVar2, ee.l<? super String, td.t> lVar3, w wVar) {
            super(1);
            this.e = lVar;
            this.f = lVar2;
            this.g = lVar3;
            this.h = wVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ConfigResult) obj);
            return td.t.a;
        }

        public final void b(ConfigResult configResult) {
            String config;
            boolean z;
            Log.d(w.b, " .subscribe({:" + configResult);
            Gson gsonA = v2.d.a();
            ConfigInfoBean configInfoBean = null;
            String config2 = null;
            configInfoBean = null;
            if (configResult.getData() != null) {
                ConfigData data = configResult.getData();
                if (data != null) {
                    config = data.getConfig();
                } else {
                    config = null;
                }
                if (config != null && config.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    ConfigData data2 = configResult.getData();
                    if (data2 != null) {
                        config2 = data2.getConfig();
                    }
                    configInfoBean = (ConfigInfoBean) gsonA.fromJson(config2, ConfigInfoBean.class);
                }
            }
            w.L(w.a, configInfoBean, this.e, this.f, this.g, false, 16, null);
            synchronized (this.h) {
                w.n = 1;
                td.t tVar = td.t.a;
            }
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        final /* synthetic */ ee.l<String, td.t> f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(ee.l<? super String, td.t> lVar) {
            super(1);
            this.f = lVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
            synchronized (w.this) {
                w.n = 2;
                td.t tVar = td.t.a;
            }
            w.i++;
            String string = ua.c.b.a().getString(R$string.setting_about_email);
            kotlin.jvm.internal.k.e(string, "BaseApp.context.getStrin…ring.setting_about_email)");
            ee.l<String, td.t> lVar = this.f;
            if (lVar != null) {
                lVar.invoke(string);
            }
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<GetEmailSuffixResult, td.t> {
        public static final d e = new d();

        d() {
            super(1);
        }

        public final void b(GetEmailSuffixResult getEmailSuffixResult) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((GetEmailSuffixResult) obj);
            return td.t.a;
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<GetEmailSuffixResult, List<? extends String>> {
        public static final e e = new e();

        e() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final List<String> invoke(GetEmailSuffixResult getEmailSuffixResult) {
            kotlin.jvm.internal.k.f(getEmailSuffixResult, "it");
            EmailSuffixData data = getEmailSuffixResult.getData();
            String emailSuffixStr = data != null ? data.getEmailSuffixStr() : null;
            if (emailSuffixStr != null) {
                return me.l.T(emailSuffixStr, new String[]{","}, false, 0, 6, null);
            }
            return null;
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.l<List<? extends String>, td.t> {
        final /* synthetic */ ee.l<ArrayList<String>, td.t> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(ee.l<? super ArrayList<String>, td.t> lVar) {
            super(1);
            this.e = lVar;
        }

        public final void b(List<String> list) {
            ee.l<ArrayList<String>, td.t> lVar = this.e;
            if (lVar != null) {
                kotlin.jvm.internal.k.d(list, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
                lVar.invoke((ArrayList) list);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((List) obj);
            return td.t.a;
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final g e = new g();

        g() {
            super(1);
        }

        public final void invoke(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }
    }

    private w() {
    }

    private final void K(ConfigInfoBean configInfoBean, ee.l<? super String, td.t> lVar, ee.l<? super String, td.t> lVar2, ee.l<? super String, td.t> lVar3, boolean z) {
        String downloadSpeed;
        String downloadNumber;
        if (!TextUtils.isEmpty(configInfoBean != null ? configInfoBean.getOfficialWebsiteLink() : null) && !z) {
            String officialWebsiteLink = configInfoBean != null ? configInfoBean.getOfficialWebsiteLink() : null;
            e = officialWebsiteLink;
            if (lVar2 != null) {
                kotlin.jvm.internal.k.c(officialWebsiteLink);
                lVar2.invoke(officialWebsiteLink);
            }
        }
        if (!TextUtils.isEmpty(configInfoBean != null ? configInfoBean.getUpdateDownloadUrl() : null) && !z) {
            String updateDownloadUrl = configInfoBean != null ? configInfoBean.getUpdateDownloadUrl() : null;
            f = updateDownloadUrl;
            if (lVar3 != null) {
                kotlin.jvm.internal.k.c(updateDownloadUrl);
                lVar3.invoke(updateDownloadUrl);
            }
        }
        if (TextUtils.isEmpty(configInfoBean != null ? configInfoBean.getCustomerEmail() : null)) {
            String string = ua.c.b.a().getString(R$string.setting_about_email);
            kotlin.jvm.internal.k.e(string, "BaseApp.context.getStrin…ring.setting_about_email)");
            if (lVar != null) {
                lVar.invoke(string);
            }
        } else if (z) {
            String customerEmail = configInfoBean != null ? configInfoBean.getCustomerEmail() : null;
            d = customerEmail;
            if (lVar != null) {
                kotlin.jvm.internal.k.c(customerEmail);
                lVar.invoke(customerEmail);
            }
        } else {
            String customerEmail2 = configInfoBean != null ? configInfoBean.getCustomerEmail() : null;
            c = customerEmail2;
            if (lVar != null) {
                kotlin.jvm.internal.k.c(customerEmail2);
                lVar.invoke(customerEmail2);
            }
        }
        if (configInfoBean != null && (downloadNumber = configInfoBean.getDownloadNumber()) != null && TextUtils.isDigitsOnly(downloadNumber)) {
            k = Integer.parseInt(downloadNumber);
        }
        if (configInfoBean != null && (downloadSpeed = configInfoBean.getDownloadSpeed()) != null && TextUtils.isDigitsOnly(downloadSpeed)) {
            m = true;
            l = Long.parseLong(downloadSpeed) * ((long) 1024);
        }
        if ((configInfoBean != null ? configInfoBean.getDownloadSpeed() : null) == null) {
            m = false;
        }
        f = configInfoBean != null ? configInfoBean.getUpdateDownloadUrl() : null;
        e = configInfoBean != null ? configInfoBean.getOfficialWebsiteLink() : null;
        if (!z) {
            o = true;
        }
        p = configInfoBean != null ? configInfoBean.getWhatsAppA() : null;
        q = configInfoBean != null ? configInfoBean.getWhatsAppB() : null;
        r = configInfoBean != null ? configInfoBean.getWhatsApp1() : null;
        s = configInfoBean != null ? configInfoBean.getDownloadTVUrl() : null;
        t = configInfoBean != null ? configInfoBean.getDownloadApkUrl() : null;
        u = configInfoBean != null ? configInfoBean.getTVtutorialUrl() : null;
    }

    static {
        w wVar = new w();
        a = wVar;
        String simpleName = wVar.getClass().getSimpleName();
        kotlin.jvm.internal.k.e(simpleName, "javaClass.simpleName");
        b = simpleName;
        j = 3;
        k = 5;
        l = 512000L;
        n = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List B(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void L(w wVar, ConfigInfoBean configInfoBean, ee.l lVar, ee.l lVar2, ee.l lVar3, boolean z, int i2, Object obj) {
        wVar.K(configInfoBean, lVar, (i2 & 4) != 0 ? null : lVar2, (i2 & 8) != 0 ? null : lVar3, (i2 & 16) != 0 ? false : z);
    }

    public static /* synthetic */ void O(w wVar, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        wVar.N(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(boolean z) {
        String strF = k.a.f("Properties");
        if (TextUtils.isEmpty(strF)) {
            return;
        }
        ConfigInfoBean configInfoBean = (ConfigInfoBean) v2.d.a().fromJson(strF, ConfigInfoBean.class);
        g = configInfoBean;
        a.K(configInfoBean, null, null, null, !z);
    }

    private final void n(ee.l<? super String, td.t> lVar, ee.l<? super String, td.t> lVar2, ee.l<? super String, td.t> lVar3) {
        Disposable disposable;
        Disposable disposable2 = h;
        boolean z = false;
        if (disposable2 != null && !disposable2.isDisposed()) {
            z = true;
        }
        if (z && (disposable = h) != null) {
            disposable.dispose();
        }
        Observable observableB = db.f.f.a().B();
        final a aVar = new a(lVar, lVar2, lVar3);
        Observable observableCompose = observableB.doOnNext(new Consumer() { // from class: ca.o
            public final void accept(Object obj) {
                w.p(aVar, obj);
            }
        }).compose(v2.f.b());
        final b bVar = new b(lVar, lVar2, lVar3, this);
        Consumer consumer = new Consumer() { // from class: ca.p
            public final void accept(Object obj) {
                w.q(bVar, obj);
            }
        };
        final c cVar = new c(lVar);
        h = observableCompose.subscribe(consumer, new Consumer() { // from class: ca.q
            public final void accept(Object obj) {
                w.r(cVar, obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void o(w wVar, ee.l lVar, ee.l lVar2, ee.l lVar3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            lVar = null;
        }
        if ((i2 & 2) != 0) {
            lVar2 = null;
        }
        if ((i2 & 4) != 0) {
            lVar3 = null;
        }
        wVar.n(lVar, lVar2, lVar3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void w(w wVar, ee.l lVar, ee.l lVar2, ee.l lVar3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            lVar = null;
        }
        if ((i2 & 2) != 0) {
            lVar2 = null;
        }
        if ((i2 & 4) != 0) {
            lVar3 = null;
        }
        wVar.v(lVar, lVar2, lVar3);
    }

    private final void z(ee.l<? super ArrayList<String>, td.t> lVar) {
        Observable observableD = db.f.f.a().D();
        final d dVar = d.e;
        Observable observableDoOnNext = observableD.doOnNext(new Consumer() { // from class: ca.r
            public final void accept(Object obj) {
                w.A(dVar, obj);
            }
        });
        final e eVar = e.e;
        Observable observableCompose = observableDoOnNext.map(new Function() { // from class: ca.s
            public final Object apply(Object obj) {
                return w.B(eVar, obj);
            }
        }).compose(v2.f.b());
        final f fVar = new f(lVar);
        Consumer consumer = new Consumer() { // from class: ca.t
            public final void accept(Object obj) {
                w.C(fVar, obj);
            }
        };
        final g gVar = g.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: ca.u
            public final void accept(Object obj) {
                w.D(gVar, obj);
            }
        });
    }

    public final String E() {
        if (!TextUtils.isEmpty(c)) {
            String str = c;
            kotlin.jvm.internal.k.c(str);
            return str;
        }
        if (TextUtils.isEmpty(d)) {
            String string = ua.c.b.a().getString(R$string.setting_about_email);
            kotlin.jvm.internal.k.e(string, "BaseApp.context.getStrin…ring.setting_about_email)");
            return string;
        }
        String str2 = d;
        kotlin.jvm.internal.k.c(str2);
        return str2;
    }

    public final String F() {
        return !k2.a.a.a().z() ? "" : E();
    }

    public final String G() {
        return u;
    }

    public final String H() {
        return r;
    }

    public final String I() {
        return p;
    }

    public final String J() {
        return q;
    }

    public final boolean M() {
        return o;
    }

    public final void N(final boolean z) {
        v2.g.c("loadCacheConfigInfo", new Runnable() { // from class: ca.v
            @Override // java.lang.Runnable
            public final void run() {
                w.P(z);
            }
        }, false);
    }

    public final void Q(Context context, ee.l<? super ArrayList<String>, td.t> lVar) {
        kotlin.jvm.internal.k.f(context, "context");
        try {
            z(lVar);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void R(boolean z) {
        o = z;
    }

    public final String s() {
        return t;
    }

    public final String t() {
        return s;
    }

    public final String u() {
        return c;
    }

    public final void v(ee.l<? super String, td.t> lVar, ee.l<? super String, td.t> lVar2, ee.l<? super String, td.t> lVar3) {
        if (lVar2 != null) {
            if (TextUtils.isEmpty(e)) {
                o(this, lVar, lVar2, null, 4, null);
                return;
            } else {
                String str = e;
                kotlin.jvm.internal.k.c(str);
                lVar2.invoke(str);
            }
        }
        if (lVar3 != null) {
            if (TextUtils.isEmpty(f)) {
                n(lVar, null, lVar3);
                return;
            } else {
                String str2 = f;
                kotlin.jvm.internal.k.c(str2);
                lVar3.invoke(str2);
            }
        }
        if (!TextUtils.isEmpty(c)) {
            if (lVar != null) {
                String str3 = c;
                kotlin.jvm.internal.k.c(str3);
                lVar.invoke(str3);
                return;
            }
            return;
        }
        if (i >= j) {
            String strE = E();
            if (lVar != null) {
                lVar.invoke(strE);
                return;
            }
            return;
        }
        synchronized (this) {
            if (n != 2) {
                String strE2 = a.E();
                if (lVar != null) {
                    lVar.invoke(strE2);
                }
            } else {
                n = 3;
                td.t tVar = td.t.a;
                o(this, lVar, null, null, 6, null);
            }
        }
    }

    public final String x(String str) {
        kotlin.jvm.internal.k.f(str, "email");
        int iB = me.l.B(str, '@', 0, false, 6, null);
        if (iB == -1) {
            return null;
        }
        String strSubstring = str.substring(iB);
        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public final String y() {
        return e;
    }
}
