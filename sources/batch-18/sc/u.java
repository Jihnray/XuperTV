package sc;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import android.text.TextUtils;
import ca.v1;
import ca.w0;
import cb.s0;
import cb.y0;
import core.request.result.AssetList;
import core.request.result.ChildColumn;
import core.request.result.GetNextColumnData;
import core.request.result.GetNextColumnResult;
import core.request.result.GetRecommendsResult;
import core.request.result.GetRecommendsResultData;
import core.request.result.HomeRecommend;
import core.request.result.RecommendList;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import va.k0;
import va.q0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u implements qc.a, o9.b, k0 {
    private kc.b a;
    private qc.b b;
    private final String c;
    private final String d;
    private final String e;
    private String f;
    private int g;
    private final int h;
    private final String i;
    private Disposable j;
    private Disposable k;
    private Disposable l;
    private ChildColumn m;
    private final td.f n;
    private final ArrayList<String> o;

    static final class a extends kotlin.jvm.internal.l implements ee.l<List<? extends HomeRecommend>, List<? extends nc.d>> {
        final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i) {
            super(1);
            this.f = i;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final List<nc.d> invoke(List<HomeRecommend> list) {
            kotlin.jvm.internal.k.f(list, "recommends");
            u.this.x5().n4(list.size());
            ArrayList arrayList = new ArrayList();
            u uVar = u.this;
            int i = this.f;
            while (true) {
                nc.d dVar = null;
                for (HomeRecommend homeRecommend : list) {
                    if (wa.b.g(homeRecommend.getAggregationList())) {
                        List<HomeRecommend> aggregationList = homeRecommend.getAggregationList();
                        kotlin.jvm.internal.k.c(aggregationList);
                        for (HomeRecommend homeRecommend2 : aggregationList) {
                            if (TextUtils.equals(homeRecommend2.getStyle(), uVar.e)) {
                                if (dVar != null) {
                                    List<nc.c> listB = dVar.b();
                                    if ((listB != null ? listB.size() : 0) < 6) {
                                        nc.c cVar = new nc.c(homeRecommend2.getColumnId(), Integer.valueOf(i), homeRecommend2.getName(), homeRecommend2.getCode(), homeRecommend2.getAlias(), homeRecommend2.getPosterList());
                                        List<nc.c> listB2 = dVar.b();
                                        kotlin.jvm.internal.k.d(listB2, "null cannot be cast to non-null type java.util.ArrayList<com.vod.bean.HomeVodColumn>{ kotlin.collections.TypeAliasesKt.ArrayList<com.vod.bean.HomeVodColumn> }");
                                        ((ArrayList) listB2).add(cVar);
                                    }
                                }
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(new nc.c(homeRecommend2.getColumnId(), Integer.valueOf(i), homeRecommend2.getName(), homeRecommend2.getCode(), homeRecommend2.getAlias(), homeRecommend2.getPosterList()));
                                dVar = new nc.d(arrayList.size(), nc.e.b(), null, arrayList2, homeRecommend2.getAssetList(), false);
                                arrayList.add(dVar);
                            }
                        }
                    } else if (TextUtils.equals(homeRecommend.getStyle(), uVar.d)) {
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(new nc.c(homeRecommend.getColumnId(), Integer.valueOf(i), homeRecommend.getName(), homeRecommend.getCode(), homeRecommend.getAlias(), homeRecommend.getPosterList()));
                        arrayList.add(new nc.d(arrayList.size(), nc.e.a(), null, arrayList3, homeRecommend.getAssetList(), false, 32, null));
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(new nc.c(homeRecommend.getColumnId(), Integer.valueOf(i), homeRecommend.getName(), homeRecommend.getCode(), homeRecommend.getAlias(), homeRecommend.getPosterList()));
                        arrayList.add(new nc.d(arrayList.size(), nc.e.f(), null, arrayList4, homeRecommend.getAssetList(), false, 32, null));
                    }
                }
                return arrayList;
            }
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Integer, ObservableSource<? extends List<? extends RecommendList>>> {
        b() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ObservableSource<? extends List<RecommendList>> invoke(Integer num) {
            kotlin.jvm.internal.k.f(num, "it");
            int iIntValue = num.intValue();
            return 4 <= iIntValue && iIntValue < 7 ? Observable.concatArrayDelayError(new ObservableSource[]{u.this.P4(), u.this.U4(), u.this.a5(num.intValue())}) : Observable.empty();
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<List<? extends RecommendList>, nc.d> {
        final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i) {
            super(1);
            this.e = i;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final nc.d invoke(List<RecommendList> list) {
            int iC;
            kotlin.jvm.internal.k.f(list, "recommendList");
            int i = this.e;
            if (i == 4) {
                iC = nc.e.c();
            } else if (i == 5) {
                iC = nc.e.d();
            } else {
                if (i != 6) {
                    throw new IllegalArgumentException("recommend num(" + this.e + ") is ilegal argument");
                }
                iC = nc.e.e();
            }
            return new nc.d(0, iC, list, null, null, false, 16, null);
        }
    }

    public static final class d implements q0 {
        final /* synthetic */ ObservableEmitter<List<RecommendList>> b;

        d(ObservableEmitter<List<RecommendList>> observableEmitter) {
            this.b = observableEmitter;
        }

        @Override // va.q0
        public void M4(String str) {
            kotlin.jvm.internal.k.f(str, "errCode");
            this.b.onError(new RuntimeException("errCode:" + str));
        }

        public <T> ic.b<T> N3() {
            return u.this.N3();
        }

        @Override // va.q0
        public void o5(GetRecommendsResult getRecommendsResult) {
            kotlin.jvm.internal.k.f(getRecommendsResult, "result");
            String strQ5 = u.this.q5();
            GetRecommendsResultData data = getRecommendsResult.getData();
            List<RecommendList> recommendList = data != null ? data.getRecommendList() : null;
            if (recommendList != null) {
                u uVar = u.this;
                ObservableEmitter<List<RecommendList>> observableEmitter = this.b;
                l2.a.a.c(ua.c.b.a(), uVar.v5(), Long.valueOf(uVar.E4()));
                o9.a aVar = o9.a.a;
                aVar.f(strQ5, recommendList);
                aVar.h(strQ5, recommendList);
                observableEmitter.onNext(recommendList);
                observableEmitter.onComplete();
            }
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<nc.d, td.t> {
        e() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((nc.d) obj);
            return td.t.a;
        }

        public final void b(nc.d dVar) {
            if (wa.b.g(dVar.a())) {
                qc.b bVarX5 = u.this.x5();
                kotlin.jvm.internal.k.e(dVar, "it");
                bVarX5.K2(dVar);
            } else {
                qc.b bVarX6 = u.this.x5();
                kotlin.jvm.internal.k.e(dVar, "it");
                bVarX6.N4(dVar);
            }
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final f e = new f();

        f() {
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

    static final class g extends kotlin.jvm.internal.l implements ee.l<ArrayList<nc.d>, td.t> {
        g() {
            super(1);
        }

        public final void b(ArrayList<nc.d> arrayList) {
            i2.b.d(u.this.c, "query pageNub" + u.this.g + " column data : " + arrayList, new Object[0]);
            u.this.x5().n5(false);
            qc.b bVarX5 = u.this.x5();
            kotlin.jvm.internal.k.e(arrayList, "it");
            bVarX5.h3(arrayList);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        h() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            u.this.g--;
            i2.b.d(u.this.c, "query pageNub" + u.this.g + " column data error", new Object[0]);
            u.this.x5().n5(false);
            th.printStackTrace();
        }
    }

    public static final class i implements k0 {
        final /* synthetic */ ObservableEmitter<List<HomeRecommend>> b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ int e;

        i(ObservableEmitter<List<HomeRecommend>> observableEmitter, int i, String str, int i2) {
            this.b = observableEmitter;
            this.c = i;
            this.d = str;
            this.e = i2;
        }

        public <T> ic.b<T> N3() {
            return u.this.N3();
        }

        @Override // va.k0
        public void S2(String str) {
            kotlin.jvm.internal.k.f(str, "errCode");
            if (kotlin.jvm.internal.k.a(str, "aaa100027") || kotlin.jvm.internal.k.a(str, "aaa100028")) {
                this.b.onError(new w0());
                return;
            }
            this.b.onError(new RuntimeException("errCode:" + str));
        }

        @Override // va.k0
        public void o2(GetNextColumnResult getNextColumnResult, String str) {
            ArrayList recommendList;
            Integer totalSize;
            kotlin.jvm.internal.k.f(getNextColumnResult, "result");
            kotlin.jvm.internal.k.f(str, "pageAndCodKey");
            boolean z = true;
            int iIntValue = 0;
            if (kotlin.jvm.internal.k.a(getNextColumnResult.getReturnCode(), "304")) {
                String strF = ca.k.a.f(str);
                if (strF != null && strF.length() != 0) {
                    z = false;
                }
                GetNextColumnData getNextColumnData = !z ? (GetNextColumnData) v2.d.a().fromJson(strF, GetNextColumnData.class) : null;
                if (wa.b.g(getNextColumnData != null ? getNextColumnData.getRecommendList() : null)) {
                    qc.b bVarX5 = u.this.x5();
                    if (getNextColumnData != null && (totalSize = getNextColumnData.getTotalSize()) != null) {
                        iIntValue = totalSize.intValue();
                    }
                    bVarX5.y2(iIntValue);
                    ObservableEmitter<List<HomeRecommend>> observableEmitter = this.b;
                    recommendList = getNextColumnData != null ? getNextColumnData.getRecommendList() : null;
                    kotlin.jvm.internal.k.c(recommendList);
                    observableEmitter.onNext(recommendList);
                } else {
                    l2.a.a.c(ua.c.b.a(), str, "");
                    if (!u.this.o.contains(str)) {
                        u.this.G5(this.c, this.e, this.d, this.b);
                        u.this.o.add(str);
                        return;
                    }
                }
            } else {
                String json = v2.d.a().toJson(getNextColumnResult.getData());
                if (json != null && json.length() != 0) {
                    z = false;
                }
                if (!z) {
                    ca.k kVar = ca.k.a;
                    kotlin.jvm.internal.k.e(json, "strJson");
                    kVar.g(str, json);
                }
                qc.b bVarX6 = u.this.x5();
                GetNextColumnData data = getNextColumnResult.getData();
                kotlin.jvm.internal.k.c(data);
                Integer totalSize2 = data.getTotalSize();
                bVarX6.y2(totalSize2 != null ? totalSize2.intValue() : 0);
                ObservableEmitter<List<HomeRecommend>> observableEmitter2 = this.b;
                GetNextColumnData data2 = getNextColumnResult.getData();
                recommendList = data2 != null ? data2.getRecommendList() : null;
                kotlin.jvm.internal.k.c(recommendList);
                observableEmitter2.onNext(recommendList);
            }
            this.b.onComplete();
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.a<s0> {
        j() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final s0 invoke() {
            return new s0(u.this);
        }
    }

    static final class k extends kotlin.jvm.internal.l implements ee.l<String, td.t> {
        k() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return td.t.a;
        }

        public final void invoke(String str) {
            u.this.x5().W5();
            u.this.x5().n5(false);
        }
    }

    static final class l extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final l e = new l();

        l() {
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

    static final class m extends kotlin.jvm.internal.l implements ee.p<ArrayList<nc.d>, Object, td.t> {
        public static final m e = new m();

        m() {
            super(2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void b(ArrayList<nc.d> arrayList, Object obj) {
            if (obj instanceof nc.d) {
                arrayList.add(0, obj);
            } else if (obj instanceof List) {
                arrayList.addAll((List) obj);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((ArrayList) obj, obj2);
            return td.t.a;
        }
    }

    static final class n extends kotlin.jvm.internal.l implements ee.l<ArrayList<nc.d>, ArrayList<nc.d>> {
        public static final n e = new n();

        n() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final ArrayList<nc.d> invoke(ArrayList<nc.d> arrayList) {
            kotlin.jvm.internal.k.f(arrayList, "homeVodExtras");
            int i = 0;
            for (Object obj : arrayList) {
                int i2 = i + 1;
                if (i < 0) {
                    ud.l.l();
                }
                ((nc.d) obj).h(i);
                i = i2;
            }
            return arrayList;
        }
    }

    static final class o extends kotlin.jvm.internal.l implements ee.l<ArrayList<nc.d>, td.t> {
        o() {
            super(1);
        }

        public final void b(ArrayList<nc.d> arrayList) {
            u.this.x5().n5(false);
            qc.b bVarX5 = u.this.x5();
            kotlin.jvm.internal.k.e(arrayList, "it");
            bVarX5.Z5(arrayList);
            u.this.h5(arrayList);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((ArrayList) obj);
            return td.t.a;
        }
    }

    static final class p extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        p() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0027 */
        public final void invoke(Throwable th) {
            if (th instanceof w0) {
                u.this.x5().J4();
            } else {
                u uVar = u.this;
                kotlin.jvm.internal.k.e(th, "it");
                if (uVar.I5(th)) {
                    u.this.x5().J4();
                } else {
                    u.this.x5().w0();
                    u.this.x5().n5(false);
                }
            }
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B5(ArrayList arrayList, u uVar, int i2, ObservableEmitter observableEmitter) {
        HomeRecommend homeRecommend;
        kotlin.jvm.internal.k.f(arrayList, "$recommend");
        kotlin.jvm.internal.k.f(uVar, "this$0");
        kotlin.jvm.internal.k.f(observableEmitter, "emitter");
        ArrayList<nc.d> arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        loop0: while (true) {
            nc.d dVar = null;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                homeRecommend = (HomeRecommend) it.next();
                if (wa.b.g(homeRecommend.getAggregationList())) {
                    List<HomeRecommend> aggregationList = homeRecommend.getAggregationList();
                    kotlin.jvm.internal.k.c(aggregationList);
                    for (HomeRecommend homeRecommend2 : aggregationList) {
                        if (TextUtils.equals(homeRecommend2.getStyle(), uVar.e)) {
                            if (dVar != null) {
                                List<nc.c> listB = dVar.b();
                                if ((listB != null ? listB.size() : 0) < 6) {
                                    nc.c cVar = new nc.c(homeRecommend2.getColumnId(), Integer.valueOf(i2), homeRecommend2.getName(), homeRecommend2.getCode(), homeRecommend2.getAlias(), homeRecommend2.getPosterList());
                                    List<nc.c> listB2 = dVar.b();
                                    kotlin.jvm.internal.k.d(listB2, "null cannot be cast to non-null type java.util.ArrayList<com.vod.bean.HomeVodColumn>{ kotlin.collections.TypeAliasesKt.ArrayList<com.vod.bean.HomeVodColumn> }");
                                    ((ArrayList) listB2).add(cVar);
                                }
                            }
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(new nc.c(homeRecommend2.getColumnId(), Integer.valueOf(i2), homeRecommend2.getName(), homeRecommend2.getCode(), homeRecommend2.getAlias(), homeRecommend2.getPosterList()));
                            dVar = new nc.d(arrayList2.size(), nc.e.b(), null, arrayList4, homeRecommend2.getAssetList(), false);
                            arrayList2.add(dVar);
                        }
                    }
                }
            }
            if (TextUtils.equals(homeRecommend.getStyle(), uVar.d)) {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(new nc.c(homeRecommend.getColumnId(), Integer.valueOf(i2), homeRecommend.getName(), homeRecommend.getCode(), homeRecommend.getAlias(), homeRecommend.getPosterList()));
                arrayList2.add(new nc.d(arrayList2.size(), nc.e.a(), null, arrayList5, homeRecommend.getAssetList(), false, 32, null));
            } else {
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(new nc.c(homeRecommend.getColumnId(), Integer.valueOf(i2), homeRecommend.getName(), homeRecommend.getCode(), homeRecommend.getAlias(), homeRecommend.getPosterList()));
                arrayList2.add(new nc.d(arrayList2.size(), nc.e.f(), null, arrayList6, homeRecommend.getAssetList(), false, 32, null));
            }
        }
        for (nc.d dVar2 : arrayList2) {
            if (dVar2.c() == nc.e.a() || dVar2.c() == nc.e.f()) {
                List<AssetList> listA = dVar2.a();
                if (wa.b.g(listA)) {
                    kotlin.jvm.internal.k.c(listA);
                    for (AssetList assetList : listA) {
                        assetList.setMIconPosterUrl(ca.q0.a.i(assetList.getPosterList(), dVar2.c() == nc.e.a() ? ca.q0.a.g : ca.q0.a.d));
                        String strC = m2.i.c(assetList.getName(), assetList.getAlias());
                        if (wa.b.c(strC)) {
                            assetList.setMShowName("");
                        } else {
                            v1 v1Var = new v1();
                            kotlin.jvm.internal.k.e(strC, "showName");
                            assetList.setMShowName(v1Var.a(strC).getName());
                        }
                    }
                    dVar2.g(listA);
                    dVar2.i(false);
                    arrayList3.add(dVar2);
                } else {
                    i2.b.b(uVar.c, "request asset list is empty(" + uVar.f + ')', new Object[0]);
                }
            }
        }
        observableEmitter.onNext(arrayList3);
        observableEmitter.onComplete();
    }

    private final Maybe<List<nc.d>> F4(String str, int i2) {
        Maybe maybeFirstElement = Observable.concatArray(new ObservableSource[]{n5(this.g, this.h, str)}).firstElement();
        final a aVar = new a(i2);
        Maybe<List<nc.d>> map = maybeFirstElement.map(new Function() { // from class: sc.b
            public final Object apply(Object obj) {
                return u.G4(aVar, obj);
            }
        });
        kotlin.jvm.internal.k.e(map, "private fun createColumn…xtras\n            }\n    }");
        return map;
    }

    public void q0() {
    }

    public u(kc.b bVar, qc.b bVar2) {
        kotlin.jvm.internal.k.f(bVar, "fragment");
        kotlin.jvm.internal.k.f(bVar2, "view");
        this.a = bVar;
        this.b = bVar2;
        this.c = "HomeVodPresenter";
        this.d = "normal";
        this.e = "person";
        this.f = "";
        this.h = 10;
        this.i = k2.a.a.a().I() ? "1" : "0";
        this.n = td.h.a(new j());
        this.o = new ArrayList<>();
    }

    @SuppressLint({"CheckResult"})
    private final void A5(final ArrayList<HomeRecommend> arrayList, final int i2) {
        this.b.n4(arrayList.size());
        Observable observableCompose = Observable.create(new ObservableOnSubscribe() { // from class: sc.r
            public final void subscribe(ObservableEmitter observableEmitter) {
                u.B5(arrayList, this, i2, observableEmitter);
            }
        }).compose(v2.f.b());
        final g gVar = new g();
        Consumer consumer = new Consumer() { // from class: sc.s
            public final void accept(Object obj) {
                u.D5(gVar, obj);
            }
        };
        final h hVar = new h();
        observableCompose.subscribe(consumer, new Consumer() { // from class: sc.t
            public final void accept(Object obj) {
                u.F5(hVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long E4() {
        return (g1.h.a.a() + SystemClock.elapsedRealtime()) - ((Number) l2.a.a.a(ua.c.b.a(), "dcs_realtime", 0L)).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List G4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G5(int i2, int i3, String str, ObservableEmitter<List<HomeRecommend>> observableEmitter) {
        new s0(new i(observableEmitter, i2, str, i3)).b(i2, i3, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean I5(Throwable th) {
        CompositeException compositeException = th instanceof CompositeException ? (CompositeException) th : null;
        if (compositeException != null) {
            List exceptions = compositeException.getExceptions();
            kotlin.jvm.internal.k.e(exceptions, "it.exceptions");
            Iterator it = exceptions.iterator();
            while (it.hasNext()) {
                if (((Throwable) it.next()) instanceof w0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObservableSource J4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (ObservableSource) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nc.d N4(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (nc.d) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Observable<List<RecommendList>> P4() {
        Observable<List<RecommendList>> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: sc.j
            public final void subscribe(ObservableEmitter observableEmitter) {
                u.Q4(this.a, observableEmitter);
            }
        });
        kotlin.jvm.internal.k.e(observableCreate, "create {\n            if …it.onComplete()\n        }");
        return observableCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList P5() {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q4(u uVar, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(uVar, "this$0");
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        List<RecommendList> listB = o9.a.a.b(uVar.q5());
        if (wa.b.d(listB)) {
            observableEmitter.onComplete();
            return;
        }
        kotlin.jvm.internal.k.c(listB);
        observableEmitter.onNext(listB);
        observableEmitter.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Observable<List<RecommendList>> U4() {
        Observable<List<RecommendList>> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: sc.k
            public final void subscribe(ObservableEmitter observableEmitter) {
                u.X4(this.a, observableEmitter);
            }
        });
        kotlin.jvm.internal.k.e(observableCreate, "create {\n            if …it.onComplete()\n        }");
        return observableCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U5(ee.p pVar, Object obj, Object obj2) {
        kotlin.jvm.internal.k.f(pVar, "$tmp0");
        pVar.invoke(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList W5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (ArrayList) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X4(u uVar, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(uVar, "this$0");
        kotlin.jvm.internal.k.f(observableEmitter, "it");
        List<RecommendList> listC = o9.a.a.c(uVar.q5());
        if (wa.b.d(listC)) {
            observableEmitter.onComplete();
            return;
        }
        l2.a aVar = l2.a.a;
        ua.c.a aVar2 = ua.c.b;
        long jLongValue = ((Number) aVar.a(aVar2.a(), uVar.v5(), 0L)).longValue();
        int iIntValue = ((Number) aVar.a(aVar2.a(), "recommends_cache_time", 0)).intValue();
        long jE4 = uVar.E4();
        long j2 = ((long) (iIntValue * 60 * 1000)) + jLongValue;
        if (jLongValue != 0 && iIntValue != 0 && jE4 < j2) {
            kotlin.jvm.internal.k.c(listC);
            observableEmitter.onNext(listC);
        }
        observableEmitter.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Observable<List<RecommendList>> a5(final int i2) {
        Observable<List<RecommendList>> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: sc.i
            public final void subscribe(ObservableEmitter observableEmitter) {
                u.c5(this.a, i2, observableEmitter);
            }
        });
        kotlin.jvm.internal.k.e(observableCreate, "create { emitter ->\n    …recommendArray)\n        }");
        return observableCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c5(u uVar, int i2, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(uVar, "this$0");
        kotlin.jvm.internal.k.f(observableEmitter, "emitter");
        String[] strArr = new String[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            strArr[i3] = "";
        }
        if (1 <= i2) {
            int i4 = 1;
            while (true) {
                kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                String str = String.format("%s_%s%02d", Arrays.copyOf(new Object[]{eb.e0.a.s(), uVar.f, Integer.valueOf(i4)}, 3));
                kotlin.jvm.internal.k.e(str, "format(format, *args)");
                strArr[i4 - 1] = str;
                if (i4 == i2) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        new y0(uVar.new d(observableEmitter), null, 2, null).b(strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i5(List list, u uVar, ObservableEmitter observableEmitter) throws InterruptedException {
        kotlin.jvm.internal.k.f(list, "$homeVodExtras");
        kotlin.jvm.internal.k.f(uVar, "this$0");
        kotlin.jvm.internal.k.f(observableEmitter, "emitter");
        CountDownLatch countDownLatch = new CountDownLatch(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nc.d dVar = (nc.d) it.next();
            if (dVar.c() == nc.e.a() || dVar.c() == nc.e.f()) {
                List<AssetList> listA = dVar.a();
                if (wa.b.g(listA)) {
                    kotlin.jvm.internal.k.c(listA);
                    for (AssetList assetList : listA) {
                        assetList.setMIconPosterUrl(ca.q0.a.i(assetList.getPosterList(), dVar.c() == nc.e.a() ? ca.q0.a.g : ca.q0.a.d));
                        String strC = m2.i.c(assetList.getName(), assetList.getAlias());
                        if (wa.b.c(strC)) {
                            assetList.setMShowName("");
                        } else {
                            v1 v1Var = new v1();
                            kotlin.jvm.internal.k.e(strC, "showName");
                            assetList.setMShowName(v1Var.a(strC).getName());
                        }
                    }
                    dVar.g(listA);
                    observableEmitter.onNext(dVar);
                } else {
                    i2.b.b(uVar.c, "request asset list is empty(" + uVar.f + ')', new Object[0]);
                    observableEmitter.onNext(dVar);
                }
            }
            countDownLatch.countDown();
        }
        countDownLatch.await();
        observableEmitter.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l5(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final Observable<List<HomeRecommend>> n5(final int i2, final int i3, final String str) {
        Observable<List<HomeRecommend>> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: sc.h
            public final void subscribe(ObservableEmitter observableEmitter) {
                u.p5(this.a, i2, i3, str, observableEmitter);
            }
        });
        kotlin.jvm.internal.k.e(observableCreate, "create { emitter ->\n    …nCode, emitter)\n        }");
        return observableCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p5(u uVar, int i2, int i3, String str, ObservableEmitter observableEmitter) {
        kotlin.jvm.internal.k.f(uVar, "this$0");
        kotlin.jvm.internal.k.f(str, "$columnCode");
        kotlin.jvm.internal.k.f(observableEmitter, "emitter");
        uVar.G5(i2, i3, str, observableEmitter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String q5() {
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String str = String.format("recommend_%s", Arrays.copyOf(new Object[]{this.f}, 1));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        return str;
    }

    private final String r5() {
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String str = String.format("%s_%s", Arrays.copyOf(new Object[]{eb.e0.a.s(), this.f}, 2));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        return str;
    }

    private final s0 s5() {
        return (s0) this.n.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String v5() {
        kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
        String str = String.format("%s_%s", Arrays.copyOf(new Object[]{"service_time_recommends", this.f}, 2));
        kotlin.jvm.internal.k.e(str, "format(format, *args)");
        return str;
    }

    public void I0() {
        o9.a aVar = o9.a.a;
        aVar.i(this);
        Object objA = aVar.a(r5());
        ChildColumn childColumn = objA instanceof ChildColumn ? (ChildColumn) objA : null;
        if (childColumn == null) {
            Observable observableCompose = Observable.just("child column(" + r5() + ") is null").compose(v2.f.b());
            kotlin.jvm.internal.k.e(observableCompose, "just(\"child column(${get…chedulerHelper.io2main())");
            Observable observableA = wa.b.a(observableCompose, N3());
            final k kVar = new k();
            Consumer consumer = new Consumer() { // from class: sc.a
                public final void accept(Object obj) {
                    u.J5(kVar, obj);
                }
            };
            final l lVar = l.e;
            observableA.subscribe(consumer, new Consumer() { // from class: sc.l
                public final void accept(Object obj) {
                    u.N5(lVar, obj);
                }
            });
            return;
        }
        this.g = 1;
        this.m = childColumn;
        this.b.b6();
        Flowable flowableMergeArrayDelayError = Maybe.mergeArrayDelayError(new MaybeSource[]{H4(childColumn.getRecommendNum()), F4(childColumn.getCode(), childColumn.getId())});
        Callable callable = new Callable() { // from class: sc.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return u.P5();
            }
        };
        final m mVar = m.e;
        Single singleCollect = flowableMergeArrayDelayError.collect(callable, new BiConsumer() { // from class: sc.n
            public final void accept(Object obj, Object obj2) {
                u.U5(mVar, obj, obj2);
            }
        });
        final n nVar = n.e;
        Single singleObserveOn = singleCollect.map(new Function() { // from class: sc.o
            public final Object apply(Object obj) {
                return u.W5(nVar, obj);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final o oVar = new o();
        Consumer consumer2 = new Consumer() { // from class: sc.p
            public final void accept(Object obj) {
                u.X5(oVar, obj);
            }
        };
        final p pVar = new p();
        this.j = singleObserveOn.subscribe(consumer2, new Consumer() { // from class: sc.q
            public final void accept(Object obj) {
                u.Y5(pVar, obj);
            }
        });
    }

    public <T> ic.b<T> N3() {
        ic.b<T> bVarJ9 = this.a.j9(jc.b.DESTROY_VIEW);
        kotlin.jvm.internal.k.e(bVarJ9, "fragment.bindUntilEvent(…agmentEvent.DESTROY_VIEW)");
        return bVarJ9;
    }

    @Override // qc.a
    public void Q() {
        if (this.m == null) {
            Object objA = o9.a.a.a(r5());
            this.m = objA instanceof ChildColumn ? (ChildColumn) objA : null;
        }
        if (this.m == null) {
            return;
        }
        this.g++;
        this.b.n5(true);
        s0 s0VarS5 = s5();
        int i2 = this.g;
        int i3 = this.h;
        ChildColumn childColumn = this.m;
        kotlin.jvm.internal.k.c(childColumn);
        s0VarS5.b(i2, i3, childColumn.getCode());
    }

    @Override // va.k0
    public void S2(String str) {
        kotlin.jvm.internal.k.f(str, "errCode");
        if (kotlin.jvm.internal.k.a(str, "aaa100027") || kotlin.jvm.internal.k.a(str, "aaa100028")) {
            this.b.J4();
            return;
        }
        this.g--;
        this.b.n5(false);
        this.b.r5(false);
    }

    @Override // qc.a
    public void f3(String str) {
        kotlin.jvm.internal.k.f(str, "concreteColumnCode");
        this.f = str;
    }

    public void h2() {
        Disposable disposable = this.j;
        if ((disposable == null || disposable.isDisposed()) ? false : true) {
            Disposable disposable2 = this.j;
            kotlin.jvm.internal.k.c(disposable2);
            disposable2.dispose();
        }
        this.j = null;
        Disposable disposable3 = this.k;
        if ((disposable3 == null || disposable3.isDisposed()) ? false : true) {
            Disposable disposable4 = this.k;
            kotlin.jvm.internal.k.c(disposable4);
            disposable4.dispose();
        }
        this.k = null;
        Disposable disposable5 = this.l;
        if ((disposable5 == null || disposable5.isDisposed()) ? false : true) {
            Disposable disposable6 = this.l;
            kotlin.jvm.internal.k.c(disposable6);
            disposable6.dispose();
        }
        this.l = null;
        o9.a.a.i(this);
    }

    @Override // va.k0
    public void o2(GetNextColumnResult getNextColumnResult, String str) {
        ArrayList recommendList;
        kotlin.jvm.internal.k.f(getNextColumnResult, "result");
        kotlin.jvm.internal.k.f(str, "pageAndCodKey");
        boolean z = true;
        if (kotlin.jvm.internal.k.a(getNextColumnResult.getReturnCode(), "304")) {
            String strF = ca.k.a.f(str);
            if (strF != null && strF.length() != 0) {
                z = false;
            }
            GetNextColumnData getNextColumnData = !z ? (GetNextColumnData) v2.d.a().fromJson(strF, GetNextColumnData.class) : null;
            if (wa.b.g(getNextColumnData != null ? getNextColumnData.getRecommendList() : null)) {
                recommendList = getNextColumnData != null ? getNextColumnData.getRecommendList() : null;
                kotlin.jvm.internal.k.c(recommendList);
                ChildColumn childColumn = this.m;
                kotlin.jvm.internal.k.c(childColumn);
                A5(recommendList, childColumn.getId());
            } else {
                this.g--;
                l2.a.a.c(ua.c.b.a(), str, "");
                if (!this.o.contains(str)) {
                    Q();
                    this.o.add(str);
                }
            }
        } else {
            String json = v2.d.a().toJson(getNextColumnResult.getData());
            if (json != null && json.length() != 0) {
                z = false;
            }
            if (!z) {
                ca.k kVar = ca.k.a;
                kotlin.jvm.internal.k.e(json, "strJson");
                kVar.g(str, json);
            }
            qc.b bVar = this.b;
            GetNextColumnData data = getNextColumnResult.getData();
            kotlin.jvm.internal.k.c(data);
            Integer totalSize = data.getTotalSize();
            bVar.y2(totalSize != null ? totalSize.intValue() : 0);
            GetNextColumnData data2 = getNextColumnResult.getData();
            recommendList = data2 != null ? data2.getRecommendList() : null;
            kotlin.jvm.internal.k.c(recommendList);
            ChildColumn childColumn2 = this.m;
            kotlin.jvm.internal.k.c(childColumn2);
            A5(recommendList, childColumn2.getId());
        }
        this.b.r5(false);
    }

    @Override // qc.a
    public void w0() {
        this.b.n5(true);
        o9.a.a.g(this);
    }

    public final qc.b x5() {
        return this.b;
    }

    private final Maybe<nc.d> H4(int i2) {
        Observable observableJust = Observable.just(Integer.valueOf(i2));
        final b bVar = new b();
        Maybe maybeFirstElement = observableJust.flatMap(new Function() { // from class: sc.f
            public final Object apply(Object obj) {
                return u.J4(bVar, obj);
            }
        }).firstElement();
        final c cVar = new c(i2);
        Maybe<nc.d> map = maybeFirstElement.map(new Function() { // from class: sc.g
            public final Object apply(Object obj) {
                return u.N4(cVar, obj);
            }
        });
        kotlin.jvm.internal.k.e(map, "private fun createRecomm…    )\n            }\n    }");
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h5(final List<nc.d> list) {
        if (wa.b.d(list)) {
            return;
        }
        Observable observableCompose = Observable.create(new ObservableOnSubscribe() { // from class: sc.c
            public final void subscribe(ObservableEmitter observableEmitter) throws InterruptedException {
                u.i5(list, this, observableEmitter);
            }
        }).compose(v2.f.b());
        final e eVar = new e();
        Consumer consumer = new Consumer() { // from class: sc.d
            public final void accept(Object obj) {
                u.j5(eVar, obj);
            }
        };
        final f fVar = f.e;
        this.k = observableCompose.subscribe(consumer, new Consumer() { // from class: sc.e
            public final void accept(Object obj) {
                u.l5(fVar, obj);
            }
        });
    }
}
