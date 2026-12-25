package t;

import android.os.CancellationSignal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f1798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f1799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1800d;

    public interface a {
        void a();
    }

    public void a() {
        synchronized (this) {
            if (this.f1797a) {
                return;
            }
            this.f1797a = true;
            this.f1800d = true;
            a aVar = this.f1798b;
            Object obj = this.f1799c;
            try {
                if (aVar != null) {
                    aVar.a();
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f1800d = false;
                    notifyAll();
                }
            } catch (Throwable th) {
                synchronized (this) {
                    this.f1800d = false;
                    notifyAll();
                    throw th;
                }
            }
        }
    }

    public boolean b() {
        boolean z2;
        synchronized (this) {
            z2 = this.f1797a;
        }
        return z2;
    }

    public void c(a aVar) {
        synchronized (this) {
            d();
            if (this.f1798b == aVar) {
                return;
            }
            this.f1798b = aVar;
            if (this.f1797a && aVar != null) {
                aVar.a();
            }
        }
    }

    private void d() {
        while (this.f1800d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }
}
