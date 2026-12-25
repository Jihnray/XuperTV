package cb;

import core.request.result.AssetList;
import core.request.result.SearchByNameResult;
import core.request.result.SearchByNameResultData;
import core.request.result.SearchItem;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p extends j<va.m> {
    private final String b;
    private Disposable c;

    public static final class a extends ya.a<SearchByNameResult> {
        final /* synthetic */ String c;

        /* JADX INFO: renamed from: cb.p$a$a, reason: collision with other inner class name */
        static final class C0004a extends kotlin.jvm.internal.l implements ee.l<List<? extends SearchItem>, List<AssetList>> {
            public static final C0004a e = new C0004a();

            C0004a() {
                super(1);
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public final List<AssetList> invoke(List<SearchItem> list) {
                kotlin.jvm.internal.k.f(list, "it");
                ArrayList arrayList = new ArrayList();
                for (SearchItem searchItem : list) {
                    if (!wa.b.d(searchItem.getItemList())) {
                        List itemList = searchItem.getItemList();
                        kotlin.jvm.internal.k.c(itemList);
                        arrayList.addAll(itemList);
                    }
                }
                return arrayList;
            }
        }

        static final class b extends kotlin.jvm.internal.l implements ee.l<List<AssetList>, td.t> {
            final /* synthetic */ p e;
            final /* synthetic */ SearchByNameResult f;
            final /* synthetic */ String g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(p pVar, SearchByNameResult searchByNameResult, String str) {
                super(1);
                this.e = pVar;
                this.f = searchByNameResult;
                this.g = str;
            }

            public final void b(List<AssetList> list) {
                va.m mVarA = this.e.a();
                kotlin.jvm.internal.k.e(list, "it");
                SearchByNameResultData data = this.f.getData();
                kotlin.jvm.internal.k.c(data);
                Integer totalSize = data.getTotalSize();
                kotlin.jvm.internal.k.c(totalSize);
                mVarA.Y2(list, totalSize.intValue(), this.g);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b((List) obj);
                return td.t.a;
            }
        }

        a(String str) {
            this.c = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List f(ee.l lVar, Object obj) {
            kotlin.jvm.internal.k.f(lVar, "$tmp0");
            return (List) lVar.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(ee.l lVar, Object obj) {
            kotlin.jvm.internal.k.f(lVar, "$tmp0");
            lVar.invoke(obj);
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public void onNext(SearchByNameResult searchByNameResult) {
            kotlin.jvm.internal.k.f(searchByNameResult, "t");
            super.onNext(searchByNameResult);
            if (searchByNameResult.getData() != null) {
                SearchByNameResultData data = searchByNameResult.getData();
                kotlin.jvm.internal.k.c(data);
                if (!wa.b.d(data.getSearchItemList())) {
                    SearchByNameResultData data2 = searchByNameResult.getData();
                    kotlin.jvm.internal.k.c(data2);
                    List searchItemList = data2.getSearchItemList();
                    kotlin.jvm.internal.k.c(searchItemList);
                    Observable observableJust = Observable.just(searchItemList);
                    final C0004a c0004a = C0004a.e;
                    Observable observableCompose = observableJust.map(new Function() { // from class: cb.n
                        public final Object apply(Object obj) {
                            return p.a.f(c0004a, obj);
                        }
                    }).compose(v2.f.a());
                    final b bVar = new b(p.this, searchByNameResult, this.c);
                    observableCompose.subscribe(new Consumer() { // from class: cb.o
                        public final void accept(Object obj) {
                            p.a.g(bVar, obj);
                        }
                    });
                    return;
                }
            }
            p.this.a().g4();
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            p.this.a().q3(wa.a.a(th, "eb2", "500", "500"), this.c);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.k.f(disposable, "d");
            super.onSubscribe(disposable);
            p.this.c();
            p.this.e(disposable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(va.m mVar) {
        super(mVar);
        kotlin.jvm.internal.k.f(mVar, "view");
        this.b = "BlSearchByNameModel";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        Disposable disposable = this.c;
        if (disposable != null) {
            wa.b.b(disposable);
        }
        this.c = null;
    }

    public final void d(String str, String str2, String str3, int i, int i2, String str4) {
        kotlin.jvm.internal.k.f(str2, "value");
        kotlin.jvm.internal.k.f(str3, "type");
        wa.b.a(db.f.f.a().k(str, str2, str3, i, i2, str4), a().N3()).subscribe(new a(str2));
    }

    public final void e(Disposable disposable) {
        this.c = disposable;
    }
}
