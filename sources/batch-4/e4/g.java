package e4;

import android.os.SystemClock;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g implements d {
    private static final g a = new g();

    private g() {
    }

    public static d b() {
        return a;
    }

    @Override // e4.d
    public final long a() {
        return System.nanoTime();
    }

    @Override // e4.d
    public final long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // e4.d
    public final long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }
}
