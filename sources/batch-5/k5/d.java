package k5;

import e3.f;
import e3.h;
import e5.b0;
import e5.p;
import g5.a0;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import v4.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class d {
    private final double a;
    private final double b;
    private final long c;
    private final int d;
    private final BlockingQueue<Runnable> e;
    private final ThreadPoolExecutor f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f<a0> f191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b0 f192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f194j;

    private final class b implements Runnable {
        private final p a;
        private final i<p> b;

        private b(p pVar, i<p> iVar) {
            this.a = pVar;
            this.b = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.m(this.a, this.b);
            d.this.f192h.c();
            double dF = d.this.f();
            b5.f.f().b("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dF / 1000.0d)) + " s for report: " + this.a.d());
            d.n(dF);
        }
    }

    d(f<a0> fVar, l5.d dVar, b0 b0Var) {
        this(dVar.f, dVar.f233g, ((long) dVar.f234h) * 1000, fVar, b0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n(double d) {
        try {
            Thread.sleep((long) d);
        } catch (InterruptedException unused) {
        }
    }

    d(double d, double d2, long j2, f<a0> fVar, b0 b0Var) {
        this.a = d;
        this.b = d2;
        this.c = j2;
        this.f191g = fVar;
        this.f192h = b0Var;
        int i8 = (int) d;
        this.d = i8;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i8);
        this.e = arrayBlockingQueue;
        this.f = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f193i = 0;
        this.f194j = 0L;
    }

    private int g() {
        if (this.f194j == 0) {
            this.f194j = l();
        }
        int iL = (int) ((l() - this.f194j) / this.c);
        int iMin = j() ? Math.min(100, this.f193i + iL) : Math.max(0, this.f193i - iL);
        if (this.f193i != iMin) {
            this.f193i = iMin;
            this.f194j = l();
        }
        return iMin;
    }

    private boolean i() {
        return this.e.size() < this.d;
    }

    private boolean j() {
        return this.e.size() == this.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(i iVar, p pVar, Exception exc) {
        if (exc != null) {
            iVar.d(exc);
        } else {
            iVar.e(pVar);
        }
    }

    i<p> h(p pVar, boolean z) {
        synchronized (this.e) {
            i<p> iVar = new i<>();
            if (!z) {
                m(pVar, iVar);
                return iVar;
            }
            this.f192h.b();
            if (!i()) {
                g();
                b5.f.f().b("Dropping report due to queue being full: " + pVar.d());
                this.f192h.a();
                iVar.e(pVar);
                return iVar;
            }
            b5.f.f().b("Enqueueing report: " + pVar.d());
            b5.f.f().b("Queue size: " + this.e.size());
            this.f.execute(new b(pVar, iVar));
            b5.f.f().b("Closing task for report: " + pVar.d());
            iVar.e(pVar);
            return iVar;
        }
    }

    private long l() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(final p pVar, final i<p> iVar) {
        b5.f.f().b("Sending report through Google DataTransport: " + pVar.d());
        this.f191g.a(e3.c.e(pVar.b()), new h() { // from class: k5.c
            public final void a(Exception exc) {
                d.k(iVar, pVar, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double f() {
        return Math.min(3600000.0d, (60000.0d / this.a) * Math.pow(this.b, g()));
    }
}
