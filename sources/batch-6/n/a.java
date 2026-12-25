package n;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a {
    private static void f(g gVar, f fVar, h hVar) {
        hVar.d = false;
        gVar.O0 = false;
        fVar.i0 = false;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x015b */
    /* JADX WARN: Code duplicated, block: B:88:0x0112 */
    private static boolean k(f fVar, h hVar, List<h> list, boolean z) {
        e eVar;
        e eVar2;
        if (fVar == null) {
            return true;
        }
        fVar.j0 = false;
        g gVar = (g) fVar.u();
        h hVar2 = fVar.r;
        if (hVar2 != null) {
            if (hVar2 != hVar) {
                hVar.a.addAll(hVar2.a);
                hVar.f.addAll(fVar.r.f);
                hVar.g.addAll(fVar.r.g);
                h hVar3 = fVar.r;
                if (!hVar3.d) {
                    hVar.d = false;
                }
                list.remove(hVar3);
                Iterator<f> it = fVar.r.a.iterator();
                while (it.hasNext()) {
                    it.next().r = hVar;
                }
            }
            return true;
        }
        fVar.i0 = true;
        hVar.a.add(fVar);
        fVar.r = hVar;
        if (fVar.f47u.d == null && fVar.w.d == null && fVar.v.d == null && fVar.x.d == null && fVar.y.d == null && fVar.B.d == null) {
            f(gVar, fVar, hVar);
            if (z) {
                return false;
            }
        }
        if (fVar.v.d != null && fVar.x.d != null) {
            gVar.B();
            f.b bVar = f.b.FIXED;
            if (z) {
                f(gVar, fVar, hVar);
                return false;
            }
            if (fVar.v.d.b != fVar.u() || fVar.x.d.b != fVar.u()) {
                f(gVar, fVar, hVar);
            }
        }
        if (fVar.f47u.d != null && fVar.w.d != null) {
            gVar.s();
            f.b bVar2 = f.b.FIXED;
            if (z) {
                f(gVar, fVar, hVar);
                return false;
            }
            if (fVar.f47u.d.b != fVar.u() || fVar.w.d.b != fVar.u()) {
                f(gVar, fVar, hVar);
            }
        }
        f.b bVarS = fVar.s();
        f.b bVar3 = f.b.MATCH_CONSTRAINT;
        if (((bVarS == bVar3) ^ (fVar.B() == bVar3)) && fVar.I != 0.0f) {
            g(fVar);
        } else if (fVar.s() == bVar3 || fVar.B() == bVar3) {
            f(gVar, fVar, hVar);
            if (z) {
                return false;
            }
        }
        e eVar3 = fVar.f47u.d;
        if ((eVar3 == null && fVar.w.d == null) || ((eVar3 != null && eVar3.b == fVar.F && fVar.w.d == null) || ((eVar = fVar.w.d) != null && eVar.b == fVar.F && eVar3 == null))) {
            if (fVar.B.d == null) {
                hVar.f.add(fVar);
            }
        } else if (eVar3 != null) {
            f fVar2 = eVar3.b;
            f fVar3 = fVar.F;
            if (fVar2 == fVar3 && eVar != null && eVar.b == fVar3) {
                if (fVar.B.d == null && !(fVar instanceof i) && !(fVar instanceof j)) {
                    hVar.f.add(fVar);
                }
            }
        }
        e eVar4 = fVar.v.d;
        if ((eVar4 == null && fVar.x.d == null) || ((eVar4 != null && eVar4.b == fVar.F && fVar.x.d == null) || ((eVar2 = fVar.x.d) != null && eVar2.b == fVar.F && eVar4 == null))) {
            if (fVar.B.d == null) {
                hVar.g.add(fVar);
            }
        } else if (eVar4 != null) {
            f fVar4 = eVar4.b;
            f fVar5 = fVar.F;
            if (fVar4 == fVar5 && eVar2 != null && eVar2.b == fVar5) {
                if (fVar.B.d == null && fVar.y.d == null && !(fVar instanceof i) && !(fVar instanceof j)) {
                    hVar.g.add(fVar);
                }
            }
        }
        if (fVar instanceof j) {
            f(gVar, fVar, hVar);
            if (z) {
                return false;
            }
            j jVar = (j) fVar;
            for (int i = 0; i < jVar.w0; i++) {
                if (!k(jVar.v0[i], hVar, list, z)) {
                    return false;
                }
            }
        }
        int length = fVar.C.length;
        for (int i2 = 0; i2 < length; i2++) {
            e eVar5 = fVar.C[i2];
            e eVar6 = eVar5.d;
            if (eVar6 != null && eVar6.b != fVar.u()) {
                if (eVar5.c == e.d.CENTER) {
                    f(gVar, fVar, hVar);
                    if (z) {
                        return false;
                    }
                } else {
                    h(eVar5);
                }
                if (!k(eVar5.d.b, hVar, list, z)) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean b(f fVar, List<h> list, boolean z) {
        h hVar = new h(new ArrayList(), true);
        list.add(hVar);
        return k(fVar, hVar, list, z);
    }

    private static int c(h hVar, int i) {
        int i2 = i * 2;
        List<f> listB = hVar.b(i);
        int size = listB.size();
        int iMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            f fVar = listB.get(i3);
            e[] eVarArr = fVar.C;
            e eVar = eVarArr[i2 + 1].d;
            iMax = Math.max(iMax, d(fVar, i, eVar == null || !(eVarArr[i2].d == null || eVar == null), 0));
        }
        hVar.e[i] = iMax;
        return iMax;
    }

    private static int d(f fVar, int i, boolean z, int i2) {
        int iR;
        int iJ;
        int i3;
        int i4;
        int i5;
        int iD;
        int i6;
        int i7;
        int iMax = 0;
        if (!fVar.i0) {
            return 0;
        }
        boolean z2 = fVar.y.d != null && i == 1;
        if (z) {
            iR = fVar.j();
            iJ = fVar.r() - fVar.j();
            i4 = i * 2;
            i3 = i4 + 1;
        } else {
            iR = fVar.r() - fVar.j();
            iJ = fVar.j();
            i3 = i * 2;
            i4 = i3 + 1;
        }
        e[] eVarArr = fVar.C;
        if (eVarArr[i3].d == null || eVarArr[i4].d != null) {
            i5 = 1;
        } else {
            i5 = -1;
            int i8 = i3;
            i3 = i4;
            i4 = i8;
        }
        int i9 = z2 ? i2 - iR : i2;
        int iD2 = (eVarArr[i4].d() * i5) + e(fVar, i);
        int i10 = i9 + iD2;
        int iD3 = (i == 0 ? fVar.D() : fVar.r()) * i5;
        Iterator<o> it = fVar.C[i4].f().a.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, d(((m) it.next()).c.b, i, z, i10));
        }
        int iMax2 = 0;
        for (Iterator<o> it2 = fVar.C[i3].f().a.iterator(); it2.hasNext(); it2 = it2) {
            iMax2 = Math.max(iMax2, d(((m) it2.next()).c.b, i, z, iD3 + i10));
        }
        if (z2) {
            iMax -= iR;
            iD = iMax2 + iJ;
        } else {
            iD = iMax2 + ((i == 0 ? fVar.D() : fVar.r()) * i5);
        }
        int i11 = 1;
        if (i == 1) {
            Iterator<o> it3 = fVar.y.f().a.iterator();
            int iMax3 = 0;
            while (it3.hasNext()) {
                Iterator<o> it4 = it3;
                m mVar = (m) it3.next();
                iMax3 = i5 == i11 ? Math.max(iMax3, d(mVar.c.b, i, z, iR + i10)) : Math.max(iMax3, d(mVar.c.b, i, z, (iJ * i5) + i10));
                it3 = it4;
                i3 = i3;
                i11 = 1;
            }
            i6 = i3;
            int i12 = iMax3;
            i7 = (fVar.y.f().a.size() <= 0 || z2) ? i12 : i5 == 1 ? i12 + iR : i12 - iJ;
        } else {
            i6 = i3;
            i7 = 0;
        }
        int iMax4 = iD2 + Math.max(iMax, Math.max(iD, i7));
        int i13 = iD3 + i10;
        if (i5 == -1) {
            i13 = i10;
            i10 = i13;
        }
        if (z) {
            k.e(fVar, i, i10);
            fVar.Z(i10, i13, i);
        } else {
            fVar.r.a(fVar, i);
            fVar.q0(i10, i);
        }
        if (fVar.o(i) == f.b.MATCH_CONSTRAINT && fVar.I != 0.0f) {
            fVar.r.a(fVar, i);
        }
        e[] eVarArr2 = fVar.C;
        if (eVarArr2[i4].d != null && eVarArr2[i6].d != null) {
            f fVarU = fVar.u();
            e[] eVarArr3 = fVar.C;
            if (eVarArr3[i4].d.b == fVarU && eVarArr3[i6].d.b == fVarU) {
                fVar.r.a(fVar, i);
            }
        }
        return iMax4;
    }

    private static int e(f fVar, int i) {
        e eVar;
        int i2 = i * 2;
        e[] eVarArr = fVar.C;
        e eVar2 = eVarArr[i2];
        e eVar3 = eVarArr[i2 + 1];
        e eVar4 = eVar2.d;
        if (eVar4 == null) {
            return 0;
        }
        f fVar2 = eVar4.b;
        f fVar3 = fVar.F;
        if (fVar2 != fVar3 || (eVar = eVar3.d) == null || eVar.b != fVar3) {
            return 0;
        }
        return (int) ((((fVar3.t(i) - eVar2.d()) - eVar3.d()) - fVar.t(i)) * (i == 0 ? fVar.Z : fVar.a0));
    }

    private static void j(g gVar) {
        gVar.H0.clear();
        gVar.H0.add(0, new h(gVar.v0));
    }

    private static void l(f fVar, int i, int i2) {
        int i3 = i * 2;
        e[] eVarArr = fVar.C;
        e eVar = eVarArr[i3];
        e eVar2 = eVarArr[i3 + 1];
        if ((eVar.d == null || eVar2.d == null) ? false : true) {
            k.e(fVar, i, e(fVar, i) + eVar.d());
            return;
        }
        if (fVar.I == 0.0f || fVar.o(i) != f.b.MATCH_CONSTRAINT) {
            int iV = i2 - fVar.v(i);
            int iT = iV - fVar.t(i);
            fVar.Z(iT, iV, i);
            k.e(fVar, i, iT);
            return;
        }
        int iG = g(fVar);
        int i4 = (int) fVar.C[i3].f().h;
        eVar2.f().g = eVar.f();
        eVar2.f().h = iG;
        eVar2.f().b = 1;
        fVar.Z(i4, i4 + iG, i);
    }

    public static void a(g gVar) {
        boolean z;
        boolean z2;
        boolean z3;
        if ((gVar.S0() & 32) != 32) {
            j(gVar);
            return;
        }
        gVar.O0 = true;
        gVar.I0 = false;
        gVar.J0 = false;
        gVar.K0 = false;
        ArrayList<f> arrayList = gVar.v0;
        List<h> list = gVar.H0;
        f.b bVarS = gVar.s();
        f.b bVar = f.b.WRAP_CONTENT;
        if (bVarS == bVar) {
            z = true;
        } else {
            z = false;
        }
        if (gVar.B() == bVar) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        list.clear();
        for (f fVar : arrayList) {
            fVar.r = null;
            fVar.k0 = false;
            fVar.S();
        }
        for (f fVar2 : arrayList) {
            if (fVar2.r == null && !b(fVar2, list, z3)) {
                j(gVar);
                gVar.O0 = false;
                return;
            }
        }
        int iMax = 0;
        int iMax2 = 0;
        for (h hVar : list) {
            iMax = Math.max(iMax, c(hVar, 0));
            iMax2 = Math.max(iMax2, c(hVar, 1));
        }
        if (z) {
            gVar.g0(f.b.FIXED);
            gVar.y0(iMax);
            gVar.I0 = true;
            gVar.J0 = true;
            gVar.L0 = iMax;
        }
        if (z2) {
            gVar.u0(f.b.FIXED);
            gVar.b0(iMax2);
            gVar.I0 = true;
            gVar.K0 = true;
            gVar.M0 = iMax2;
        }
        i(list, 0, gVar.D());
        i(list, 1, gVar.r());
    }

    private static int g(f fVar) {
        float fD;
        float fR;
        f.b bVarS = fVar.s();
        f.b bVar = f.b.MATCH_CONSTRAINT;
        if (bVarS == bVar) {
            if (fVar.J == 0) {
                fR = fVar.r() * fVar.I;
            } else {
                fR = fVar.r() / fVar.I;
            }
            int i = (int) fR;
            fVar.y0(i);
            return i;
        }
        if (fVar.B() == bVar) {
            if (fVar.J == 1) {
                fD = fVar.D() * fVar.I;
            } else {
                fD = fVar.D() / fVar.I;
            }
            int i2 = (int) fD;
            fVar.b0(i2);
            return i2;
        }
        return -1;
    }

    private static void h(e eVar) {
        m mVarF = eVar.f();
        e eVar2 = eVar.d;
        if (eVar2 != null && eVar2.d != eVar) {
            eVar2.f().a(mVarF);
        }
    }

    public static void i(List<h> list, int i, int i2) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            for (f fVar : list.get(i3).c(i)) {
                if (fVar.i0) {
                    l(fVar, i, i2);
                }
            }
        }
    }
}
