package n;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class g extends q {
    int A0;
    int B0;
    int C0;
    private p y0;
    int z0;
    private boolean w0 = false;
    protected m.e x0 = new m.e();
    int D0 = 0;
    int E0 = 0;
    d[] F0 = new d[4];
    d[] G0 = new d[4];
    public List<h> H0 = new ArrayList();
    public boolean I0 = false;
    public boolean J0 = false;
    public boolean K0 = false;
    public int L0 = 0;
    public int M0 = 0;
    private int N0 = 7;
    public boolean O0 = false;
    private boolean P0 = false;
    private boolean Q0 = false;
    int R0 = 0;

    private void c1() {
        this.D0 = 0;
        this.E0 = 0;
    }

    public boolean T0() {
        return false;
    }

    public void g1(m.e eVar, boolean[] zArr) {
        zArr[2] = false;
        G0(eVar);
        int size = this.v0.size();
        for (int i = 0; i < size; i++) {
            f fVar = this.v0.get(i);
            fVar.G0(eVar);
            f.b bVar = fVar.E[0];
            f.b bVar2 = f.b.MATCH_CONSTRAINT;
            if (bVar == bVar2 && fVar.D() < fVar.F()) {
                zArr[2] = true;
            }
            if (fVar.E[1] == bVar2 && fVar.r() < fVar.E()) {
                zArr[2] = true;
            }
        }
    }

    private void P0(f fVar) {
        int i = this.D0 + 1;
        d[] dVarArr = this.G0;
        if (i >= dVarArr.length) {
            this.G0 = (d[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
        }
        this.G0[this.D0] = new d(fVar, 0, V0());
        this.D0++;
    }

    private void Q0(f fVar) {
        int i = this.E0 + 1;
        d[] dVarArr = this.F0;
        if (i >= dVarArr.length) {
            this.F0 = (d[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
        }
        this.F0[this.E0] = new d(fVar, 1, V0());
        this.E0++;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0248 */
    /* JADX WARN: Code duplicated, block: B:108:0x0259 */
    /* JADX WARN: Code duplicated, block: B:111:0x0276 */
    /* JADX WARN: Code duplicated, block: B:112:0x0283 */
    /* JADX WARN: Code duplicated, block: B:114:0x0288 */
    /* JADX WARN: Code duplicated, block: B:126:0x02c3 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v15 */
    /* JADX WARN: Type inference failed for: r18v16 */
    /* JADX WARN: Type inference failed for: r18v17 */
    /* JADX WARN: Type inference failed for: r18v18 */
    /* JADX WARN: Type inference failed for: r18v19 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v41, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v50 */
    /* JADX WARN: Type inference failed for: r8v51 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // n.q
    public void K0() {
        int i;
        int i2;
        Exception e;
        ?? r8;
        ?? r18;
        int i3;
        char c;
        boolean z;
        int iMax;
        int iMax2;
        ?? r9;
        boolean z2;
        boolean z3;
        f.b bVar;
        f.b bVar2;
        int i4 = this.K;
        int i5 = this.L;
        int iMax3 = Math.max(0, D());
        int iMax4 = Math.max(0, r());
        this.P0 = false;
        this.Q0 = false;
        if (this.F != null) {
            if (this.y0 == null) {
                this.y0 = new p(this);
            }
            this.y0.b(this);
            C0(this.z0);
            D0(this.A0);
            R();
            T(this.x0.x());
        } else {
            this.K = 0;
            this.L = 0;
        }
        int i6 = 32;
        if (this.N0 != 0) {
            if (!Y0(8)) {
                a1();
            }
            if (!Y0(32)) {
                X0();
            }
            this.x0.g = true;
        } else {
            this.x0.g = false;
        }
        f.b[] bVarArr = this.E;
        f.b bVar3 = bVarArr[1];
        f.b bVar4 = bVarArr[0];
        c1();
        if (this.H0.size() == 0) {
            this.H0.clear();
            this.H0.add(0, new h(this.v0));
        }
        int size = this.H0.size();
        ArrayList<f> arrayList = this.v0;
        f.b bVarS = s();
        f.b bVar5 = f.b.WRAP_CONTENT;
        boolean z4 = bVarS == bVar5 || B() == bVar5;
        boolean z5 = false;
        int i7 = 0;
        while (i7 < size && !this.O0) {
            if (this.H0.get(i7).d) {
                i = i5;
                i2 = size;
            } else {
                if (Y0(i6)) {
                    f.b bVarS2 = s();
                    f.b bVar6 = f.b.FIXED;
                    if (bVarS2 == bVar6 && B() == bVar6) {
                        this.v0 = (ArrayList) this.H0.get(i7).d();
                    } else {
                        this.v0 = (ArrayList) this.H0.get(i7).a;
                    }
                }
                c1();
                int size2 = this.v0.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    f fVar = this.v0.get(i8);
                    if (fVar instanceof q) {
                        ((q) fVar).K0();
                    }
                }
                boolean z6 = z5;
                int i9 = 0;
                ?? O0 = 1;
                ?? r19 = r19;
                while (O0 != 0) {
                    boolean z7 = z6;
                    int i10 = i9 + 1;
                    try {
                        this.x0.F();
                        c1();
                        g(this.x0);
                        int i11 = 0;
                        while (i11 < size2) {
                            try {
                                f fVar2 = this.v0.get(i11);
                                r19 = O0 == true ? 1 : 0;
                                fVar2.g(this.x0);
                                i11++;
                                O0 = r19 == true ? 1 : 0;
                            } catch (Exception e2) {
                                e = e2;
                                O0 = r19;
                            }
                        }
                        r18 = O0 == true ? 1 : 0;
                        O0 = O0(this.x0);
                        if (O0 != 0) {
                            try {
                                this.x0.B();
                            } catch (Exception e3) {
                                e = e3;
                                e.printStackTrace();
                                ?? r110 = O0;
                                System.out.println("EXCEPTION : " + e);
                                r8 = r110 == true ? 1 : 0;
                                r18 = r110;
                            }
                        }
                        r8 = O0;
                    } catch (Exception e4) {
                        e = e4;
                        boolean z8 = O0 == true ? 1 : 0;
                    }
                    if (r8 != 0) {
                        g1(this.x0, k.a);
                    } else {
                        G0(this.x0);
                        int i12 = 0;
                        while (true) {
                            if (i12 < size2) {
                                f fVar3 = this.v0.get(i12);
                                f.b bVar7 = fVar3.E[0];
                                f.b bVar8 = f.b.MATCH_CONSTRAINT;
                                if (bVar7 == bVar8) {
                                    i3 = i5;
                                    if (fVar3.D() < fVar3.F()) {
                                        c = 2;
                                        k.a[2] = true;
                                        break;
                                    }
                                } else {
                                    i3 = i5;
                                }
                                if (fVar3.E[1] == bVar8 && fVar3.r() < fVar3.E()) {
                                    c = 2;
                                    k.a[2] = true;
                                    break;
                                } else {
                                    i12++;
                                    i5 = i3;
                                }
                            }
                        }
                        if (z4 || i10 >= 8 || !k.a[c]) {
                            z = false;
                        } else {
                            int i13 = 0;
                            int iMax5 = 0;
                            int iMax6 = 0;
                            r18 = r18;
                            while (i13 < size2) {
                                f fVar4 = this.v0.get(i13);
                                int i14 = fVar4.K;
                                int iD = fVar4.D();
                                iMax5 = Math.max(iMax5, i14 + iD);
                                iMax6 = Math.max(iMax6, fVar4.L + fVar4.r());
                                i13++;
                                r18 = iD;
                            }
                            int iMax7 = Math.max(this.V, iMax5);
                            int iMax8 = Math.max(this.W, iMax6);
                            f.b bVar9 = f.b.WRAP_CONTENT;
                            if (bVar4 != bVar9 || D() >= iMax7) {
                                z = false;
                            } else {
                                y0(iMax7);
                                this.E[0] = bVar9;
                                z = true;
                                z7 = true;
                            }
                            if (bVar3 == bVar9 && r() < iMax8) {
                                b0(iMax8);
                                this.E[1] = bVar9;
                                z = true;
                                z7 = true;
                            }
                        }
                        iMax = Math.max(this.V, D());
                        if (iMax > D()) {
                            y0(iMax);
                            this.E[0] = f.b.FIXED;
                            z = true;
                            z7 = true;
                        }
                        iMax2 = Math.max(this.W, r());
                        if (iMax2 > r()) {
                            b0(iMax2);
                            r9 = 1;
                            this.E[1] = f.b.FIXED;
                            z = true;
                            z2 = true;
                        } else {
                            r9 = 1;
                            z2 = z7;
                        }
                        if (z2) {
                            z3 = z;
                        } else {
                            bVar = this.E[0];
                            bVar2 = f.b.WRAP_CONTENT;
                            if (bVar == bVar2 && iMax3 > 0 && D() > iMax3) {
                                this.P0 = r9;
                                this.E[0] = f.b.FIXED;
                                y0(iMax3);
                                z = true;
                                z2 = true;
                            }
                            if (this.E[r9] == bVar2 || iMax4 <= 0 || r() <= iMax4) {
                                z3 = z;
                            } else {
                                this.Q0 = r9;
                                this.E[r9] = f.b.FIXED;
                                b0(iMax4);
                                z3 = true;
                                z2 = true;
                            }
                        }
                        i9 = i10;
                        z6 = z2;
                        size = size;
                        i5 = i3;
                        O0 = z3;
                        r19 = r18;
                    }
                    i3 = i5;
                    c = 2;
                    if (z4) {
                        z = false;
                    } else {
                        z = false;
                    }
                    iMax = Math.max(this.V, D());
                    if (iMax > D()) {
                        y0(iMax);
                        this.E[0] = f.b.FIXED;
                        z = true;
                        z7 = true;
                    }
                    iMax2 = Math.max(this.W, r());
                    if (iMax2 > r()) {
                        b0(iMax2);
                        r9 = 1;
                        this.E[1] = f.b.FIXED;
                        z = true;
                        z2 = true;
                    } else {
                        r9 = 1;
                        z2 = z7;
                    }
                    if (z2) {
                        bVar = this.E[0];
                        bVar2 = f.b.WRAP_CONTENT;
                        if (bVar == bVar2) {
                            this.P0 = r9;
                            this.E[0] = f.b.FIXED;
                            y0(iMax3);
                            z = true;
                            z2 = true;
                        }
                        if (this.E[r9] == bVar2) {
                            z3 = z;
                        } else {
                            z3 = z;
                        }
                    } else {
                        z3 = z;
                    }
                    i9 = i10;
                    z6 = z2;
                    size = size;
                    i5 = i3;
                    O0 = z3;
                    r19 = r18;
                }
                i = i5;
                i2 = size;
                this.H0.get(i7).g();
                z5 = z6;
            }
            i7++;
            size = i2;
            i5 = i;
            i6 = 32;
        }
        int i15 = i5;
        this.v0 = arrayList;
        if (this.F != null) {
            int iMax9 = Math.max(this.V, D());
            int iMax10 = Math.max(this.W, r());
            this.y0.a(this);
            y0(iMax9 + this.z0 + this.B0);
            b0(iMax10 + this.A0 + this.C0);
        } else {
            this.K = i4;
            this.L = i15;
        }
        if (z5) {
            f.b[] bVarArr2 = this.E;
            bVarArr2[0] = bVar4;
            bVarArr2[1] = bVar3;
        }
        T(this.x0.x());
        if (this == J0()) {
            F0();
        }
    }

    void N0(f fVar, int i) {
        if (i == 0) {
            P0(fVar);
        } else if (i == 1) {
            Q0(fVar);
        }
    }

    @Override // n.q, n.f
    public void Q() {
        this.x0.F();
        this.z0 = 0;
        this.B0 = 0;
        this.A0 = 0;
        this.C0 = 0;
        this.H0.clear();
        this.O0 = false;
        super.Q();
    }

    public void R0(m.f fVar) {
        this.x0.w(fVar);
    }

    public int S0() {
        return this.N0;
    }

    public boolean U0() {
        return this.Q0;
    }

    public boolean V0() {
        return this.w0;
    }

    public boolean W0() {
        return this.P0;
    }

    public void X0() {
        if (!Y0(8)) {
            d(this.N0);
        }
        f1();
    }

    public boolean Y0(int i) {
        return (this.N0 & i) == i;
    }

    public void Z0(int i, int i2) {
        n nVar;
        n nVar2;
        f.b bVar = this.E[0];
        f.b bVar2 = f.b.WRAP_CONTENT;
        if (bVar != bVar2 && (nVar2 = this.c) != null) {
            nVar2.h(i);
        }
        if (this.E[1] == bVar2 || (nVar = this.d) == null) {
            return;
        }
        nVar.h(i2);
    }

    public void a1() {
        int size = this.v0.size();
        S();
        for (int i = 0; i < size; i++) {
            this.v0.get(i).S();
        }
    }

    public void d1(int i) {
        this.N0 = i;
    }

    public void e1(boolean z) {
        this.w0 = z;
    }

    public void f1() {
        m mVarF = h(e.d.LEFT).f();
        m mVarF2 = h(e.d.TOP).f();
        mVarF.l(null, 0.0f);
        mVarF2.l(null, 0.0f);
    }

    public boolean O0(m.e eVar) {
        b(eVar);
        int size = this.v0.size();
        for (int i = 0; i < size; i++) {
            f fVar = this.v0.get(i);
            if (fVar instanceof g) {
                f.b[] bVarArr = fVar.E;
                f.b bVar = bVarArr[0];
                f.b bVar2 = bVarArr[1];
                f.b bVar3 = f.b.WRAP_CONTENT;
                if (bVar == bVar3) {
                    fVar.g0(f.b.FIXED);
                }
                if (bVar2 == bVar3) {
                    fVar.u0(f.b.FIXED);
                }
                fVar.b(eVar);
                if (bVar == bVar3) {
                    fVar.g0(bVar);
                }
                if (bVar2 == bVar3) {
                    fVar.u0(bVar2);
                }
            } else {
                k.c(this, eVar, fVar);
                fVar.b(eVar);
            }
        }
        if (this.D0 > 0) {
            c.a(this, eVar, 0);
        }
        if (this.E0 > 0) {
            c.a(this, eVar, 1);
        }
        return true;
    }

    public void b1() {
        a1();
        d(this.N0);
    }

    @Override // n.f
    public void d(int i) {
        super.d(i);
        int size = this.v0.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.v0.get(i2).d(i);
        }
    }
}
