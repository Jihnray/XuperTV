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
public final class c2 extends j<va.e1> {
    private final String b;
    private Disposable c;

    public static final class a extends ya.a<SearchByNameResult> {
        final /* synthetic */ String c;

        /* JADX INFO: renamed from: cb.c2$a$a, reason: collision with other inner class name */
        static final class C0003a extends kotlin.jvm.internal.l implements ee.l<List<? extends SearchItem>, List<AssetList>> {
            public static final C0003a e = new C0003a();

            C0003a() {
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
            final /* synthetic */ c2 e;
            final /* synthetic */ SearchByNameResult f;
            final /* synthetic */ String g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(c2 c2Var, SearchByNameResult searchByNameResult, String str) {
                super(1);
                this.e = c2Var;
                this.f = searchByNameResult;
                this.g = str;
            }

            public final void b(List<AssetList> list) {
                va.e1 e1VarA = this.e.a();
                kotlin.jvm.internal.k.e(list, "it");
                SearchByNameResultData data = this.f.getData();
                kotlin.jvm.internal.k.c(data);
                Integer totalSize = data.getTotalSize();
                kotlin.jvm.internal.k.c(totalSize);
                e1VarA.Y2(list, totalSize.intValue(), this.g);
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
                    final C0003a c0003a = C0003a.e;
                    Observable observableCompose = observableJust.map(new Function() { // from class: cb.a2
                        public final Object apply(Object obj) {
                            return c2.a.f(c0003a, obj);
                        }
                    }).compose(v2.f.b());
                    final b bVar = new b(c2.this, searchByNameResult, this.c);
                    observableCompose.subscribe(new Consumer() { // from class: cb.b2
                        public final void accept(Object obj) {
                            c2.a.g(bVar, obj);
                        }
                    });
                    return;
                }
            }
            c2.this.a().q3("", this.c);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            c2.this.a().q3(wa.a.a(th, "eb2", "500", "500"), this.c);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.k.f(disposable, "d");
            super.onSubscribe(disposable);
            c2.this.c();
            c2.this.e(disposable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(va.e1 e1Var) {
        super(e1Var);
        kotlin.jvm.internal.k.f(e1Var, "view");
        this.b = "SearchByNamePresenter";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        Disposable disposable = this.c;
        if (disposable != null) {
            wa.b.b(disposable);
        }
        this.c = null;
    }

    public final void d(int i, String str, String str2, int i2, int i3, String str3) {
        kotlin.jvm.internal.k.f(str, "value");
        kotlin.jvm.internal.k.f(str2, "type");
        wa.b.a(db.f.f.a().q0(i, str, str2, i2, i3, str3), a().N3()).subscribe(new a(str));
    }

    public final void e(Disposable disposable) {
        this.c = disposable;
    }
}
