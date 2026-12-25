package c8;

import com.dcs.bean.DomainInfo;
import u8.a$e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class r$g implements a$e {
    final /* synthetic */ DomainInfo a;

    r$g(DomainInfo domainInfo) {
        this.a = domainInfo;
    }

    @Override // u8.a$e
    public String a() {
        return w2.a.a.j("key_appdownload");
    }

    @Override // u8.a$e
    public void onBusinessFailure() {
        w2.a.a.v(this.a, "key_update");
    }
}
