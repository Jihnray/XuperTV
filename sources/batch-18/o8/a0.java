package o8;

import android.content.Context;
import android.util.Log;
import cb.u0;
import cb.w1;
import core.request.result.ApkQueryCouponResult;
import core.request.result.ConfigInfoBean;
import core.request.result.GetPackageResult;
import core.request.result.PackageInfo;
import core.request.result.QueryCouponData;
import eb.e0;
import i8.k0;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import va.m0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a0 implements m8.w, va.b, m0, va.d0 {
    private e9.c a;
    private m8.x b;
    private final td.f c;
    private final td.f d;
    private final td.f e;

    static final class a extends kotlin.jvm.internal.l implements ee.a<u0> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final u0 invoke() {
            return new u0(a0.this);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<HashMap<String, List<PackageInfo>>, td.t> {
        final /* synthetic */ ArrayList<k0> f;
        final /* synthetic */ HashMap<String, List<PackageInfo>> g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ArrayList<k0> arrayList, HashMap<String, List<PackageInfo>> map) {
            super(1);
            this.f = arrayList;
            this.g = map;
        }

        public final void b(HashMap<String, List<PackageInfo>> map) {
            a0.this.G3().l4(this.f, this.g);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((HashMap) obj);
            return td.t.a;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final c e = new c();

        c() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return vd.b.a(Integer.valueOf(((k0) t).c()), Integer.valueOf(((k0) t2).c()));
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.a<cb.k0> {
        e() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.k0 invoke() {
            return new cb.k0(a0.this);
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.a<w1> {
        f() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final w1 invoke() {
            return new w1(a0.this);
        }
    }

    public void h2() {
    }

    public a0(e9.c cVar, m8.x xVar) {
        kotlin.jvm.internal.k.f(cVar, "fragment");
        kotlin.jvm.internal.k.f(xVar, "view");
        this.a = cVar;
        this.b = xVar;
        this.c = td.h.a(new a());
        this.d = td.h.a(new e());
        this.e = td.h.a(new f());
    }

    private final u0 B3() {
        return (u0) this.c.getValue();
    }

    private final cb.k0 C3() {
        return (cb.k0) this.d.getValue();
    }

    private final w1 F3() {
        return (w1) this.e.getValue();
    }

    private final void H3(final List<PackageInfo> list) {
        if (list == null || list.isEmpty()) {
            this.b.F4();
            return;
        }
        final HashMap map = new HashMap();
        final ArrayList arrayList = new ArrayList();
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: o8.x
            public final void subscribe(ObservableEmitter observableEmitter) {
                a0.I3(list, map, arrayList, observableEmitter);
            }
        });
        kotlin.jvm.internal.k.e(observableCreate, "create<HashMap<String, M…packageMap)\n            }");
        Observable observableCompose = wa.b.a(observableCreate, this.a.N3()).compose(v2.f.a());
        final b bVar = new b(arrayList, map);
        Consumer consumer = new Consumer() { // from class: o8.y
            public final void accept(Object obj) {
                a0.J3(bVar, obj);
            }
        };
        final c cVar = c.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: o8.z
            public final void accept(Object obj) {
                a0.L3(cVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I3(List list, HashMap map, ArrayList arrayList, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(map, "$packageMap");
        kotlin.jvm.internal.k.f(arrayList, "$arrayTab");
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PackageInfo packageInfo = (PackageInfo) it.next();
            if (!map.containsKey(packageInfo.getLabelTitle())) {
                map.put(packageInfo.getLabelTitle(), new ArrayList());
            }
            List list2 = (List) map.get(packageInfo.getLabelTitle());
            if (list2 != null) {
                list2.add(packageInfo);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String labelRemark = ((PackageInfo) ((List) entry.getValue()).get(0)).getLabelRemark();
            if (labelRemark == null) {
                labelRemark = "";
            }
            arrayList.add(new k0(str, labelRemark, ((PackageInfo) ((List) entry.getValue()).get(0)).getLabelSequence()));
        }
        if (arrayList.size() > 1) {
            ud.p.n(arrayList, new d());
        }
        observableEmitter.onNext(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @Override // m8.w
    public void C2() {
        this.b.c();
        B3().b("2", String.valueOf(m2.c.l(this.a.G6())));
    }

    @Override // va.d0
    public void C4(String str) {
        kotlin.jvm.internal.k.f(str, "bean");
        ca.k.a.g("Properties", str);
        Object objFromJson = v2.d.a().fromJson(str, ConfigInfoBean.class);
        kotlin.jvm.internal.k.e(objFromJson, "jsoner.fromJson(bean, ConfigInfoBean::class.java)");
        ca.w wVar = ca.w.a;
        wVar.R(true);
        wVar.N(true);
        this.b.g1((ConfigInfoBean) objFromJson);
    }

    @Override // va.m0
    public void E3(GetPackageResult getPackageResult) {
        kotlin.jvm.internal.k.f(getPackageResult, "result");
        Log.d("PurchasePresenter", "result: " + getPackageResult.getData() + ";dismissLoadingView");
        this.b.d();
        H3(getPackageResult.getData());
    }

    @Override // va.b
    public void F2(ApkQueryCouponResult apkQueryCouponResult) {
        kotlin.jvm.internal.k.f(apkQueryCouponResult, "apkQueryCouponResult");
        k9.a aVar = k9.a.a;
        QueryCouponData data = apkQueryCouponResult.getData();
        kotlin.jvm.internal.k.c(data);
        aVar.d(data.getCouponCodeList());
        e0 e0Var = e0.a;
        String str = e0Var.o() + "isHasCouponQualification";
        String str2 = e0Var.o() + "couponQualificationTime";
        String str3 = e0Var.o() + "couponQualificationInvalidTime";
        long jCurrentTimeMillis = System.currentTimeMillis();
        QueryCouponData data2 = apkQueryCouponResult.getData();
        String receiveFlag = data2 != null ? data2.getReceiveFlag() : null;
        if (receiveFlag == null || receiveFlag.length() == 0) {
            return;
        }
        QueryCouponData data3 = apkQueryCouponResult.getData();
        kotlin.jvm.internal.k.c(data3);
        boolean zA = kotlin.jvm.internal.k.a(data3.getReceiveFlag(), "1");
        e0Var.Z(zA);
        l2.a aVar2 = l2.a.a;
        d9.b.a aVar3 = d9.b.d;
        aVar2.c(aVar3.a(), str, Boolean.valueOf(zA));
        aVar2.c(aVar3.a(), str2, String.valueOf(jCurrentTimeMillis));
        Context contextA = aVar3.a();
        QueryCouponData data4 = apkQueryCouponResult.getData();
        kotlin.jvm.internal.k.c(data4);
        aVar2.c(contextA, str3, String.valueOf(((long) (data4.getDataCacheTime() * 60)) * 1000));
        this.b.c4(zA);
    }

    public final m8.x G3() {
        return this.b;
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    @Override // va.b
    public void X2(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "errCode");
        k9.a.a.d(null);
        if (str2 != null) {
            e0.a.Z(false);
        }
    }

    @Override // va.d0
    public void d3(int i, String str) {
        this.b.n6(i);
    }

    @Override // va.m0
    public void n0(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.d();
        this.b.n0(str);
    }

    public void q0() {
        String str;
        e0 e0Var = e0.a;
        String str2 = e0Var.o() + "isHasCouponQualification";
        String str3 = e0Var.o() + "couponQualificationTime";
        String str4 = e0Var.o() + "couponQualificationInvalidTime";
        l2.a aVar = l2.a.a;
        d9.b.a aVar2 = d9.b.d;
        if (System.currentTimeMillis() - Long.parseLong((String) aVar.a(aVar2.a(), str3, "0")) < Long.parseLong((String) aVar.a(aVar2.a(), str4, "0"))) {
            e0Var.Z(((Boolean) aVar.a(aVar2.a(), str2, Boolean.FALSE)).booleanValue());
            str = null;
        } else {
            str = "1";
        }
        F3().c(e0Var.o(), e0Var.p(), "0", str);
    }

    @Override // m8.w
    public void getConfig() {
        C3().d();
    }
}
