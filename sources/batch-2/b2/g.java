package b2;

import android.graphics.drawable.Drawable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import m1.q;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g<R> implements d<R>, h<R> {
    private static final a k = new a();
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f303c;
    private final a d;
    private R e;
    private e f;
    private boolean g;
    private boolean h;
    private boolean i;
    private q j;

    public g(int i, int i2) {
        this(i, i2, true, k);
    }

    private synchronized R c(Long l) {
        if (this.f303c && !isDone()) {
            f2.l.a();
        }
        if (this.g) {
            throw new CancellationException();
        }
        if (this.i) {
            throw new ExecutionException(this.j);
        }
        if (this.h) {
            return this.e;
        }
        if (l == null) {
            this.d.b(this, 0L);
        } else if (l.longValue() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = l.longValue() + jCurrentTimeMillis;
            while (!isDone() && jCurrentTimeMillis < jLongValue) {
                this.d.b(this, jLongValue - jCurrentTimeMillis);
                jCurrentTimeMillis = System.currentTimeMillis();
            }
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        if (this.i) {
            throw new ExecutionException(this.j);
        }
        if (this.g) {
            throw new CancellationException();
        }
        if (!this.h) {
            throw new TimeoutException();
        }
        return this.e;
    }

    @Override // b2.h
    public synchronized boolean a(R r, Object obj, c2.j<R> jVar, k1.a aVar, boolean z) {
        this.h = true;
        this.e = r;
        this.d.a(this);
        return false;
    }

    @Override // b2.h
    public synchronized boolean b(q qVar, Object obj, c2.j<R> jVar, boolean z) {
        this.i = true;
        this.j = qVar;
        this.d.a(this);
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        synchronized (this) {
            if (isDone()) {
                return false;
            }
            this.g = true;
            this.d.a(this);
            e eVar = null;
            if (z) {
                e eVar2 = this.f;
                this.f = null;
                eVar = eVar2;
            }
            if (eVar != null) {
                eVar.clear();
            }
            return true;
        }
    }

    @Override // java.util.concurrent.Future
    public R get() {
        try {
            return c(null);
        } catch (TimeoutException e) {
            throw new AssertionError(e);
        }
    }

    @Override // c2.j
    public synchronized e getRequest() {
        return this.f;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.g;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        return this.g || this.h || this.i;
    }

    @Override // com.bumptech.glide.manager.k
    public void onDestroy() {
    }

    @Override // c2.j
    public void onLoadCleared(Drawable drawable) {
    }

    @Override // c2.j
    public synchronized void onLoadFailed(Drawable drawable) {
    }

    @Override // c2.j
    public void onLoadStarted(Drawable drawable) {
    }

    @Override // c2.j
    public synchronized void onResourceReady(R r, d2.b<? super R> bVar) {
    }

    @Override // com.bumptech.glide.manager.k
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.k
    public void onStop() {
    }

    @Override // c2.j
    public void removeCallback(c2.i iVar) {
    }

    @Override // c2.j
    public synchronized void setRequest(e eVar) {
        this.f = eVar;
    }

    static class a {
        a() {
        }

        void a(Object obj) {
            obj.notifyAll();
        }

        void b(Object obj, long j) throws InterruptedException {
            obj.wait(j);
        }
    }

    g(int i, int i2, boolean z, a aVar) {
        this.a = i;
        this.f302b = i2;
        this.f303c = z;
        this.d = aVar;
    }

    @Override // c2.j
    public void getSize(c2.i iVar) {
        iVar.d(this.a, this.f302b);
    }

    public String toString() {
        e eVar;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            eVar = null;
            if (this.g) {
                str = "CANCELLED";
            } else if (this.i) {
                str = "FAILURE";
            } else if (this.h) {
                str = "SUCCESS";
            } else {
                str = "PENDING";
                eVar = this.f;
            }
        }
        if (eVar == null) {
            return str2 + str + "]";
        }
        return str2 + str + ", request=[" + eVar + "]]";
    }

    @Override // java.util.concurrent.Future
    public R get(long j, TimeUnit timeUnit) {
        return c(Long.valueOf(timeUnit.toMillis(j)));
    }
}
