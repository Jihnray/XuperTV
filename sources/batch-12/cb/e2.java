package cb;

import core.request.result.ProgramSearchResult;
import core.request.result.SearchROrPData;
import core.request.result.SearchROrPResult;
import core.request.result.SeriesSearchResult;
import io.reactivex.disposables.Disposable;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e2 extends j<va.g1> {
    private Disposable b;

    public static final class a extends ya.a<SearchROrPResult> {
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        a(String str, String str2) {
            this.c = str;
            this.d = str2;
        }

        @Override // ya.a, io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public void onNext(SearchROrPResult searchROrPResult) {
            kotlin.jvm.internal.k.f(searchROrPResult, "t");
            super.onNext(searchROrPResult);
            if (kotlin.jvm.internal.k.a(this.c, "1")) {
                if (searchROrPResult.getData() != null) {
                    SearchROrPData data = searchROrPResult.getData();
                    kotlin.jvm.internal.k.c(data);
                    ProgramSearchResult programResult = data.getProgramResult();
                    if (wa.b.g(programResult != null ? programResult.getProgramList() : null)) {
                        va.g1 g1VarA = e2.this.a();
                        SearchROrPData data2 = searchROrPResult.getData();
                        kotlin.jvm.internal.k.c(data2);
                        ProgramSearchResult programResult2 = data2.getProgramResult();
                        kotlin.jvm.internal.k.c(programResult2);
                        List programList = programResult2.getProgramList();
                        kotlin.jvm.internal.k.c(programList);
                        SearchROrPData data3 = searchROrPResult.getData();
                        kotlin.jvm.internal.k.c(data3);
                        ProgramSearchResult programResult3 = data3.getProgramResult();
                        kotlin.jvm.internal.k.c(programResult3);
                        g1VarA.R4(programList, programResult3.getTotalSize(), this.d, this.c);
                        return;
                    }
                }
                e2.this.a().i4("", this.d, this.c);
                return;
            }
            if (kotlin.jvm.internal.k.a(this.c, "2")) {
                if (searchROrPResult.getData() != null) {
                    SearchROrPData data4 = searchROrPResult.getData();
                    kotlin.jvm.internal.k.c(data4);
                    SeriesSearchResult seriesResult = data4.getSeriesResult();
                    if (wa.b.g(seriesResult != null ? seriesResult.getSeriesList() : null)) {
                        va.g1 g1VarA2 = e2.this.a();
                        SearchROrPData data5 = searchROrPResult.getData();
                        kotlin.jvm.internal.k.c(data5);
                        SeriesSearchResult seriesResult2 = data5.getSeriesResult();
                        kotlin.jvm.internal.k.c(seriesResult2);
                        List seriesList = seriesResult2.getSeriesList();
                        kotlin.jvm.internal.k.c(seriesList);
                        SearchROrPData data6 = searchROrPResult.getData();
                        kotlin.jvm.internal.k.c(data6);
                        SeriesSearchResult seriesResult3 = data6.getSeriesResult();
                        kotlin.jvm.internal.k.c(seriesResult3);
                        g1VarA2.e4(seriesList, seriesResult3.getTotalSize(), this.d, this.c);
                        return;
                    }
                }
                e2.this.a().i4("", this.d, this.c);
                return;
            }
            if (kotlin.jvm.internal.k.a(this.c, "3")) {
                if (searchROrPResult.getData() == null) {
                    e2.this.a().i4("", this.d, this.c);
                    return;
                }
                va.g1 g1VarA3 = e2.this.a();
                SearchROrPData data7 = searchROrPResult.getData();
                kotlin.jvm.internal.k.c(data7);
                g1VarA3.y5(data7.getPersonResult(), this.d, this.c);
                return;
            }
            if (kotlin.jvm.internal.k.a(this.c, "4")) {
                if (searchROrPResult.getData() == null) {
                    e2.this.a().i4("", this.d, this.c);
                    return;
                }
                va.g1 g1VarA4 = e2.this.a();
                SearchROrPData data8 = searchROrPResult.getData();
                kotlin.jvm.internal.k.c(data8);
                g1VarA4.G1(data8.getResourceResult(), this.d, this.c);
                return;
            }
            if (searchROrPResult.getData() == null) {
                e2.this.a().i4("", this.d, this.c);
                return;
            }
            va.g1 g1VarA5 = e2.this.a();
            SearchROrPData data9 = searchROrPResult.getData();
            kotlin.jvm.internal.k.c(data9);
            g1VarA5.f5(data9, this.d, this.c);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onError(Throwable th) {
            kotlin.jvm.internal.k.f(th, "e");
            super.onError(th);
            e2.this.a().i4(wa.a.a(th, "eb2", "500", "500"), this.d, this.c);
        }

        @Override // ya.a, io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            kotlin.jvm.internal.k.f(disposable, "d");
            super.onSubscribe(disposable);
            e2.this.d();
            e2.this.b = disposable;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(va.g1 g1Var) {
        super(g1Var);
        kotlin.jvm.internal.k.f(g1Var, "view");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        Disposable disposable = this.b;
        if (disposable != null) {
            wa.b.b(disposable);
        }
        this.b = null;
    }

    public final void e(String str, String str2, int i, int i2) {
        kotlin.jvm.internal.k.f(str, "value");
        wa.b.a(db.f.f.a().s0(str, str2, i, i2), a().N3()).subscribe(new a(str2, str));
    }
}
