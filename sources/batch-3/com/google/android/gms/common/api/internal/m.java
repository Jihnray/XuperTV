package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m implements y3.f.a, y3.f.b {

    @NotOnlyInitialized
    private final y3.a.f b;
    private final z3.b c;
    private final e d;
    private final int g;
    private final z3.z h;
    private boolean i;
    final /* synthetic */ b m;
    private final Queue a = new LinkedList();
    private final Set e = new HashSet();
    private final Map f = new HashMap();
    private final List j = new ArrayList();
    private x3.b k = null;
    private int l = 0;

    private final x3.d c(x3.d[] dVarArr) {
        if (dVarArr != null && dVarArr.length != 0) {
            x3.d[] dVarArrL = this.b.l();
            if (dVarArrL == null) {
                dVarArrL = new x3.d[0];
            }
            l.a aVar = new l.a(dVarArrL.length);
            for (x3.d dVar : dVarArrL) {
                aVar.put(dVar.f(), Long.valueOf(dVar.h()));
            }
            for (x3.d dVar2 : dVarArr) {
                Long l = (Long) aVar.get(dVar2.f());
                if (l == null || l.longValue() < dVar2.h()) {
                    return dVar2;
                }
            }
        }
        return null;
    }

    final void G() {
        this.l++;
    }

    public final boolean a() {
        return q(true);
    }

    @Override // z3.h
    public final void g(x3.b bVar) {
        H(bVar, null);
    }

    public final int r() {
        return this.g;
    }

    final int s() {
        return this.l;
    }

    public final y3.a.f v() {
        return this.b;
    }

    public final Map x() {
        return this.f;
    }

    public m(b bVar, y3.e eVar) {
        this.m = bVar;
        y3.a.f fVarI = eVar.i(bVar.p.getLooper(), this);
        this.b = fVarI;
        this.c = eVar.f();
        this.d = new e();
        this.g = eVar.h();
        if (fVarI.n()) {
            this.h = eVar.j(bVar.g, bVar.p);
        } else {
            this.h = null;
        }
    }

    static /* bridge */ /* synthetic */ void B(m mVar, n nVar) {
        if (mVar.j.contains(nVar) && !mVar.i) {
            if (mVar.b.i()) {
                mVar.h();
            } else {
                mVar.E();
            }
        }
    }

    static /* bridge */ /* synthetic */ void C(m mVar, n nVar) {
        x3.d[] dVarArrG;
        if (mVar.j.remove(nVar)) {
            mVar.m.p.removeMessages(15, nVar);
            mVar.m.p.removeMessages(16, nVar);
            x3.d dVar = nVar.b;
            ArrayList arrayList = new ArrayList(mVar.a.size());
            for (x xVar : mVar.a) {
                if ((xVar instanceof z3.r) && (dVarArrG = ((z3.r) xVar).g(mVar)) != null && e4.b.c(dVarArrG, dVar)) {
                    arrayList.add(xVar);
                }
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                x xVar2 = (x) arrayList.get(i);
                mVar.a.remove(xVar2);
                xVar2.b(new y3.l(dVar));
            }
        }
    }

    private final void d(x3.b bVar) {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((z3.b0) it.next()).b(this.c, bVar, a4.m.a(bVar, x3.b.e) ? this.b.g() : null);
        }
        this.e.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Status status) {
        a4.n.c(this.m.p);
        f(status, null, false);
    }

    private final void f(Status status, Exception exc, boolean z) {
        a4.n.c(this.m.p);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            x xVar = (x) it.next();
            if (!z || xVar.a == 2) {
                if (status != null) {
                    xVar.a(status);
                } else {
                    xVar.b(exc);
                }
                it.remove();
            }
        }
    }

    private final void h() {
        ArrayList arrayList = new ArrayList(this.a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            x xVar = (x) arrayList.get(i);
            if (!this.b.i()) {
                return;
            }
            if (o(xVar)) {
                this.a.remove(xVar);
            }
        }
    }

    private final void l() {
        this.m.p.removeMessages(12, this.c);
        b bVar = this.m;
        bVar.p.sendMessageDelayed(bVar.p.obtainMessage(12, this.c), this.m.c);
    }

    private final void m(x xVar) {
        xVar.d(this.d, P());
        try {
            xVar.c(this);
        } catch (DeadObjectException unused) {
            b(1);
            this.b.b("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void n() {
        if (this.i) {
            this.m.p.removeMessages(11, this.c);
            this.m.p.removeMessages(9, this.c);
            this.i = false;
        }
    }

    private final boolean o(x xVar) {
        if (!(xVar instanceof z3.r)) {
            m(xVar);
            return true;
        }
        z3.r rVar = (z3.r) xVar;
        x3.d dVarC = c(rVar.g(this));
        if (dVarC == null) {
            m(xVar);
            return true;
        }
        Log.w("GoogleApiManager", this.b.getClass().getName() + " could not execute call because it requires feature (" + dVarC.f() + ", " + dVarC.h() + ").");
        if (!this.m.q || !rVar.f(this)) {
            rVar.b(new y3.l(dVarC));
            return true;
        }
        n nVar = new n(this.c, dVarC, null);
        int iIndexOf = this.j.indexOf(nVar);
        if (iIndexOf >= 0) {
            n nVar2 = (n) this.j.get(iIndexOf);
            this.m.p.removeMessages(15, nVar2);
            b bVar = this.m;
            bVar.p.sendMessageDelayed(Message.obtain(bVar.p, 15, nVar2), this.m.a);
            return false;
        }
        this.j.add(nVar);
        b bVar2 = this.m;
        bVar2.p.sendMessageDelayed(Message.obtain(bVar2.p, 15, nVar), this.m.a);
        b bVar3 = this.m;
        bVar3.p.sendMessageDelayed(Message.obtain(bVar3.p, 16, nVar), this.m.b);
        x3.b bVar4 = new x3.b(2, null);
        if (p(bVar4)) {
            return false;
        }
        this.m.g(bVar4, this.g);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean q(boolean z) {
        a4.n.c(this.m.p);
        if (!this.b.i() || this.f.size() != 0) {
            return false;
        }
        if (!this.d.e()) {
            this.b.b("Timing out service connection.");
            return true;
        }
        if (z) {
            l();
        }
        return false;
    }

    public final void D() {
        a4.n.c(this.m.p);
        this.k = null;
    }

    public final void E() {
        a4.n.c(this.m.p);
        if (this.b.i() || this.b.f()) {
            return;
        }
        try {
            b bVar = this.m;
            int iB = bVar.i.b(bVar.g, this.b);
            if (iB == 0) {
                b bVar2 = this.m;
                y3.a.f fVar = this.b;
                p pVar = new p(bVar2, fVar, this.c);
                if (fVar.n()) {
                    ((z3.z) a4.n.i(this.h)).j0(pVar);
                }
                try {
                    this.b.c(pVar);
                    return;
                } catch (SecurityException e) {
                    H(new x3.b(10), e);
                    return;
                }
            }
            x3.b bVar3 = new x3.b(iB, null);
            Log.w("GoogleApiManager", "The service for " + this.b.getClass().getName() + " is not available: " + bVar3.toString());
            H(bVar3, null);
        } catch (IllegalStateException e2) {
            H(new x3.b(10), e2);
        }
    }

    public final void F(x xVar) {
        a4.n.c(this.m.p);
        if (this.b.i()) {
            if (o(xVar)) {
                l();
                return;
            } else {
                this.a.add(xVar);
                return;
            }
        }
        this.a.add(xVar);
        x3.b bVar = this.k;
        if (bVar == null || !bVar.k()) {
            E();
        } else {
            H(this.k, null);
        }
    }

    public final void H(x3.b bVar, Exception exc) {
        a4.n.c(this.m.p);
        z3.z zVar = this.h;
        if (zVar != null) {
            zVar.k0();
        }
        D();
        this.m.i.c();
        d(bVar);
        if ((this.b instanceof c4.e) && bVar.f() != 24) {
            this.m.d = true;
            b bVar2 = this.m;
            bVar2.p.sendMessageDelayed(bVar2.p.obtainMessage(19), 300000L);
        }
        if (bVar.f() == 4) {
            e(b.s);
            return;
        }
        if (this.a.isEmpty()) {
            this.k = bVar;
            return;
        }
        if (exc != null) {
            a4.n.c(this.m.p);
            f(null, exc, false);
            return;
        }
        if (!this.m.q) {
            e(b.h(this.c, bVar));
            return;
        }
        f(b.h(this.c, bVar), null, true);
        if (this.a.isEmpty() || p(bVar) || this.m.g(bVar, this.g)) {
            return;
        }
        if (bVar.f() == 18) {
            this.i = true;
        }
        if (!this.i) {
            e(b.h(this.c, bVar));
        } else {
            b bVar3 = this.m;
            bVar3.p.sendMessageDelayed(Message.obtain(bVar3.p, 9, this.c), this.m.a);
        }
    }

    public final void I(x3.b bVar) {
        a4.n.c(this.m.p);
        y3.a.f fVar = this.b;
        fVar.b("onSignInFailed for " + fVar.getClass().getName() + " with " + String.valueOf(bVar));
        H(bVar, null);
    }

    public final void J(z3.b0 b0Var) {
        a4.n.c(this.m.p);
        this.e.add(b0Var);
    }

    public final void K() {
        a4.n.c(this.m.p);
        if (this.i) {
            E();
        }
    }

    public final void L() {
        a4.n.c(this.m.p);
        e(b.r);
        this.d.d();
        for (z3.f fVar : (z3.f[]) this.f.keySet().toArray(new z3.f[0])) {
            F(new w(fVar, new v4.i()));
        }
        d(new x3.b(4));
        if (this.b.i()) {
            this.b.e(new l(this));
        }
    }

    public final void M() {
        a4.n.c(this.m.p);
        if (this.i) {
            n();
            b bVar = this.m;
            e(bVar.h.g(bVar.g) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.b.b("Timing out connection while resuming.");
        }
    }

    final boolean O() {
        return this.b.i();
    }

    public final boolean P() {
        return this.b.n();
    }

    public final x3.b t() {
        a4.n.c(this.m.p);
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        D();
        d(x3.b.e);
        n();
        Iterator it = this.f.values().iterator();
        if (!it.hasNext()) {
            h();
            l();
        } else {
            ((z3.v) it.next()).getClass();
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(int i) {
        D();
        this.i = true;
        this.d.c(i, this.b.m());
        b bVar = this.m;
        bVar.p.sendMessageDelayed(Message.obtain(bVar.p, 9, this.c), this.m.a);
        b bVar2 = this.m;
        bVar2.p.sendMessageDelayed(Message.obtain(bVar2.p, 11, this.c), this.m.b);
        this.m.i.c();
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            ((z3.v) it.next()).a.run();
        }
    }

    private final boolean p(x3.b bVar) {
        synchronized (b.t) {
            b bVar2 = this.m;
            if (bVar2.m != null && bVar2.n.contains(this.c)) {
                this.m.m.s(bVar, this.g);
                return true;
            }
            return false;
        }
    }

    @Override // z3.c
    public final void b(int i) {
        if (Looper.myLooper() == this.m.p.getLooper()) {
            k(i);
        } else {
            this.m.p.post(new j(this, i));
        }
    }

    @Override // z3.c
    public final void i(Bundle bundle) {
        if (Looper.myLooper() == this.m.p.getLooper()) {
            j();
        } else {
            this.m.p.post(new i(this));
        }
    }
}
