package core.request.proxy.bean;

import java.util.Map;
import kotlin.jvm.internal.k;
import td.q;
import ud.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetMatchEventReqParams extends BaseRequestParams {
    private final String gameId;

    public GetMatchEventReqParams(String str) {
        k.f(str, "gameId");
        this.gameId = str;
    }

    public final String getGameId() {
        return this.gameId;
    }

    @Override // core.request.proxy.bean.BaseRequestParams, hd.a
    public Map<String, Object> toMap() {
        return z.b(q.a("gameId", this.gameId));
    }
}
