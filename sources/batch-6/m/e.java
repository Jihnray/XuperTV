package m;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e {
    private static int q = 1000;
    public static final /* synthetic */ int r = 0;
    private a c;
    b[] f;
    final c l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final a f9p;
    int a = 0;
    private HashMap<String, i> b = null;
    private int d = 32;
    private int e = 32;
    public boolean g = false;
    private boolean[] h = new boolean[32];
    int i = 1;
    int j = 0;
    private int k = 32;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private i[] f6m = new i[q];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f7n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b[] f8o = new b[32];

    interface a {
        i a(e eVar, boolean[] zArr);

        void b(i iVar);

        void c(a aVar);

        void clear();

        i getKey();
    }

    private final int D(a aVar, boolean z) {
        for (int i = 0; i < this.i; i++) {
            this.h[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            i2++;
            if (i2 >= this.i * 2) {
                return i2;
            }
            if (aVar.getKey() != null) {
                this.h[aVar.getKey().b] = true;
            }
            i iVarA = aVar.a(this, this.h);
            if (iVarA != null) {
                boolean[] zArr = this.h;
                int i3 = iVarA.b;
                if (zArr[i3]) {
                    return i2;
                }
                zArr[i3] = true;
            }
            if (iVarA != null) {
                float f = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.j; i5++) {
                    b bVar = this.f[i5];
                    if (bVar.a.g != i.a.UNRESTRICTED && !bVar.e && bVar.s(iVarA)) {
                        float f2 = bVar.d.f(iVarA);
                        if (f2 < 0.0f) {
                            float f3 = (-bVar.b) / f2;
                            if (f3 < f) {
                                i4 = i5;
                                f = f3;
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    b bVar2 = this.f[i4];
                    bVar2.a.c = -1;
                    bVar2.v(iVarA);
                    i iVar = bVar2.a;
                    iVar.c = i4;
                    iVar.f(bVar2);
                }
            }
            z2 = true;
        }
        return i2;
    }

    private void E() {
        int i = 0;
        while (true) {
            b[] bVarArr = this.f;
            if (i >= bVarArr.length) {
                return;
            }
            b bVar = bVarArr[i];
            if (bVar != null) {
                this.l.a.a(bVar);
            }
            this.f[i] = null;
            i++;
        }
    }

    private void g(b bVar) {
        bVar.d(this, 0);
    }

    private void o() {
        for (int i = 0; i < this.j; i++) {
            b bVar = this.f[i];
            bVar.a.e = bVar.b;
        }
    }

    public static f y() {
        return null;
    }

    void C(a aVar) {
        G((b) aVar);
        v(aVar);
        D(aVar, false);
        o();
    }

    public void F() {
        c cVar;
        int i = 0;
        while (true) {
            cVar = this.l;
            i[] iVarArr = cVar.c;
            if (i >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i];
            if (iVar != null) {
                iVar.d();
            }
            i++;
        }
        cVar.b.c(this.f6m, this.f7n);
        this.f7n = 0;
        Arrays.fill(this.l.c, (Object) null);
        HashMap<String, i> map = this.b;
        if (map != null) {
            map.clear();
        }
        this.a = 0;
        this.c.clear();
        this.i = 1;
        for (int i2 = 0; i2 < this.j; i2++) {
            this.f[i2].c = false;
        }
        E();
        this.j = 0;
    }

    public void c(i iVar, i iVar2, int i, float f, i iVar3, i iVar4, int i2, int i3) {
        b bVarS = s();
        bVarS.g(iVar, iVar2, i, f, iVar3, iVar4, i2);
        if (i3 != 6) {
            bVarS.d(this, i3);
        }
        d(bVarS);
    }

    void n(b bVar, int i, int i2) {
        bVar.e(p(i2, null), i);
    }

    public i r(Object obj) {
        i iVarG = null;
        if (obj == null) {
            return null;
        }
        if (this.i + 1 >= this.e) {
            A();
        }
        if (obj instanceof n.e) {
            n.e eVar = (n.e) obj;
            iVarG = eVar.g();
            if (iVarG == null) {
                eVar.n(this.l);
                iVarG = eVar.g();
            }
            int i = iVarG.b;
            if (i == -1 || i > this.a || this.l.c[i] == null) {
                if (i != -1) {
                    iVarG.d();
                }
                int i2 = this.a + 1;
                this.a = i2;
                this.i++;
                iVarG.b = i2;
                iVarG.g = i.a.UNRESTRICTED;
                this.l.c[i2] = iVarG;
            }
        }
        return iVarG;
    }

    public void w(f fVar) {
    }

    private void A() {
        int i = this.d * 2;
        this.d = i;
        this.f = (b[]) Arrays.copyOf(this.f, i);
        c cVar = this.l;
        cVar.c = (i[]) Arrays.copyOf(cVar.c, this.d);
        int i2 = this.d;
        this.h = new boolean[i2];
        this.e = i2;
        this.k = i2;
    }

    private final void G(b bVar) {
        if (this.j > 0) {
            bVar.d.o(bVar, this.f);
            if (bVar.d.a == 0) {
                bVar.e = true;
            }
        }
    }

    private i a(i.a aVar, String str) {
        i iVarB = this.l.b.b();
        if (iVarB == null) {
            iVarB = new i(aVar, str);
            iVarB.e(aVar, str);
        } else {
            iVarB.d();
            iVarB.e(aVar, str);
        }
        int i = this.f7n;
        int i2 = q;
        if (i >= i2) {
            int i3 = i2 * 2;
            q = i3;
            this.f6m = (i[]) Arrays.copyOf(this.f6m, i3);
        }
        i[] iVarArr = this.f6m;
        int i4 = this.f7n;
        this.f7n = i4 + 1;
        iVarArr[i4] = iVarB;
        return iVarB;
    }

    private final void m(b bVar) {
        b bVar2 = this.f[this.j];
        if (bVar2 != null) {
            this.l.a.a(bVar2);
        }
        b[] bVarArr = this.f;
        int i = this.j;
        bVarArr[i] = bVar;
        i iVar = bVar.a;
        iVar.c = i;
        this.j = i + 1;
        iVar.f(bVar);
    }

    private int v(a aVar) {
        float f;
        boolean z;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= this.j) {
                z = false;
                break;
            }
            b bVar = this.f[i];
            if (bVar.a.g != i.a.UNRESTRICTED && bVar.b < 0.0f) {
                z = true;
                break;
            }
            i++;
        }
        if (!z) {
            return 0;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            i2++;
            float f2 = Float.MAX_VALUE;
            int i3 = 0;
            int i4 = -1;
            int i5 = -1;
            int i6 = 0;
            while (i3 < this.j) {
                b bVar2 = this.f[i3];
                if (bVar2.a.g != i.a.UNRESTRICTED && !bVar2.e && bVar2.b < f) {
                    int i7 = 1;
                    while (i7 < this.i) {
                        i iVar = this.l.c[i7];
                        float f3 = bVar2.d.f(iVar);
                        if (f3 > f) {
                            for (int i8 = 0; i8 < 7; i8++) {
                                float f4 = iVar.f[i8] / f3;
                                if ((f4 < f2 && i8 == i6) || i8 > i6) {
                                    i6 = i8;
                                    f2 = f4;
                                    i4 = i3;
                                    i5 = i7;
                                }
                            }
                        }
                        i7++;
                        f = 0.0f;
                    }
                }
                i3++;
                f = 0.0f;
            }
            if (i4 != -1) {
                b bVar3 = this.f[i4];
                bVar3.a.c = -1;
                bVar3.v(this.l.c[i5]);
                i iVar2 = bVar3.a;
                iVar2.c = i4;
                iVar2.f(bVar3);
            } else {
                z2 = true;
            }
            if (i2 > this.i / 2) {
                z2 = true;
            }
            f = 0.0f;
        }
        return i2;
    }

    public void B() {
        if (!this.g) {
            C(this.c);
            return;
        }
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= this.j) {
                z = true;
                break;
            } else if (!this.f[i].e) {
                break;
            } else {
                i++;
            }
        }
        if (z) {
            o();
        } else {
            C(this.c);
        }
    }

    public void b(n.f fVar, n.f fVar2, float f, int i) {
        n.e.d dVar = n.e.d.LEFT;
        i iVarR = r(fVar.h(dVar));
        n.e.d dVar2 = n.e.d.TOP;
        i iVarR2 = r(fVar.h(dVar2));
        n.e.d dVar3 = n.e.d.RIGHT;
        i iVarR3 = r(fVar.h(dVar3));
        n.e.d dVar4 = n.e.d.BOTTOM;
        i iVarR4 = r(fVar.h(dVar4));
        i iVarR5 = r(fVar2.h(dVar));
        i iVarR6 = r(fVar2.h(dVar2));
        i iVarR7 = r(fVar2.h(dVar3));
        i iVarR8 = r(fVar2.h(dVar4));
        b bVarS = s();
        double d = f;
        double dSin = Math.sin(d);
        double d2 = i;
        Double.isNaN(d2);
        bVarS.p(iVarR2, iVarR4, iVarR6, iVarR8, (float) (dSin * d2));
        d(bVarS);
        b bVarS2 = s();
        double dCos = Math.cos(d);
        Double.isNaN(d2);
        bVarS2.p(iVarR, iVarR3, iVarR5, iVarR7, (float) (dCos * d2));
        d(bVarS2);
    }

    public void d(b bVar) {
        i iVarU;
        if (bVar == null) {
            return;
        }
        boolean z = true;
        if (this.j + 1 >= this.k || this.i + 1 >= this.e) {
            A();
        }
        boolean z2 = false;
        if (!bVar.e) {
            G(bVar);
            if (bVar.t()) {
                return;
            }
            bVar.q();
            if (bVar.f(this)) {
                i iVarQ = q();
                bVar.a = iVarQ;
                m(bVar);
                this.f9p.c(bVar);
                D(this.f9p, true);
                if (iVarQ.c == -1) {
                    if (bVar.a == iVarQ && (iVarU = bVar.u(iVarQ)) != null) {
                        bVar.v(iVarU);
                    }
                    if (!bVar.e) {
                        bVar.a.f(bVar);
                    }
                    this.j--;
                }
            } else {
                z = false;
            }
            if (!bVar.r()) {
                return;
            } else {
                z2 = z;
            }
        }
        if (z2) {
            return;
        }
        m(bVar);
    }

    public void f(i iVar, int i) {
        int i2 = iVar.c;
        if (i2 == -1) {
            b bVarS = s();
            bVarS.h(iVar, i);
            d(bVarS);
            return;
        }
        b bVar = this.f[i2];
        if (bVar.e) {
            bVar.b = i;
            return;
        }
        if (bVar.d.a == 0) {
            bVar.e = true;
            bVar.b = i;
        } else {
            b bVarS2 = s();
            bVarS2.l(iVar, i);
            d(bVarS2);
        }
    }

    public i p(int i, String str) {
        if (this.i + 1 >= this.e) {
            A();
        }
        i iVarA = a(i.a.ERROR, str);
        int i2 = this.a + 1;
        this.a = i2;
        this.i++;
        iVarA.b = i2;
        iVarA.d = i;
        this.l.c[i2] = iVarA;
        this.c.b(iVarA);
        return iVarA;
    }

    public i q() {
        if (this.i + 1 >= this.e) {
            A();
        }
        i iVarA = a(i.a.SLACK, null);
        int i = this.a + 1;
        this.a = i;
        this.i++;
        iVarA.b = i;
        this.l.c[i] = iVarA;
        return iVarA;
    }

    public b s() {
        b bVarB = this.l.a.b();
        if (bVarB == null) {
            bVarB = new b(this.l);
        } else {
            bVarB.w();
        }
        i.b();
        return bVarB;
    }

    public i u() {
        if (this.i + 1 >= this.e) {
            A();
        }
        i iVarA = a(i.a.SLACK, null);
        int i = this.a + 1;
        this.a = i;
        this.i++;
        iVarA.b = i;
        this.l.c[i] = iVarA;
        return iVarA;
    }

    public c x() {
        return this.l;
    }

    public int z(Object obj) {
        i iVarG = ((n.e) obj).g();
        if (iVarG != null) {
            return (int) (iVarG.e + 0.5f);
        }
        return 0;
    }

    public e() {
        this.f = null;
        this.f = new b[32];
        E();
        c cVar = new c();
        this.l = cVar;
        this.c = new d(cVar);
        this.f9p = new b(cVar);
    }

    public static b t(e eVar, i iVar, i iVar2, i iVar3, float f, boolean z) {
        b bVarS = eVar.s();
        if (z) {
            eVar.g(bVarS);
        }
        return bVarS.i(iVar, iVar2, iVar3, f);
    }

    public b e(i iVar, i iVar2, int i, int i2) {
        b bVarS = s();
        bVarS.m(iVar, iVar2, i);
        if (i2 != 6) {
            bVarS.d(this, i2);
        }
        d(bVarS);
        return bVarS;
    }

    public void h(i iVar, i iVar2, boolean z) {
        b bVarS = s();
        i iVarU = u();
        iVarU.d = 0;
        bVarS.n(iVar, iVar2, iVarU, 0);
        if (z) {
            n(bVarS, (int) (bVarS.d.f(iVarU) * (-1.0f)), 1);
        }
        d(bVarS);
    }

    public void i(i iVar, i iVar2, int i, int i2) {
        b bVarS = s();
        i iVarU = u();
        iVarU.d = 0;
        bVarS.n(iVar, iVar2, iVarU, i);
        if (i2 != 6) {
            n(bVarS, (int) (bVarS.d.f(iVarU) * (-1.0f)), i2);
        }
        d(bVarS);
    }

    public void j(i iVar, i iVar2, boolean z) {
        b bVarS = s();
        i iVarU = u();
        iVarU.d = 0;
        bVarS.o(iVar, iVar2, iVarU, 0);
        if (z) {
            n(bVarS, (int) (bVarS.d.f(iVarU) * (-1.0f)), 1);
        }
        d(bVarS);
    }

    public void k(i iVar, i iVar2, int i, int i2) {
        b bVarS = s();
        i iVarU = u();
        iVarU.d = 0;
        bVarS.o(iVar, iVar2, iVarU, i);
        if (i2 != 6) {
            n(bVarS, (int) (bVarS.d.f(iVarU) * (-1.0f)), i2);
        }
        d(bVarS);
    }

    public void l(i iVar, i iVar2, i iVar3, i iVar4, float f, int i) {
        b bVarS = s();
        bVarS.j(iVar, iVar2, iVar3, iVar4, f);
        if (i != 6) {
            bVarS.d(this, i);
        }
        d(bVarS);
    }
}
