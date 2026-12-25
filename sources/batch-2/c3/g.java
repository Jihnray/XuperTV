package c3;

import android.os.SystemClock;
import java.util.Random;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g {
    public static final g a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Random f370b = new Random();

    private g() {
    }

    public final String a() {
        try {
            StringBuilder sb = new StringBuilder(12);
            for (int i = 0; i < 12; i++) {
                sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(f370b.nextInt(62)));
            }
            String string = sb.toString();
            kotlin.jvm.internal.k.e(string, "sb.toString()");
            return string;
        } catch (Exception unused) {
            return String.valueOf(SystemClock.elapsedRealtime());
        }
    }
}
