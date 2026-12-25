package rc;

import core.request.result.ChildColumn;
import core.request.result.GetColumnContentsResult;
import core.request.result.GetColumnContentsResultData;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q implements pc.k, va.c0 {
    private e9.a a;
    private pc.l b;
    private final td.f c;
    private final td.f d;

    static final class a extends kotlin.jvm.internal.l implements ee.a<cb.h0> {
        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final cb.h0 invoke() {
            return new cb.h0(q.this, null, 2, null);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.a<String> {
        public static final b e = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return k2.a.a.a().I() ? "1" : "0";
        }
    }

    public void h2() {
    }

    public q(e9.a aVar, pc.l lVar) {
        kotlin.jvm.internal.k.f(aVar, "activity");
        kotlin.jvm.internal.k.f(lVar, "view");
        this.a = aVar;
        this.b = lVar;
        this.c = td.h.a(new a());
        this.d = td.h.a(b.e);
    }

    private final cb.h0 I0() {
        return (cb.h0) this.c.getValue();
    }

    private final String z3() {
        return (String) this.d.getValue();
    }

    @Override // va.c0
    public void K5(String str, int i, boolean z) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.b();
        this.b.j2();
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    public void q0() {
        Object objA = o9.a.a.a("Special_root");
        ChildColumn childColumn = objA instanceof ChildColumn ? (ChildColumn) objA : null;
        if (childColumn != null) {
            this.b.a();
            I0().b(Integer.valueOf(childColumn.getId()), "1", 1, 1000, null, 0, z3());
        }
    }

    @Override // va.c0
    public void v0(GetColumnContentsResult getColumnContentsResult, int i) {
        List childColumnList;
        kotlin.jvm.internal.k.f(getColumnContentsResult, "result");
        this.b.b();
        GetColumnContentsResultData data = getColumnContentsResult.getData();
        if (((data == null || (childColumnList = data.getChildColumnList()) == null) ? 0 : childColumnList.size()) <= 0) {
            this.b.j2();
            return;
        }
        pc.l lVar = this.b;
        GetColumnContentsResultData data2 = getColumnContentsResult.getData();
        kotlin.jvm.internal.k.c(data2);
        lVar.j0(data2);
    }
}
