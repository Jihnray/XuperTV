package kb;

import cb.z;
import core.request.result.ExchangeResult;
import kotlin.jvm.internal.k;
import va.w;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a implements w {
    private jb.a a;
    private final z b = new z(this);

    public void d() {
        this.a = null;
    }

    @Override // va.w
    public void M(String str) {
        k.f(str, "errCode");
        jb.a aVar = this.a;
        if (aVar != null) {
            aVar.M(str);
        }
    }

    @Override // va.w
    public void Y(ExchangeResult exchangeResult) {
        k.f(exchangeResult, "it");
        jb.a aVar = this.a;
        if (aVar != null) {
            aVar.Y(exchangeResult);
        }
    }

    public final void c(String str) {
        k.f(str, "exchangeCode");
        this.b.b(str);
    }

    public a(jb.a aVar) {
        this.a = aVar;
    }
}
