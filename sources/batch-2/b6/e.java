package b6;

import com.google.firebase.installations.i;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class e {
    private static final long d = TimeUnit.HOURS.toMillis(24L);
    private static final long e = TimeUnit.MINUTES.toMillis(30L);
    private final i a = i.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f338c;

    private synchronized long a(int i) {
        if (!c(i)) {
            return d;
        }
        double dPow = Math.pow(2.0d, this.f338c);
        double dE = this.a.e();
        Double.isNaN(dE);
        return (long) Math.min(dPow + dE, e);
    }

    private static boolean c(int i) {
        return i == 429 || (i >= 500 && i < 600);
    }

    private static boolean d(int i) {
        return (i >= 200 && i < 300) || i == 401 || i == 404;
    }

    private synchronized void e() {
        this.f338c = 0;
    }

    public synchronized boolean b() {
        return this.f338c == 0 || this.a.a() > this.f337b;
    }

    public synchronized void f(int i) {
        if (d(i)) {
            e();
            return;
        }
        this.f338c++;
        this.f337b = this.a.a() + a(i);
    }

    e() {
    }
}
