package core.request.proxy.bean;

import java.util.Map;
import kotlin.jvm.internal.k;
import td.l;
import td.q;
import ud.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetAllMatchReqParams extends BaseRequestParams {
    private final String appId;
    private final String gameId;
    private final String match;
    private final int pageSize;

    @Override // core.request.proxy.bean.BaseRequestParams, hd.a
    public Map<String, Object> toMap() {
        return z.f(new l[]{q.a("appId", this.appId), q.a("match", this.match), q.a("gameId", this.gameId), q.a("pageSize", Integer.valueOf(this.pageSize))});
    }

    public GetAllMatchReqParams(String str, String str2, String str3, int i) {
        k.f(str, "appId");
        k.f(str2, "match");
        k.f(str3, "gameId");
        this.appId = str;
        this.match = str2;
        this.gameId = str3;
        this.pageSize = i;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final String getMatch() {
        return this.match;
    }

    public final int getPageSize() {
        return this.pageSize;
    }
}
