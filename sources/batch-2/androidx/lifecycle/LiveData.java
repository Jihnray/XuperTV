package androidx.lifecycle;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class LiveData<T> {
    static final Object k = new Object();
    final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j.b<o<? super T>, LiveData<T>.c> f9b = new j.b<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f10c = 0;
    private boolean d;
    private volatile Object e;
    volatile Object f;
    private int g;
    private boolean h;
    private boolean i;
    private final Runnable j;

    class LifecycleBoundObserver extends LiveData<T>.c implements g {
        final i e;
        final /* synthetic */ LiveData f;

        @Override // androidx.lifecycle.LiveData.c
        void e() {
            this.e.q0().c(this);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean f() {
            return this.e.q0().b().e(d.b.STARTED);
        }

        public void onStateChanged(i iVar, d.a aVar) {
            d.b bVarB = this.e.q0().b();
            if (bVarB == d.b.DESTROYED) {
                this.f.h(this.a);
                return;
            }
            d.b bVar = null;
            while (bVar != bVarB) {
                d(f());
                bVar = bVarB;
                bVarB = this.e.q0().b();
            }
        }
    }

    class a implements Runnable {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.a) {
                obj = LiveData.this.f;
                LiveData.this.f = LiveData.k;
            }
            LiveData.this.i(obj);
        }
    }

    private class b extends LiveData<T>.c {
        @Override // androidx.lifecycle.LiveData.c
        boolean f() {
            return true;
        }

        b(o<? super T> oVar) {
            super(oVar);
        }
    }

    private abstract class c {
        final o<? super T> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f11b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12c = -1;

        void e() {
        }

        abstract boolean f();

        c(o<? super T> oVar) {
            this.a = oVar;
        }

        void d(boolean z) {
            if (z == this.f11b) {
                return;
            }
            this.f11b = z;
            LiveData.this.b(z ? 1 : -1);
            if (this.f11b) {
                LiveData.this.d(this);
            }
        }
    }

    protected void f() {
    }

    protected void g() {
    }

    private void c(LiveData<T>.c cVar) {
        if (cVar.f11b) {
            if (!cVar.f()) {
                cVar.d(false);
                return;
            }
            int i = cVar.f12c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            cVar.f12c = i2;
            cVar.a.a(this.e);
        }
    }

    void b(int i) {
        int i2 = this.f10c;
        this.f10c = i + i2;
        if (this.d) {
            return;
        }
        this.d = true;
        while (true) {
            try {
                int i3 = this.f10c;
                if (i2 == i3) {
                    this.d = false;
                    return;
                }
                boolean z = i2 == 0 && i3 > 0;
                boolean z2 = i2 > 0 && i3 == 0;
                if (z) {
                    f();
                } else if (z2) {
                    g();
                }
                i2 = i3;
            } catch (Throwable th) {
                this.d = false;
                throw th;
            }
        }
    }

    void d(LiveData<T>.c cVar) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (cVar != null) {
                c(cVar);
                cVar = null;
            } else {
                j.b.d dVarH = this.f9b.h();
                while (dVarH.hasNext()) {
                    c((c) ((Map.Entry) dVarH.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public void e(o<? super T> oVar) {
        a("observeForever");
        b bVar = new b(oVar);
        c cVar = (c) this.f9b.l(oVar, bVar);
        if (cVar instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVar != null) {
            return;
        }
        bVar.d(true);
    }

    public void h(o<? super T> oVar) {
        a("removeObserver");
        c cVar = (c) this.f9b.m(oVar);
        if (cVar == null) {
            return;
        }
        cVar.e();
        cVar.d(false);
    }

    protected void i(T t) {
        a("setValue");
        this.g++;
        this.e = t;
        d(null);
    }

    public LiveData() {
        Object obj = k;
        this.f = obj;
        this.j = new a();
        this.e = obj;
        this.g = -1;
    }

    static void a(String str) {
        if (i.c.f().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }
}
