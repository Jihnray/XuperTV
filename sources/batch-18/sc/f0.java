package sc;

import android.text.TextUtils;
import av.r0;
import ca.p1;
import cb.e2;
import core.request.result.AssetList;
import core.request.result.PersonSearchResult;
import core.request.result.ResourceSearchResult;
import core.request.result.SearchROrPData;
import java.util.List;
import va.g1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f0 implements qc.h, g1 {
    private g9.d<qc.h> a;
    private qc.i b;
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
            return new e2(f0.this);
        }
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

    @Override // va.g1
    public void y5(PersonSearchResult personSearchResult, String str, String str2) {
        kotlin.jvm.internal.k.f(str, "searchStr");
        kotlin.jvm.internal.k.f(str2, "searchType");
    }

    public f0(g9.d<qc.h> dVar, qc.i iVar) {
        kotlin.jvm.internal.k.f(dVar, "frag");
        kotlin.jvm.internal.k.f(iVar, "view");
        this.a = dVar;
        this.b = iVar;
        this.c = "";
        this.e = 25;
        this.f = td.h.a(new a());
    }

    private final e2 I0() {
        return (e2) this.f.getValue();
    }

    /* JADX WARN: Unreachable blocks removed: 9, instructions: 9 */
    @Override // va.g1
    public void G1(ResourceSearchResult resourceSearchResult, String str, String str2) {
        kotlin.jvm.internal.k.f(str, "searchStr");
        kotlin.jvm.internal.k.f(str2, "searchType");
        if (r0.f(this.c, str)) {
            return;
        }
        this.b.b();
        if (this.d > 1) {
            List<AssetList> resourceList = resourceSearchResult != null ? resourceSearchResult.getResourceList() : null;
            List<AssetList> list = kotlin.jvm.internal.a0.j(resourceList) ? resourceList : null;
            if (wa.b.d(list)) {
                return;
            }
            r0.e(list);
            qc.i iVar = this.b;
            kotlin.jvm.internal.k.c(list);
            iVar.q(list);
            return;
        }
        String strD = r0.d(this.c, str, resourceSearchResult);
        if (strD != null) {
            I0().e(strD, "4", this.d, this.e);
            return;
        }
        List<AssetList> listC = r0.c(this.c, str, resourceSearchResult);
        int iA = r0.a(resourceSearchResult, listC);
        if (iA == 0 || wa.b.d(listC)) {
            this.d--;
            this.b.m();
        } else {
            qc.i iVar2 = this.b;
            kotlin.jvm.internal.k.c(listC);
            iVar2.t(listC, iA);
        }
    }

    public <T> ic.b<T> N3() {
        return this.a.j9(jc.b.DESTROY);
    }

    @Override // va.g1
    public void i4(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "errCode");
        kotlin.jvm.internal.k.f(str2, "searchStr");
        String str4 = this.c;
        if (r0.f(str4, str2)) {
            return;
        }
        if (this.d > 1 || !r0.o(this.b, str4)) {
            int i = this.d;
            if (i <= 1) {
                this.c = "";
            }
            this.d = i - 1;
            this.b.b();
            this.b.i(str);
        }
    }

    @Override // qc.h
    public void t() {
        this.d++;
        this.b.a();
        I0().e(this.c, "4", this.d, this.e);
    }

    @Override // qc.h
    public String x() {
        return this.c;
    }

    @Override // qc.h
    public void c(String str) {
        if (!wa.b.c(str) && !TextUtils.equals(str, this.c)) {
            this.d = 1;
            kotlin.jvm.internal.k.c(str);
            this.c = str;
            if (!r0.n(this.b, str)) {
                this.b.a();
                this.b.Q();
            }
            I0().e(this.c, "4", this.d, this.e);
            p1.a.s("EVENT_SEARCH_GLOBAL", this.c, 1);
        }
    }
}
