package f1;

import b1.e;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import v2.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d implements f1.a {
    private e a;
    private long b;
    private final ScheduledThreadPoolExecutor c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Future<?> f561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f563f;
    private boolean g;

    public static final class a implements b1.d {
        a() {
        }

        public void a(long j) {
            if (j == d.this.b) {
                d.this.g = false;
                return;
            }
            d.this.b = j;
            d.this.f563f = j;
            d.this.k();
            d.this.l();
        }
    }

    public d(e eVar, long j) {
        k.f(eVar, "mReporter");
        this.a = eVar;
        this.b = j;
        this.c = g.d();
        this.f562e = d.class.getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        Future<?> future = this.f561d;
        if (future != null) {
            future.cancel(true);
        }
        this.f561d = null;
        this.g = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        this.f561d = this.c.scheduleWithFixedDelay(new g.e("interval report", new Runnable() { // from class: f1.c
            @Override // java.lang.Runnable
            public final void run() {
                d.m(this.a);
            }
        }, false), this.f563f, this.b, TimeUnit.MINUTES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(d dVar) {
        k.f(dVar, "this$0");
        try {
            dVar.g = true;
            dVar.a.a(dVar.new a());
        } catch (InterruptedException e8) {
            e8.printStackTrace();
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(d dVar) {
        k.f(dVar, "this$0");
        try {
            e.a.a(dVar.a, null, 1, null);
        } catch (InterruptedException e8) {
            e8.printStackTrace();
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    @Override // f1.a
    public void a() {
        if (this.g) {
            return;
        }
        this.c.submit(new g.e("interval report trigger", new Runnable() { // from class: f1.b
            @Override // java.lang.Runnable
            public final void run() {
                d.n(this.a);
            }
        }, false));
    }

    @Override // f1.a
    public void b() {
        g1.a.a.j(this.b);
        k();
        l();
    }

    public /* synthetic */ d(e eVar, long j, int i, kotlin.jvm.internal.g gVar) {
        this(eVar, (i & 2) != 0 ? 10L : j);
    }
}
