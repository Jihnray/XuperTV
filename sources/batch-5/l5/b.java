package l5;

import e5.r;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class b implements h {
    b() {
    }

    static d b(r rVar) {
        return new d(((long) 3600000) + rVar.a(), new d.b(8, 4), new d.a(true, false), 0, 3600, 10.0d, 1.2d, 60);
    }

    @Override // l5.h
    public d a(r rVar, JSONObject jSONObject) {
        return b(rVar);
    }
}
