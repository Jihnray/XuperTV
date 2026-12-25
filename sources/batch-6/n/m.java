package n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class m extends o {
    e c;
    float d;
    m e;
    float f;
    m g;
    float h;
    private m j;
    private float k;
    int i = 0;
    private n l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f48m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private n f49n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f50o = 1;

    String m(int i) {
        if (i == 1) {
            return "DIRECT";
        }
        if (i == 2) {
            return "CENTER";
        }
        if (i == 3) {
            return "MATCH";
        }
        if (i == 4) {
            return "CHAIN";
        }
        return i == 5 ? "BARRIER" : "UNCONNECTED";
    }

    @Override // n.o
    public void f() {
        int i;
        m mVar;
        m mVar2;
        m mVar3;
        m mVar4;
        m mVar5;
        m mVar6;
        float fD;
        float f;
        m mVar7;
        boolean z = true;
        if (this.b == 1 || (i = this.i) == 4) {
            return;
        }
        n nVar = this.l;
        if (nVar != null) {
            if (nVar.b != 1) {
                return;
            } else {
                this.f = this.f48m * nVar.c;
            }
        }
        n nVar2 = this.f49n;
        if (nVar2 != null) {
            if (nVar2.b != 1) {
                return;
            } else {
                this.k = this.f50o * nVar2.c;
            }
        }
        if (i == 1 && ((mVar7 = this.e) == null || mVar7.b == 1)) {
            if (mVar7 == null) {
                this.g = this;
                this.h = this.f;
            } else {
                this.g = mVar7.g;
                this.h = mVar7.h + this.f;
            }
            b();
            return;
        }
        if (i != 2 || (mVar4 = this.e) == null || mVar4.b != 1 || (mVar5 = this.j) == null || (mVar6 = mVar5.e) == null || mVar6.b != 1) {
            if (i != 3 || (mVar = this.e) == null || mVar.b != 1 || (mVar2 = this.j) == null || (mVar3 = mVar2.e) == null || mVar3.b != 1) {
                if (i == 5) {
                    this.c.b.U();
                    return;
                }
                return;
            }
            m.e.y();
            m mVar8 = this.e;
            this.g = mVar8.g;
            m mVar9 = this.j;
            m mVar10 = mVar9.e;
            mVar9.g = mVar10.g;
            this.h = mVar8.h + this.f;
            mVar9.h = mVar10.h + mVar9.f;
            b();
            this.j.b();
            return;
        }
        m.e.y();
        m mVar11 = this.e;
        this.g = mVar11.g;
        m mVar12 = this.j;
        m mVar13 = mVar12.e;
        mVar12.g = mVar13.g;
        e eVar = this.c;
        e.d dVar = eVar.c;
        e.d dVar2 = e.d.RIGHT;
        int i2 = 0;
        if (dVar != dVar2 && dVar != e.d.BOTTOM) {
            z = false;
        }
        float f2 = z ? mVar11.h - mVar13.h : mVar13.h - mVar11.h;
        if (dVar == e.d.LEFT || dVar == dVar2) {
            fD = f2 - eVar.b.D();
            f = this.c.b.Z;
        } else {
            fD = f2 - eVar.b.r();
            f = this.c.b.a0;
        }
        int iD = this.c.d();
        int iD2 = this.j.c.d();
        if (this.c.i() == this.j.c.i()) {
            f = 0.5f;
            iD2 = 0;
        } else {
            i2 = iD;
        }
        float f3 = i2;
        float f4 = iD2;
        float f5 = (fD - f3) - f4;
        if (z) {
            m mVar14 = this.j;
            mVar14.h = mVar14.e.h + f4 + (f5 * f);
            this.h = (this.e.h - f3) - (f5 * (1.0f - f));
        } else {
            this.h = this.e.h + f3 + (f5 * f);
            m mVar15 = this.j;
            mVar15.h = (mVar15.e.h - f4) - (f5 * (1.0f - f));
        }
        b();
        this.j.b();
    }

    void g(m.e eVar) {
        m.i iVarG = this.c.g();
        m mVar = this.g;
        if (mVar == null) {
            eVar.f(iVarG, (int) (this.h + 0.5f));
        } else {
            eVar.e(iVarG, eVar.r(mVar.c), (int) (this.h + 0.5f), 6);
        }
    }

    public void h(int i, m mVar, int i2) {
        this.i = i;
        this.e = mVar;
        this.f = i2;
        mVar.a(this);
    }

    public void i(m mVar, int i) {
        this.e = mVar;
        this.f = i;
        mVar.a(this);
    }

    public void j(m mVar, int i, n nVar) {
        this.e = mVar;
        mVar.a(this);
        this.l = nVar;
        this.f48m = i;
        nVar.a(this);
    }

    public float k() {
        return this.h;
    }

    public void l(m mVar, float f) {
        int i = this.b;
        if (i == 0 || !(this.g == mVar || this.h == f)) {
            this.g = mVar;
            this.h = f;
            if (i == 1) {
                c();
            }
            b();
        }
    }

    public void n(m mVar, float f) {
        this.j = mVar;
        this.k = f;
    }

    public void o(m mVar, int i, n nVar) {
        this.j = mVar;
        this.f49n = nVar;
        this.f50o = i;
    }

    public void p(int i) {
        this.i = i;
    }

    public void q() {
        e eVarI = this.c.i();
        if (eVarI == null) {
            return;
        }
        if (eVarI.i() == this.c) {
            this.i = 4;
            eVarI.f().i = 4;
        }
        int iD = this.c.d();
        e.d dVar = this.c.c;
        if (dVar == e.d.RIGHT || dVar == e.d.BOTTOM) {
            iD = -iD;
        }
        i(eVarI.f(), iD);
    }

    public String toString() {
        if (this.b != 1) {
            return "{ " + this.c + " UNRESOLVED} type: " + m(this.i);
        }
        if (this.g == this) {
            return "[" + this.c + ", RESOLVED: " + this.h + "]  type: " + m(this.i);
        }
        return "[" + this.c + ", RESOLVED: " + this.g + ":" + this.h + "] type: " + m(this.i);
    }

    public m(e eVar) {
        this.c = eVar;
    }

    @Override // n.o
    public void e() {
        super.e();
        this.e = null;
        this.f = 0.0f;
        this.l = null;
        this.f48m = 1;
        this.f49n = null;
        this.f50o = 1;
        this.g = null;
        this.h = 0.0f;
        this.d = 0.0f;
        this.j = null;
        this.k = 0.0f;
        this.i = 0;
    }
}
