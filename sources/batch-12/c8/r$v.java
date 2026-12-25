package c8;

import core.request.result.GetAuthInfoResult;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r$v implements va.a {
    final /* synthetic */ r a;

    r$v(r rVar) {
        this.a = rVar;
    }

    @Override // va.u1
    public <T> ic.b<T> N3() {
        return this.a.N3();
    }

    @Override // va.a
    public void n(GetAuthInfoResult getAuthInfoResult) {
        kotlin.jvm.internal.k.f(getAuthInfoResult, "result");
        this.a.n(getAuthInfoResult);
        try {
            this.a.L2(true);
        } finally {
            r.Z3(this.a);
        }
    }

    @Override // va.a
    public void r(String str) {
        this.a.r(str);
        r.Z3(this.a);
    }
}
