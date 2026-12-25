package b1;

import a1.g;
import android.annotation.SuppressLint;
import com.bigbee.bean.request.BBEventRequestBean;
import com.bigbee.bean.request.BBRequestBean;
import com.bigbee.bean.request.CustomizeEventBean;
import com.bigbee.db.EventDbModel;
import com.dcs.bean.OwnHttpException;
import com.google.gson.Gson;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c implements e {
    private x0.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Gson f291c;

    public static final class a extends x2.a<Throwable, Observable<e1.a>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ BBRequestBean f293c;
        final /* synthetic */ String d;
        final /* synthetic */ HashMap<String, String> e;

        a(BBRequestBean bBRequestBean, String str, HashMap<String, String> map) {
            this.f293c = bBRequestBean;
            this.d = str;
            this.e = map;
        }

        @Override // x2.a
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public Observable<e1.a> a(Throwable th) {
            k.f(th, "it");
            if (th instanceof OwnHttpException) {
                int iCode = ((OwnHttpException) th).code();
                boolean z = false;
                if (400 <= iCode && iCode < 500) {
                    z = true;
                }
                if (!z) {
                    Observable<e1.a> observableError = Observable.error(th);
                    k.e(observableError, "{\n                      …it)\n                    }");
                    return observableError;
                }
            }
            g gVarA = g.b.a();
            BBRequestBean bBRequestBean = this.f293c;
            String str = y0.a.f;
            k.e(str, "URL_HOST_BACKUP");
            return gVarA.d(bBRequestBean, str, this.d, "https", "POST", this.e);
        }
    }

    static final class b extends l implements ee.l<e1.a, t> {
        final /* synthetic */ List<EventDbModel> f;
        final /* synthetic */ d g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List<EventDbModel> list, d dVar) {
            super(1);
            this.f = list;
            this.g = dVar;
        }

        public final void b(e1.a aVar) {
            c.this.a.f(this.f);
            List<EventDbModel> list = this.f;
            if (list != null && list.size() > 998) {
                c.this.g();
            }
            d dVar = this.g;
            if (dVar != null) {
                dVar.a(aVar.a());
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((e1.a) obj);
            return t.a;
        }
    }

    /* JADX INFO: renamed from: b1.c$c, reason: collision with other inner class name */
    static final class C0013c extends l implements ee.l<Throwable, t> {
        final /* synthetic */ List<EventDbModel> f;
        final /* synthetic */ d g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0013c(List<EventDbModel> list, d dVar) {
            super(1);
            this.f = list;
            this.g = dVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            c3.k kVar = c3.k.a;
            k.e(th, "it");
            if (kVar.j(th)) {
                w2.a.a.w("tdc", "key_tdc");
            }
            List<EventDbModel> list = this.f;
            if (list != null && list.size() > 998) {
                c.this.g();
            }
            th.printStackTrace();
            d dVar = this.g;
            if (dVar != null) {
                dVar.a(10L);
            }
        }
    }

    protected List<EventDbModel> k() {
        List<EventDbModel> listE;
        synchronized (this) {
            listE = this.a.e();
            t tVar = t.a;
        }
        return listE;
    }

    public c(x0.b bVar) {
        k.f(bVar, "mCollector");
        this.a = bVar;
        String simpleName = c.class.getSimpleName();
        k.e(simpleName, "this.javaClass.simpleName");
        this.f290b = simpleName;
        this.f291c = new Gson();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final List<EventDbModel> j(List<EventDbModel> list) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (EventDbModel eventDbModel : list) {
            if (k.a(eventDbModel.eventId, "app_cast")) {
                String str = eventDbModel.reserveA;
                k.e(str, "it.reserveA");
                if (me.l.t(str, "\"errorCode\",\"value\":\"\"", false, 2, null)) {
                    String str2 = eventDbModel.reserveA;
                    k.e(str2, "it.reserveA");
                    int iC = me.l.C(str2, "transId", 0, false, 6, null);
                    String str3 = eventDbModel.reserveA;
                    k.e(str3, "it.reserveA");
                    int iC2 = me.l.C(str3, "currId", 0, false, 6, null);
                    String str4 = eventDbModel.reserveA;
                    k.e(str4, "it.reserveA");
                    String strSubstring = str4.substring(iC + 18, iC + 54);
                    k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    String str5 = eventDbModel.reserveA;
                    k.e(str5, "it.reserveA");
                    String strSubstring2 = str5.substring(iC2 + 17, iC2 + 18);
                    k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    if (map.get(strSubstring) != null) {
                        String str6 = (String) map2.get(strSubstring);
                        if (str6 == null) {
                            str6 = "0";
                        }
                        if (str6.compareTo(strSubstring2) < 0) {
                        }
                    }
                    map.put(strSubstring, eventDbModel);
                    map2.put(strSubstring, strSubstring2);
                } else {
                    arrayList.add(eventDbModel);
                }
            } else {
                arrayList.add(eventDbModel);
            }
        }
        if (!map.isEmpty()) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(((Map.Entry) it.next()).getValue());
            }
        }
        return arrayList;
    }

    @Override // b1.e
    public void b(EventDbModel eventDbModel) {
        k.f(eventDbModel, "dbModel");
        this.a.b(eventDbModel);
    }

    @Override // b1.e
    public void c(EventDbModel eventDbModel) {
        k.f(eventDbModel, "dbModel");
        this.a.d(eventDbModel);
    }

    public final void g() {
        g1.a aVar = g1.a.a;
        if (aVar.b()) {
            this.a.a();
        }
        aVar.i(false);
    }

    @Override // b1.e
    @SuppressLint({"CheckResult"})
    public void a(d dVar) {
        BBEventRequestBean bBEventRequestBeanC;
        List<EventDbModel> listK = k();
        if (listK == null || g1.g.a(listK) || (bBEventRequestBeanC = this.a.c(j(listK))) == null) {
            return;
        }
        ArrayList<CustomizeEventBean> event = bBEventRequestBeanC.getEvent();
        boolean z = false;
        if (event != null && g1.g.a(event)) {
            z = true;
        }
        if (z) {
            return;
        }
        BBRequestBean bBRequestBean = new BBRequestBean(bBEventRequestBeanC);
        HashMap map = new HashMap();
        map.put("Content-type", "application/json;charset=utf-8");
        g gVarA = g.b.a();
        String str = y0.a.e;
        k.e(str, "URL_HOST_MAIN");
        Observable observableOnErrorResumeNext = gVarA.d(bBRequestBean, str, "/tdc/v2/report", "https", "POST", map).onErrorResumeNext(new a(bBRequestBean, "/tdc/v2/report", map));
        c1.a.C0018a c0018a = c1.a.f356b;
        Observable observableObserveOn = observableOnErrorResumeNext.subscribeOn(Schedulers.from(c0018a.a().c())).observeOn(Schedulers.from(c0018a.a().c()));
        final b bVar = new b(listK, dVar);
        Consumer consumer = new Consumer() { // from class: b1.a
            public final void accept(Object obj) {
                c.h(bVar, obj);
            }
        };
        final C0013c c0013c = new C0013c(listK, dVar);
        observableObserveOn.subscribe(consumer, new Consumer() { // from class: b1.b
            public final void accept(Object obj) {
                c.i(c0013c, obj);
            }
        });
    }
}
