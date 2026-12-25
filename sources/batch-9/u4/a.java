package u4;

import a4.n;
import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import e4.g;
import e4.m;
import e4.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.ThreadSafe;
import o4.h;
import o4.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@ThreadSafe
public class a {
    private static final long r = TimeUnit.DAYS.toMillis(366L);
    private static volatile ScheduledExecutorService s = null;
    private static final Object t = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static volatile e f5u = new c();
    private final Object a;
    private final PowerManager.WakeLock b;
    private int c;
    private Future<?> d;
    private long e;
    private final Set<f> f;
    private boolean g;
    private int h;
    o4.b i;
    private e4.d j;
    private WorkSource k;
    private final String l;
    private final String m;
    private final Context n;
    private final Map<String, d> o;
    private AtomicInteger p;
    private final ScheduledExecutorService q;

    public static /* synthetic */ void e(a aVar) {
        synchronized (aVar.a) {
            if (aVar.b()) {
                Log.e("WakeLock", String.valueOf(aVar.l).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                aVar.g();
                if (aVar.b()) {
                    aVar.c = 1;
                    aVar.h(0);
                }
            }
        }
    }

    private final String f(String str) {
        if (this.g) {
            TextUtils.isEmpty(null);
        }
        return null;
    }

    private final void g() {
        if (this.f.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f);
        this.f.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        throw null;
    }

    private final void h(int i) {
        synchronized (this.a) {
            if (b()) {
                if (this.g) {
                    int i2 = this.c - 1;
                    this.c = i2;
                    if (i2 > 0) {
                        return;
                    }
                } else {
                    this.c = 0;
                }
                g();
                Iterator<d> it = this.o.values().iterator();
                while (it.hasNext()) {
                    it.next().a = 0;
                }
                this.o.clear();
                Future<?> future = this.d;
                if (future != null) {
                    future.cancel(false);
                    this.d = null;
                    this.e = 0L;
                }
                this.h = 0;
                try {
                    if (this.b.isHeld()) {
                        try {
                            this.b.release();
                            if (this.i != null) {
                                this.i = null;
                            }
                        } catch (RuntimeException e) {
                            if (!e.getClass().equals(RuntimeException.class)) {
                                throw e;
                            }
                            Log.e("WakeLock", String.valueOf(this.l).concat(" failed to release!"), e);
                            if (this.i != null) {
                                this.i = null;
                            }
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.l).concat(" should be held!"));
                    }
                } catch (Throwable th) {
                    if (this.i != null) {
                        this.i = null;
                    }
                    throw th;
                }
            }
        }
    }

    public void a(long j) {
        this.p.incrementAndGet();
        long jMax = Math.max(Math.min(Long.MAX_VALUE, r), 1L);
        if (j > 0) {
            jMax = Math.min(j, jMax);
        }
        synchronized (this.a) {
            if (!b()) {
                this.i = o4.b.a(false, null);
                this.b.acquire();
                this.j.elapsedRealtime();
            }
            this.c++;
            this.h++;
            f(null);
            d dVar = this.o.get(null);
            if (dVar == null) {
                dVar = new d(null);
                this.o.put(null, dVar);
            }
            dVar.a++;
            long jElapsedRealtime = this.j.elapsedRealtime();
            long j2 = Long.MAX_VALUE - jElapsedRealtime > jMax ? jElapsedRealtime + jMax : Long.MAX_VALUE;
            if (j2 > this.e) {
                this.e = j2;
                Future<?> future = this.d;
                if (future != null) {
                    future.cancel(false);
                }
                this.d = this.q.schedule(new Runnable() { // from class: u4.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.e(this.a);
                    }
                }, jMax, TimeUnit.MILLISECONDS);
            }
        }
    }

    public boolean b() {
        boolean z;
        synchronized (this.a) {
            z = this.c > 0;
        }
        return z;
    }

    public void c() {
        if (this.p.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.l).concat(" release without a matched acquire!"));
        }
        synchronized (this.a) {
            f(null);
            if (this.o.containsKey(null)) {
                d dVar = this.o.get(null);
                if (dVar != null) {
                    int i = dVar.a - 1;
                    dVar.a = i;
                    if (i == 0) {
                        this.o.remove(null);
                    }
                }
            } else {
                Log.w("WakeLock", String.valueOf(this.l).concat(" counter does not exist"));
            }
            h(0);
        }
    }

    public void d(boolean z) {
        synchronized (this.a) {
            this.g = z;
        }
    }

    public a(Context context, int i, String str) {
        String str2;
        String packageName = context.getPackageName();
        this.a = new Object();
        this.c = 0;
        this.f = new HashSet();
        this.g = true;
        this.j = g.b();
        this.o = new HashMap();
        this.p = new AtomicInteger(0);
        n.j(context, "WakeLock: context must not be null");
        n.f(str, "WakeLock: wakeLockName must not be empty");
        this.n = context.getApplicationContext();
        this.m = str;
        this.i = null;
        if (!"com.google.android.gms".equals(context.getPackageName())) {
            String strValueOf = String.valueOf(str);
            if (strValueOf.length() != 0) {
                str2 = "*gcore*:".concat(strValueOf);
            } else {
                str2 = new String("*gcore*:");
            }
            this.l = str2;
        } else {
            this.l = str;
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager != null) {
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(i, str);
            this.b = wakeLockNewWakeLock;
            if (o.c(context)) {
                WorkSource workSourceB = o.b(context, m.a(packageName) ? context.getPackageName() : packageName);
                this.k = workSourceB;
                if (workSourceB != null) {
                    i(wakeLockNewWakeLock, workSourceB);
                }
            }
            ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = s;
            if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                synchronized (t) {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = s;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        h.a();
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        s = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                }
            }
            this.q = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
            return;
        }
        StringBuilder sb = new StringBuilder(29);
        sb.append((CharSequence) "expected a non-null reference", 0, 29);
        throw new i(sb.toString());
    }

    private static void i(PowerManager.WakeLock wakeLock, WorkSource workSource) {
        try {
            wakeLock.setWorkSource(workSource);
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e) {
            Log.wtf("WakeLock", e.toString());
        }
    }
}
