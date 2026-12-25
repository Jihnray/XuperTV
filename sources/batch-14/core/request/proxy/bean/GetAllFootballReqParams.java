package core.request.proxy.bean;

import java.util.Map;
import kotlin.jvm.internal.k;
import td.l;
import td.q;
import ud.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetAllFootballReqParams extends BaseRequestParams {
    private final String appId;
    private final String appLanguage;
    private final String date;
    private final String gameId;
    private final String match;

    @Override // core.request.proxy.bean.BaseRequestParams, hd.a
    public Map<String, Object> toMap() {
        return z.f(new l[]{q.a("appId", this.appId), q.a("match", this.match), q.a("date", this.date), q.a("gameId", this.gameId), q.a("appLanguage", this.appLanguage)});
    }

    public GetAllFootballReqParams(String str, String str2, String str3, String str4, String str5) {
        k.f(str, "appId");
        k.f(str2, "match");
        k.f(str3, "date");
        k.f(str5, "appLanguage");
        this.appId = str;
        this.match = str2;
        this.date = str3;
        this.gameId = str4;
        this.appLanguage = str5;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppLanguage() {
        return this.appLanguage;
    }

    public final String getDate() {
        return this.date;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final String getMatch() {
        return this.match;
    }
}
