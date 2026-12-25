package m;

import me.jessyan.autosize.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b implements e.a {
    public final a d;
    i a = null;
    float b = 0.0f;
    boolean c = false;
    boolean e = false;

    public b k(float f, float f2, float f3, i iVar, i iVar2, i iVar3, i iVar4) {
        this.b = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.d.l(iVar, 1.0f);
            this.d.l(iVar2, -1.0f);
            this.d.l(iVar4, 1.0f);
            this.d.l(iVar3, -1.0f);
        } else if (f == 0.0f) {
            this.d.l(iVar, 1.0f);
            this.d.l(iVar2, -1.0f);
        } else if (f3 == 0.0f) {
            this.d.l(iVar3, 1.0f);
            this.d.l(iVar4, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.d.l(iVar, 1.0f);
            this.d.l(iVar2, -1.0f);
            this.d.l(iVar4, f4);
            this.d.l(iVar3, -f4);
        }
        return this;
    }

    public b m(i iVar, i iVar2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.d.l(iVar, 1.0f);
            this.d.l(iVar2, -1.0f);
        } else {
            this.d.l(iVar, -1.0f);
            this.d.l(iVar2, 1.0f);
        }
        return this;
    }

    public b n(i iVar, i iVar2, i iVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.d.l(iVar, 1.0f);
            this.d.l(iVar2, -1.0f);
            this.d.l(iVar3, -1.0f);
        } else {
            this.d.l(iVar, -1.0f);
            this.d.l(iVar2, 1.0f);
            this.d.l(iVar3, 1.0f);
        }
        return this;
    }

    public b o(i iVar, i iVar2, i iVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.d.l(iVar, 1.0f);
            this.d.l(iVar2, -1.0f);
            this.d.l(iVar3, 1.0f);
        } else {
            this.d.l(iVar, -1.0f);
            this.d.l(iVar2, 1.0f);
            this.d.l(iVar3, -1.0f);
        }
        return this;
    }

    public void w() {
        this.a = null;
        this.d.c();
        this.b = 0.0f;
        this.e = false;
    }

    @Override // m.e.a
    public i a(e eVar, boolean[] zArr) {
        return this.d.g(zArr, null);
    }

    @Override // m.e.a
    public void b(i iVar) {
        int i = iVar.d;
        float f = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
        }
        this.d.l(iVar, f);
    }

    @Override // m.e.a
    public void c(e.a aVar) {
        if (!(aVar instanceof b)) {
            return;
        }
        b bVar = (b) aVar;
        this.a = null;
        this.d.c();
        int i = 0;
        while (true) {
            a aVar2 = bVar.d;
            if (i >= aVar2.a) {
                return;
            }
            this.d.a(aVar2.h(i), bVar.d.i(i), true);
            i++;
        }
    }

    @Override // m.e.a
    public void clear() {
        this.d.c();
        this.a = null;
        this.b = 0.0f;
    }

    public b d(e eVar, int i) {
        this.d.l(eVar.p(i, "ep"), 1.0f);
        this.d.l(eVar.p(i, "em"), -1.0f);
        return this;
    }

    b e(i iVar, int i) {
        this.d.l(iVar, i);
        return this;
    }

    boolean f(e eVar) {
        boolean z;
        i iVarB = this.d.b(eVar);
        if (iVarB == null) {
            z = true;
        } else {
            v(iVarB);
            z = false;
        }
        if (this.d.a == 0) {
            this.e = true;
        }
        return z;
    }

    b g(i iVar, i iVar2, int i, float f, i iVar3, i iVar4, int i2) {
        if (iVar2 == iVar3) {
            this.d.l(iVar, 1.0f);
            this.d.l(iVar4, 1.0f);
            this.d.l(iVar2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.d.l(iVar, 1.0f);
            this.d.l(iVar2, -1.0f);
            this.d.l(iVar3, -1.0f);
            this.d.l(iVar4, 1.0f);
            if (i > 0 || i2 > 0) {
                this.b = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            this.d.l(iVar, -1.0f);
            this.d.l(iVar2, 1.0f);
            this.b = i;
        } else if (f >= 1.0f) {
            this.d.l(iVar3, -1.0f);
            this.d.l(iVar4, 1.0f);
            this.b = i2;
        } else {
            float f2 = 1.0f - f;
            this.d.l(iVar, f2 * 1.0f);
            this.d.l(iVar2, f2 * (-1.0f));
            this.d.l(iVar3, (-1.0f) * f);
            this.d.l(iVar4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                this.b = ((-i) * f2) + (i2 * f);
            }
        }
        return this;
    }

    @Override // m.e.a
    public i getKey() {
        return this.a;
    }

    b h(i iVar, int i) {
        this.a = iVar;
        float f = i;
        iVar.e = f;
        this.b = f;
        this.e = true;
        return this;
    }

    b i(i iVar, i iVar2, i iVar3, float f) {
        this.d.l(iVar, -1.0f);
        this.d.l(iVar2, 1.0f - f);
        this.d.l(iVar3, f);
        return this;
    }

    public b j(i iVar, i iVar2, i iVar3, i iVar4, float f) {
        this.d.l(iVar, -1.0f);
        this.d.l(iVar2, 1.0f);
        this.d.l(iVar3, f);
        this.d.l(iVar4, -f);
        return this;
    }

    public b l(i iVar, int i) {
        if (i < 0) {
            this.b = i * (-1);
            this.d.l(iVar, 1.0f);
        } else {
            this.b = i;
            this.d.l(iVar, -1.0f);
        }
        return this;
    }

    public b p(i iVar, i iVar2, i iVar3, i iVar4, float f) {
        this.d.l(iVar3, 0.5f);
        this.d.l(iVar4, 0.5f);
        this.d.l(iVar, -0.5f);
        this.d.l(iVar2, -0.5f);
        this.b = -f;
        return this;
    }

    void q() {
        float f = this.b;
        if (f < 0.0f) {
            this.b = f * (-1.0f);
            this.d.j();
        }
    }

    boolean r() {
        i iVar = this.a;
        return iVar != null && (iVar.g == i.a.UNRESTRICTED || this.b >= 0.0f);
    }

    boolean s(i iVar) {
        return this.d.d(iVar);
    }

    public boolean t() {
        return this.a == null && this.b == 0.0f && this.d.a == 0;
    }

    i u(i iVar) {
        return this.d.g(null, iVar);
    }

    void v(i iVar) {
        i iVar2 = this.a;
        if (iVar2 != null) {
            this.d.l(iVar2, -1.0f);
            this.a = null;
        }
        float fM = this.d.m(iVar, true) * (-1.0f);
        this.a = iVar;
        if (fM == 1.0f) {
            return;
        }
        this.b /= fM;
        this.d.e(fM);
    }

    String x() {
        boolean z;
        String str = (this.a == null ? BuildConfig.FLAVOR + "0" : BuildConfig.FLAVOR + this.a) + " = ";
        if (this.b != 0.0f) {
            str = str + this.b;
            z = true;
        } else {
            z = false;
        }
        int i = this.d.a;
        for (int i2 = 0; i2 < i; i2++) {
            i iVarH = this.d.h(i2);
            if (iVarH != null) {
                float fI = this.d.i(i2);
                if (fI != 0.0f) {
                    String string = iVarH.toString();
                    if (z) {
                        if (fI > 0.0f) {
                            str = str + " + ";
                        } else {
                            str = str + " - ";
                            fI *= -1.0f;
                        }
                    } else if (fI < 0.0f) {
                        str = str + "- ";
                        fI *= -1.0f;
                    }
                    str = fI == 1.0f ? str + string : str + fI + " " + string;
                    z = true;
                }
            }
        }
        if (z) {
            return str;
        }
        return str + "0.0";
    }

    public b(c cVar) {
        this.d = new a(this, cVar);
    }

    public String toString() {
        return x();
    }
}
