package com.google.android.gms.common.api.internal;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class q implements v4.d {
    private final b a;
    private final int b;
    private final z3.b c;
    private final long d;
    private final long e;

    q(b bVar, int i, z3.b bVar2, long j, long j3, String str, String str2) {
        this.a = bVar;
        this.b = i;
        this.c = bVar2;
        this.d = j;
        this.e = j3;
    }

    @Override // v4.d
    public final void onComplete(Task task) {
        m mVarW;
        int iL;
        int i;
        int i2;
        int i3;
        int iF;
        long j;
        long jCurrentTimeMillis;
        int iElapsedRealtime;
        if (this.a.f()) {
            a4.p pVarA = a4.o.b().a();
            if ((pVarA == null || pVarA.i()) && (mVarW = this.a.w(this.c)) != null && (mVarW.v() instanceof a4.c)) {
                a4.c cVar = (a4.c) mVarW.v();
                boolean zK = this.d > 0;
                int iZ = cVar.z();
                if (pVarA != null) {
                    zK &= pVarA.k();
                    int iF2 = pVarA.f();
                    int iH = pVarA.h();
                    iL = pVarA.l();
                    if (cVar.J() && !cVar.f()) {
                        a4.e eVarB = b(mVarW, cVar, this.b);
                        if (eVarB == null) {
                            return;
                        }
                        boolean z = eVarB.l() && this.d > 0;
                        iH = eVarB.f();
                        zK = z;
                    }
                    i = iF2;
                    i2 = iH;
                } else {
                    iL = 0;
                    i = 5000;
                    i2 = 100;
                }
                b bVar = this.a;
                if (task.o()) {
                    i3 = 0;
                    iF = 0;
                } else {
                    if (task.m()) {
                        i3 = 100;
                    } else {
                        Exception excJ = task.j();
                        if (excJ instanceof y3.b) {
                            Status statusA = ((y3.b) excJ).a();
                            int iH2 = statusA.h();
                            x3.b bVarF = statusA.f();
                            iF = bVarF == null ? -1 : bVarF.f();
                            i3 = iH2;
                        } else {
                            i3 = 101;
                        }
                    }
                    iF = -1;
                }
                if (zK) {
                    long j3 = this.d;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    j = j3;
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.e);
                } else {
                    j = 0;
                    jCurrentTimeMillis = 0;
                    iElapsedRealtime = -1;
                }
                bVar.E(new a4.l(this.b, i3, iF, j, jCurrentTimeMillis, null, null, iZ, iElapsedRealtime), iL, i, i2);
            }
        }
    }

    static q a(b bVar, int i, z3.b bVar2) {
        boolean zK;
        long jCurrentTimeMillis;
        long jElapsedRealtime;
        if (!bVar.f()) {
            return null;
        }
        a4.p pVarA = a4.o.b().a();
        if (pVarA != null) {
            if (!pVarA.i()) {
                return null;
            }
            zK = pVarA.k();
            m mVarW = bVar.w(bVar2);
            if (mVarW != null) {
                if (!(mVarW.v() instanceof a4.c)) {
                    return null;
                }
                a4.c cVar = (a4.c) mVarW.v();
                if (cVar.J() && !cVar.f()) {
                    a4.e eVarB = b(mVarW, cVar, i);
                    if (eVarB == null) {
                        return null;
                    }
                    mVarW.G();
                    zK = eVarB.l();
                }
            }
        } else {
            zK = true;
        }
        if (zK) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        if (zK) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            jElapsedRealtime = 0;
        }
        return new q(bVar, i, bVar2, jCurrentTimeMillis, jElapsedRealtime, null, null);
    }

    private static a4.e b(m mVar, a4.c cVar, int i) {
        int[] iArrH;
        int[] iArrI;
        a4.e eVarH = cVar.H();
        if (eVarH == null || !eVarH.k() || ((iArrH = eVarH.h()) != null ? !e4.b.b(iArrH, i) : !((iArrI = eVarH.i()) == null || !e4.b.b(iArrI, i))) || mVar.s() >= eVarH.f()) {
            return null;
        }
        return eVarH;
    }
}
