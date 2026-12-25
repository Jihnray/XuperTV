package cb;

import core.request.result.FilterGenreResult;
import core.request.result.FilterGenreResultData;
import core.request.result.FilterInfo;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c0 extends j<va.x> {
    private final String b;

    static final class a extends kotlin.jvm.internal.l implements ee.l<FilterGenreResult, FilterGenreResult> {
        final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(1);
            this.e = str;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final FilterGenreResult invoke(FilterGenreResult filterGenreResult) {
            kotlin.jvm.internal.k.f(filterGenreResult, "it");
            FilterGenreResultData data = filterGenreResult.getData();
            if (wa.b.g(data != null ? data.getYear() : null)) {
                FilterGenreResultData data2 = filterGenreResult.getData();
                kotlin.jvm.internal.k.c(data2);
                List year = data2.getYear();
                ArrayList arrayList = new ArrayList();
                FilterGenreResultData data3 = filterGenreResult.getData();
                kotlin.jvm.internal.k.c(data3);
                data3.setFixYear(arrayList);
                int size = year.size();
                int iMin = Math.min(size, 10);
                int i = 0;
                for (int i2 = 0; i2 < iMin; i2++) {
                    arrayList.add(new FilterInfo((String) year.get(i2), (String) year.get(i2)));
                }
                Object obj = arrayList.get(iMin - 1);
                kotlin.jvm.internal.k.e(obj, "fixYearList[fixYearCount - 1]");
                FilterInfo filterInfo = (FilterInfo) obj;
                String str = (String) year.get(size - 1);
                if (filterInfo.getKey().compareTo(str) > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append('-');
                    String key = filterInfo.getKey();
                    if (!(key == null || key.length() == 0)) {
                        try {
                            i = Integer.parseInt(key);
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                    }
                    sb.append(i - 1);
                    arrayList.add(new FilterInfo(sb.toString(), this.e));
                }
            }
            return filterGenreResult;
        }
    }

    public static final class b extends ya.a<FilterGenreResult> {
        b() {
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(FilterGenreResult filterGenreResult) {
            kotlin.jvm.internal.k.f(filterGenreResult, "t");
            super.onNext(filterGenreResult);
            if (filterGenreResult.getData() != null) {
                c0.this.a().P0(filterGenreResult);
            } else {
                c0.this.a().m4("portal100022");
            }
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            c0.this.a().m4(wa.a.a(th, "eb2", "500", "500"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(va.x xVar) {
        super(xVar);
        kotlin.jvm.internal.k.f(xVar, "view");
        this.b = c0.class.getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FilterGenreResult d(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (FilterGenreResult) lVar.invoke(obj);
    }

    public final void c(String str) {
        kotlin.jvm.internal.k.f(str, "earlierStr");
        Observable observableCompose = db.f.f.a().w().compose(v2.f.d());
        final a aVar = new a(str);
        Observable observableCompose2 = observableCompose.map(new Function() { // from class: cb.b0
            public final Object apply(Object obj) {
                return c0.d(aVar, obj);
            }
        }).compose(v2.f.e());
        kotlin.jvm.internal.k.e(observableCompose2, "earlierStr : String) {\n …erHelper.observeOnMain())");
        wa.b.a(observableCompose2, a().N3()).subscribe(new b());
    }
}
