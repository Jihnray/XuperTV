package n;

import java.util.ArrayList;
import org.mozilla.intl.chardet.nsPSMDetector;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i extends f {
    protected float v0 = -1.0f;
    protected int w0 = -1;
    protected int x0 = -1;
    private e y0 = this.v;
    private int z0 = 0;
    private boolean A0 = false;
    private int B0 = 0;
    private l C0 = new l();
    private int D0 = 8;

    public void J0(int i) {
        if (i > -1) {
            this.v0 = -1.0f;
            this.w0 = i;
            this.x0 = -1;
        }
    }

    public void K0(int i) {
        if (i > -1) {
            this.v0 = -1.0f;
            this.w0 = -1;
            this.x0 = i;
        }
    }

    @Override // n.f
    public boolean c() {
        return true;
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e.d.values().length];
            a = iArr;
            try {
                iArr[e.d.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[e.d.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[e.d.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[e.d.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[e.d.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[e.d.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[e.d.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[e.d.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[e.d.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public int I0() {
        return this.z0;
    }

    public void L0(float f) {
        if (f > -1.0f) {
            this.v0 = f;
            this.w0 = -1;
            this.x0 = -1;
        }
    }

    public void M0(int i) {
        if (this.z0 == i) {
            return;
        }
        this.z0 = i;
        this.D.clear();
        if (this.z0 == 1) {
            this.y0 = this.f47u;
        } else {
            this.y0 = this.v;
        }
        this.D.add(this.y0);
        int length = this.C.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.C[i2] = this.y0;
        }
    }

    @Override // n.f
    public e h(e.d dVar) {
        switch (a.a[dVar.ordinal()]) {
            case nsPSMDetector.JAPANESE /* 1 */:
            case nsPSMDetector.CHINESE /* 2 */:
                if (this.z0 == 1) {
                    return this.y0;
                }
                break;
            case nsPSMDetector.SIMPLIFIED_CHINESE /* 3 */:
            case 4:
                if (this.z0 == 0) {
                    return this.y0;
                }
                break;
            case 5:
            case nsPSMDetector.NO_OF_LANGUAGES /* 6 */:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(dVar.name());
    }

    @Override // n.f
    public ArrayList<e> i() {
        return this.D;
    }

    public i() {
        this.D.clear();
        this.D.add(this.y0);
        int length = this.C.length;
        for (int i = 0; i < length; i++) {
            this.C[i] = this.y0;
        }
    }

    @Override // n.f
    public void G0(m.e eVar) {
        if (u() == null) {
            return;
        }
        int iZ = eVar.z(this.y0);
        if (this.z0 == 1) {
            C0(iZ);
            D0(0);
            b0(u().r());
            y0(0);
            return;
        }
        C0(0);
        D0(iZ);
        y0(u().D());
        b0(0);
    }

    @Override // n.f
    public void b(m.e eVar) {
        boolean z;
        g gVar = (g) u();
        if (gVar == null) {
            return;
        }
        e eVarH = gVar.h(e.d.LEFT);
        e eVarH2 = gVar.h(e.d.RIGHT);
        f fVar = this.F;
        boolean z2 = true;
        if (fVar != null && fVar.E[0] == f.b.WRAP_CONTENT) {
            z = true;
        } else {
            z = false;
        }
        if (this.z0 == 0) {
            eVarH = gVar.h(e.d.TOP);
            eVarH2 = gVar.h(e.d.BOTTOM);
            f fVar2 = this.F;
            if (fVar2 == null || fVar2.E[1] != f.b.WRAP_CONTENT) {
                z2 = false;
            }
            z = z2;
        }
        if (this.w0 != -1) {
            m.i iVarR = eVar.r(this.y0);
            eVar.e(iVarR, eVar.r(eVarH), this.w0, 6);
            if (z) {
                eVar.i(eVar.r(eVarH2), iVarR, 0, 5);
                return;
            }
            return;
        }
        if (this.x0 != -1) {
            m.i iVarR2 = eVar.r(this.y0);
            m.i iVarR3 = eVar.r(eVarH2);
            eVar.e(iVarR2, iVarR3, -this.x0, 6);
            if (z) {
                eVar.i(iVarR2, eVar.r(eVarH), 0, 5);
                eVar.i(iVarR3, iVarR2, 0, 5);
                return;
            }
            return;
        }
        if (this.v0 != -1.0f) {
            eVar.d(m.e.t(eVar, eVar.r(this.y0), eVar.r(eVarH), eVar.r(eVarH2), this.v0, this.A0));
        }
    }

    @Override // n.f
    public void d(int i) {
        f fVarU = u();
        if (fVarU == null) {
            return;
        }
        if (I0() == 1) {
            this.v.f().h(1, fVarU.v.f(), 0);
            this.x.f().h(1, fVarU.v.f(), 0);
            if (this.w0 != -1) {
                this.f47u.f().h(1, fVarU.f47u.f(), this.w0);
                this.w.f().h(1, fVarU.f47u.f(), this.w0);
                return;
            } else if (this.x0 != -1) {
                this.f47u.f().h(1, fVarU.w.f(), -this.x0);
                this.w.f().h(1, fVarU.w.f(), -this.x0);
                return;
            } else {
                if (this.v0 != -1.0f && fVarU.s() == f.b.FIXED) {
                    int i2 = (int) (fVarU.G * this.v0);
                    this.f47u.f().h(1, fVarU.f47u.f(), i2);
                    this.w.f().h(1, fVarU.f47u.f(), i2);
                    return;
                }
                return;
            }
        }
        this.f47u.f().h(1, fVarU.f47u.f(), 0);
        this.w.f().h(1, fVarU.f47u.f(), 0);
        if (this.w0 != -1) {
            this.v.f().h(1, fVarU.v.f(), this.w0);
            this.x.f().h(1, fVarU.v.f(), this.w0);
        } else if (this.x0 != -1) {
            this.v.f().h(1, fVarU.x.f(), -this.x0);
            this.x.f().h(1, fVarU.x.f(), -this.x0);
        } else if (this.v0 != -1.0f && fVarU.B() == f.b.FIXED) {
            int i3 = (int) (fVarU.H * this.v0);
            this.v.f().h(1, fVarU.v.f(), i3);
            this.x.f().h(1, fVarU.v.f(), i3);
        }
    }
}
