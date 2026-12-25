package o8;

import android.content.Context;
import android.text.TextUtils;
import cb.w1;
import cb.x1;
import com.module.event.UpdateCouponReceiveStatus;
import core.request.result.ApkQueryCouponResult;
import core.request.result.ApkReceiveCouponResult;
import core.request.result.AvailableCouponCodeList;
import core.request.result.CouponCodeList;
import core.request.result.QueryCouponData;
import eb.e0;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h implements m8.e, va.b, va.c {
    private e9.c a;
    private m8.f b;
    private x1 c;
    private w1 d;
    private Map<String, Boolean> e;

    public static final class a implements Observer<List<AvailableCouponCodeList>> {
        public void onComplete() {
        }

        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
        }

        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.k.f(disposable, "d");
        }

        a() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onNext(List<AvailableCouponCodeList> list) {
            kotlin.jvm.internal.k.f(list, "sortedAvailableList");
            h.this.F3().F0(list);
        }
    }

    public static final class b implements Observer<List<CouponCodeList>> {
        public void onComplete() {
        }

        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
        }

        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.k.f(disposable, "d");
        }

        b() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onNext(List<CouponCodeList> list) {
            kotlin.jvm.internal.k.f(list, "sortedList");
            h.this.F3().h2(null);
        }
    }

    public static final class c implements Observer<List<CouponCodeList>> {
        public void onComplete() {
        }

        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
        }

        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.k.f(disposable, "d");
        }

        c() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void onNext(List<CouponCodeList> list) {
            kotlin.jvm.internal.k.f(list, "sortedList");
            h.this.F3().h2(list);
        }
    }

    public void h2() {
    }

    public void q0() {
    }

    public h(e9.c cVar, m8.f fVar) {
        kotlin.jvm.internal.k.f(cVar, "fragment");
        kotlin.jvm.internal.k.f(fVar, "view");
        this.a = cVar;
        this.b = fVar;
        this.e = new LinkedHashMap();
    }

    private final List<AvailableCouponCodeList> G3(List<AvailableCouponCodeList> list) {
        return (list == null || list.isEmpty()) ? list : ud.t.U(ud.t.O(list, new Comparator() { // from class: o8.g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return h.H3((AvailableCouponCodeList) obj, (AvailableCouponCodeList) obj2);
            }
        }));
    }

    private final List<CouponCodeList> I3(List<CouponCodeList> list) {
        return (list == null || list.isEmpty()) ? list : ud.t.U(ud.t.O(list, new Comparator() { // from class: o8.f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return h.J3((CouponCodeList) obj, (CouponCodeList) obj2);
            }
        }));
    }

    private final void L3(final List<AvailableCouponCodeList> list) {
        Observable.create(new ObservableOnSubscribe() { // from class: o8.e
            public final void subscribe(ObservableEmitter observableEmitter) {
                h.O3(this.a, list, observableEmitter);
            }
        }).compose(this.a.N3()).observeOn(AndroidSchedulers.mainThread()).subscribe(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O3(h hVar, List list, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(hVar, "this$0");
        kotlin.jvm.internal.k.f(list, "$receiveCouponCodeList");
        kotlin.jvm.internal.k.f(observableEmitter, "emitter");
        List<AvailableCouponCodeList> listG3 = hVar.G3(list);
        kotlin.jvm.internal.k.c(listG3);
        observableEmitter.onNext(listG3);
    }

    private final void P3(final List<CouponCodeList> list) {
        if (list == null || list.isEmpty()) {
            Observable.create(new ObservableOnSubscribe() { // from class: o8.c
                public final void subscribe(ObservableEmitter observableEmitter) {
                    h.Q3(this.a, list, observableEmitter);
                }
            }).compose(this.a.N3()).observeOn(AndroidSchedulers.mainThread()).subscribe(new b());
        } else {
            Observable.create(new ObservableOnSubscribe() { // from class: o8.d
                public final void subscribe(ObservableEmitter observableEmitter) {
                    h.S3(this.a, list, observableEmitter);
                }
            }).compose(this.a.N3()).observeOn(AndroidSchedulers.mainThread()).subscribe(new c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q3(h hVar, List list, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(hVar, "this$0");
        kotlin.jvm.internal.k.f(observableEmitter, "emitter");
        List<CouponCodeList> listI3 = hVar.I3(list);
        kotlin.jvm.internal.k.c(listI3);
        observableEmitter.onNext(listI3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S3(h hVar, List list, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(hVar, "this$0");
        kotlin.jvm.internal.k.f(observableEmitter, "emitter");
        List<CouponCodeList> listI3 = hVar.I3(list);
        kotlin.jvm.internal.k.c(listI3);
        observableEmitter.onNext(listI3);
    }

    @Override // va.b
    public void F2(ApkQueryCouponResult apkQueryCouponResult) {
        kotlin.jvm.internal.k.f(apkQueryCouponResult, "apkQueryCouponResult");
        this.b.I();
        e0 e0Var = e0.a;
        String str = e0Var.o() + "isHasCouponQualification";
        String str2 = e0Var.o() + "couponQualificationTime";
        String str3 = e0Var.o() + "couponQualificationInvalidTime";
        long jCurrentTimeMillis = System.currentTimeMillis();
        k9.a aVar = k9.a.a;
        QueryCouponData data = apkQueryCouponResult.getData();
        kotlin.jvm.internal.k.c(data);
        aVar.d(data.getCouponCodeList());
        if (apkQueryCouponResult.getData() == null) {
            this.b.D4();
            return;
        }
        QueryCouponData data2 = apkQueryCouponResult.getData();
        P3(data2 != null ? data2.getCouponCodeList() : null);
        QueryCouponData data3 = apkQueryCouponResult.getData();
        String receiveFlag = data3 != null ? data3.getReceiveFlag() : null;
        if (!(receiveFlag == null || receiveFlag.length() == 0)) {
            QueryCouponData data4 = apkQueryCouponResult.getData();
            kotlin.jvm.internal.k.c(data4);
            boolean zA = kotlin.jvm.internal.k.a(data4.getReceiveFlag(), "1");
            e0Var.Z(zA);
            l2.a aVar2 = l2.a.a;
            d9.b.a aVar3 = d9.b.d;
            aVar2.c(aVar3.a(), str, Boolean.valueOf(zA));
            aVar2.c(aVar3.a(), str2, String.valueOf(jCurrentTimeMillis));
            Context contextA = aVar3.a();
            QueryCouponData data5 = apkQueryCouponResult.getData();
            kotlin.jvm.internal.k.c(data5);
            aVar2.c(contextA, str3, String.valueOf(((long) (data5.getDataCacheTime() * 60)) * 1000));
            QueryCouponData data6 = apkQueryCouponResult.getData();
            if (wa.b.g(data6 != null ? data6.getReceiveCouponCodeList() : null)) {
                QueryCouponData data7 = apkQueryCouponResult.getData();
                kotlin.jvm.internal.k.c(data7);
                List receiveCouponCodeList = data7.getReceiveCouponCodeList();
                kotlin.jvm.internal.k.c(receiveCouponCodeList);
                L3(receiveCouponCodeList);
            }
            re.c.d().m(new UpdateCouponReceiveStatus());
        }
        this.b.X5();
    }

    public final m8.f F3() {
        return this.b;
    }

    @Override // va.c
    public void K0(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "errCode");
        kotlin.jvm.internal.k.f(str2, "userid");
        if (kotlin.jvm.internal.k.a(str, "aaa7000")) {
            this.b.P4("noQualification");
        } else {
            e0 e0Var = e0.a;
            e0Var.h0(e0Var.t() + 1);
            this.b.P4("failed");
        }
        this.e.put(str2, Boolean.FALSE);
    }

    @Override // m8.e
    public void M2() {
        this.b.a();
        e0 e0Var = e0.a;
        String str = e0Var.o() + "isHasCouponQualification";
        String str2 = e0Var.o() + "couponQualificationTime";
        String str3 = e0Var.o() + "couponQualificationInvalidTime";
        l2.a aVar = l2.a.a;
        d9.b.a aVar2 = d9.b.d;
        long j = Long.parseLong((String) aVar.a(aVar2.a(), str2, "0"));
        long j2 = Long.parseLong((String) aVar.a(aVar2.a(), str3, "0"));
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        String str4 = "1";
        if (jCurrentTimeMillis < j2) {
            boolean zBooleanValue = ((Boolean) aVar.a(aVar2.a(), str, Boolean.FALSE)).booleanValue();
            e0Var.Z(zBooleanValue);
            if (!zBooleanValue) {
                str4 = null;
            }
        }
        w1 w1Var = new w1(this);
        this.d = w1Var;
        w1Var.c(e0Var.o(), e0Var.p(), null, str4);
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    @Override // va.c
    public void S1(ApkReceiveCouponResult apkReceiveCouponResult, String str) {
        kotlin.jvm.internal.k.f(apkReceiveCouponResult, "t");
        kotlin.jvm.internal.k.f(str, "userid");
        this.b.P4("success");
        w1 w1Var = this.d;
        if (w1Var == null) {
            kotlin.jvm.internal.k.u("mQueryCouponModel");
            w1Var = null;
        }
        e0 e0Var = e0.a;
        w1Var.c(e0Var.o(), e0Var.p(), null, null);
        this.e.put(str, Boolean.FALSE);
    }

    @Override // va.b
    public void X2(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.I();
        this.b.D4();
        if (str2 != null) {
            e0.a.Z(false);
        }
    }

    @Override // m8.e
    public void h1() {
        Map<String, Boolean> map = this.e;
        e0 e0Var = e0.a;
        if (kotlin.jvm.internal.k.a(map.get(e0Var.o()), Boolean.TRUE)) {
            return;
        }
        x1 x1Var = new x1(this);
        this.c = x1Var;
        x1Var.b(e0Var.o(), e0Var.p());
    }

    @Override // va.c
    public void h4(String str) {
        kotlin.jvm.internal.k.f(str, "userid");
        this.e.put(str, Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int H3(AvailableCouponCodeList availableCouponCodeList, AvailableCouponCodeList availableCouponCodeList2) {
        float fFloatValue;
        Float f;
        Float f2;
        String couponCurrency = availableCouponCodeList.getCouponCurrency();
        String str = "";
        if (couponCurrency == null) {
            couponCurrency = "";
        }
        Map couponAmount = availableCouponCodeList.getCouponAmount();
        float fFloatValue2 = 0.0f;
        if (couponAmount != null && (f2 = (Float) couponAmount.get(couponCurrency)) != null) {
            fFloatValue = f2.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        String couponCurrency2 = availableCouponCodeList2.getCouponCurrency();
        if (couponCurrency2 != null) {
            str = couponCurrency2;
        }
        Map couponAmount2 = availableCouponCodeList2.getCouponAmount();
        if (couponAmount2 != null && (f = (Float) couponAmount2.get(str)) != null) {
            fFloatValue2 = f.floatValue();
        }
        return Float.compare(fFloatValue2, fFloatValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int J3(CouponCodeList couponCodeList, CouponCodeList couponCodeList2) {
        float fFloatValue;
        Float f;
        Float f2;
        float fFloatValue2;
        Float f3;
        Float f4;
        float fFloatValue3;
        Float f5;
        Float f6;
        if (TextUtils.equals(couponCodeList.getStatus(), "0") && !TextUtils.equals(couponCodeList2.getStatus(), "0")) {
            return -1;
        }
        if (!TextUtils.equals(couponCodeList.getStatus(), "0") && TextUtils.equals(couponCodeList2.getStatus(), "0")) {
            return 1;
        }
        if (TextUtils.equals(couponCodeList.getStatus(), "1") && TextUtils.equals(couponCodeList2.getStatus(), "2")) {
            return -1;
        }
        if (TextUtils.equals(couponCodeList.getStatus(), "2") && TextUtils.equals(couponCodeList2.getStatus(), "1")) {
            return 1;
        }
        float fFloatValue4 = 0.0f;
        String str = "";
        if (TextUtils.equals(couponCodeList.getStatus(), "0") && TextUtils.equals(couponCodeList2.getStatus(), "0")) {
            String couponCurrency = couponCodeList.getCouponCurrency();
            if (couponCurrency == null) {
                couponCurrency = "";
            }
            Map couponAmount = couponCodeList.getCouponAmount();
            if (couponAmount != null && (f6 = (Float) couponAmount.get(couponCurrency)) != null) {
                fFloatValue3 = f6.floatValue();
            } else {
                fFloatValue3 = 0.0f;
            }
            String couponCurrency2 = couponCodeList2.getCouponCurrency();
            if (couponCurrency2 != null) {
                str = couponCurrency2;
            }
            Map couponAmount2 = couponCodeList2.getCouponAmount();
            if (couponAmount2 != null && (f5 = (Float) couponAmount2.get(str)) != null) {
                fFloatValue4 = f5.floatValue();
            }
            return Float.compare(fFloatValue4, fFloatValue3);
        }
        if (TextUtils.equals(couponCodeList.getStatus(), "1") && TextUtils.equals(couponCodeList2.getStatus(), "1")) {
            String couponCurrency3 = couponCodeList.getCouponCurrency();
            if (couponCurrency3 == null) {
                couponCurrency3 = "";
            }
            Map couponAmount3 = couponCodeList.getCouponAmount();
            if (couponAmount3 != null && (f4 = (Float) couponAmount3.get(couponCurrency3)) != null) {
                fFloatValue2 = f4.floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            String couponCurrency4 = couponCodeList2.getCouponCurrency();
            if (couponCurrency4 != null) {
                str = couponCurrency4;
            }
            Map couponAmount4 = couponCodeList2.getCouponAmount();
            if (couponAmount4 != null && (f3 = (Float) couponAmount4.get(str)) != null) {
                fFloatValue4 = f3.floatValue();
            }
            return Float.compare(fFloatValue4, fFloatValue2);
        }
        if (TextUtils.equals(couponCodeList.getStatus(), "2") && TextUtils.equals(couponCodeList2.getStatus(), "2")) {
            String couponCurrency5 = couponCodeList.getCouponCurrency();
            if (couponCurrency5 == null) {
                couponCurrency5 = "";
            }
            Map couponAmount5 = couponCodeList.getCouponAmount();
            if (couponAmount5 != null && (f2 = (Float) couponAmount5.get(couponCurrency5)) != null) {
                fFloatValue = f2.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            String couponCurrency6 = couponCodeList2.getCouponCurrency();
            if (couponCurrency6 != null) {
                str = couponCurrency6;
            }
            Map couponAmount6 = couponCodeList2.getCouponAmount();
            if (couponAmount6 != null && (f = (Float) couponAmount6.get(str)) != null) {
                fFloatValue4 = f.floatValue();
            }
            return Float.compare(fFloatValue4, fFloatValue);
        }
        return 0;
    }
}
