package n;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b extends j {
    private int x0 = 0;
    private ArrayList<m> y0 = new ArrayList<>(4);
    private boolean z0 = true;

    @Override // n.f
    public boolean c() {
        return true;
    }

    public void K0(boolean z) {
        this.z0 = z;
    }

    public void L0(int i) {
        this.x0 = i;
    }

    @Override // n.f
    public void U() {
        m mVarF;
        float f;
        m mVar;
        int i = this.x0;
        float f2 = Float.MAX_VALUE;
        if (i != 0) {
            if (i == 1) {
                mVarF = this.w.f();
            } else if (i == 2) {
                mVarF = this.v.f();
            } else if (i != 3) {
                return;
            } else {
                mVarF = this.x.f();
            }
            f2 = 0.0f;
        } else {
            mVarF = this.f47u.f();
        }
        int size = this.y0.size();
        m mVar2 = null;
        for (int i2 = 0; i2 < size; i2++) {
            m mVar3 = this.y0.get(i2);
            if (mVar3.b != 1) {
                return;
            }
            int i3 = this.x0;
            if (i3 == 0 || i3 == 2) {
                f = mVar3.h;
                if (f < f2) {
                    mVar = mVar3.g;
                    mVar2 = mVar;
                    f2 = f;
                }
            } else {
                f = mVar3.h;
                if (f > f2) {
                    mVar = mVar3.g;
                    mVar2 = mVar;
                    f2 = f;
                }
            }
        }
        m.e.y();
        mVarF.g = mVar2;
        mVarF.h = f2;
        mVarF.b();
        int i4 = this.x0;
        if (i4 == 0) {
            this.w.f().l(mVar2, f2);
            return;
        }
        if (i4 == 1) {
            this.f47u.f().l(mVar2, f2);
        } else if (i4 == 2) {
            this.x.f().l(mVar2, f2);
        } else {
            if (i4 != 3) {
                return;
            }
            this.v.f().l(mVar2, f2);
        }
    }

    @Override // n.f
    public void b(m.e eVar) {
        e[] eVarArr;
        boolean z;
        int i;
        int i2;
        e[] eVarArr2 = this.C;
        eVarArr2[0] = this.f47u;
        eVarArr2[2] = this.v;
        eVarArr2[1] = this.w;
        eVarArr2[3] = this.x;
        int i3 = 0;
        while (true) {
            eVarArr = this.C;
            if (i3 >= eVarArr.length) {
                break;
            }
            e eVar2 = eVarArr[i3];
            eVar2.j = eVar.r(eVar2);
            i3++;
        }
        int i4 = this.x0;
        if (i4 < 0 || i4 >= 4) {
            return;
        }
        e eVar3 = eVarArr[i4];
        int i5 = 0;
        while (true) {
            if (i5 >= this.w0) {
                z = false;
                break;
            }
            f fVar = this.v0[i5];
            if ((this.z0 || fVar.c()) && ((((i = this.x0) == 0 || i == 1) && fVar.s() == f.b.MATCH_CONSTRAINT) || (((i2 = this.x0) == 2 || i2 == 3) && fVar.B() == f.b.MATCH_CONSTRAINT))) {
                z = true;
                break;
            }
            i5++;
        }
        int i6 = this.x0;
        if (i6 == 0 || i6 == 1 ? u().s() == f.b.WRAP_CONTENT : u().B() == f.b.WRAP_CONTENT) {
            z = false;
        }
        for (int i7 = 0; i7 < this.w0; i7++) {
            f fVar2 = this.v0[i7];
            if (this.z0 || fVar2.c()) {
                m.i iVarR = eVar.r(fVar2.C[this.x0]);
                e[] eVarArr3 = fVar2.C;
                int i8 = this.x0;
                eVarArr3[i8].j = iVarR;
                if (i8 == 0 || i8 == 2) {
                    eVar.j(eVar3.j, iVarR, z);
                } else {
                    eVar.h(eVar3.j, iVarR, z);
                }
            }
        }
        int i9 = this.x0;
        if (i9 == 0) {
            eVar.e(this.w.j, this.f47u.j, 0, 6);
            if (z) {
                return;
            }
            eVar.e(this.f47u.j, this.F.w.j, 0, 5);
            return;
        }
        if (i9 == 1) {
            eVar.e(this.f47u.j, this.w.j, 0, 6);
            if (z) {
                return;
            }
            eVar.e(this.f47u.j, this.F.f47u.j, 0, 5);
            return;
        }
        if (i9 == 2) {
            eVar.e(this.x.j, this.v.j, 0, 6);
            if (z) {
                return;
            }
            eVar.e(this.v.j, this.F.x.j, 0, 5);
            return;
        }
        if (i9 == 3) {
            eVar.e(this.v.j, this.x.j, 0, 6);
            if (z) {
                return;
            }
            eVar.e(this.v.j, this.F.v.j, 0, 5);
        }
    }

    @Override // n.f
    public void d(int i) {
        m mVarF;
        m mVarF2;
        f fVar = this.F;
        if (fVar != null && ((g) fVar).Y0(2)) {
            int i2 = this.x0;
            if (i2 == 0) {
                mVarF = this.f47u.f();
            } else if (i2 == 1) {
                mVarF = this.w.f();
            } else if (i2 == 2) {
                mVarF = this.v.f();
            } else if (i2 != 3) {
                return;
            } else {
                mVarF = this.x.f();
            }
            mVarF.p(5);
            int i3 = this.x0;
            if (i3 == 0 || i3 == 1) {
                this.v.f().l(null, 0.0f);
                this.x.f().l(null, 0.0f);
            } else {
                this.f47u.f().l(null, 0.0f);
                this.w.f().l(null, 0.0f);
            }
            this.y0.clear();
            for (int i4 = 0; i4 < this.w0; i4++) {
                f fVar2 = this.v0[i4];
                if (this.z0 || fVar2.c()) {
                    int i5 = this.x0;
                    if (i5 == 0) {
                        mVarF2 = fVar2.f47u.f();
                    } else if (i5 == 1) {
                        mVarF2 = fVar2.w.f();
                    } else if (i5 != 2) {
                        mVarF2 = i5 != 3 ? null : fVar2.x.f();
                    } else {
                        mVarF2 = fVar2.v.f();
                    }
                    if (mVarF2 != null) {
                        this.y0.add(mVarF2);
                        mVarF2.a(mVarF);
                    }
                }
            }
        }
    }

    @Override // n.f
    public void S() {
        super.S();
        this.y0.clear();
    }
}
