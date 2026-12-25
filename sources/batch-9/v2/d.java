package v2;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d {
    private static Gson a;

    private d() {
    }

    public static Gson a() {
        if (a == null) {
            synchronized (d.class) {
                if (a == null) {
                    a = new GsonBuilder().disableHtmlEscaping().create();
                }
            }
        }
        return a;
    }
}
