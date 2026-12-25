package n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class k {
    static boolean[] a = new boolean[3];

    /* JADX WARN: Code duplicated, block: B:12:0x002c */
    /* JADX WARN: Code duplicated, block: B:13:0x002e */
    /* JADX WARN: Code duplicated, block: B:72:0x00ee */
    static boolean b(g gVar, m.e eVar, int i, int i2, d dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        m mVar;
        float fD;
        float f;
        f fVar;
        boolean z4;
        f fVar2 = dVar.a;
        f fVar3 = dVar.c;
        f fVar4 = dVar.b;
        f fVar5 = dVar.d;
        f fVar6 = dVar.e;
        float f2 = dVar.k;
        f.b bVar = gVar.E[i];
        f.b bVar2 = f.b.FIXED;
        if (i == 0) {
            int i3 = fVar6.l0;
            z = i3 == 0;
            z2 = i3 == 1;
            if (i3 == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            int i4 = fVar6.f39m0;
            z = i4 == 0;
            z2 = i4 == 1;
            if (i4 == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        f fVar7 = fVar2;
        int i5 = 0;
        boolean z5 = false;
        int i6 = 0;
        float fD2 = 0.0f;
        float fD3 = 0.0f;
        while (!z5) {
            if (fVar7.C() != 8) {
                i6++;
                fD2 += i == 0 ? fVar7.D() : fVar7.r();
                if (fVar7 != fVar4) {
                    fD2 += fVar7.C[i2].d();
                }
                if (fVar7 != fVar5) {
                    fD2 += fVar7.C[i2 + 1].d();
                }
                fD3 = fD3 + fVar7.C[i2].d() + fVar7.C[i2 + 1].d();
            }
            e eVar2 = fVar7.C[i2];
            if (fVar7.C() != 8 && fVar7.E[i] == f.b.MATCH_CONSTRAINT) {
                i5++;
                if (i != 0) {
                    z4 = false;
                    if (fVar7.f != 0) {
                        return false;
                    }
                    if (fVar7.k != 0 || fVar7.l != 0) {
                    }
                    return z4;
                }
                if (fVar7.e != 0) {
                    return false;
                }
                z4 = false;
                if (fVar7.h != 0 || fVar7.i != 0) {
                    return false;
                }
                if (fVar7.I != 0.0f) {
                    return z4;
                }
            }
            e eVar3 = fVar7.C[i2 + 1].d;
            if (eVar3 != null) {
                f fVar8 = eVar3.b;
                e eVar4 = fVar8.C[i2].d;
                if (eVar4 == null || eVar4.b != fVar7) {
                    fVar = null;
                } else {
                    fVar = fVar8;
                }
            } else {
                fVar = null;
            }
            if (fVar != null) {
                fVar7 = fVar;
            } else {
                z5 = true;
            }
        }
        m mVarF = fVar2.C[i2].f();
        int i7 = i2 + 1;
        m mVarF2 = fVar3.C[i7].f();
        m mVar2 = mVarF.e;
        if (mVar2 == null || (mVar = mVarF2.e) == null || mVar2.b != 1 || mVar.b != 1) {
            return false;
        }
        if (i5 > 0 && i5 != i6) {
            return false;
        }
        if (z3 || z || z2) {
            fD = fVar4 != null ? fVar4.C[i2].d() : 0.0f;
            if (fVar5 != null) {
                fD += fVar5.C[i7].d();
            }
        } else {
            fD = 0.0f;
        }
        float f3 = mVarF.e.h;
        float f4 = mVarF2.e.h;
        float f5 = (f3 < f4 ? f4 - f3 : f3 - f4) - fD2;
        if (i5 > 0 && i5 == i6) {
            if (fVar7.u() != null && fVar7.u().E[i] == f.b.WRAP_CONTENT) {
                return false;
            }
            float f6 = (f5 + fD2) - fD3;
            float fD4 = f3;
            f fVar9 = fVar2;
            while (fVar9 != null) {
                int i8 = m.e.r;
                f fVar10 = fVar9.f46r0[i];
                if (fVar10 != null || fVar9 == fVar3) {
                    float f7 = f6 / i5;
                    if (f2 > 0.0f) {
                        float f8 = fVar9.f45p0[i];
                        if (f8 == -1.0f) {
                            f = 0.0f;
                        } else {
                            f7 = (f8 * f6) / f2;
                            f = f7;
                        }
                    } else {
                        f = f7;
                    }
                    if (fVar9.C() == 8) {
                        f = 0.0f;
                    }
                    float fD5 = fD4 + fVar9.C[i2].d();
                    fVar9.C[i2].f().l(mVarF.g, fD5);
                    float f9 = fD5 + f;
                    fVar9.C[i7].f().l(mVarF.g, f9);
                    fVar9.C[i2].f().g(eVar);
                    fVar9.C[i7].f().g(eVar);
                    fD4 = f9 + fVar9.C[i7].d();
                }
                fVar9 = fVar10;
            }
            return true;
        }
        if (f5 < 0.0f) {
            z3 = true;
            z = false;
            z2 = false;
        }
        if (z3) {
            f fVar11 = fVar2;
            float fK = f3 + ((f5 - fD) * fVar11.k(i));
            while (true) {
                f fVar12 = fVar11;
                if (fVar12 == null) {
                    return true;
                }
                int i9 = m.e.r;
                fVar11 = fVar12.f46r0[i];
                if (fVar11 != null || fVar12 == fVar3) {
                    int iD = i == 0 ? fVar12.D() : fVar12.r();
                    float fD6 = fK + fVar12.C[i2].d();
                    fVar12.C[i2].f().l(mVarF.g, fD6);
                    float f10 = fD6 + iD;
                    fVar12.C[i7].f().l(mVarF.g, f10);
                    fVar12.C[i2].f().g(eVar);
                    fVar12.C[i7].f().g(eVar);
                    fK = f10 + fVar12.C[i7].d();
                }
            }
        } else {
            f fVar13 = fVar2;
            if (!z && !z2) {
                return true;
            }
            if (z || z2) {
                f5 -= fD;
            }
            float f11 = f5 / (i6 + 1);
            if (z2) {
                f11 = f5 / (i6 > 1 ? i6 - 1 : 2.0f);
            }
            float fD7 = fVar13.C() != 8 ? f3 + f11 : f3;
            if (z2 && i6 > 1) {
                fD7 = fVar4.C[i2].d() + f3;
            }
            if (z && fVar4 != null) {
                fD7 += fVar4.C[i2].d();
            }
            while (true) {
                f fVar14 = fVar13;
                if (fVar14 == null) {
                    return true;
                }
                int i10 = m.e.r;
                fVar13 = fVar14.f46r0[i];
                if (fVar13 != null || fVar14 == fVar3) {
                    float fD8 = i == 0 ? fVar14.D() : fVar14.r();
                    if (fVar14 != fVar4) {
                        fD7 += fVar14.C[i2].d();
                    }
                    fVar14.C[i2].f().l(mVarF.g, fD7);
                    fVar14.C[i7].f().l(mVarF.g, fD7 + fD8);
                    fVar14.C[i2].f().g(eVar);
                    fVar14.C[i7].f().g(eVar);
                    fD7 += fD8 + fVar14.C[i7].d();
                    if (fVar13 != null) {
                        if (fVar13.C() != 8) {
                            fD7 += f11;
                        }
                    }
                }
            }
        }
    }

    static void a(int i, f fVar) {
        fVar.H0();
        m mVarF = fVar.f47u.f();
        m mVarF2 = fVar.v.f();
        m mVarF3 = fVar.w.f();
        m mVarF4 = fVar.x.f();
        boolean z = (i & 8) == 8;
        f.b bVar = fVar.E[0];
        f.b bVar2 = f.b.MATCH_CONSTRAINT;
        boolean z2 = bVar == bVar2 && d(fVar, 0);
        if (mVarF.i != 4 && mVarF3.i != 4) {
            if (fVar.E[0] == f.b.FIXED || (z2 && fVar.C() == 8)) {
                e eVar = fVar.f47u.d;
                if (eVar == null && fVar.w.d == null) {
                    mVarF.p(1);
                    mVarF3.p(1);
                    if (z) {
                        mVarF3.j(mVarF, 1, fVar.x());
                    } else {
                        mVarF3.i(mVarF, fVar.D());
                    }
                } else if (eVar != null && fVar.w.d == null) {
                    mVarF.p(1);
                    mVarF3.p(1);
                    if (z) {
                        mVarF3.j(mVarF, 1, fVar.x());
                    } else {
                        mVarF3.i(mVarF, fVar.D());
                    }
                } else if (eVar == null && fVar.w.d != null) {
                    mVarF.p(1);
                    mVarF3.p(1);
                    mVarF.i(mVarF3, -fVar.D());
                    if (z) {
                        mVarF.j(mVarF3, -1, fVar.x());
                    } else {
                        mVarF.i(mVarF3, -fVar.D());
                    }
                } else if (eVar != null && fVar.w.d != null) {
                    mVarF.p(2);
                    mVarF3.p(2);
                    if (z) {
                        fVar.x().a(mVarF);
                        fVar.x().a(mVarF3);
                        mVarF.o(mVarF3, -1, fVar.x());
                        mVarF3.o(mVarF, 1, fVar.x());
                    } else {
                        mVarF.n(mVarF3, -fVar.D());
                        mVarF3.n(mVarF, fVar.D());
                    }
                }
            } else if (z2) {
                int iD = fVar.D();
                mVarF.p(1);
                mVarF3.p(1);
                e eVar2 = fVar.f47u.d;
                if (eVar2 == null && fVar.w.d == null) {
                    if (z) {
                        mVarF3.j(mVarF, 1, fVar.x());
                    } else {
                        mVarF3.i(mVarF, iD);
                    }
                } else if (eVar2 == null || fVar.w.d != null) {
                    if (eVar2 != null || fVar.w.d == null) {
                        if (eVar2 != null && fVar.w.d != null) {
                            if (z) {
                                fVar.x().a(mVarF);
                                fVar.x().a(mVarF3);
                            }
                            if (fVar.I == 0.0f) {
                                mVarF.p(3);
                                mVarF3.p(3);
                                mVarF.n(mVarF3, 0.0f);
                                mVarF3.n(mVarF, 0.0f);
                            } else {
                                mVarF.p(2);
                                mVarF3.p(2);
                                mVarF.n(mVarF3, -iD);
                                mVarF3.n(mVarF, iD);
                                fVar.y0(iD);
                            }
                        }
                    } else if (z) {
                        mVarF.j(mVarF3, -1, fVar.x());
                    } else {
                        mVarF.i(mVarF3, -iD);
                    }
                } else if (z) {
                    mVarF3.j(mVarF, 1, fVar.x());
                } else {
                    mVarF3.i(mVarF, iD);
                }
            }
        }
        boolean z3 = fVar.E[1] == bVar2 && d(fVar, 1);
        if (mVarF2.i == 4 || mVarF4.i == 4) {
            return;
        }
        if (fVar.E[1] != f.b.FIXED && (!z3 || fVar.C() != 8)) {
            if (z3) {
                int iR = fVar.r();
                mVarF2.p(1);
                mVarF4.p(1);
                e eVar3 = fVar.v.d;
                if (eVar3 == null && fVar.x.d == null) {
                    if (z) {
                        mVarF4.j(mVarF2, 1, fVar.w());
                        return;
                    } else {
                        mVarF4.i(mVarF2, iR);
                        return;
                    }
                }
                if (eVar3 != null && fVar.x.d == null) {
                    if (z) {
                        mVarF4.j(mVarF2, 1, fVar.w());
                        return;
                    } else {
                        mVarF4.i(mVarF2, iR);
                        return;
                    }
                }
                if (eVar3 == null && fVar.x.d != null) {
                    if (z) {
                        mVarF2.j(mVarF4, -1, fVar.w());
                        return;
                    } else {
                        mVarF2.i(mVarF4, -iR);
                        return;
                    }
                }
                if (eVar3 == null || fVar.x.d == null) {
                    return;
                }
                if (z) {
                    fVar.w().a(mVarF2);
                    fVar.x().a(mVarF4);
                }
                if (fVar.I == 0.0f) {
                    mVarF2.p(3);
                    mVarF4.p(3);
                    mVarF2.n(mVarF4, 0.0f);
                    mVarF4.n(mVarF2, 0.0f);
                    return;
                }
                mVarF2.p(2);
                mVarF4.p(2);
                mVarF2.n(mVarF4, -iR);
                mVarF4.n(mVarF2, iR);
                fVar.b0(iR);
                if (fVar.U > 0) {
                    fVar.y.f().h(1, mVarF2, fVar.U);
                    return;
                }
                return;
            }
            return;
        }
        e eVar4 = fVar.v.d;
        if (eVar4 == null && fVar.x.d == null) {
            mVarF2.p(1);
            mVarF4.p(1);
            if (z) {
                mVarF4.j(mVarF2, 1, fVar.w());
            } else {
                mVarF4.i(mVarF2, fVar.r());
            }
            e eVar5 = fVar.y;
            if (eVar5.d != null) {
                eVar5.f().p(1);
                mVarF2.h(1, fVar.y.f(), -fVar.U);
                return;
            }
            return;
        }
        if (eVar4 != null && fVar.x.d == null) {
            mVarF2.p(1);
            mVarF4.p(1);
            if (z) {
                mVarF4.j(mVarF2, 1, fVar.w());
            } else {
                mVarF4.i(mVarF2, fVar.r());
            }
            if (fVar.U > 0) {
                fVar.y.f().h(1, mVarF2, fVar.U);
                return;
            }
            return;
        }
        if (eVar4 == null && fVar.x.d != null) {
            mVarF2.p(1);
            mVarF4.p(1);
            if (z) {
                mVarF2.j(mVarF4, -1, fVar.w());
            } else {
                mVarF2.i(mVarF4, -fVar.r());
            }
            if (fVar.U > 0) {
                fVar.y.f().h(1, mVarF2, fVar.U);
                return;
            }
            return;
        }
        if (eVar4 == null || fVar.x.d == null) {
            return;
        }
        mVarF2.p(2);
        mVarF4.p(2);
        if (z) {
            mVarF2.o(mVarF4, -1, fVar.w());
            mVarF4.o(mVarF2, 1, fVar.w());
            fVar.w().a(mVarF2);
            fVar.x().a(mVarF4);
        } else {
            mVarF2.n(mVarF4, -fVar.r());
            mVarF4.n(mVarF2, fVar.r());
        }
        if (fVar.U > 0) {
            fVar.y.f().h(1, mVarF2, fVar.U);
        }
    }

    static void c(g gVar, m.e eVar, f fVar) {
        f.b bVar = gVar.E[0];
        f.b bVar2 = f.b.WRAP_CONTENT;
        if (bVar != bVar2 && fVar.E[0] == f.b.MATCH_PARENT) {
            int i = fVar.f47u.e;
            int iD = gVar.D() - fVar.w.e;
            e eVar2 = fVar.f47u;
            eVar2.j = eVar.r(eVar2);
            e eVar3 = fVar.w;
            eVar3.j = eVar.r(eVar3);
            eVar.f(fVar.f47u.j, i);
            eVar.f(fVar.w.j, iD);
            fVar.a = 2;
            fVar.f0(i, iD);
        }
        if (gVar.E[1] == bVar2 || fVar.E[1] != f.b.MATCH_PARENT) {
            return;
        }
        int i2 = fVar.v.e;
        int iR = gVar.r() - fVar.x.e;
        e eVar4 = fVar.v;
        eVar4.j = eVar.r(eVar4);
        e eVar5 = fVar.x;
        eVar5.j = eVar.r(eVar5);
        eVar.f(fVar.v.j, i2);
        eVar.f(fVar.x.j, iR);
        if (fVar.U > 0 || fVar.C() == 8) {
            e eVar6 = fVar.y;
            eVar6.j = eVar.r(eVar6);
            eVar.f(fVar.y.j, fVar.U + i2);
        }
        fVar.b = 2;
        fVar.t0(i2, iR);
    }

    private static boolean d(f fVar, int i) {
        f.b[] bVarArr = fVar.E;
        if (bVarArr[i] != f.b.MATCH_CONSTRAINT) {
            return false;
        }
        if (fVar.I != 0.0f) {
            f.b bVar = bVarArr[i != 0 ? (char) 0 : (char) 1];
            return false;
        }
        if (i == 0) {
            if (fVar.e != 0 || fVar.h != 0 || fVar.i != 0) {
                return false;
            }
        } else if (fVar.f != 0 || fVar.k != 0 || fVar.l != 0) {
            return false;
        }
        return true;
    }

    static void e(f fVar, int i, int i2) {
        int i3 = i * 2;
        int i4 = i3 + 1;
        fVar.C[i3].f().g = fVar.u().f47u.f();
        fVar.C[i3].f().h = i2;
        fVar.C[i3].f().b = 1;
        fVar.C[i4].f().g = fVar.C[i3].f();
        fVar.C[i4].f().h = fVar.t(i);
        fVar.C[i4].f().b = 1;
    }
}
