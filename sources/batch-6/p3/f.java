package p3;

import android.content.Context;
import javax.inject.Named;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class f {
    @Named("SQLITE_DB_NAME")
    static String a() {
        return "com.google.android.datatransport.events";
    }

    @Named("SCHEMA_VERSION")
    static int c() {
        return t0.d;
    }

    static e d() {
        return e.a;
    }

    @Named("PACKAGE_NAME")
    static String b(Context context) {
        return context.getPackageName();
    }
}
