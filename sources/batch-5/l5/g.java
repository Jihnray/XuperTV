package l5;

import e5.r;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g {
    private final r a;

    private static h a(int i8) {
        if (i8 == 3) {
            return new l();
        }
        b5.f.f().d("Could not determine SettingsJsonTransform for settings version " + i8 + ". Using default settings values.");
        return new b();
    }

    public d b(JSONObject jSONObject) {
        return a(jSONObject.getInt("settings_version")).a(this.a, jSONObject);
    }

    g(r rVar) {
        this.a = rVar;
    }
}
