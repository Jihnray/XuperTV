package sc;

import android.text.TextUtils;
import av.r0;
import ca.p1;
import cb.e2;
import core.request.result.AssetList;
import core.request.result.PersonDetailInfo;
import core.request.result.PersonSearchResult;
import core.request.result.ResourceSearchResult;
import core.request.result.SearchROrPData;
import java.util.List;
import va.g1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d0 implements qc.e, g1 {
    private g9.d<qc.e> a;
    private qc.f b;
    private String c;
    private int d;
    private final int e;
    private final td.f f;

    static final class a extends kotlin.jvm.internal.l implements ee.a<e2> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final e2 invoke() {
            return new e2(d0.this);
        }
    }

    @Override // va.g1
    public void G1(ResourceSearchResult resourceSearchResult, String str, String str2) {
        kotlin.jvm.internal.k.f(str, "searchStr");
        kotlin.jvm.internal.k.f(str2, "searchType");
    }

    @Override // va.g1
    public void R4(List<AssetList> list, int i, String str, String str2) {
        kotlin.jvm.internal.k.f(list, "data");
        kotlin.jvm.internal.k.f(str, "searchStr");
        kotlin.jvm.internal.k.f(str2, "searchType");
    }

    @Override // va.g1
    public void e4(List<AssetList> list, int i, String str, String str2) {
        kotlin.jvm.internal.k.f(list, "data");
        kotlin.jvm.internal.k.f(str, "searchStr");
        kotlin.jvm.internal.k.f(str2, "searchType");
    }

    @Override // va.g1
    public void f5(SearchROrPData searchROrPData, String str, String str2) {
        kotlin.jvm.internal.k.f(searchROrPData, "data");
        kotlin.jvm.internal.k.f(str, "searchStr");
    }

    public void h2() {
    }

    public void q0() {
    }

    public d0(g9.d<qc.e> dVar, qc.f fVar) {
        kotlin.jvm.internal.k.f(dVar, "frag");
        kotlin.jvm.internal.k.f(fVar, "view");
        this.a = dVar;
        this.b = fVar;
        this.c = "";
        this.e = 25;
        this.f = td.h.a(new a());
    }

    private final e2 I0() {
        return (e2) this.f.getValue();
    }

    public <T> ic.b<T> N3() {
        return this.a.j9(jc.b.DESTROY);
    }

    @Override // va.g1
    public void i4(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "errCode");
        kotlin.jvm.internal.k.f(str2, "searchStr");
        int i = this.d;
        if (i <= 1) {
            this.c = "";
        }
        this.d = i - 1;
        this.b.b();
        this.b.i(str);
    }

    @Override // qc.e
    public void t() {
        this.d++;
        this.b.a();
        I0().e(this.c, "3", this.d, this.e);
    }

    @Override // qc.e
    public String x() {
        return this.c;
    }

    @Override // va.g1
    public void y5(PersonSearchResult personSearchResult, String str, String str2) {
        List<PersonDetailInfo> list;
        kotlin.jvm.internal.k.f(str, "searchStr");
        kotlin.jvm.internal.k.f(str2, "searchType");
        if (r0.f(this.c, str)) {
            return;
        }
        this.b.b();
        if (this.d > 1) {
            List<PersonDetailInfo> personList = personSearchResult != null ? personSearchResult.getPersonList() : null;
            list = kotlin.jvm.internal.a0.j(personList) ? personList : null;
            if (list != null) {
                this.b.q(list);
                return;
            }
            return;
        }
        int totalSize = personSearchResult != null ? personSearchResult.getTotalSize() : 0;
        List<PersonDetailInfo> personList2 = personSearchResult != null ? personSearchResult.getPersonList() : null;
        list = kotlin.jvm.internal.a0.j(personList2) ? personList2 : null;
        if (totalSize == 0 || wa.b.d(list)) {
            this.b.m();
            return;
        }
        qc.f fVar = this.b;
        kotlin.jvm.internal.k.c(list);
        fVar.t(list, totalSize);
    }

    @Override // qc.e
    public void c(String str) {
        if (!wa.b.c(str) && !TextUtils.equals(str, this.c)) {
            this.d = 1;
            kotlin.jvm.internal.k.c(str);
            this.c = str;
            this.b.a();
            this.b.Q();
            I0().e(this.c, "3", this.d, this.e);
            p1.a.s("EVENT_SEARCH_GLOBAL", this.c, 2);
        }
    }
}
