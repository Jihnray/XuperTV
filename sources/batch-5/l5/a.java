package l5;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a {
    private final File a;

    private File a() {
        return this.a;
    }

    public JSONObject b() throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        Exception e;
        JSONObject jSONObject;
        b5.f.f().b("Checking for cached settings...");
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File fileA = a();
                if (fileA.exists()) {
                    fileInputStream = new FileInputStream(fileA);
                    try {
                        jSONObject = new JSONObject(e5.g.C(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        b5.f.f().e("Failed to fetch cached settings", e);
                        e5.g.e(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } else {
                    b5.f.f().i("Settings file does not exist.");
                    jSONObject = null;
                }
                e5.g.e(fileInputStream2, "Error while closing settings cache file.");
                return jSONObject;
            } catch (Throwable th2) {
                th = th2;
                e5.g.e(fileInputStream, "Error while closing settings cache file.");
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th3) {
            fileInputStream = null;
            th = th3;
            e5.g.e(fileInputStream, "Error while closing settings cache file.");
            throw th;
        }
    }

    public void c(long j2, JSONObject jSONObject) throws Throwable {
        Exception e;
        Throwable th;
        b5.f.f().i("Writing settings to cache file...");
        if (jSONObject != null) {
            FileWriter fileWriter = null;
            try {
                try {
                    jSONObject.put("expires_at", j2);
                    FileWriter fileWriter2 = new FileWriter(a());
                    try {
                        fileWriter2.write(jSONObject.toString());
                        fileWriter2.flush();
                        e5.g.e(fileWriter2, "Failed to close settings writer.");
                    } catch (Exception e2) {
                        e = e2;
                        fileWriter = fileWriter2;
                        b5.f.f().e("Failed to cache settings", e);
                        e5.g.e(fileWriter, "Failed to close settings writer.");
                    } catch (Throwable th2) {
                        th = th2;
                        fileWriter = fileWriter2;
                        e5.g.e(fileWriter, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
    }

    public a(j5.f fVar) {
        this.a = fVar.e("com.crashlytics.settings.json");
    }
}
