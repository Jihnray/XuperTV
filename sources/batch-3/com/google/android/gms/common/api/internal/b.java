package com.google.android.gms.common.api.internal;

import a4.f0;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.GuardedBy;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b implements Handler.Callback {
    public static final Status r = new Status(4, "Sign-out occurred while this API call was in progress.");
    private static final Status s = new Status(4, "The user must be signed in to make this API call.");
    private static final Object t = new Object();

    @GuardedBy("lock")
    private static b u;
    private a4.r e;
    private a4.t f;
    private final Context g;
    private final x3.i h;
    private final f0 i;

    @NotOnlyInitialized
    private final Handler p;
    private volatile boolean q;
    private long a = 5000L;
    private long b = 120000L;
    private long c = 10000L;
    private boolean d = false;
    private final AtomicInteger j = new AtomicInteger(1);
    private final AtomicInteger k = new AtomicInteger(0);
    private final Map l = new ConcurrentHashMap(5, 0.75f, 1);

    @GuardedBy("lock")
    private f m = null;

    @GuardedBy("lock")
    private final Set n = new l.b();
    private final Set o = new l.b();

    /* JADX INFO: Access modifiers changed from: private */
    public static Status h(z3.b bVar, x3.b bVar2) {
        return new Status(bVar2, "API: " + bVar.b() + " is not available on this device. Connection failed with: " + String.valueOf(bVar2));
    }

    private final a4.t j() {
        if (this.f == null) {
            this.f = a4.s.a(this.g);
        }
        return this.f;
    }

    private final void k() {
        a4.r rVar = this.e;
        if (rVar != null) {
            if (rVar.f() > 0 || f()) {
                j().b(rVar);
            }
            this.e = null;
        }
    }

    private final void l(v4.i iVar, int i, y3.e eVar) {
        q qVarA;
        if (i == 0 || (qVarA = q.a(this, i, eVar.f())) == null) {
            return;
        }
        Task taskA = iVar.a();
        Handler handler = this.p;
        handler.getClass();
        taskA.b(new z3.m(handler), qVarA);
    }

    public static b x(Context context) {
        b bVar;
        synchronized (t) {
            if (u == null) {
                u = new b(context.getApplicationContext(), a4.h.c().getLooper(), x3.i.m());
            }
            bVar = u;
        }
        return bVar;
    }

    final void E(a4.l lVar, int i, long j, int i2) {
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(18, new r(lVar, i, j, i2)));
    }

    public final void a() {
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void b(y3.e eVar) {
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(7, eVar));
    }

    public final void c(f fVar) {
        synchronized (t) {
            if (this.m != fVar) {
                this.m = fVar;
                this.n.clear();
            }
            this.n.addAll(fVar.t());
        }
    }

    final void d(f fVar) {
        synchronized (t) {
            if (this.m == fVar) {
                this.m = null;
                this.n.clear();
            }
        }
    }

    final boolean f() {
        if (this.d) {
            return false;
        }
        a4.p pVarA = a4.o.b().a();
        if (pVarA != null && !pVarA.i()) {
            return false;
        }
        int iA = this.i.a(this.g, 203400000);
        return iA == -1 || iA == 0;
    }

    final boolean g(x3.b bVar, int i) {
        return this.h.w(this.g, bVar, i);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01eb */
    /* JADX WARN: Code duplicated, block: B:65:0x01f1 */
    /* JADX WARN: Code duplicated, block: B:66:0x0224 */
    /* JADX WARN: Code duplicated, block: B:67:0x0231 */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x01f1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x0231, please report this as an issue */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        m mVar = null;
        switch (i) {
            case 1:
                this.c = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.p.removeMessages(12);
                for (z3.b bVar : this.l.keySet()) {
                    Handler handler = this.p;
                    handler.sendMessageDelayed(handler.obtainMessage(12, bVar), this.c);
                }
                return true;
            case 2:
                z3.b0 b0Var = (z3.b0) message.obj;
                for (z3.b bVar2 : b0Var.a()) {
                    m mVar2 = (m) this.l.get(bVar2);
                    if (mVar2 == null) {
                        b0Var.b(bVar2, new x3.b(13), null);
                        return true;
                    }
                    if (mVar2.O()) {
                        b0Var.b(bVar2, x3.b.e, mVar2.v().g());
                    } else {
                        x3.b bVarT = mVar2.t();
                        if (bVarT != null) {
                            b0Var.b(bVar2, bVarT, null);
                        } else {
                            mVar2.J(b0Var);
                            mVar2.E();
                        }
                    }
                }
                return true;
            case 3:
                for (m mVar3 : this.l.values()) {
                    mVar3.D();
                    mVar3.E();
                }
                return true;
            case 4:
            case 8:
            case 13:
                z3.u uVar = (z3.u) message.obj;
                m mVarI = (m) this.l.get(uVar.c.f());
                if (mVarI == null) {
                    mVarI = i(uVar.c);
                }
                if (!mVarI.P() || this.k.get() == uVar.b) {
                    mVarI.F(uVar.a);
                } else {
                    uVar.a.a(r);
                    mVarI.L();
                }
                return true;
            case 5:
                int i2 = message.arg1;
                x3.b bVar3 = (x3.b) message.obj;
                for (m mVar4 : this.l.values()) {
                    if (mVar4.r() == i2) {
                        mVar = mVar4;
                        if (mVar != null) {
                            Log.wtf("GoogleApiManager", "Could not find API instance " + i2 + " while trying to fail enqueued calls.", new Exception());
                        } else if (bVar3.f() == 13) {
                            mVar.e(new Status(17, "Error resolution was canceled by the user, original error message: " + this.h.e(bVar3.f()) + ": " + bVar3.h()));
                        } else {
                            mVar.e(h(mVar.c, bVar3));
                        }
                        return true;
                    }
                }
                if (mVar != null) {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i2 + " while trying to fail enqueued calls.", new Exception());
                } else if (bVar3.f() == 13) {
                    mVar.e(new Status(17, "Error resolution was canceled by the user, original error message: " + this.h.e(bVar3.f()) + ": " + bVar3.h()));
                } else {
                    mVar.e(h(mVar.c, bVar3));
                }
                return true;
            case 6:
                if (this.g.getApplicationContext() instanceof Application) {
                    a.c((Application) this.g.getApplicationContext());
                    a.b().a(new h(this));
                    if (!a.b().e(true)) {
                        this.c = 300000L;
                    }
                }
                return true;
            case 7:
                i((y3.e) message.obj);
                return true;
            case 9:
                if (this.l.containsKey(message.obj)) {
                    ((m) this.l.get(message.obj)).K();
                }
                return true;
            case 10:
                Iterator it = this.o.iterator();
                while (it.hasNext()) {
                    m mVar5 = (m) this.l.remove((z3.b) it.next());
                    if (mVar5 != null) {
                        mVar5.L();
                    }
                }
                this.o.clear();
                return true;
            case 11:
                if (this.l.containsKey(message.obj)) {
                    ((m) this.l.get(message.obj)).M();
                }
                return true;
            case 12:
                if (this.l.containsKey(message.obj)) {
                    ((m) this.l.get(message.obj)).a();
                }
                return true;
            case 14:
                g gVar = (g) message.obj;
                z3.b bVarA = gVar.a();
                if (this.l.containsKey(bVarA)) {
                    gVar.b().c(Boolean.valueOf(((m) this.l.get(bVarA)).q(false)));
                } else {
                    gVar.b().c(Boolean.FALSE);
                }
                return true;
            case 15:
                n nVar = (n) message.obj;
                if (this.l.containsKey(nVar.a)) {
                    m.B((m) this.l.get(nVar.a), nVar);
                }
                return true;
            case 16:
                n nVar2 = (n) message.obj;
                if (this.l.containsKey(nVar2.a)) {
                    m.C((m) this.l.get(nVar2.a), nVar2);
                }
                return true;
            case 17:
                k();
                return true;
            case 18:
                r rVar = (r) message.obj;
                if (rVar.c == 0) {
                    j().b(new a4.r(rVar.b, Arrays.asList(rVar.a)));
                } else {
                    a4.r rVar2 = this.e;
                    if (rVar2 != null) {
                        List listH = rVar2.h();
                        if (rVar2.f() != rVar.b || (listH != null && listH.size() >= rVar.d)) {
                            this.p.removeMessages(17);
                            k();
                        } else {
                            this.e.i(rVar.a);
                        }
                    }
                    if (this.e == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(rVar.a);
                        this.e = new a4.r(rVar.b, arrayList);
                        Handler handler2 = this.p;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), rVar.c);
                    }
                }
                return true;
            case 19:
                this.d = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i);
                return false;
        }
    }

    public final int m() {
        return this.j.getAndIncrement();
    }

    final m w(z3.b bVar) {
        return (m) this.l.get(bVar);
    }

    private b(Context context, Looper looper, x3.i iVar) {
        this.q = true;
        this.g = context;
        l4.k kVar = new l4.k(looper, this);
        this.p = kVar;
        this.h = iVar;
        this.i = new f0(iVar);
        if (e4.h.a(context)) {
            this.q = false;
        }
        kVar.sendMessage(kVar.obtainMessage(6));
    }

    private final m i(y3.e eVar) {
        z3.b bVarF = eVar.f();
        m mVar = (m) this.l.get(bVarF);
        if (mVar == null) {
            mVar = new m(this, eVar);
            this.l.put(bVarF, mVar);
        }
        if (mVar.P()) {
            this.o.add(bVarF);
        }
        mVar.E();
        return mVar;
    }

    public final void D(y3.e eVar, int i, c cVar, v4.i iVar, z3.j jVar) {
        l(iVar, cVar.d(), eVar);
        v vVar = new v(i, cVar, iVar, jVar);
        Handler handler = this.p;
        handler.sendMessage(handler.obtainMessage(4, new z3.u(vVar, this.k.get(), eVar)));
    }

    public final void F(x3.b bVar, int i) {
        if (!g(bVar, i)) {
            Handler handler = this.p;
            handler.sendMessage(handler.obtainMessage(5, i, 0, bVar));
        }
    }
}
