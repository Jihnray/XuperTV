package o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class a {
    private final float a;
    private final float b;
    private final float c;
    private final float d;
    private final float e;
    private final float f;
    private final float g;
    private final float h;
    private final float i;

    private static a b(float f, float f2, float f3) {
        float f4 = 100.0f;
        float f5 = 1000.0f;
        a aVar = null;
        float f6 = 1000.0f;
        float f7 = 0.0f;
        while (Math.abs(f7 - f4) > 0.01f) {
            float f8 = ((f4 - f7) / 2.0f) + f7;
            int iP = e(f8, f2, f).p();
            float fB = b.b(iP);
            float fAbs = Math.abs(f3 - fB);
            if (fAbs < 0.2f) {
                a aVarC = c(iP);
                float fA = aVarC.a(e(aVarC.k(), aVarC.i(), f));
                if (fA <= 1.0f) {
                    aVar = aVarC;
                    f5 = fAbs;
                    f6 = fA;
                }
            }
            if (f5 == 0.0f && f6 == 0.0f) {
                break;
            }
            if (fB < f3) {
                f7 = f8;
            } else {
                f4 = f8;
            }
        }
        return aVar;
    }

    private static a f(float f, float f2, float f3, l lVar) {
        float fB = 4.0f / lVar.b();
        double d = f;
        Double.isNaN(d);
        double d2 = d / 100.0d;
        float fSqrt = fB * ((float) Math.sqrt(d2)) * (lVar.a() + 4.0f) * lVar.d();
        float fD = f2 * lVar.d();
        float fSqrt2 = ((float) Math.sqrt(((f2 / ((float) Math.sqrt(d2))) * lVar.b()) / (lVar.a() + 4.0f))) * 50.0f;
        float f4 = (1.7f * f) / ((0.007f * f) + 1.0f);
        double d3 = fD;
        Double.isNaN(d3);
        float fLog = ((float) Math.log((d3 * 0.0228d) + 1.0d)) * 43.85965f;
        double d4 = (3.1415927f * f3) / 180.0f;
        return new a(f3, f2, f, fSqrt, fD, fSqrt2, f4, fLog * ((float) Math.cos(d4)), fLog * ((float) Math.sin(d4)));
    }

    static int n(float f, float f2, float f3, l lVar) {
        if (f2 < 1.0d || Math.round(f3) <= 0.0d || Math.round(f3) >= 100.0d) {
            return b.a(f3);
        }
        float fMin = f < 0.0f ? 0.0f : Math.min(360.0f, f);
        float f4 = f2;
        a aVar = null;
        float f5 = 0.0f;
        boolean z = true;
        while (Math.abs(f5 - f2) >= 0.4f) {
            a aVarB = b(fMin, f4, f3);
            if (!z) {
                if (aVarB == null) {
                    f2 = f4;
                } else {
                    f5 = f4;
                    aVar = aVarB;
                }
                f4 = ((f2 - f5) / 2.0f) + f5;
            } else {
                if (aVarB != null) {
                    return aVarB.o(lVar);
                }
                f4 = ((f2 - f5) / 2.0f) + f5;
                z = false;
            }
        }
        return aVar == null ? b.a(f3) : aVar.o(lVar);
    }

    static a c(int i) {
        return d(i, l.k);
    }

    private static a e(float f, float f2, float f3) {
        return f(f, f2, f3, l.k);
    }

    static int m(float f, float f2, float f3) {
        return n(f, f2, f3, l.k);
    }

    float g() {
        return this.h;
    }

    float h() {
        return this.i;
    }

    float i() {
        return this.b;
    }

    float j() {
        return this.a;
    }

    float k() {
        return this.c;
    }

    float l() {
        return this.g;
    }

    int p() {
        return o(l.k);
    }

    a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = f8;
        this.i = f9;
    }

    static a d(int i, l lVar) {
        float f;
        float[] fArrF = b.f(i);
        float[][] fArr = b.a;
        float f2 = fArrF[0];
        float[] fArr2 = fArr[0];
        float f3 = fArr2[0] * f2;
        float f4 = fArrF[1];
        float f5 = f3 + (fArr2[1] * f4);
        float f6 = fArrF[2];
        float f7 = f5 + (fArr2[2] * f6);
        float[] fArr3 = fArr[1];
        float f8 = (fArr3[0] * f2) + (fArr3[1] * f4) + (fArr3[2] * f6);
        float[] fArr4 = fArr[2];
        float f9 = (f2 * fArr4[0]) + (f4 * fArr4[1]) + (f6 * fArr4[2]);
        float f10 = lVar.i()[0] * f7;
        float f11 = lVar.i()[1] * f8;
        float f12 = lVar.i()[2] * f9;
        double dC = lVar.c() * Math.abs(f10);
        Double.isNaN(dC);
        float fPow = (float) Math.pow(dC / 100.0d, 0.42d);
        double dC2 = lVar.c() * Math.abs(f11);
        Double.isNaN(dC2);
        float fPow2 = (float) Math.pow(dC2 / 100.0d, 0.42d);
        double dC3 = lVar.c() * Math.abs(f12);
        Double.isNaN(dC3);
        float fPow3 = (float) Math.pow(dC3 / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f10) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f11) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f12) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum;
        Double.isNaN(d);
        double d2 = fSignum2;
        Double.isNaN(d2);
        double d3 = fSignum3;
        Double.isNaN(d3);
        float f13 = ((float) (((d * 11.0d) + (d2 * (-12.0d))) + d3)) / 11.0f;
        double d4 = fSignum + fSignum2;
        Double.isNaN(d3);
        Double.isNaN(d4);
        float f14 = ((float) (d4 - (d3 * 2.0d))) / 9.0f;
        float f15 = fSignum2 * 20.0f;
        float f16 = (((fSignum * 20.0f) + f15) + (21.0f * fSignum3)) / 20.0f;
        float f17 = (((fSignum * 40.0f) + f15) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f14, f13)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f18 = fAtan2;
        float f19 = (3.1415927f * f18) / 180.0f;
        float fPow4 = ((float) Math.pow((f17 * lVar.f()) / lVar.a(), lVar.b() * lVar.j())) * 100.0f;
        float fD = lVar.d() * (4.0f / lVar.b()) * ((float) Math.sqrt(fPow4 / 100.0f)) * (lVar.a() + 4.0f);
        if (f18 < 20.14d) {
            f = 360.0f + f18;
        } else {
            f = f18;
        }
        double d5 = f;
        Double.isNaN(d5);
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, lVar.e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((d5 * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * lVar.g()) * lVar.h()) * ((float) Math.sqrt((f13 * f13) + (f14 * f14)))) / (f16 + 0.305f), 0.9d));
        double d6 = fPow4;
        Double.isNaN(d6);
        float fSqrt = fPow5 * ((float) Math.sqrt(d6 / 100.0d));
        float fD2 = fSqrt * lVar.d();
        float fSqrt2 = ((float) Math.sqrt((fPow5 * lVar.b()) / (lVar.a() + 4.0f))) * 50.0f;
        float f20 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * fD2) + 1.0f)) * 43.85965f;
        double d7 = f19;
        return new a(f18, fSqrt, fPow4, fD, fD2, fSqrt2, f20, fLog * ((float) Math.cos(d7)), fLog * ((float) Math.sin(d7)));
    }

    float a(a aVar) {
        float fL = l() - aVar.l();
        float fG = g() - aVar.g();
        float fH = h() - aVar.h();
        return (float) (Math.pow(Math.sqrt((fL * fL) + (fG * fG) + (fH * fH)), 0.63d) * 1.41d);
    }

    int o(l lVar) {
        float fSqrt;
        if (i() != 0.0d && k() != 0.0d) {
            float fI = i();
            double dK = k();
            Double.isNaN(dK);
            fSqrt = fI / ((float) Math.sqrt(dK / 100.0d));
        } else {
            fSqrt = 0.0f;
        }
        double d = fSqrt;
        double dPow = Math.pow(1.64d - Math.pow(0.29d, lVar.e()), 0.73d);
        Double.isNaN(d);
        float fPow = (float) Math.pow(d / dPow, 1.1111111111111112d);
        double dJ = (j() * 3.1415927f) / 180.0f;
        Double.isNaN(dJ);
        float fCos = ((float) (Math.cos(2.0d + dJ) + 3.8d)) * 0.25f;
        float fA = lVar.a();
        double dK2 = k();
        Double.isNaN(dK2);
        double dB = lVar.b();
        Double.isNaN(dB);
        double d2 = 1.0d / dB;
        double dJ2 = lVar.j();
        Double.isNaN(dJ2);
        float fPow2 = fA * ((float) Math.pow(dK2 / 100.0d, d2 / dJ2));
        float fG = fCos * 3846.1538f * lVar.g() * lVar.h();
        float f = fPow2 / lVar.f();
        float fSin = (float) Math.sin(dJ);
        float fCos2 = (float) Math.cos(dJ);
        float f2 = (((0.305f + f) * 23.0f) * fPow) / (((fG * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f3 = fCos2 * f2;
        float f4 = f2 * fSin;
        float f5 = f * 460.0f;
        float f6 = (((451.0f * f3) + f5) + (288.0f * f4)) / 1403.0f;
        float f7 = ((f5 - (891.0f * f3)) - (261.0f * f4)) / 1403.0f;
        float f8 = ((f5 - (f3 * 220.0f)) - (f4 * 6300.0f)) / 1403.0f;
        double dAbs = Math.abs(f6);
        Double.isNaN(dAbs);
        double dAbs2 = Math.abs(f6);
        Double.isNaN(dAbs2);
        float fSignum = Math.signum(f6) * (100.0f / lVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (dAbs * 27.13d) / (400.0d - dAbs2)), 2.380952380952381d));
        double dAbs3 = Math.abs(f7);
        Double.isNaN(dAbs3);
        double dAbs4 = Math.abs(f7);
        Double.isNaN(dAbs4);
        float fSignum2 = Math.signum(f7) * (100.0f / lVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (dAbs3 * 27.13d) / (400.0d - dAbs4)), 2.380952380952381d));
        double dAbs5 = Math.abs(f8);
        Double.isNaN(dAbs5);
        double dAbs6 = Math.abs(f8);
        Double.isNaN(dAbs6);
        float fSignum3 = Math.signum(f8) * (100.0f / lVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (dAbs5 * 27.13d) / (400.0d - dAbs6)), 2.380952380952381d));
        float f9 = fSignum / lVar.i()[0];
        float f10 = fSignum2 / lVar.i()[1];
        float f11 = fSignum3 / lVar.i()[2];
        float[][] fArr = b.b;
        float[] fArr2 = fArr[0];
        float f12 = (fArr2[0] * f9) + (fArr2[1] * f10) + (fArr2[2] * f11);
        float[] fArr3 = fArr[1];
        float f13 = (fArr3[0] * f9) + (fArr3[1] * f10) + (fArr3[2] * f11);
        float[] fArr4 = fArr[2];
        return p.a.a(f12, f13, (f9 * fArr4[0]) + (f10 * fArr4[1]) + (f11 * fArr4[2]));
    }
}
