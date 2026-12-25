package fa;

import android.net.TrafficStats;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e {
    public static final e a = new e();

    private e() {
    }

    public final long a() {
        return TrafficStats.getTotalRxBytes();
    }
}
