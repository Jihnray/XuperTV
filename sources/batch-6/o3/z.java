package o3;

import android.app.job.JobInfo;
import com.google.auto.value.AutoValue;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@AutoValue
public abstract class z {

    public static class a {
        private r3.a a;
        private Map<e3.d, b> b = new HashMap();

        public a a(e3.d dVar, b bVar) {
            this.b.put(dVar, bVar);
            return this;
        }

        public z b() {
            if (this.a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.b.keySet().size() < e3.d.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map<e3.d, b> map = this.b;
            this.b = new HashMap();
            return z.d(this.a, map);
        }

        public a c(r3.a aVar) {
            this.a = aVar;
            return this;
        }
    }

    @AutoValue
    public static abstract class b {

        @AutoValue.Builder
        public static abstract class a {
            public abstract b a();

            public abstract a b(long j);

            public abstract a c(Set<c> set);

            public abstract a d(long j);
        }

        abstract long b();

        abstract Set<c> c();

        abstract long d();

        public static a a() {
            return new d.b().c(Collections.emptySet());
        }
    }

    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    abstract r3.a e();

    abstract Map<e3.d, b> h();

    private long a(int i, long j) {
        int i2 = i - 1;
        double dMax = Math.max(1.0d, Math.log(10000.0d) / Math.log((j > 1 ? j : 2L) * ((long) i2)));
        double dPow = Math.pow(3.0d, i2);
        double d = j;
        Double.isNaN(d);
        return (long) (dPow * d * dMax);
    }

    public static a b() {
        return new a();
    }

    static z d(r3.a aVar, Map<e3.d, b> map) {
        return new o3.c(aVar, map);
    }

    private static <T> Set<T> i(T... tArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(tArr)));
    }

    private void j(JobInfo.Builder builder, Set<c> set) {
        if (set.contains(c.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(c.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(c.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    public static z f(r3.a aVar) {
        return b().a(e3.d.a, b.a().b(30000L).d(86400000L).a()).a(e3.d.c, b.a().b(1000L).d(86400000L).a()).a(e3.d.b, b.a().b(86400000L).d(86400000L).c(i(c.NETWORK_UNMETERED, c.DEVICE_IDLE)).a()).c(aVar).b();
    }

    public JobInfo.Builder c(JobInfo.Builder builder, e3.d dVar, long j, int i) {
        builder.setMinimumLatency(g(dVar, j, i));
        j(builder, h().get(dVar).c());
        return builder;
    }

    public long g(e3.d dVar, long j, int i) {
        long jA = j - e().a();
        b bVar = h().get(dVar);
        return Math.min(Math.max(a(i, bVar.b()), jA), bVar.d());
    }
}
