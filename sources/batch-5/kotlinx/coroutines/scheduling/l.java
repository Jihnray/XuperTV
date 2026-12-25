package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.x;
import kotlinx.coroutines.internal.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l {
    public static final long a = z.e("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, null);
    public static final int b = z.d("kotlinx.coroutines.scheduler.core.pool.size", je.f.a(x.a(), 2), 1, 0, 8, null);
    public static final int c = z.d("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
    public static final long d = TimeUnit.SECONDS.toNanos(z.e("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null));
    public static g e = e.a;
    public static final i f = new j(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f228g = new j(1);
}
