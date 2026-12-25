package t;

import android.content.res.Configuration;
import android.os.Build;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c {
    public static d a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? d.d(androidx.appcompat.app.h.a(configuration)) : d.a(configuration.locale);
    }
}
