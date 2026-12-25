package n;

import org.mozilla.intl.chardet.nsPSMDetector;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e {
    final f b;
    final d c;
    e d;
    m.i j;
    private m a = new m(this);
    public int e = 0;
    int f = -1;
    private c g = c.NONE;
    private b h = b.RELAXED;
    private int i = 0;

    public enum b {
        RELAXED,
        STRICT
    }

    public enum c {
        NONE,
        STRONG,
        WEAK
    }

    public enum d {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public boolean a(e eVar, int i, int i2, c cVar, int i3, boolean z) {
        if (eVar == null) {
            this.d = null;
            this.e = 0;
            this.f = -1;
            this.g = c.NONE;
            this.i = 2;
            return true;
        }
        if (!z && !l(eVar)) {
            return false;
        }
        this.d = eVar;
        if (i > 0) {
            this.e = i;
        } else {
            this.e = 0;
        }
        this.f = i2;
        this.g = cVar;
        this.i = i3;
        return true;
    }

    public boolean b(e eVar, int i, c cVar, int i2) {
        return a(eVar, i, -1, cVar, i2, false);
    }

    public boolean l(e eVar) {
        if (eVar == null) {
            return false;
        }
        d dVarJ = eVar.j();
        d dVar = this.c;
        if (dVarJ == dVar) {
            return dVar != d.BASELINE || (eVar.e().I() && e().I());
        }
        switch (a.a[dVar.ordinal()]) {
            case nsPSMDetector.JAPANESE /* 1 */:
                return (dVarJ == d.BASELINE || dVarJ == d.CENTER_X || dVarJ == d.CENTER_Y) ? false : true;
            case nsPSMDetector.CHINESE /* 2 */:
            case nsPSMDetector.SIMPLIFIED_CHINESE /* 3 */:
                boolean z = dVarJ == d.LEFT || dVarJ == d.RIGHT;
                if (eVar.e() instanceof i) {
                    return z || dVarJ == d.CENTER_X;
                }
                return z;
            case 4:
            case 5:
                boolean z2 = dVarJ == d.TOP || dVarJ == d.BOTTOM;
                if (eVar.e() instanceof i) {
                    return z2 || dVarJ == d.CENTER_Y;
                }
                return z2;
            case nsPSMDetector.NO_OF_LANGUAGES /* 6 */:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.c.name());
        }
    }

    public void m() {
        this.d = null;
        this.e = 0;
        this.f = -1;
        this.g = c.STRONG;
        this.i = 0;
        this.h = b.RELAXED;
        this.a.e();
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            a = iArr;
            try {
                iArr[d.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[d.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[d.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[d.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[d.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[d.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[d.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[d.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[d.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public int c() {
        return this.i;
    }

    public int d() {
        e eVar;
        if (this.b.C() == 8) {
            return 0;
        }
        return (this.f <= -1 || (eVar = this.d) == null || eVar.b.C() != 8) ? this.e : this.f;
    }

    public f e() {
        return this.b;
    }

    public m f() {
        return this.a;
    }

    public m.i g() {
        return this.j;
    }

    public c h() {
        return this.g;
    }

    public e i() {
        return this.d;
    }

    public d j() {
        return this.c;
    }

    public boolean k() {
        return this.d != null;
    }

    public void n(m.c cVar) {
        m.i iVar = this.j;
        if (iVar == null) {
            this.j = new m.i(m.i.a.UNRESTRICTED, null);
        } else {
            iVar.d();
        }
    }

    public String toString() {
        return this.b.n() + ":" + this.c.toString();
    }

    public e(f fVar, d dVar) {
        this.b = fVar;
        this.c = dVar;
    }
}
