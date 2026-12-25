package o0;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.ImageView;
import com.advertlib.bean.AdInfo;
import com.advertlib.bean.AdInfoWrapper;
import com.advertlib.bean.AdReportBean;
import com.advertlib.bean.AdReportBeanWrapper;
import com.advertlib.bean.AdReportRequest;
import com.advertlib.bean.AdvertBean;
import com.advertlib.bean.AdvertPosition;
import com.advertlib.bean.AdvertResult;
import com.advertlib.bean.ReportResult;
import com.advertlib.bean.TimeInfoBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import me.jessyan.autosize.BuildConfig;
import okhttp3.ConnectionPool;
import okhttp3.Dns;
import okhttp3.Interceptor;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o {
    private static TimeInfoBean c;
    private static TimeInfoBean d;
    private static Disposable f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static String f52n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static String f53o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static Dns f54p;
    private static Interceptor q;
    private static HashMap<String, Boolean> r;
    private static HashMap<String, ArrayList<r0.a>> s;
    private static g t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final td.f f55u;
    private static a v;
    private static final td.f w;
    private static AdvertResult x;
    public static final o a = new o();
    private static final String b = s.class.getSimpleName();
    private static final long e = 15L;
    private static r0.c g = new r0.d();
    private static r0.e h = new r0.e();
    private static final String i = "ad_exist_status";
    private static final String j = "apk_booting";
    private static final ScheduledThreadPoolExecutor k = v2.g.d();
    private static HashMap<String, List<AdInfo>> l = new HashMap<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static Handler f51m = new Handler(Looper.getMainLooper());

    public interface a {
        String a();

        String b();

        void onBusinessFailure();
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<t0.b> {
        public static final b e = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final t0.b invoke() {
            String strB;
            String strA;
            o oVar = o.a;
            a aVarU = oVar.U();
            String str = BuildConfig.FLAVOR;
            if (aVarU == null || (strB = aVarU.b()) == null) {
                strB = BuildConfig.FLAVOR;
            }
            a aVarU2 = oVar.U();
            if (aVarU2 != null && (strA = aVarU2.a()) != null) {
                str = strA;
            }
            Dns dnsQ = oVar.Q();
            Interceptor interceptorS = oVar.S();
            ConnectionPool connectionPoolA = r2.a.a();
            kotlin.jvm.internal.k.e(connectionPoolA, "getConnectionPool()");
            return new t0.b(strB, str, dnsQ, interceptorS, connectionPoolA);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<List<AdInfoWrapper>, t> {
        final /* synthetic */ r0.f e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(r0.f fVar) {
            super(1);
            this.e = fVar;
        }

        public final void b(List<AdInfoWrapper> list) {
            this.e.a(list);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((List) obj);
            return t.a;
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        final /* synthetic */ r0.f e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(r0.f fVar) {
            super(1);
            this.e = fVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
            this.e.a(new ArrayList());
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.a<HashMap<String, s0.a>> {
        public static final f e = new f();

        f() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final HashMap<String, s0.a> invoke() {
            HashMap<String, s0.a> map = new HashMap<>();
            map.put("picture", new s0.c());
            map.put("video", new s0.f(o.a.N()));
            return map;
        }
    }

    public static final class g implements r0.a {
        g() {
        }

        @Override // r0.a
        public void a(String str) {
            kotlin.jvm.internal.k.f(str, "mediaType");
            o.r.put(str, Boolean.TRUE);
            ArrayList arrayList = (ArrayList) o.s.remove(str);
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((r0.a) it.next()).a(str);
                }
            }
            if (arrayList != null) {
                arrayList.clear();
            }
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        public static final h e = new h();

        h() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            a aVarU = o.a.U();
            if (aVarU != null) {
                aVarU.onBusinessFailure();
            }
        }
    }

    static final class i extends kotlin.jvm.internal.l implements ee.l<ReportResult, t> {
        final /* synthetic */ List<Integer> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(List<Integer> list) {
            super(1);
            this.e = list;
        }

        public final void b(ReportResult reportResult) {
            s.a.d(this.e);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ReportResult) obj);
            return t.a;
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        public static final j e = new j();

        j() {
            super(1);
        }

        public final void invoke(Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }
    }

    static final class k extends kotlin.jvm.internal.l implements ee.l<AdvertResult, t> {
        final /* synthetic */ Context e;
        final /* synthetic */ boolean f;
        final /* synthetic */ r0.b g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Context context, boolean z, r0.b bVar) {
            super(1);
            this.e = context;
            this.f = z;
            this.g = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(r0.b bVar) {
            if (bVar != null) {
                bVar.b(true);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            d((AdvertResult) obj);
            return t.a;
        }

        public final void d(AdvertResult advertResult) {
            boolean z;
            o.x = advertResult;
            u0.f.a.c(this.e, o.j, BuildConfig.FLAVOR);
            HashMap map = new HashMap();
            List<AdvertPosition> ad_positions = advertResult.getAd_positions();
            if (ad_positions != null) {
                Context context = this.e;
                boolean z2 = this.f;
                for (AdvertPosition advertPosition : ad_positions) {
                    String ad_type = advertPosition.getAd_type();
                    boolean z3 = false;
                    if (ad_type != null && ad_type.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        List ads = advertPosition.getAds();
                        if (ads != null && !ads.isEmpty()) {
                            z3 = true;
                        }
                        if (z3) {
                            String ad_type2 = advertPosition.getAd_type();
                            kotlin.jvm.internal.k.c(ad_type2);
                            List ads2 = advertPosition.getAds();
                            kotlin.jvm.internal.k.c(ads2);
                            map.put(ad_type2, ads2);
                            String ad_type3 = advertPosition.getAd_type();
                            if (kotlin.jvm.internal.k.a(o.j, ad_type3)) {
                                Gson gson = new Gson();
                                List ads3 = advertPosition.getAds();
                                kotlin.jvm.internal.k.c(ads3);
                                u0.f.a.c(context, o.j, gson.toJson(ads3));
                            }
                            if (z2) {
                                o oVar = o.a;
                                kotlin.jvm.internal.k.c(ad_type3);
                                List ads4 = advertPosition.getAds();
                                kotlin.jvm.internal.k.c(ads4);
                                oVar.A(context, ad_type3, ads4);
                            }
                        }
                    }
                }
            }
            o.l = map;
            Handler handlerV = o.a.V();
            final r0.b bVar = this.g;
            handlerV.post(new Runnable() { // from class: o0.p
                @Override // java.lang.Runnable
                public final void run() {
                    o.k.e(bVar);
                }
            });
            if (!map.isEmpty()) {
                Context context2 = this.e;
                r0.b bVar2 = this.g;
                for (Map.Entry entry : map.entrySet()) {
                    for (AdInfo adInfo : (Iterable) entry.getValue()) {
                        s0.a aVar = (s0.a) o.a.T().get(adInfo.getMedia_type());
                        if (aVar != null) {
                            aVar.b(context2, (String) entry.getKey(), adInfo, bVar2);
                        }
                    }
                }
            }
        }
    }

    static final class l extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        public static final l e = new l();

        l() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            a aVarU = o.a.U();
            if (aVarU != null) {
                aVarU.onBusinessFailure();
            }
        }
    }

    static final class m extends kotlin.jvm.internal.l implements ee.l<AdvertResult, t> {
        final /* synthetic */ Context e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(Context context) {
            super(1);
            this.e = context;
        }

        public final void b(AdvertResult advertResult) {
            o oVar = o.a;
            oVar.R().a("picture");
            Long timestamp = advertResult.getTimestamp();
            o.c = new TimeInfoBean(timestamp != null ? timestamp.longValue() : System.currentTimeMillis(), SystemClock.elapsedRealtime());
            s.a.c();
            Context applicationContext = this.e.getApplicationContext();
            kotlin.jvm.internal.k.e(applicationContext, "context.applicationContext");
            Integer reporting_interval = advertResult.getReporting_interval();
            oVar.s0(applicationContext, reporting_interval != null ? reporting_interval.intValue() : o.e);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((AdvertResult) obj);
            return t.a;
        }
    }

    static final class n extends kotlin.jvm.internal.l implements ee.l<Throwable, t> {
        final /* synthetic */ r0.b e;
        final /* synthetic */ Context f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(r0.b bVar, Context context) {
            super(1);
            this.e = bVar;
            this.f = context;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            r0.b bVar = this.e;
            if (bVar != null) {
                bVar.b(false);
            }
            o.a.a0(this.f);
        }
    }

    /* JADX INFO: renamed from: o0.o$o, reason: collision with other inner class name */
    static final class C0006o extends kotlin.jvm.internal.l implements ee.l<Long, t> {
        final /* synthetic */ Context e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0006o(Context context) {
            super(1);
            this.e = context;
        }

        public final void b(Long l) {
            o.a.a0(this.e);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Long) obj);
            return t.a;
        }
    }

    private o() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(Context context, String str, List<AdInfo> list) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        if (sharedPreferences.getAll().isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Map<String, ?> all = sharedPreferences.getAll();
        kotlin.jvm.internal.k.e(all, "sp.all");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    editorEdit.remove(entry.getKey());
                    break;
                }
            } while (!kotlin.jvm.internal.k.a(entry.getKey(), ((AdInfo) it.next()).getAd_id()));
        }
        editorEdit.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(Context context, String str, String str2, boolean z, String str3, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(context, "$context");
        kotlin.jvm.internal.k.f(str, "$adType");
        kotlin.jvm.internal.k.f(str2, "$userIdentity");
        kotlin.jvm.internal.k.f(str3, "$hasPay");
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        u0.g gVar = u0.g.a;
        List<AdInfo> listB = a.B(str);
        TimeInfoBean timeInfoBean = c;
        ArrayList arrayListC = gVar.c(context, str, listB, str2, timeInfoBean != null ? TimeInfoBean.getCurrTime$default(timeInfoBean, 0L, 1, null) : 0L, z, str3);
        if (arrayListC == null || arrayListC.isEmpty()) {
            observableEmitter.onNext(new ArrayList());
            observableEmitter.onComplete();
            return;
        }
        int size = arrayListC.size();
        ArrayList arrayList = new ArrayList();
        if (1 <= size) {
            int i2 = 1;
            while (true) {
                List<AdInfo> listA = r0.c.a.a(g, str, arrayListC, null, 4, null);
                if (listA != null) {
                    for (AdInfo adInfo : listA) {
                        s0.a aVar = a.T().get(adInfo.getMedia_type());
                        File fileA = aVar != null ? aVar.a(context, str, adInfo) : null;
                        if (fileA != null) {
                            String absolutePath = fileA.getAbsolutePath();
                            kotlin.jvm.internal.k.e(absolutePath, "cacheFile.absolutePath");
                            arrayList.add(new AdInfoWrapper(adInfo, absolutePath));
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        observableEmitter.onNext(arrayList);
                        observableEmitter.onComplete();
                        return;
                    }
                }
                if (i2 == size) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        observableEmitter.onNext(new ArrayList());
        observableEmitter.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(final Context context, String str, final AdInfo adInfo, final ImageView imageView, final Integer num, final ee.l lVar, final Integer num2, final boolean z, final int i2) {
        kotlin.jvm.internal.k.f(context, "$context");
        kotlin.jvm.internal.k.f(str, "$adType");
        kotlin.jvm.internal.k.f(imageView, "$iv");
        s0.a aVar = a.T().get("picture");
        final File fileA = aVar != null ? aVar.a(context, str, adInfo) : null;
        f51m.post(new Runnable() { // from class: o0.f
            @Override // java.lang.Runnable
            public final void run() {
                o.r0(context, imageView, adInfo, fileA, num, lVar, num2, z, i2);
            }
        });
    }

    public final List<AdInfo> J(Context context, String str, String str2, String str3, boolean z, String str4) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "adType");
        kotlin.jvm.internal.k.f(str2, "mediaType");
        kotlin.jvm.internal.k.f(str3, "userIdentity");
        kotlin.jvm.internal.k.f(str4, "hasPay");
        List<AdInfo> list = l.get(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        r0.e eVar = h;
        TimeInfoBean timeInfoBean = c;
        return eVar.a(context, str, list, str2, str3, timeInfoBean != null ? TimeInfoBean.getCurrTime$default(timeInfoBean, 0L, 1, null) : 0L, z, str4);
    }

    public final void f0(Context context, String str, String str2, String str3, String str4, String str5, Dns dns, r0.b bVar, String str6, boolean z, Interceptor interceptor, a aVar) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str2, "userId");
        kotlin.jvm.internal.k.f(str3, "channel");
        kotlin.jvm.internal.k.f(dns, "dns");
        kotlin.jvm.internal.k.f(str6, "ad_version");
        kotlin.jvm.internal.k.f(aVar, "requestCallback");
        String str7 = Build.VERSION.RELEASE;
        kotlin.jvm.internal.k.e(str7, "RELEASE");
        String str8 = str == null ? BuildConfig.FLAVOR : str;
        String language = Locale.getDefault().getLanguage();
        kotlin.jvm.internal.k.e(language, "getDefault().language");
        String packageName = context.getPackageName();
        kotlin.jvm.internal.k.e(packageName, "context.packageName");
        AdvertBean advertBean = new AdvertBean("android", str7, str6, str8, language, "jpg/png/bmp", "mp4/rmvb/flv", packageName, String.valueOf(u0.g.a.b(context)), str3, str4 == null ? BuildConfig.FLAVOR : str4, str5 == null ? BuildConfig.FLAVOR : str5);
        f52n = str;
        f53o = str2;
        f54p = dns;
        q = interceptor;
        v = aVar;
        N().h(aVar.b(), aVar.a());
        Observable observableSubscribeOn = N().c(advertBean).subscribeOn(Schedulers.io());
        final k kVar = new k(context, z, bVar);
        Observable observableDoOnNext = observableSubscribeOn.doOnNext(new Consumer() { // from class: o0.g
            public final void accept(Object obj) {
                o.h0(kVar, obj);
            }
        });
        final l lVar = l.e;
        Observable observableObserveOn = observableDoOnNext.doOnError(new Consumer() { // from class: o0.h
            public final void accept(Object obj) {
                o.i0(lVar, obj);
            }
        }).observeOn(AndroidSchedulers.mainThread());
        final m mVar = new m(context);
        Consumer consumer = new Consumer() { // from class: o0.i
            public final void accept(Object obj) {
                o.j0(mVar, obj);
            }
        };
        final n nVar = new n(bVar, context);
        observableObserveOn.subscribe(consumer, new Consumer() { // from class: o0.j
            public final void accept(Object obj) {
                o.k0(nVar, obj);
            }
        });
    }

    public final void o0(final Context context, final ImageView imageView, final String str, final AdInfo adInfo, final Integer num, final ee.l<? super Boolean, t> lVar, final Integer num2, final boolean z, final int i2) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(imageView, "iv");
        kotlin.jvm.internal.k.f(str, "adType");
        if (adInfo == null || m0.b.a.a(context)) {
            return;
        }
        v2.g.c("showAdGetCache", new Runnable() { // from class: o0.a
            @Override // java.lang.Runnable
            public final void run() {
                o.q0(context, str, adInfo, imageView, num, lVar, num2, z, i2);
            }
        }, false);
    }

    public static final class e extends TypeToken<List<AdInfo>> {
        e() {
        }
    }

    static {
        Dns dns = Dns.SYSTEM;
        kotlin.jvm.internal.k.e(dns, "SYSTEM");
        f54p = dns;
        r = new HashMap<>();
        s = new HashMap<>();
        t = new g();
        f55u = td.g.a(f.e);
        w = td.g.a(b.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static /* synthetic */ ArrayList M(o oVar, Context context, String str, String str2, String str3, boolean z, String str4, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str3 = "picture";
        }
        return oVar.L(context, str, str2, str3, (i2 & 16) != 0 ? false : z, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final t0.b N() {
        return (t0.b) w.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HashMap<String, s0.a> T() {
        return (HashMap) f55u.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0(final Context context) {
        k.execute(new v2.g.e("report ad", new Runnable() { // from class: o0.n
            @Override // java.lang.Runnable
            public final void run() {
                o.b0(context);
            }
        }, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(Context context) {
        kotlin.jvm.internal.k.f(context, "$context");
        List<AdReportBeanWrapper> listF = s.a.f(context);
        ArrayList arrayList = new ArrayList();
        if (listF == null || listF.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AdReportBeanWrapper adReportBeanWrapper : listF) {
            arrayList.add(Integer.valueOf(adReportBeanWrapper.getId()));
            if (!kotlin.jvm.internal.k.a(adReportBeanWrapper.getBean().getAd_id(), "0") || adReportBeanWrapper.getBean().getGame_stay_time() <= 0) {
                String str = adReportBeanWrapper.getBean().getAd_id() + adReportBeanWrapper.getBean().getUser_name() + adReportBeanWrapper.getBean().getAd_type();
                AdReportBean adReportBean = (AdReportBean) linkedHashMap.get(str);
                if (adReportBean == null) {
                    AdReportBean bean = adReportBeanWrapper.getBean();
                    String str2 = f52n;
                    if (str2 == null) {
                        str2 = "unknown";
                    }
                    bean.setSn(str2);
                    AdReportBean bean2 = adReportBeanWrapper.getBean();
                    String str3 = f53o;
                    bean2.setUser_id(str3 != null ? str3 : "unknown");
                    AdReportBean bean3 = adReportBeanWrapper.getBean();
                    String packageName = context.getPackageName();
                    kotlin.jvm.internal.k.e(packageName, "context.packageName");
                    bean3.setApp_id(packageName);
                    linkedHashMap.put(str, adReportBeanWrapper.getBean());
                    arrayList2.add(adReportBeanWrapper.getBean());
                } else {
                    adReportBean.setDisplay_times(adReportBean.getDisplay_times() + adReportBeanWrapper.getBean().getDisplay_times());
                    adReportBean.setClick_times(adReportBean.getClick_times() + adReportBeanWrapper.getBean().getClick_times());
                    if (adReportBeanWrapper.getBean().getLast_update_timestamp() > adReportBean.getLast_update_timestamp()) {
                        adReportBean.setLast_update_timestamp(adReportBeanWrapper.getBean().getLast_update_timestamp());
                    }
                }
            } else {
                AdReportBean bean4 = adReportBeanWrapper.getBean();
                String str4 = f52n;
                if (str4 == null) {
                    str4 = "unknown";
                }
                bean4.setSn(str4);
                AdReportBean bean5 = adReportBeanWrapper.getBean();
                String str5 = f53o;
                bean5.setUser_id(str5 != null ? str5 : "unknown");
                AdReportBean bean6 = adReportBeanWrapper.getBean();
                String packageName2 = context.getPackageName();
                kotlin.jvm.internal.k.e(packageName2, "context.packageName");
                bean6.setApp_id(packageName2);
                arrayList2.add(adReportBeanWrapper.getBean());
            }
        }
        Observable observableI = a.N().i(new AdReportRequest(arrayList2));
        final h hVar = h.e;
        Observable observableSubscribeOn = observableI.doOnError(new Consumer() { // from class: o0.c
            public final void accept(Object obj) {
                o.c0(hVar, obj);
            }
        }).subscribeOn(Schedulers.io());
        final i iVar = new i(arrayList);
        Consumer consumer = new Consumer() { // from class: o0.d
            public final void accept(Object obj) {
                o.d0(iVar, obj);
            }
        };
        final j jVar = j.e;
        observableSubscribeOn.subscribe(consumer, new Consumer() { // from class: o0.e
            public final void accept(Object obj) {
                o.e0(jVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c0(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d0(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(Context context, ImageView imageView, AdInfo adInfo, File file, Integer num, ee.l lVar, Integer num2, boolean z, int i2) {
        kotlin.jvm.internal.k.f(context, "$context");
        kotlin.jvm.internal.k.f(imageView, "$iv");
        m0.b bVar = m0.b.a;
        String url = adInfo.getUrl();
        if (url == null) {
            url = BuildConfig.FLAVOR;
        }
        bVar.h(context, imageView, url, file, num, lVar, num2, z, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0(Context context, long j2) {
        Disposable disposable;
        Disposable disposable2 = f;
        if (!(disposable2 != null ? disposable2.isDisposed() : true) && (disposable = f) != null) {
            disposable.dispose();
        }
        Observable observableInterval = Observable.interval(0L, j2, TimeUnit.MINUTES);
        final C0006o c0006o = new C0006o(context);
        f = observableInterval.subscribe(new Consumer() { // from class: o0.b
            public final void accept(Object obj) {
                o.t0(c0006o, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final List<AdInfo> B(String str) {
        if (str == null) {
            return null;
        }
        return l.get(str);
    }

    public final List<AdInfo> C(Context context, String str, String str2, boolean z, String str3) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str2, "userIdentity");
        kotlin.jvm.internal.k.f(str3, "hasPay");
        if (str == null) {
            return null;
        }
        u0.g gVar = u0.g.a;
        List<AdInfo> list = l.get(str);
        TimeInfoBean timeInfoBean = c;
        return gVar.c(context, str, list, str2, timeInfoBean != null ? TimeInfoBean.getCurrTime$default(timeInfoBean, 0L, 1, null) : 0L, z, str3);
    }

    public final void E(final Context context, final String str, r0.f fVar, final String str2, final boolean z, final String str3) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "adType");
        kotlin.jvm.internal.k.f(fVar, "callback");
        kotlin.jvm.internal.k.f(str2, "userIdentity");
        kotlin.jvm.internal.k.f(str3, "hasPay");
        Observable observableObserveOn = Observable.create(new ObservableOnSubscribe() { // from class: o0.k
            public final void subscribe(ObservableEmitter observableEmitter) {
                o.G(context, str, str2, z, str3, observableEmitter);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final c cVar = new c(fVar);
        Consumer consumer = new Consumer() { // from class: o0.l
            public final void accept(Object obj) {
                o.H(cVar, obj);
            }
        };
        final d dVar = new d(fVar);
        observableObserveOn.subscribe(consumer, new Consumer() { // from class: o0.m
            public final void accept(Object obj) {
                o.I(dVar, obj);
            }
        });
    }

    public final ArrayList<AdInfo> L(Context context, String str, String str2, String str3, boolean z, String str4) {
        ArrayList<AdInfo> arrayList;
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "adType");
        kotlin.jvm.internal.k.f(str2, "userIdentity");
        kotlin.jvm.internal.k.f(str3, "mediaType");
        kotlin.jvm.internal.k.f(str4, "hasPay");
        List<AdInfo> list = l.get(str);
        int i2 = 1;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList<AdInfo> arrayList2 = new ArrayList<>();
        for (AdInfo adInfo : list) {
            if (kotlin.jvm.internal.k.a(adInfo.getMedia_type(), str3)) {
                u0.g gVar = u0.g.a;
                TimeInfoBean timeInfoBean = c;
                long currTime$default = timeInfoBean != null ? TimeInfoBean.getCurrTime$default(timeInfoBean, 0L, i2, null) : 0L;
                arrayList = arrayList2;
                AdInfo adInfoA = gVar.a(context, str, adInfo, str2, currTime$default, z, str4);
                if (adInfoA != null) {
                    arrayList.add(adInfoA);
                }
            } else {
                arrayList = arrayList2;
            }
            arrayList2 = arrayList;
            i2 = 1;
        }
        ArrayList<AdInfo> arrayList3 = arrayList2;
        if (arrayList3.size() > 0) {
            return arrayList3;
        }
        return null;
    }

    public final AdInfo O(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "adType");
        kotlin.jvm.internal.k.f(str2, "mediaType");
        List<AdInfo> list = l.get(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return g.b(str, list, str2);
    }

    public final List<AdInfo> P(Context context, String str) {
        List list;
        kotlin.jvm.internal.k.f(context, "context");
        u0.f fVar = u0.f.a;
        String str2 = j;
        String str3 = (String) fVar.a(context, str2, BuildConfig.FLAVOR);
        if (!(str3.length() > 0) || (list = (List) new Gson().fromJson(str3, new e().getType())) == null || list.isEmpty()) {
            return null;
        }
        return g.a(str2, list, str);
    }

    public final Dns Q() {
        return f54p;
    }

    public final r0.a R() {
        return t;
    }

    public final Interceptor S() {
        return q;
    }

    public final a U() {
        return v;
    }

    public final Handler V() {
        return f51m;
    }

    public final ScheduledThreadPoolExecutor W() {
        return k;
    }

    public final TimeInfoBean X() {
        TimeInfoBean timeInfoBean = c;
        return timeInfoBean != null ? timeInfoBean : d;
    }

    public final void Y(AdInfo adInfo) {
        kotlin.jvm.internal.k.f(adInfo, "adInfo");
        h.b(adInfo);
    }

    public final void Z(AdInfo adInfo) {
        kotlin.jvm.internal.k.f(adInfo, "adInfo");
        g.c(adInfo);
    }

    public final void l0(Context context, String str, String str2) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "ad_type");
        kotlin.jvm.internal.k.f(str2, "ad_id");
        u0.f fVar = u0.f.a;
        TimeInfoBean timeInfoBean = c;
        fVar.d(context, str, str2, Long.valueOf(timeInfoBean != null ? TimeInfoBean.getCurrTime$default(timeInfoBean, 0L, 1, null) : 0L));
    }

    public final void m0(Dns dns) {
        kotlin.jvm.internal.k.f(dns, "<set-?>");
        f54p = dns;
    }

    public final void n0(Interceptor interceptor) {
        q = interceptor;
    }
}
