package core.request.proxy.bean;

import java.util.Map;
import kotlin.jvm.internal.k;
import td.q;
import ud.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetShelveMatchReqParams extends BaseRequestParams {
    private final String appId;

    public GetShelveMatchReqParams(String str) {
        k.f(str, "appId");
        this.appId = str;
    }

    public final String getAppId() {
        return this.appId;
    }

    @Override // core.request.proxy.bean.BaseRequestParams, hd.a
    public Map<String, Object> toMap() {
        return z.b(q.a("appId", this.appId));
    }
}
