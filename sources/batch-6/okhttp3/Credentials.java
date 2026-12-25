package okhttp3;

import java.nio.charset.Charset;
import okhttp3.internal.Util;
import okio.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class Credentials {
    public static String basic(String str, String str2) {
        return basic(str, str2, Util.ISO_8859_1);
    }

    public static String basic(String str, String str2, Charset charset) {
        return "Basic " + f.k(str + ":" + str2, charset).a();
    }

    private Credentials() {
    }
}
