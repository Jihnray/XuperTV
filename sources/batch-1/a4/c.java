package a4;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class c<T extends IInterface> {
    private boolean A;
    private volatile a1 B;
    protected AtomicInteger C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f83a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f84b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f85c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f86d;
    private long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile String f87f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    m1 f88g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f89h;
    private final Looper i;
    private final h j;
    private final x3.j k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Handler f90l;
    private final Object m;
    private final Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @GuardedBy("mServiceBrokerLock")
    private k f91o;
    protected InterfaceC0001c p;

    @GuardedBy("mLock")
    private IInterface q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayList f92r;

    @GuardedBy("mLock")
    private x0 s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @GuardedBy("mLock")
    private int f93t;
    private final a u;
    private final b v;
    private final int w;
    private final String x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile String f94y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private x3.b f95z;
    private static final x3.d[] E = new x3.d[0];
    public static final String[] D = {"service_esmobile", "service_googleme"};

    public interface a {
        void b(int i);

        void i(Bundle bundle);
    }

    public interface b {
        void g(x3.b bVar);
    }

    /* JADX INFO: renamed from: a4.c$c, reason: collision with other inner class name */
    public interface InterfaceC0001c {
        void c(x3.b bVar);
    }

    public interface e {
        void a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected c(Context context, Looper looper, int i, a aVar, b bVar, String str) {
        h hVarB = h.b(context);
        x3.j jVarF = x3.j.f();
        n.i(aVar);
        n.i(bVar);
        this(context, looper, hVarB, jVarF, i, aVar, bVar, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0(int i, IInterface iInterface) {
        m1 m1Var;
        n.a((i == 4) == (iInterface != null));
        synchronized (this.m) {
            this.f93t = i;
            this.q = iInterface;
            if (i == 1) {
                x0 x0Var = this.s;
                if (x0Var != null) {
                    h hVar = this.j;
                    String strC = this.f88g.c();
                    n.i(strC);
                    hVar.e(strC, this.f88g.b(), this.f88g.a(), x0Var, X(), this.f88g.d());
                    this.s = null;
                }
            } else if (i == 2 || i == 3) {
                x0 x0Var2 = this.s;
                if (x0Var2 != null && (m1Var = this.f88g) != null) {
                    Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + m1Var.c() + " on " + m1Var.b());
                    h hVar2 = this.j;
                    String strC2 = this.f88g.c();
                    n.i(strC2);
                    hVar2.e(strC2, this.f88g.b(), this.f88g.a(), x0Var2, X(), this.f88g.d());
                    this.C.incrementAndGet();
                }
                x0 x0Var3 = new x0(this, this.C.get());
                this.s = x0Var3;
                m1 m1Var2 = (this.f93t != 3 || B() == null) ? new m1(G(), F(), false, h.a(), I()) : new m1(y().getPackageName(), B(), true, h.a(), false);
                this.f88g = m1Var2;
                if (m1Var2.d() && k() < 17895000) {
                    throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f88g.c())));
                }
                h hVar3 = this.j;
                String strC3 = this.f88g.c();
                n.i(strC3);
                if (!hVar3.f(new e1(strC3, this.f88g.b(), this.f88g.a(), this.f88g.d()), x0Var3, X(), w())) {
                    Log.w("GmsClient", "unable to connect to service: " + this.f88g.c() + " on " + this.f88g.b());
                    e0(16, null, this.C.get());
                }
            } else if (i == 4) {
                n.i(iInterface);
                K(iInterface);
            }
        }
    }

    protected String B() {
        return null;
    }

    protected abstract String E();

    protected abstract String F();

    protected String G() {
        return "com.google.android.gms";
    }

    public a4.e H() {
        a1 a1Var = this.B;
        if (a1Var == null) {
            return null;
        }
        return a1Var.f80d;
    }

    public boolean J() {
        return this.B != null;
    }

    public boolean O() {
        return false;
    }

    public void P(String str) {
        this.f94y = str;
    }

    public boolean S() {
        return false;
    }

    public boolean j() {
        return true;
    }

    public final x3.d[] l() {
        a1 a1Var = this.B;
        if (a1Var == null) {
            return null;
        }
        return a1Var.f78b;
    }

    public String m() {
        return this.f87f;
    }

    public boolean n() {
        return false;
    }

    protected abstract T s(IBinder iBinder);

    protected boolean t() {
        return false;
    }

    public Account u() {
        return null;
    }

    public x3.d[] v() {
        return E;
    }

    protected Executor w() {
        return null;
    }

    public Bundle x() {
        return null;
    }

    public final Context y() {
        return this.f89h;
    }

    public int z() {
        return this.w;
    }

    protected class d implements InterfaceC0001c {
        public d() {
        }

        @Override // a4.c.InterfaceC0001c
        public final void c(x3.b bVar) {
            if (bVar.l()) {
                c cVar = c.this;
                cVar.d(null, cVar.C());
            } else if (c.this.v != null) {
                c.this.v.g(bVar);
            }
        }
    }

    static /* bridge */ /* synthetic */ void c0(c cVar, a1 a1Var) {
        cVar.B = a1Var;
        if (cVar.S()) {
            a4.e eVar = a1Var.f80d;
            o.b().c(eVar == null ? null : eVar.m());
        }
    }

    static /* bridge */ /* synthetic */ void d0(c cVar, int i) {
        int i2;
        int i3;
        synchronized (cVar.m) {
            i2 = cVar.f93t;
        }
        if (i2 == 3) {
            cVar.A = true;
            i3 = 5;
        } else {
            i3 = 4;
        }
        Handler handler = cVar.f90l;
        handler.sendMessage(handler.obtainMessage(i3, cVar.C.get(), 16));
    }

    static /* bridge */ /* synthetic */ boolean g0(c cVar, int i, int i2, IInterface iInterface) {
        synchronized (cVar.m) {
            if (cVar.f93t != i) {
                return false;
            }
            cVar.i0(i2, iInterface);
            return true;
        }
    }

    static /* bridge */ /* synthetic */ boolean h0(c cVar) {
        if (cVar.A || TextUtils.isEmpty(cVar.E()) || TextUtils.isEmpty(cVar.B())) {
            return false;
        }
        try {
            Class.forName(cVar.E());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    protected Bundle A() {
        return new Bundle();
    }

    public final T D() {
        T t2;
        synchronized (this.m) {
            if (this.f93t == 5) {
                throw new DeadObjectException();
            }
            r();
            t2 = (T) this.q;
            n.j(t2, "Client is connected but service is null");
        }
        return t2;
    }

    protected void M(int i) {
        this.f83a = i;
        this.f84b = System.currentTimeMillis();
    }

    protected void N(int i, IBinder iBinder, Bundle bundle, int i2) {
        Handler handler = this.f90l;
        handler.sendMessage(handler.obtainMessage(1, i2, -1, new y0(this, i, iBinder, bundle)));
    }

    public void Q(int i) {
        Handler handler = this.f90l;
        handler.sendMessage(handler.obtainMessage(6, this.C.get(), i));
    }

    protected void R(InterfaceC0001c interfaceC0001c, int i, PendingIntent pendingIntent) {
        n.j(interfaceC0001c, "Connection progress callbacks cannot be null.");
        this.p = interfaceC0001c;
        Handler handler = this.f90l;
        handler.sendMessage(handler.obtainMessage(3, this.C.get(), i, pendingIntent));
    }

    protected final String X() {
        String str = this.x;
        return str == null ? this.f89h.getClass().getName() : str;
    }

    public void b(String str) {
        this.f87f = str;
        h();
    }

    public void c(InterfaceC0001c interfaceC0001c) {
        n.j(interfaceC0001c, "Connection progress callbacks cannot be null.");
        this.p = interfaceC0001c;
        i0(2, null);
    }

    public void d(i iVar, Set<Scope> set) {
        Throwable e2;
        Bundle bundleA = A();
        int i = this.w;
        String str = this.f94y;
        int i2 = x3.j.a;
        Scope[] scopeArr = f.f120o;
        Bundle bundle = new Bundle();
        x3.d[] dVarArr = f.p;
        f fVar = new f(6, i, i2, null, null, scopeArr, bundle, null, dVarArr, dVarArr, true, 0, false, str);
        fVar.f124d = this.f89h.getPackageName();
        fVar.f126g = bundleA;
        if (set != null) {
            fVar.f125f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (n()) {
            Account accountU = u();
            if (accountU == null) {
                accountU = new Account("<<default account>>", "com.google");
            }
            fVar.f127h = accountU;
            if (iVar != null) {
                fVar.e = iVar.asBinder();
            }
        } else if (O()) {
            fVar.f127h = u();
        }
        fVar.i = E;
        fVar.j = v();
        if (S()) {
            fVar.m = true;
        }
        try {
            synchronized (this.n) {
                k kVar = this.f91o;
                if (kVar != null) {
                    kVar.a0(new w0(this, this.C.get()), fVar);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e3) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e3);
            Q(3);
        } catch (RemoteException e4) {
            e2 = e4;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            N(8, null, null, this.C.get());
        } catch (SecurityException e5) {
            throw e5;
        } catch (RuntimeException e6) {
            e2 = e6;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            N(8, null, null, this.C.get());
        }
    }

    protected final void e0(int i, Bundle bundle, int i2) {
        Handler handler = this.f90l;
        handler.sendMessage(handler.obtainMessage(7, i2, -1, new z0(this, i, null)));
    }

    public boolean f() {
        boolean z2;
        synchronized (this.m) {
            int i = this.f93t;
            z2 = true;
            if (i != 2 && i != 3) {
                z2 = false;
            }
        }
        return z2;
    }

    public void h() {
        this.C.incrementAndGet();
        synchronized (this.f92r) {
            int size = this.f92r.size();
            for (int i = 0; i < size; i++) {
                ((v0) this.f92r.get(i)).d();
            }
            this.f92r.clear();
        }
        synchronized (this.n) {
            this.f91o = null;
        }
        i0(1, null);
    }

    public boolean i() {
        boolean z2;
        synchronized (this.m) {
            z2 = this.f93t == 4;
        }
        return z2;
    }

    public int k() {
        return x3.j.a;
    }

    public void q() {
        int iH = this.k.h(this.f89h, k());
        if (iH == 0) {
            c(new d());
        } else {
            i0(1, null);
            R(new d(), iH, null);
        }
    }

    protected Set<Scope> C() {
        return Collections.emptySet();
    }

    protected boolean I() {
        if (k() >= 211700000) {
            return true;
        }
        return false;
    }

    protected void K(T t2) {
        this.f85c = System.currentTimeMillis();
    }

    protected void L(x3.b bVar) {
        this.f86d = bVar.f();
        this.e = System.currentTimeMillis();
    }

    public void e(e eVar) {
        eVar.a();
    }

    public String g() {
        m1 m1Var;
        if (i() && (m1Var = this.f88g) != null) {
            return m1Var.b();
        }
        throw new RuntimeException("Failed to connect when checking package");
    }

    protected final void r() {
        if (i()) {
        } else {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    protected c(Context context, Looper looper, h hVar, x3.j jVar, int i, a aVar, b bVar, String str) {
        this.f87f = null;
        this.m = new Object();
        this.n = new Object();
        this.f92r = new ArrayList();
        this.f93t = 1;
        this.f95z = null;
        this.A = false;
        this.B = null;
        this.C = new AtomicInteger(0);
        n.j(context, "Context must not be null");
        this.f89h = context;
        n.j(looper, "Looper must not be null");
        this.i = looper;
        n.j(hVar, "Supervisor must not be null");
        this.j = hVar;
        n.j(jVar, "API availability must not be null");
        this.k = jVar;
        this.f90l = new u0(this, looper);
        this.w = i;
        this.u = aVar;
        this.v = bVar;
        this.x = str;
    }
}
