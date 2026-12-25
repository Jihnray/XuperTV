package com.open.leanback.widget;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class m extends l {
    private int R(boolean z) {
        boolean z2 = false;
        if (z) {
            for (int i = this.g; i >= this.f; i--) {
                int i2 = q(i).a;
                if (i2 == 0) {
                    z2 = true;
                } else if (z2 && i2 == this.e - 1) {
                    return i;
                }
            }
            return -1;
        }
        for (int i3 = this.f; i3 <= this.g; i3++) {
            int i4 = q(i3).a;
            if (i4 == this.e - 1) {
                z2 = true;
            } else if (z2 && i4 == 0) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.open.leanback.widget.l
    protected boolean J(int i, boolean z) {
        int i2;
        int i3;
        boolean z2;
        int iT;
        int i4;
        int i5;
        int count = this.b.getCount();
        int i6 = this.g;
        if (i6 < 0) {
            int i7 = this.i;
            i2 = i7 != -1 ? i7 : 0;
            i3 = (this.j.h() > 0 ? q(M()).a + 1 : i2) % this.e;
            z2 = false;
            iT = 0;
        } else {
            if (i6 < M()) {
                return false;
            }
            int i8 = this.g;
            i2 = i8 + 1;
            i3 = q(i8).a;
            int iR = R(true);
            if (iR < 0) {
                iT = Integer.MIN_VALUE;
                for (int i9 = 0; i9 < this.e; i9++) {
                    iT = this.c ? T(i9) : S(i9);
                    if (iT != Integer.MIN_VALUE) {
                        break;
                    }
                }
            } else {
                iT = this.c ? k(false, iR, null) : i(true, iR, null);
            }
            if (!this.c ? S(i3) >= iT : T(i3) <= iT) {
                i3++;
                if (i3 == this.e) {
                    iT = this.c ? l(false, null) : j(true, null);
                    i3 = 0;
                }
            }
            z2 = true;
        }
        boolean z3 = false;
        while (true) {
            if (i3 < this.e) {
                if (i2 == count || (!z && d(i))) {
                    break;
                }
                int iT2 = this.c ? T(i3) : S(i3);
                if (iT2 != Integer.MAX_VALUE && iT2 != Integer.MIN_VALUE) {
                    if (this.c) {
                        i5 = this.d;
                        i4 = -i5;
                    } else {
                        i4 = this.d;
                    }
                    iT2 += i4;
                } else if (i3 == 0) {
                    iT2 = this.c ? T(this.e - 1) : S(this.e - 1);
                    if (iT2 != Integer.MAX_VALUE && iT2 != Integer.MIN_VALUE) {
                        if (this.c) {
                            i5 = this.d;
                            i4 = -i5;
                        } else {
                            i4 = this.d;
                        }
                        iT2 += i4;
                    }
                } else {
                    iT2 = this.c ? S(i3 - 1) : T(i3 - 1);
                }
                int i10 = i2 + 1;
                int I = I(i2, i3, iT2);
                if (z2) {
                    while (true) {
                        if (!this.c) {
                            if (iT2 + I >= iT) {
                                break;
                            }
                            if (i10 != count) {
                            }
                            return true;
                        }
                        if (iT2 - I <= iT) {
                            break;
                        }
                        if (i10 != count || (!z && d(i))) {
                            return true;
                        }
                        iT2 += this.c ? (-I) - this.d : I + this.d;
                        int i11 = i10 + 1;
                        int I2 = I(i10, i3, iT2);
                        i10 = i11;
                        I = I2;
                    }
                    i2 = i10;
                } else {
                    iT = this.c ? T(i3) : S(i3);
                    i2 = i10;
                    z2 = true;
                }
                i3++;
                z3 = true;
            } else {
                if (z) {
                    return z3;
                }
                iT = this.c ? l(false, null) : j(true, null);
                i3 = 0;
            }
        }
        return z3;
    }

    @Override // com.open.leanback.widget.l
    protected boolean Q(int i, boolean z) {
        int i2;
        int i3;
        boolean z2;
        int iS;
        int i4;
        int i5;
        int i6 = this.f;
        if (i6 < 0) {
            int i7 = this.i;
            i2 = i7 != -1 ? i7 : 0;
            i3 = (this.j.h() >= 0 ? (q(L()).a + this.e) - 1 : i2) % this.e;
            z2 = false;
            iS = 0;
        } else {
            if (i6 > L()) {
                return false;
            }
            int i8 = this.f;
            i2 = i8 - 1;
            i3 = q(i8).a;
            int iR = R(false);
            if (iR < 0) {
                i3--;
                iS = Integer.MAX_VALUE;
                for (int i9 = this.e - 1; i9 >= 0; i9--) {
                    iS = this.c ? S(i9) : T(i9);
                    if (iS != Integer.MAX_VALUE) {
                        break;
                    }
                }
            } else {
                iS = this.c ? i(true, iR, null) : k(false, iR, null);
            }
            if (!this.c ? T(i3) <= iS : S(i3) >= iS) {
                i3--;
                if (i3 < 0) {
                    i3 = this.e - 1;
                    iS = this.c ? j(true, null) : l(false, null);
                }
            }
            z2 = true;
        }
        boolean z3 = false;
        while (true) {
            if (i3 >= 0) {
                if (i2 < 0 || (!z && e(i))) {
                    break;
                }
                int iS2 = this.c ? S(i3) : T(i3);
                if (iS2 != Integer.MAX_VALUE && iS2 != Integer.MIN_VALUE) {
                    if (this.c) {
                        i5 = this.d;
                    } else {
                        i4 = this.d;
                        i5 = -i4;
                    }
                    iS2 += i5;
                } else if (i3 == this.e - 1) {
                    iS2 = this.c ? S(0) : T(0);
                    if (iS2 != Integer.MAX_VALUE && iS2 != Integer.MIN_VALUE) {
                        if (this.c) {
                            i5 = this.d;
                        } else {
                            i4 = this.d;
                            i5 = -i4;
                        }
                        iS2 += i5;
                    }
                } else {
                    iS2 = this.c ? T(i3 + 1) : S(i3 + 1);
                }
                int i10 = i2 - 1;
                int iP = P(i2, i3, iS2);
                if (z2) {
                    while (true) {
                        if (!this.c) {
                            if (iS2 - iP <= iS) {
                                break;
                            }
                            if (i10 >= 0) {
                            }
                            return true;
                        }
                        if (iS2 + iP >= iS) {
                            break;
                        }
                        if (i10 >= 0 || (!z && e(i))) {
                            return true;
                        }
                        iS2 += this.c ? iP + this.d : (-iP) - this.d;
                        int i11 = i10 - 1;
                        int iP2 = P(i10, i3, iS2);
                        i10 = i11;
                        iP = iP2;
                    }
                    i2 = i10;
                } else {
                    iS = this.c ? S(i3) : T(i3);
                    i2 = i10;
                    z2 = true;
                }
                i3--;
                z3 = true;
            } else {
                if (z) {
                    return z3;
                }
                iS = this.c ? j(true, null) : l(false, null);
                i3 = this.e - 1;
            }
        }
        return z3;
    }

    int S(int i) {
        int i2;
        l.a aVarQ;
        int i3 = this.f;
        if (i3 < 0) {
            return Integer.MIN_VALUE;
        }
        if (this.c) {
            int iC = this.b.c(i3);
            if (q(this.f).a == i) {
                return iC;
            }
            int i4 = this.f;
            do {
                i4++;
                if (i4 <= M()) {
                    aVarQ = q(i4);
                    iC += aVarQ.b;
                }
            } while (aVarQ.a != i);
            return iC;
        }
        int iC2 = this.b.c(this.g);
        l.a aVarQ2 = q(this.g);
        if (aVarQ2.a == i) {
            i2 = aVarQ2.c;
        } else {
            int i5 = this.g;
            do {
                i5--;
                if (i5 >= L()) {
                    iC2 -= aVarQ2.b;
                    aVarQ2 = q(i5);
                }
            } while (aVarQ2.a != i);
            i2 = aVarQ2.c;
        }
        return iC2 + i2;
        return Integer.MIN_VALUE;
    }

    int T(int i) {
        l.a aVarQ;
        int i2;
        int i3 = this.f;
        if (i3 < 0) {
            return Integer.MAX_VALUE;
        }
        if (!this.c) {
            int iC = this.b.c(i3);
            if (q(this.f).a == i) {
                return iC;
            }
            int i4 = this.f;
            do {
                i4++;
                if (i4 <= M()) {
                    aVarQ = q(i4);
                    iC += aVarQ.b;
                }
            } while (aVarQ.a != i);
            return iC;
        }
        int iC2 = this.b.c(this.g);
        l.a aVarQ2 = q(this.g);
        if (aVarQ2.a == i) {
            i2 = aVarQ2.c;
        } else {
            int i5 = this.g;
            do {
                i5--;
                if (i5 >= L()) {
                    iC2 -= aVarQ2.b;
                    aVarQ2 = q(i5);
                }
            } while (aVarQ2.a != i);
            i2 = aVarQ2.c;
        }
        return iC2 - i2;
        return Integer.MAX_VALUE;
    }

    @Override // com.open.leanback.widget.d
    public int i(boolean z, int i, int[] iArr) {
        int i2;
        int iC = this.b.c(i);
        l.a aVarQ = q(i);
        int i3 = aVarQ.a;
        if (this.c) {
            i2 = i3;
            int i4 = i2;
            int i5 = 1;
            int i6 = iC;
            for (int i7 = i + 1; i5 < this.e && i7 <= this.g; i7++) {
                l.a aVarQ2 = q(i7);
                i6 += aVarQ2.b;
                int i8 = aVarQ2.a;
                if (i8 != i4) {
                    i5++;
                    if (!z ? i6 >= iC : i6 <= iC) {
                        i4 = i8;
                    } else {
                        iC = i6;
                        i = i7;
                        i2 = i8;
                        i4 = i2;
                    }
                }
            }
        } else {
            int i9 = 1;
            int i10 = i3;
            l.a aVarQ3 = aVarQ;
            int i11 = iC;
            iC = this.b.b(i) + iC;
            i2 = i10;
            for (int i12 = i - 1; i9 < this.e && i12 >= this.f; i12--) {
                i11 -= aVarQ3.b;
                aVarQ3 = q(i12);
                int i13 = aVarQ3.a;
                if (i13 != i10) {
                    i9++;
                    int iB = this.b.b(i12) + i11;
                    if (!z ? iB >= iC : iB <= iC) {
                        i10 = i13;
                    } else {
                        iC = iB;
                        i = i12;
                        i2 = i13;
                        i10 = i2;
                    }
                }
            }
        }
        if (iArr != null) {
            iArr[0] = i2;
            iArr[1] = i;
        }
        return iC;
    }

    @Override // com.open.leanback.widget.d
    public int k(boolean z, int i, int[] iArr) {
        int iB;
        int iC = this.b.c(i);
        l.a aVarQ = q(i);
        int i2 = aVarQ.a;
        if (this.c) {
            int i3 = 1;
            iB = iC - this.b.b(i);
            int i4 = i2;
            for (int i5 = i - 1; i3 < this.e && i5 >= this.f; i5--) {
                iC -= aVarQ.b;
                aVarQ = q(i5);
                int i6 = aVarQ.a;
                if (i6 != i4) {
                    i3++;
                    int iB2 = iC - this.b.b(i5);
                    if (!z ? iB2 >= iB : iB2 <= iB) {
                        i4 = i6;
                    } else {
                        iB = iB2;
                        i = i5;
                        i2 = i6;
                        i4 = i2;
                    }
                }
            }
        } else {
            int i7 = i2;
            int i8 = i7;
            int i9 = 1;
            int i10 = iC;
            for (int i11 = i + 1; i9 < this.e && i11 <= this.g; i11++) {
                l.a aVarQ2 = q(i11);
                i10 += aVarQ2.b;
                int i12 = aVarQ2.a;
                if (i12 != i8) {
                    i9++;
                    if (!z ? i10 >= iC : i10 <= iC) {
                        i8 = i12;
                    } else {
                        iC = i10;
                        i = i11;
                        i7 = i12;
                        i8 = i7;
                    }
                }
            }
            iB = iC;
            i2 = i7;
        }
        if (iArr != null) {
            iArr[0] = i2;
            iArr[1] = i;
        }
        return iB;
    }

    m() {
    }
}
