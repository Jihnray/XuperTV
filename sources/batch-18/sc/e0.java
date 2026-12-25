package sc;

import cb.m2;
import core.request.result.StartPlayVODResult;
import core.request.result.StartPlayVODResultData;
import va.n1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e0 implements h9.a, n1 {
    private e9.c a;
    private qc.g b;
    private final String c;
    private m2 d;

    public void I0(int i, String str, String str2, String str3, int i2, String str4, int[] iArr) {
        kotlin.jvm.internal.k.f(str, "contentId");
        kotlin.jvm.internal.k.f(str3, "type");
        this.b.U3();
        m2 m2Var = new m2(this);
        this.d = m2Var;
        m2Var.b(i, str, str2, str3, i2, str4, iArr);
    }

    public void h2() {
    }

    public void q0() {
    }

    public e0(e9.c cVar, qc.g gVar) {
        kotlin.jvm.internal.k.f(cVar, "fragment");
        kotlin.jvm.internal.k.f(gVar, "view");
        this.a = cVar;
        this.b = gVar;
        this.c = e0.class.getSimpleName();
    }

    @Override // va.n1
    public void I1(StartPlayVODResult startPlayVODResult, int i) {
        kotlin.jvm.internal.k.f(startPlayVODResult, "result");
        StartPlayVODResultData data = startPlayVODResult.getData();
        if (data != null) {
            this.b.f3(data, i);
        }
    }

    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    @Override // va.n1
    public void U(String str, int i) {
        kotlin.jvm.internal.k.f(str, "errCode");
        this.b.U(str, i);
    }
}
