package core.request.proxy.bean;

import java.util.Map;
import kotlin.jvm.internal.k;
import td.l;
import td.q;
import ud.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetMatchStatReqParams extends BaseRequestParams {
    private final String gameId;
    private final String teamAName;
    private final String teamBName;

    @Override // core.request.proxy.bean.BaseRequestParams, hd.a
    public Map<String, Object> toMap() {
        return z.f(new l[]{q.a("gameId", this.gameId), q.a("teamAName", this.teamAName), q.a("teamBName", this.teamBName)});
    }

    public GetMatchStatReqParams(String str, String str2, String str3) {
        k.f(str, "gameId");
        k.f(str2, "teamAName");
        k.f(str3, "teamBName");
        this.gameId = str;
        this.teamAName = str2;
        this.teamBName = str3;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final String getTeamAName() {
        return this.teamAName;
    }

    public final String getTeamBName() {
        return this.teamBName;
    }
}
