package cc;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class c {
    private static Gson a;

    private c() {
    }

    public static Gson a() {
        if (a == null) {
            synchronized (c.class) {
                if (a == null) {
                    a = new GsonBuilder().disableHtmlEscaping().create();
                }
            }
        }
        return a;
    }
}
