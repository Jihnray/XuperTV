package eb;

import android.text.TextUtils;
import com.request.bean.RefreshUerInfoPlayEvent;
import core.request.result.CdnListBeanResult;
import core.request.result.GetSlbInfoBeanResultData;
import core.request.result.UrlListBeanResult;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z {
    public static final z a;
    private static final String b;
    private static final Object c;
    private static boolean d;
    private static String e;
    private static String f;
    private static String g;
    private static String h;
    private static GetSlbInfoBeanResultData i;
    private static HashMap<String, List<CdnListBeanResult>> j;
    private static HashMap<String, List<String>> k;
    private static HashMap<a, Integer> l;
    private static HashMap<a, String> m;
    private static HashMap<a, String> n;
    private static String o;
    private static HashMap<String, String> p;

    public enum a {
        LIVE("live"),
        VOD("vod"),
        RECORD("record");

        private String a;

        public final String e() {
            return this.a;
        }

        a(String str) {
            this.a = str;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<a, ObservableSource<? extends List<CdnListBeanResult>>> {
        public static final b e = new b();

        static final class a extends kotlin.jvm.internal.l implements ee.l<CdnListBeanResult, Boolean> {
            final /* synthetic */ a e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(a aVar) {
                super(1);
                this.e = aVar;
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public final Boolean invoke(CdnListBeanResult cdnListBeanResult) {
                kotlin.jvm.internal.k.f(cdnListBeanResult, "it");
                return Boolean.valueOf(kotlin.jvm.internal.k.a(cdnListBeanResult.getTag(), this.e.e()));
            }
        }

        b() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean f(ee.l lVar, Object obj) {
            kotlin.jvm.internal.k.f(lVar, "$tmp0");
            return ((Boolean) lVar.invoke(obj)).booleanValue();
        }

        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public final ObservableSource<? extends List<CdnListBeanResult>> invoke(a aVar) {
            kotlin.jvm.internal.k.f(aVar, "playType");
            GetSlbInfoBeanResultData getSlbInfoBeanResultData = z.i;
            kotlin.jvm.internal.k.c(getSlbInfoBeanResultData);
            Observable observableFromIterable = Observable.fromIterable(getSlbInfoBeanResultData.getCdn_list());
            final a aVar2 = new a(aVar);
            List list = (List) observableFromIterable.filter(new Predicate() { // from class: eb.a0
                public final boolean test(Object obj) {
                    return z.b.f(aVar2, obj);
                }
            }).toList().blockingGet();
            kotlin.jvm.internal.k.e(list, "list");
            ud.j.n(list, new Comparator() { // from class: eb.b0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return z.b.g((CdnListBeanResult) obj, (CdnListBeanResult) obj2);
                }
            });
            return Observable.fromArray(new List[]{list});
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int g(CdnListBeanResult cdnListBeanResult, CdnListBeanResult cdnListBeanResult2) {
            return kotlin.jvm.internal.k.h(cdnListBeanResult.getSerial_number(), cdnListBeanResult2.getSerial_number());
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<List<CdnListBeanResult>, td.t> {
        public static final c e = new c();

        c() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((List) obj);
            return td.t.a;
        }

        public final void b(List<CdnListBeanResult> list) {
            String main_addr;
            String spared_addr;
            String spared_addr_mark;
            String main_addr2;
            String main_addr_mark;
            if (list.size() < 1) {
                return;
            }
            String tag = list.get(0).getTag();
            if (tag == null) {
                tag = "";
            }
            HashMap map = z.j;
            kotlin.jvm.internal.k.e(list, "it");
            map.put(tag, list);
            for (CdnListBeanResult cdnListBeanResult : list) {
                String spared_addr2 = null;
                if (cdnListBeanResult != null) {
                    main_addr = cdnListBeanResult.getMain_addr();
                } else {
                    main_addr = null;
                }
                if (!TextUtils.isEmpty(main_addr)) {
                    HashMap<String, String> mapK = z.a.k();
                    if (cdnListBeanResult != null) {
                        main_addr2 = cdnListBeanResult.getMain_addr();
                    } else {
                        main_addr2 = null;
                    }
                    kotlin.jvm.internal.k.c(main_addr2);
                    if (cdnListBeanResult == null || (main_addr_mark = cdnListBeanResult.getMain_addr_mark()) == null) {
                        main_addr_mark = "";
                    }
                    mapK.put(main_addr2, main_addr_mark);
                }
                if (cdnListBeanResult != null) {
                    spared_addr = cdnListBeanResult.getSpared_addr();
                } else {
                    spared_addr = null;
                }
                if (!TextUtils.isEmpty(spared_addr)) {
                    HashMap<String, String> mapK2 = z.a.k();
                    if (cdnListBeanResult != null) {
                        spared_addr2 = cdnListBeanResult.getSpared_addr();
                    }
                    kotlin.jvm.internal.k.c(spared_addr2);
                    if (cdnListBeanResult == null || (spared_addr_mark = cdnListBeanResult.getSpared_addr_mark()) == null) {
                        spared_addr_mark = "";
                    }
                    mapK2.put(spared_addr2, spared_addr_mark);
                }
            }
            if (wa.b.g(list.get(0).getUrl_list())) {
                ArrayList arrayList = new ArrayList();
                List<UrlListBeanResult> url_list = list.get(0).getUrl_list();
                kotlin.jvm.internal.k.c(url_list);
                for (UrlListBeanResult urlListBeanResult : url_list) {
                    if (wa.b.f(urlListBeanResult.getUrl())) {
                        arrayList.add(urlListBeanResult.getTag());
                    }
                }
                z.k.put(tag, arrayList);
            }
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final d e = new d();

        d() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            z.a.p(true);
        }
    }

    private z() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(boolean z) {
        d = true;
        if (k2.a.a.a().R() && z) {
            re.c.d().m(new RefreshUerInfoPlayEvent());
        }
    }

    public final void h() {
        r(this, null, false, false, 6, null);
        d = false;
    }

    static {
        z zVar = new z();
        a = zVar;
        b = zVar.getClass().getSimpleName();
        c = new Object();
        e = "198.168.1.1:8080";
        f = "198.168.1.1:8080";
        g = "198.168.1.1:8080";
        h = "198.168.1.1:8080";
        j = new HashMap<>();
        k = new HashMap<>();
        l = new HashMap<>();
        m = new HashMap<>();
        n = new HashMap<>();
        o = "";
        p = new HashMap<>();
    }

    public static /* synthetic */ void r(z zVar, GetSlbInfoBeanResultData getSlbInfoBeanResultData, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        zVar.q(getSlbInfoBeanResultData, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObservableSource s(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (ObservableSource) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final List<CdnListBeanResult> i(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "mPlayType");
        List<CdnListBeanResult> list = j.get(aVar.e());
        return list == null ? new ArrayList() : list;
    }

    public final List<String> j(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "mPlayType");
        List<String> list = k.get(aVar.e());
        return list == null ? new ArrayList() : list;
    }

    public final HashMap<String, String> k() {
        return p;
    }

    public final String l() {
        return o;
    }

    public final boolean m(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "type");
        return !wa.b.d(j.get(aVar.e()));
    }

    public final boolean n() {
        return d;
    }

    public final void o(a aVar) {
        kotlin.jvm.internal.k.f(aVar, "type");
        l.put(aVar, 0);
        m.put(aVar, "");
        n.put(aVar, "");
    }

    public final void p(boolean z) {
        d = z;
    }

    public final void q(GetSlbInfoBeanResultData getSlbInfoBeanResultData, boolean z, final boolean z2) {
        String play_params;
        i = getSlbInfoBeanResultData;
        j.clear();
        k.clear();
        if (getSlbInfoBeanResultData == null || (play_params = getSlbInfoBeanResultData.getPlay_params()) == null) {
            play_params = "";
        }
        o = play_params;
        a aVar = a.LIVE;
        o(aVar);
        a aVar2 = a.VOD;
        o(aVar2);
        a aVar3 = a.RECORD;
        o(aVar3);
        GetSlbInfoBeanResultData getSlbInfoBeanResultData2 = i;
        if (wa.b.d(getSlbInfoBeanResultData2 != null ? getSlbInfoBeanResultData2.getCdn_list() : null)) {
            return;
        }
        Observable observableJust = Observable.just(aVar, aVar2, aVar3);
        final b bVar = b.e;
        Observable observableCompose = observableJust.flatMap(new Function() { // from class: eb.v
            public final Object apply(Object obj) {
                return z.s(bVar, obj);
            }
        }).compose(v2.f.c());
        final c cVar = c.e;
        Consumer consumer = new Consumer() { // from class: eb.w
            public final void accept(Object obj) {
                z.t(cVar, obj);
            }
        };
        final d dVar = d.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: eb.x
            public final void accept(Object obj) {
                z.u(dVar, obj);
            }
        }, new Action() { // from class: eb.y
            public final void run() {
                z.v(z2);
            }
        });
    }
}
