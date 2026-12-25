package n;

import java.util.ArrayList;
import me.jessyan.autosize.BuildConfig;
import org.mozilla.intl.chardet.nsPSMDetector;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f {
    public static float u0 = 0.5f;
    e B;
    protected e[] C;
    protected ArrayList<e> D;
    protected b[] E;
    f F;
    int G;
    int H;
    protected float I;
    protected int J;
    protected int K;
    protected int L;
    int M;
    int N;
    private int O;
    private int P;
    private int Q;
    private int R;
    protected int S;
    protected int T;
    int U;
    protected int V;
    protected int W;
    private int X;
    private int Y;
    float Z;
    float a0;
    private Object b0;
    n c;
    private int c0;
    n d;
    private int d0;
    private String e0;
    private String f0;
    boolean g0;
    boolean h0;
    boolean i0;
    boolean j0;
    boolean k0;
    int l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    int f39m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f40n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    boolean f41n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f42o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    boolean f43o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    float[] f45p0;
    protected f[] q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    protected f[] f46r0;
    f s0;
    f t0;
    public int a = -1;
    public int b = -1;
    int e = 0;
    int f = 0;
    int[] g = new int[2];
    int h = 0;
    int i = 0;
    float j = 1.0f;
    int k = 0;
    int l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f38m = 1.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f44p = -1;
    float q = 1.0f;
    h r = null;
    private int[] s = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    private float t = 0.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    e f47u = new e(this, e.d.LEFT);
    e v = new e(this, e.d.TOP);
    e w = new e(this, e.d.RIGHT);
    e x = new e(this, e.d.BOTTOM);
    e y = new e(this, e.d.BASELINE);
    e z = new e(this, e.d.CENTER_X);
    e A = new e(this, e.d.CENTER_Y);

    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0272 */
    /* JADX WARN: Code duplicated, block: B:156:0x02a3 */
    /* JADX WARN: Code duplicated, block: B:158:0x02ac */
    /* JADX WARN: Code duplicated, block: B:159:0x02ae */
    /* JADX WARN: Code duplicated, block: B:161:0x02b6 */
    /* JADX WARN: Code duplicated, block: B:164:0x02c5 */
    /* JADX WARN: Code duplicated, block: B:166:0x02c9 */
    /* JADX WARN: Code duplicated, block: B:167:0x02cb */
    /* JADX WARN: Code duplicated, block: B:170:0x02d6 */
    /* JADX WARN: Code duplicated, block: B:171:0x02d8 */
    /* JADX WARN: Code duplicated, block: B:175:0x02e6 */
    /* JADX WARN: Code duplicated, block: B:178:0x02ef */
    /* JADX WARN: Code duplicated, block: B:187:? */
    /* JADX WARN: Code duplicated, block: B:89:0x01ab */
    /* JADX WARN: Code duplicated, block: B:95:0x01c0 */
    private void e(m.e eVar, boolean z, m.i iVar, m.i iVar2, b bVar, boolean z2, e eVar2, e eVar3, int i, int i2, int i3, int i4, float f, boolean z3, boolean z4, int i5, int i6, int i7, float f2, boolean z5) {
        boolean z6;
        int iMin;
        int i8;
        int i9;
        int i10;
        int i11;
        m.i iVarR;
        m.i iVarR2;
        boolean z7;
        boolean z8;
        m.i iVar3;
        m.i iVar4;
        boolean z9;
        boolean z10;
        int i12;
        m.i iVar5;
        m.i iVar6;
        m.i iVar7;
        boolean z11;
        boolean z12;
        int i13;
        int i14;
        int i15;
        boolean z13;
        boolean z14;
        int i16;
        m.i iVarR3 = eVar.r(eVar2);
        m.i iVarR4 = eVar.r(eVar3);
        m.i iVarR5 = eVar.r(eVar2.i());
        m.i iVarR6 = eVar.r(eVar3.i());
        if (eVar.g && eVar2.f().b == 1 && eVar3.f().b == 1) {
            m.e.y();
            eVar2.f().g(eVar);
            eVar3.f().g(eVar);
            if (z4 || !z) {
                return;
            }
            eVar.i(iVar2, iVarR4, 0, 6);
            return;
        }
        m.e.y();
        boolean zK = eVar2.k();
        boolean zK2 = eVar3.k();
        boolean zK3 = this.B.k();
        int i17 = zK2 ? (zK ? 1 : 0) + 1 : zK ? 1 : 0;
        if (zK3) {
            i17++;
        }
        int i18 = z3 ? 3 : i5;
        int i19 = a.b[bVar.ordinal()];
        boolean z15 = (i19 == 1 || i19 == 2 || i19 == 3 || i19 != 4 || i18 == 4) ? false : true;
        if (this.d0 == 8) {
            iMin = 0;
            z6 = false;
        } else {
            z6 = z15;
            iMin = i2;
        }
        if (z5) {
            if (!zK && !zK2 && !zK3) {
                eVar.f(iVarR3, i);
            } else if (zK && !zK2) {
                i8 = 6;
                eVar.e(iVarR3, iVarR5, eVar2.d(), 6);
            }
            i8 = 6;
        } else {
            i8 = 6;
        }
        if (z6) {
            i9 = i6;
            i10 = i7;
            if (i9 == -2) {
                i9 = iMin;
            }
            if (i10 == -2) {
                i10 = iMin;
            }
            if (i9 > 0) {
                eVar.i(iVarR4, iVarR3, i9, 6);
                iMin = Math.max(iMin, i9);
            }
            if (i10 > 0) {
                eVar.k(iVarR4, iVarR3, i10, 6);
                iMin = Math.min(iMin, i10);
            }
            if (i18 == 1) {
                if (z) {
                    eVar.e(iVarR4, iVarR3, iMin, 6);
                    z6 = z6;
                } else if (z4) {
                    eVar.e(iVarR4, iVarR3, iMin, 4);
                } else {
                    eVar.e(iVarR4, iVarR3, iMin, 1);
                }
                z7 = z6;
                if (z7 || i17 == 2 || z3) {
                    z8 = z7;
                } else {
                    int iMax = Math.max(i9, iMin);
                    if (i10 > 0) {
                        iMax = Math.min(i10, iMax);
                    }
                    eVar.e(iVarR4, iVarR3, iMax, 6);
                    z8 = false;
                }
            } else {
                if (i18 == 2) {
                    e.d dVarJ = eVar2.j();
                    e.d dVar = e.d.TOP;
                    if (dVarJ != dVar) {
                        e.d dVarJ2 = eVar2.j();
                        i11 = i17 == (true ? 1 : 0) ? 1 : 0;
                        if (dVarJ2 != e.d.BOTTOM) {
                            iVarR = eVar.r(this.F.h(e.d.LEFT));
                            iVarR2 = eVar.r(this.F.h(e.d.RIGHT));
                        }
                        i17 = i11;
                        i18 = i18;
                        iVarR5 = iVarR5;
                        iMin = iMin;
                        i10 = i10;
                        iVarR6 = iVarR6;
                        eVar.d(eVar.s().j(iVarR4, iVarR3, iVarR2, iVarR, f2));
                        z7 = false;
                    } else {
                        i11 = i17 == (true ? 1 : 0) ? 1 : 0;
                    }
                    iVarR = eVar.r(this.F.h(dVar));
                    iVarR2 = eVar.r(this.F.h(e.d.BOTTOM));
                    i17 = i11;
                    i18 = i18;
                    iVarR5 = iVarR5;
                    iMin = iMin;
                    i10 = i10;
                    iVarR6 = iVarR6;
                    eVar.d(eVar.s().j(iVarR4, iVarR3, iVarR2, iVarR, f2));
                    z7 = false;
                }
                if (z7) {
                    z8 = z7;
                } else {
                    z8 = z7;
                }
            }
            z7 = z6;
            if (z7) {
                z8 = z7;
            } else {
                z8 = z7;
            }
        } else {
            if (z2) {
                eVar.e(iVarR4, iVarR3, 0, 3);
                if (i3 > 0) {
                    eVar.i(iVarR4, iVarR3, i3, 6);
                }
                if (i4 < Integer.MAX_VALUE) {
                    eVar.k(iVarR4, iVarR3, i4, 6);
                }
            } else {
                eVar.e(iVarR4, iVarR3, iMin, i8);
            }
            i9 = i6;
            i17 = i17 == (true ? 1 : 0) ? 1 : 0;
            i18 = i18;
            iVarR6 = iVarR6;
            iVarR5 = iVarR5;
            z8 = z6;
            i10 = i7;
        }
        if (!z5 || z4) {
            if (i17 >= 2 || !z) {
                return;
            }
            eVar.i(iVarR3, iVar, 0, 6);
            eVar.i(iVar2, iVarR4, 0, 6);
            return;
        }
        if (zK || zK2 || zK3) {
            if (!zK || zK2) {
                if (zK || !zK2) {
                    if (zK && zK2) {
                        if (z8) {
                            iVar3 = iVarR6;
                            if (z && i3 == 0) {
                                eVar.i(iVarR4, iVarR3, 0, 6);
                            }
                            int i20 = i18;
                            if (i20 == 0) {
                                if (i10 > 0 || i9 > 0) {
                                    z14 = true;
                                    i16 = 4;
                                } else {
                                    z14 = false;
                                    i16 = 6;
                                }
                                iVar4 = iVarR5;
                                eVar.e(iVarR3, iVar4, eVar2.d(), i16);
                                eVar.e(iVarR4, iVar3, -eVar3.d(), i16);
                                z9 = i10 > 0 || i9 > 0;
                                z10 = z14;
                            } else {
                                iVar4 = iVarR5;
                                if (i20 == 1) {
                                    z9 = true;
                                    z10 = true;
                                    i12 = 6;
                                } else if (i20 == 3) {
                                    int i21 = (z3 || this.f44p == -1 || i10 > 0) ? 4 : 6;
                                    eVar.e(iVarR3, iVar4, eVar2.d(), i21);
                                    eVar.e(iVarR4, iVar3, -eVar3.d(), i21);
                                    z9 = true;
                                    z10 = true;
                                } else {
                                    z9 = false;
                                }
                                if (z9) {
                                    iVar6 = iVar3;
                                    iVar5 = iVar4;
                                    iVar7 = iVarR4;
                                    eVar.c(iVarR3, iVar4, eVar2.d(), f, iVar3, iVarR4, eVar3.d(), i12);
                                    z13 = eVar2.d.b instanceof n.b;
                                    boolean z16 = eVar3.d.b instanceof n.b;
                                    if (!z13 && !z16) {
                                        z11 = z;
                                        i13 = 6;
                                        i14 = 5;
                                        z12 = true;
                                    } else if (z13 && z16) {
                                        z12 = z;
                                        i13 = 5;
                                        i14 = 6;
                                        z11 = true;
                                    }
                                    if (z10) {
                                        i13 = 6;
                                        i14 = 6;
                                    }
                                    if ((z8 && z11) || z10) {
                                        eVar.i(iVarR3, iVar5, eVar2.d(), i14);
                                    }
                                    if ((z8 && z12) || z10) {
                                        eVar.k(iVar7, iVar6, -eVar3.d(), i13);
                                    }
                                    i15 = 6;
                                    if (z) {
                                        eVar.i(iVarR3, iVar, 0, 6);
                                    }
                                } else {
                                    iVar5 = iVar4;
                                    iVar6 = iVar3;
                                    iVar7 = iVarR4;
                                }
                                z11 = z;
                                z12 = z11;
                                i13 = 5;
                                i14 = 5;
                                if (z10) {
                                    i13 = 6;
                                    i14 = 6;
                                }
                                if (z8) {
                                    eVar.i(iVarR3, iVar5, eVar2.d(), i14);
                                } else {
                                    eVar.i(iVarR3, iVar5, eVar2.d(), i14);
                                }
                                if (z8) {
                                    eVar.k(iVar7, iVar6, -eVar3.d(), i13);
                                } else {
                                    eVar.k(iVar7, iVar6, -eVar3.d(), i13);
                                }
                                i15 = 6;
                                if (z) {
                                    eVar.i(iVarR3, iVar, 0, 6);
                                }
                            }
                            i12 = 5;
                            if (z9) {
                                iVar6 = iVar3;
                                iVar5 = iVar4;
                                iVar7 = iVarR4;
                                eVar.c(iVarR3, iVar4, eVar2.d(), f, iVar3, iVarR4, eVar3.d(), i12);
                                z13 = eVar2.d.b instanceof n.b;
                                boolean z17 = eVar3.d.b instanceof n.b;
                                if (!z13) {
                                    if (z13) {
                                    }
                                } else if (z13) {
                                }
                                if (z10) {
                                    i13 = 6;
                                    i14 = 6;
                                }
                                if (z8) {
                                    eVar.i(iVarR3, iVar5, eVar2.d(), i14);
                                } else {
                                    eVar.i(iVarR3, iVar5, eVar2.d(), i14);
                                }
                                if (z8) {
                                    eVar.k(iVar7, iVar6, -eVar3.d(), i13);
                                } else {
                                    eVar.k(iVar7, iVar6, -eVar3.d(), i13);
                                }
                                i15 = 6;
                                if (z) {
                                    eVar.i(iVarR3, iVar, 0, 6);
                                }
                            } else {
                                iVar5 = iVar4;
                                iVar6 = iVar3;
                                iVar7 = iVarR4;
                            }
                            z11 = z;
                            z12 = z11;
                            i13 = 5;
                            i14 = 5;
                            if (z10) {
                                i13 = 6;
                                i14 = 6;
                            }
                            if (z8) {
                                eVar.i(iVarR3, iVar5, eVar2.d(), i14);
                            } else {
                                eVar.i(iVarR3, iVar5, eVar2.d(), i14);
                            }
                            if (z8) {
                                eVar.k(iVar7, iVar6, -eVar3.d(), i13);
                            } else {
                                eVar.k(iVar7, iVar6, -eVar3.d(), i13);
                            }
                            i15 = 6;
                            if (z) {
                                eVar.i(iVarR3, iVar, 0, 6);
                            }
                        } else {
                            iVar3 = iVarR6;
                            iVar4 = iVarR5;
                            z9 = true;
                        }
                        z10 = false;
                        i12 = 5;
                        if (z9) {
                            iVar6 = iVar3;
                            iVar5 = iVar4;
                            iVar7 = iVarR4;
                            eVar.c(iVarR3, iVar4, eVar2.d(), f, iVar3, iVarR4, eVar3.d(), i12);
                            z13 = eVar2.d.b instanceof n.b;
                            boolean z18 = eVar3.d.b instanceof n.b;
                            if (!z13) {
                                if (z13) {
                                }
                            } else if (z13) {
                            }
                            if (z10) {
                                i13 = 6;
                                i14 = 6;
                            }
                            if (z8) {
                                eVar.i(iVarR3, iVar5, eVar2.d(), i14);
                            } else {
                                eVar.i(iVarR3, iVar5, eVar2.d(), i14);
                            }
                            if (z8) {
                                eVar.k(iVar7, iVar6, -eVar3.d(), i13);
                            } else {
                                eVar.k(iVar7, iVar6, -eVar3.d(), i13);
                            }
                            i15 = 6;
                            if (z) {
                                eVar.i(iVarR3, iVar, 0, 6);
                            }
                        } else {
                            iVar5 = iVar4;
                            iVar6 = iVar3;
                            iVar7 = iVarR4;
                        }
                        z11 = z;
                        z12 = z11;
                        i13 = 5;
                        i14 = 5;
                        if (z10) {
                            i13 = 6;
                            i14 = 6;
                        }
                        if (z8) {
                            eVar.i(iVarR3, iVar5, eVar2.d(), i14);
                        } else {
                            eVar.i(iVarR3, iVar5, eVar2.d(), i14);
                        }
                        if (z8) {
                            eVar.k(iVar7, iVar6, -eVar3.d(), i13);
                        } else {
                            eVar.k(iVar7, iVar6, -eVar3.d(), i13);
                        }
                        i15 = 6;
                        if (z) {
                            eVar.i(iVarR3, iVar, 0, 6);
                        }
                    }
                    if (z) {
                        eVar.i(iVar2, iVar7, 0, i15);
                    }
                }
                eVar.e(iVarR4, iVarR6, -eVar3.d(), 6);
                if (z) {
                    eVar.i(iVarR3, iVar, 0, 5);
                }
            } else if (z) {
                eVar.i(iVar2, iVarR4, 0, 5);
            }
        } else if (z) {
            eVar.i(iVar2, iVarR4, 0, 5);
        }
        iVar7 = iVarR4;
        i15 = 6;
        if (z) {
            eVar.i(iVar2, iVar7, 0, i15);
        }
    }

    public void H0() {
        for (int i = 0; i < 6; i++) {
            this.C[i].f().q();
        }
    }

    public void S() {
        for (int i = 0; i < 6; i++) {
            this.C[i].f().e();
        }
    }

    public void U() {
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0089 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0089 -> B:41:0x008a). Please report as a decompilation issue!!! */
    public void Y(String str) {
        float fAbs;
        int i = 0;
        if (str == null || str.length() == 0) {
            this.I = 0.0f;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i2 = 0;
        int i3 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!strSubstring.equalsIgnoreCase("W")) {
                i2 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            }
            i3 = i2;
            i2 = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        try {
            if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                String strSubstring2 = str.substring(i2);
                if (strSubstring2.length() > 0) {
                    fAbs = Float.parseFloat(strSubstring2);
                } else {
                    fAbs = 0.0f;
                }
            } else {
                String strSubstring3 = str.substring(i2, iIndexOf2);
                String strSubstring4 = str.substring(iIndexOf2 + 1);
                if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                    fAbs = 0.0f;
                } else {
                    float f = Float.parseFloat(strSubstring3);
                    float f2 = Float.parseFloat(strSubstring4);
                    if (f <= 0.0f || f2 <= 0.0f) {
                        fAbs = 0.0f;
                    } else {
                        fAbs = i3 == 1 ? Math.abs(f2 / f) : Math.abs(f / f2);
                    }
                }
            }
        } catch (NumberFormatException unused) {
        }
        i = (fAbs > i ? 1 : (fAbs == i ? 0 : -1));
        if (i > 0) {
            this.I = fAbs;
            this.J = i3;
        }
    }

    public void Z(int i, int i2, int i3) {
        if (i3 == 0) {
            f0(i, i2);
        } else if (i3 == 1) {
            t0(i, i2);
        }
        this.j0 = true;
    }

    public void a0(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        this.K = i;
        this.L = i2;
        if (this.d0 == 8) {
            this.G = 0;
            this.H = 0;
            return;
        }
        b[] bVarArr = this.E;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i7 < (i6 = this.G)) {
            i7 = i6;
        }
        if (bVarArr[1] == bVar2 && i8 < (i5 = this.H)) {
            i8 = i5;
        }
        this.G = i7;
        this.H = i8;
        int i9 = this.W;
        if (i8 < i9) {
            this.H = i9;
        }
        int i10 = this.V;
        if (i7 < i10) {
            this.G = i10;
        }
        this.j0 = true;
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[b.values().length];
            b = iArr;
            try {
                iArr[b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[e.d.values().length];
            a = iArr2;
            try {
                iArr2[e.d.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[e.d.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[e.d.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[e.d.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[e.d.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[e.d.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[e.d.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[e.d.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[e.d.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    private boolean K(int i) {
        e eVar;
        e eVar2;
        int i2 = i * 2;
        e[] eVarArr = this.C;
        e eVar3 = eVarArr[i2];
        e eVar4 = eVar3.d;
        return (eVar4 == null || eVar4.d == eVar3 || (eVar2 = (eVar = eVarArr[i2 + 1]).d) == null || eVar2.d != eVar) ? false : true;
    }

    private void a() {
        this.D.add(this.f47u);
        this.D.add(this.v);
        this.D.add(this.w);
        this.D.add(this.x);
        this.D.add(this.z);
        this.D.add(this.A);
        this.D.add(this.B);
        this.D.add(this.y);
    }

    protected int A() {
        return this.L + this.T;
    }

    public void A0(int i) {
        this.Y = i;
    }

    public b B() {
        return this.E[1];
    }

    public void B0(int i) {
        this.X = i;
    }

    public int C() {
        return this.d0;
    }

    public void C0(int i) {
        this.K = i;
    }

    public int D() {
        if (this.d0 == 8) {
            return 0;
        }
        return this.G;
    }

    public void D0(int i) {
        this.L = i;
    }

    public int E() {
        return this.Y;
    }

    public void E0(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.f44p == -1) {
            if (z3 && !z4) {
                this.f44p = 0;
            } else if (!z3 && z4) {
                this.f44p = 1;
                if (this.J == -1) {
                    this.q = 1.0f / this.q;
                }
            }
        }
        if (this.f44p == 0 && (!this.v.k() || !this.x.k())) {
            this.f44p = 1;
        } else if (this.f44p == 1 && (!this.f47u.k() || !this.w.k())) {
            this.f44p = 0;
        }
        if (this.f44p == -1 && (!this.v.k() || !this.x.k() || !this.f47u.k() || !this.w.k())) {
            if (this.v.k() && this.x.k()) {
                this.f44p = 0;
            } else if (this.f47u.k() && this.w.k()) {
                this.q = 1.0f / this.q;
                this.f44p = 1;
            }
        }
        if (this.f44p == -1) {
            if (z && !z2) {
                this.f44p = 0;
            } else if (!z && z2) {
                this.q = 1.0f / this.q;
                this.f44p = 1;
            }
        }
        if (this.f44p == -1) {
            int i = this.h;
            if (i > 0 && this.k == 0) {
                this.f44p = 0;
            } else if (i == 0 && this.k > 0) {
                this.q = 1.0f / this.q;
                this.f44p = 1;
            }
        }
        if (this.f44p == -1 && z && z2) {
            this.q = 1.0f / this.q;
            this.f44p = 1;
        }
    }

    public int F() {
        return this.X;
    }

    public void F0() {
        int i = this.K;
        int i2 = this.L;
        int i3 = this.G + i;
        int i4 = this.H + i2;
        this.O = i;
        this.P = i2;
        this.Q = i3 - i;
        this.R = i4 - i2;
    }

    public int G() {
        return this.K;
    }

    public void G0(m.e eVar) {
        int iZ = eVar.z(this.f47u);
        int iZ2 = eVar.z(this.v);
        int iZ3 = eVar.z(this.w);
        int iZ4 = eVar.z(this.x);
        int i = iZ4 - iZ2;
        if (iZ3 - iZ < 0 || i < 0 || iZ == Integer.MIN_VALUE || iZ == Integer.MAX_VALUE || iZ2 == Integer.MIN_VALUE || iZ2 == Integer.MAX_VALUE || iZ3 == Integer.MIN_VALUE || iZ3 == Integer.MAX_VALUE || iZ4 == Integer.MIN_VALUE || iZ4 == Integer.MAX_VALUE) {
            iZ = 0;
            iZ4 = 0;
            iZ2 = 0;
            iZ3 = 0;
        }
        a0(iZ, iZ2, iZ3, iZ4);
    }

    public int H() {
        return this.L;
    }

    public boolean I() {
        return this.U > 0;
    }

    public boolean L() {
        return this.f47u.f().b == 1 && this.w.f().b == 1 && this.v.f().b == 1 && this.x.f().b == 1;
    }

    public boolean M() {
        e eVar = this.f47u;
        e eVar2 = eVar.d;
        if (eVar2 != null && eVar2.d == eVar) {
            return true;
        }
        e eVar3 = this.w;
        e eVar4 = eVar3.d;
        return eVar4 != null && eVar4.d == eVar3;
    }

    public boolean N() {
        e eVar = this.v;
        e eVar2 = eVar.d;
        if (eVar2 != null && eVar2.d == eVar) {
            return true;
        }
        e eVar3 = this.x;
        e eVar4 = eVar3.d;
        return eVar4 != null && eVar4.d == eVar3;
    }

    public boolean O() {
        return this.f == 0 && this.I == 0.0f && this.k == 0 && this.l == 0 && this.E[1] == b.MATCH_CONSTRAINT;
    }

    public boolean P() {
        return this.e == 0 && this.I == 0.0f && this.h == 0 && this.i == 0 && this.E[0] == b.MATCH_CONSTRAINT;
    }

    public void Q() {
        this.f47u.m();
        this.v.m();
        this.w.m();
        this.x.m();
        this.y.m();
        this.z.m();
        this.A.m();
        this.B.m();
        this.F = null;
        this.t = 0.0f;
        this.G = 0;
        this.H = 0;
        this.I = 0.0f;
        this.J = -1;
        this.K = 0;
        this.L = 0;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        float f = u0;
        this.Z = f;
        this.a0 = f;
        b[] bVarArr = this.E;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.b0 = null;
        this.c0 = 0;
        this.d0 = 0;
        this.f0 = null;
        this.g0 = false;
        this.h0 = false;
        this.l0 = 0;
        this.f39m0 = 0;
        this.f41n0 = false;
        this.f43o0 = false;
        float[] fArr = this.f45p0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.a = -1;
        this.b = -1;
        int[] iArr = this.s;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.e = 0;
        this.f = 0;
        this.j = 1.0f;
        this.f38m = 1.0f;
        this.i = Integer.MAX_VALUE;
        this.l = Integer.MAX_VALUE;
        this.h = 0;
        this.k = 0;
        this.f44p = -1;
        this.q = 1.0f;
        n nVar = this.c;
        if (nVar != null) {
            nVar.e();
        }
        n nVar2 = this.d;
        if (nVar2 != null) {
            nVar2.e();
        }
        this.r = null;
        this.i0 = false;
        this.j0 = false;
        this.k0 = false;
    }

    public void T(m.c cVar) {
        this.f47u.n(cVar);
        this.v.n(cVar);
        this.w.n(cVar);
        this.x.n(cVar);
        this.y.n(cVar);
        this.B.n(cVar);
        this.z.n(cVar);
        this.A.n(cVar);
    }

    public void V(int i) {
        this.U = i;
    }

    public void W(Object obj) {
        this.b0 = obj;
    }

    public void X(String str) {
        this.e0 = str;
    }

    /* JADX WARN: Code duplicated, block: B:149:0x027d */
    /* JADX WARN: Code duplicated, block: B:150:0x0286 */
    /* JADX WARN: Code duplicated, block: B:153:0x028c */
    /* JADX WARN: Code duplicated, block: B:154:0x0294 */
    /* JADX WARN: Code duplicated, block: B:157:0x02cb */
    /* JADX WARN: Code duplicated, block: B:159:0x02d3 */
    /* JADX WARN: Code duplicated, block: B:160:0x02e3 */
    /* JADX WARN: Code duplicated, block: B:161:0x02f4 */
    /* JADX WARN: Code duplicated, block: B:164:0x02fe */
    /* JADX WARN: Code duplicated, block: B:166:? */
    public void b(m.e eVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int i2;
        boolean z5;
        m.e eVar2;
        boolean z6;
        m.i iVar;
        f fVar;
        m.i iVarR;
        f fVar2;
        m.i iVarR2;
        m.i iVar2;
        f fVar3;
        int i3;
        m.e eVar3;
        m.i iVarR3;
        int i4;
        boolean zM;
        boolean zN;
        m.i iVarR4 = eVar.r(this.f47u);
        m.i iVarR5 = eVar.r(this.w);
        m.i iVarR6 = eVar.r(this.v);
        m.i iVarR7 = eVar.r(this.x);
        m.i iVarR8 = eVar.r(this.y);
        f fVar4 = this.F;
        if (fVar4 != null) {
            boolean z7 = fVar4 != null && fVar4.E[0] == b.WRAP_CONTENT;
            boolean z8 = fVar4 != null && fVar4.E[1] == b.WRAP_CONTENT;
            if (K(0)) {
                ((g) this.F).N0(this, 0);
                zM = true;
            } else {
                zM = M();
            }
            if (K(1)) {
                ((g) this.F).N0(this, 1);
                zN = true;
            } else {
                zN = N();
            }
            if (z7 && this.d0 != 8 && this.f47u.d == null && this.w.d == null) {
                eVar.i(eVar.r(this.F.w), iVarR5, 0, 1);
            }
            if (z8 && this.d0 != 8 && this.v.d == null && this.x.d == null && this.y == null) {
                eVar.i(eVar.r(this.F.x), iVarR7, 0, 1);
            }
            z2 = z8;
            z = z7;
            z3 = zM;
            z4 = zN;
        } else {
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        int i5 = this.G;
        int i6 = this.V;
        if (i5 >= i6) {
            i6 = i5;
        }
        int i7 = this.H;
        int i8 = this.W;
        if (i7 >= i8) {
            i8 = i7;
        }
        b[] bVarArr = this.E;
        b bVar = bVarArr[0];
        b bVar2 = b.MATCH_CONSTRAINT;
        boolean z9 = bVar != bVar2;
        b bVar3 = bVarArr[1];
        boolean z10 = bVar3 != bVar2;
        int i9 = this.J;
        this.f44p = i9;
        float f = this.I;
        this.q = f;
        int i10 = i6;
        int i11 = this.e;
        int i12 = i8;
        int i13 = this.f;
        if (f <= 0.0f || this.d0 == 8) {
            i11 = i11;
            i13 = i13;
            i = i10;
            i2 = i12;
            z5 = false;
        } else {
            if (bVar == bVar2 && i11 == 0) {
                i11 = 3;
            }
            if (bVar3 == bVar2 && i13 == 0) {
                i13 = 3;
            }
            if (bVar == bVar2 && bVar3 == bVar2 && i11 == 3 && i13 == 3) {
                E0(z, z2, z9, z10);
            } else if (bVar == bVar2 && i11 == 3) {
                this.f44p = 0;
                i = (int) (f * i7);
                if (bVar3 != bVar2) {
                    i13 = i13;
                    i2 = i12;
                    z5 = false;
                    i11 = 4;
                } else {
                    i2 = i12;
                    z5 = true;
                }
            } else if (bVar3 == bVar2 && i13 == 3) {
                this.f44p = 1;
                if (i9 == -1) {
                    this.q = 1.0f / f;
                }
                i2 = (int) (this.q * i5);
                i11 = i11;
                if (bVar != bVar2) {
                    i = i10;
                    z5 = false;
                    i13 = 4;
                } else {
                    i13 = i13;
                    i = i10;
                    z5 = true;
                }
            }
            i = i10;
            i2 = i12;
            z5 = true;
        }
        int[] iArr = this.g;
        iArr[0] = i11;
        iArr[1] = i13;
        boolean z11 = z5 && ((i4 = this.f44p) == 0 || i4 == -1);
        b bVar4 = this.E[0];
        b bVar5 = b.WRAP_CONTENT;
        boolean z12 = bVar4 == bVar5 && (this instanceof g);
        boolean z13 = !this.B.k();
        if (this.a != 2) {
            f fVar5 = this.F;
            if (fVar5 != null) {
                eVar3 = eVar;
                iVarR3 = eVar3.r(fVar5.w);
            } else {
                eVar3 = eVar;
                iVarR3 = null;
            }
            f fVar6 = this.F;
            e(eVar, z, fVar6 != null ? eVar3.r(fVar6.f47u) : null, iVarR3, this.E[0], z12, this.f47u, this.w, this.K, i, this.V, this.s[0], this.Z, z11, z3, i11, this.h, this.i, this.j, z13);
        }
        if (this.b == 2) {
            return;
        }
        boolean z14 = this.E[1] == bVar5 && (this instanceof g);
        boolean z15 = z5 && ((i3 = this.f44p) == 1 || i3 == -1);
        if (this.U > 0) {
            if (this.y.f().b == 1) {
                eVar2 = eVar;
                this.y.f().g(eVar2);
            } else {
                eVar2 = eVar;
                iVar = iVarR6;
                eVar2.e(iVarR8, iVar, j(), 6);
                e eVar4 = this.y.d;
                if (eVar4 != null) {
                    eVar2.e(iVarR8, eVar2.r(eVar4), 0, 6);
                    z6 = false;
                } else {
                    z6 = z13;
                }
            }
            fVar = this.F;
            if (fVar != null) {
                iVarR = eVar2.r(fVar.x);
            } else {
                iVarR = null;
            }
            fVar2 = this.F;
            if (fVar2 != null) {
                iVarR2 = eVar2.r(fVar2.v);
            } else {
                iVarR2 = null;
            }
            iVar2 = iVar;
            e(eVar, z2, iVarR2, iVarR, this.E[1], z14, this.v, this.x, this.L, i2, this.W, this.s[1], this.a0, z15, z4, i13, this.k, this.l, this.f38m, z6);
            if (z5) {
                fVar3 = this;
                if (fVar3.f44p == 1) {
                    eVar.l(iVarR7, iVar2, iVarR5, iVarR4, fVar3.q, 6);
                } else {
                    eVar.l(iVarR5, iVarR4, iVarR7, iVar2, fVar3.q, 6);
                }
            } else {
                fVar3 = this;
            }
            if (fVar3.B.k()) {
                eVar.b(fVar3, fVar3.B.i().e(), (float) Math.toRadians(fVar3.t + 90.0f), fVar3.B.d());
            }
        }
        eVar2 = eVar;
        iVar = iVarR6;
        z6 = z13;
        fVar = this.F;
        if (fVar != null) {
            iVarR = eVar2.r(fVar.x);
        } else {
            iVarR = null;
        }
        fVar2 = this.F;
        if (fVar2 != null) {
            iVarR2 = eVar2.r(fVar2.v);
        } else {
            iVarR2 = null;
        }
        iVar2 = iVar;
        e(eVar, z2, iVarR2, iVarR, this.E[1], z14, this.v, this.x, this.L, i2, this.W, this.s[1], this.a0, z15, z4, i13, this.k, this.l, this.f38m, z6);
        if (z5) {
            fVar3 = this;
            if (fVar3.f44p == 1) {
                eVar.l(iVarR7, iVar2, iVarR5, iVarR4, fVar3.q, 6);
            } else {
                eVar.l(iVarR5, iVarR4, iVarR7, iVar2, fVar3.q, 6);
            }
        } else {
            fVar3 = this;
        }
        if (fVar3.B.k()) {
            eVar.b(fVar3, fVar3.B.i().e(), (float) Math.toRadians(fVar3.t + 90.0f), fVar3.B.d());
        }
    }

    public void b0(int i) {
        this.H = i;
        int i2 = this.W;
        if (i < i2) {
            this.H = i2;
        }
    }

    public boolean c() {
        return this.d0 != 8;
    }

    public void c0(boolean z) {
        this.f42o = z;
    }

    public void d0(float f) {
        this.Z = f;
    }

    public void e0(int i) {
        this.l0 = i;
    }

    public void f(f fVar, float f, int i) {
        e.d dVar = e.d.CENTER;
        J(dVar, fVar, dVar, i, 0);
        this.t = f;
    }

    public void f0(int i, int i2) {
        this.K = i;
        int i3 = i2 - i;
        this.G = i3;
        int i4 = this.V;
        if (i3 < i4) {
            this.G = i4;
        }
    }

    public void g(m.e eVar) {
        eVar.r(this.f47u);
        eVar.r(this.v);
        eVar.r(this.w);
        eVar.r(this.x);
        if (this.U > 0) {
            eVar.r(this.y);
        }
    }

    public void g0(b bVar) {
        this.E[0] = bVar;
        if (bVar == b.WRAP_CONTENT) {
            y0(this.X);
        }
    }

    public e h(e.d dVar) {
        switch (a.a[dVar.ordinal()]) {
            case nsPSMDetector.JAPANESE /* 1 */:
                return this.f47u;
            case nsPSMDetector.CHINESE /* 2 */:
                return this.v;
            case nsPSMDetector.SIMPLIFIED_CHINESE /* 3 */:
                return this.w;
            case 4:
                return this.x;
            case 5:
                return this.y;
            case nsPSMDetector.NO_OF_LANGUAGES /* 6 */:
                return this.B;
            case 7:
                return this.z;
            case 8:
                return this.A;
            case 9:
                return null;
            default:
                throw new AssertionError(dVar.name());
        }
    }

    public void h0(int i, int i2, int i3, float f) {
        this.e = i;
        this.h = i2;
        this.i = i3;
        this.j = f;
        if (f >= 1.0f || i != 0) {
            return;
        }
        this.e = 2;
    }

    public ArrayList<e> i() {
        return this.D;
    }

    public void i0(float f) {
        this.f45p0[0] = f;
    }

    public int j() {
        return this.U;
    }

    public void j0(int i) {
        this.s[1] = i;
    }

    public float k(int i) {
        if (i == 0) {
            return this.Z;
        }
        if (i == 1) {
            return this.a0;
        }
        return -1.0f;
    }

    public void k0(int i) {
        this.s[0] = i;
    }

    public void l0(int i) {
        if (i < 0) {
            this.W = 0;
        } else {
            this.W = i;
        }
    }

    public Object m() {
        return this.b0;
    }

    public void m0(int i) {
        if (i < 0) {
            this.V = 0;
        } else {
            this.V = i;
        }
    }

    public String n() {
        return this.e0;
    }

    public void n0(int i, int i2) {
        this.S = i;
        this.T = i2;
    }

    public b o(int i) {
        if (i == 0) {
            return s();
        }
        if (i == 1) {
            return B();
        }
        return null;
    }

    public void o0(int i, int i2) {
        this.K = i;
        this.L = i2;
    }

    public int p() {
        return this.O + this.S;
    }

    public void p0(f fVar) {
        this.F = fVar;
    }

    public int q() {
        return this.P + this.T;
    }

    void q0(int i, int i2) {
        if (i2 == 0) {
            this.M = i;
        } else if (i2 == 1) {
            this.N = i;
        }
    }

    public int r() {
        if (this.d0 == 8) {
            return 0;
        }
        return this.H;
    }

    public void r0(float f) {
        this.a0 = f;
    }

    public b s() {
        return this.E[0];
    }

    public void s0(int i) {
        this.f39m0 = i;
    }

    public int t(int i) {
        if (i == 0) {
            return D();
        }
        if (i == 1) {
            return r();
        }
        return 0;
    }

    public void t0(int i, int i2) {
        this.L = i;
        int i3 = i2 - i;
        this.H = i3;
        int i4 = this.W;
        if (i3 < i4) {
            this.H = i4;
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = this.f0;
        String str3 = BuildConfig.FLAVOR;
        if (str2 != null) {
            str = "type: " + this.f0 + " ";
        } else {
            str = BuildConfig.FLAVOR;
        }
        sb.append(str);
        if (this.e0 != null) {
            str3 = "id: " + this.e0 + " ";
        }
        sb.append(str3);
        sb.append("(");
        sb.append(this.K);
        sb.append(", ");
        sb.append(this.L);
        sb.append(") - (");
        sb.append(this.G);
        sb.append(" x ");
        sb.append(this.H);
        sb.append(") wrap: (");
        sb.append(this.X);
        sb.append(" x ");
        sb.append(this.Y);
        sb.append(")");
        return sb.toString();
    }

    public f u() {
        return this.F;
    }

    public void u0(b bVar) {
        this.E[1] = bVar;
        if (bVar == b.WRAP_CONTENT) {
            b0(this.Y);
        }
    }

    int v(int i) {
        if (i == 0) {
            return this.M;
        }
        if (i == 1) {
            return this.N;
        }
        return 0;
    }

    public void v0(int i, int i2, int i3, float f) {
        this.f = i;
        this.k = i2;
        this.l = i3;
        this.f38m = f;
        if (f >= 1.0f || i != 0) {
            return;
        }
        this.f = 2;
    }

    public n w() {
        if (this.d == null) {
            this.d = new n();
        }
        return this.d;
    }

    public void w0(float f) {
        this.f45p0[1] = f;
    }

    public n x() {
        if (this.c == null) {
            this.c = new n();
        }
        return this.c;
    }

    public void x0(int i) {
        this.d0 = i;
    }

    public void y0(int i) {
        this.G = i;
        int i2 = this.V;
        if (i < i2) {
            this.G = i2;
        }
    }

    protected int z() {
        return this.K + this.S;
    }

    public void z0(boolean z) {
        this.f40n = z;
    }

    public f() {
        e eVar = new e(this, e.d.CENTER);
        this.B = eVar;
        this.C = new e[]{this.f47u, this.w, this.v, this.x, this.y, eVar};
        this.D = new ArrayList<>();
        b bVar = b.FIXED;
        this.E = new b[]{bVar, bVar};
        this.F = null;
        this.G = 0;
        this.H = 0;
        this.I = 0.0f;
        this.J = -1;
        this.K = 0;
        this.L = 0;
        this.M = 0;
        this.N = 0;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        float f = u0;
        this.Z = f;
        this.a0 = f;
        this.c0 = 0;
        this.d0 = 0;
        this.e0 = null;
        this.f0 = null;
        this.i0 = false;
        this.j0 = false;
        this.k0 = false;
        this.l0 = 0;
        this.f39m0 = 0;
        this.f45p0 = new float[]{-1.0f, -1.0f};
        this.q0 = new f[]{null, null};
        this.f46r0 = new f[]{null, null};
        this.s0 = null;
        this.t0 = null;
        a();
    }

    public void J(e.d dVar, f fVar, e.d dVar2, int i, int i2) {
        h(dVar).a(fVar.h(dVar2), i, i2, e.c.STRONG, 0, true);
    }

    public void R() {
        f fVarU = u();
        if (fVarU != null && (fVarU instanceof g) && ((g) u()).T0()) {
            return;
        }
        int size = this.D.size();
        for (int i = 0; i < size; i++) {
            this.D.get(i).m();
        }
    }

    public void d(int i) {
        k.a(i, this);
    }

    public int l() {
        return H() + this.H;
    }

    public int y() {
        return G() + this.G;
    }
}
