package m1;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class a {
    private final boolean a;
    private final Executor b;
    final Map<k1.f, c> c;
    private final ReferenceQueue<p<?>> d;
    private p.a e;
    private volatile boolean f;

    /* JADX INFO: renamed from: m1.a$a, reason: collision with other inner class name */
    class ThreadFactoryC0001a implements ThreadFactory {

        /* JADX INFO: renamed from: m1.a$a$a, reason: collision with other inner class name */
        class RunnableC0002a implements Runnable {
            final /* synthetic */ Runnable a;

            RunnableC0002a(Runnable runnable) {
                this.a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.a.run();
            }
        }

        ThreadFactoryC0001a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0002a(runnable), "glide-active-resources");
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    a(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactoryC0001a()));
    }

    synchronized void a(k1.f fVar, p<?> pVar) {
        c cVarPut = this.c.put(fVar, new c(fVar, pVar, this.d, this.a));
        if (cVarPut != null) {
            cVarPut.a();
        }
    }

    void c(c cVar) {
        v<?> vVar;
        synchronized (this) {
            this.c.remove(cVar.a);
            if (cVar.b && (vVar = cVar.c) != null) {
                this.e.c(cVar.a, new p<>(vVar, true, false, cVar.a, this.e));
            }
        }
    }

    synchronized void d(k1.f fVar) {
        c cVarRemove = this.c.remove(fVar);
        if (cVarRemove != null) {
            cVarRemove.a();
        }
    }

    synchronized p<?> e(k1.f fVar) {
        c cVar = this.c.get(fVar);
        if (cVar == null) {
            return null;
        }
        p<?> pVar = cVar.get();
        if (pVar == null) {
            c(cVar);
        }
        return pVar;
    }

    void f(p.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.e = aVar;
            }
        }
    }

    static final class c extends WeakReference<p<?>> {
        final k1.f a;
        final boolean b;
        v<?> c;

        void a() {
            this.c = null;
            clear();
        }

        c(k1.f fVar, p<?> pVar, ReferenceQueue<? super p<?>> referenceQueue, boolean z) {
            v<?> vVar;
            super(pVar, referenceQueue);
            this.a = (k1.f) f2.k.d(fVar);
            if (pVar.e() && z) {
                vVar = (v) f2.k.d(pVar.d());
            } else {
                vVar = null;
            }
            this.c = vVar;
            this.b = pVar.e();
        }
    }

    void b() {
        while (!this.f) {
            try {
                c((c) this.d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    a(boolean z, Executor executor) {
        this.c = new HashMap();
        this.d = new ReferenceQueue<>();
        this.a = z;
        this.b = executor;
        executor.execute(new b());
    }
}
