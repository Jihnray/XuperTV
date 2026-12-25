package kd;

import java.util.concurrent.TimeUnit;
import okhttp3.ConnectionPool;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class e {
    private static final ConnectionPool a = new ConnectionPool(5, 2L, TimeUnit.MINUTES);

    public static synchronized ConnectionPool a() {
        return a;
    }
}
