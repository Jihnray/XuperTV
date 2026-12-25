package core.request.proxy.bean;

import java.util.Map;
import kotlin.jvm.internal.k;
import td.l;
import td.q;
import ud.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetNearestMatchV4ReqParams extends BaseRequestParams {
    private final String appId;
    private final String appLanguage;
    private final int pageSize;

    @Override // core.request.proxy.bean.BaseRequestParams, hd.a
    public Map<String, Object> toMap() {
        return z.f(new l[]{q.a("appId", this.appId), q.a("pageSize", Integer.valueOf(this.pageSize)), q.a("appLanguage", this.appLanguage)});
    }

    public GetNearestMatchV4ReqParams(String str, int i, String str2) {
        k.f(str, "appId");
        k.f(str2, "appLanguage");
        this.appId = str;
        this.pageSize = i;
        this.appLanguage = str2;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppLanguage() {
        return this.appLanguage;
    }

    public final int getPageSize() {
        return this.pageSize;
    }
}
