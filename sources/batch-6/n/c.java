package n;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class c {
    static void a(g gVar, m.e eVar, int i) {
        int i2;
        d[] dVarArr;
        int i3;
        if (i == 0) {
            i2 = gVar.D0;
            dVarArr = gVar.G0;
            i3 = 0;
        } else {
            i2 = gVar.E0;
            dVarArr = gVar.F0;
            i3 = 2;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            d dVar = dVarArr[i4];
            dVar.a();
            if (!gVar.Y0(4)) {
                b(gVar, eVar, i, i3, dVar);
            } else if (!k.b(gVar, eVar, i, i3, dVar)) {
                b(gVar, eVar, i, i3, dVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0285 */
    /* JADX WARN: Code duplicated, block: B:25:0x003e */
    /* JADX WARN: Code duplicated, block: B:26:0x0040 */
    /* JADX WARN: Code duplicated, block: B:81:0x0137 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r35v0, types: [m.e] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30, types: [m.i] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [n.f] */
    static void b(g gVar, m.e eVar, int i, int i2, d dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        m.i iVar;
        e eVar2;
        m.i iVar2;
        e eVar3;
        m.i iVar3;
        m.i iVar4;
        int size;
        int i4;
        int i5;
        f fVar = dVar.a;
        f fVar2 = dVar.c;
        f fVar3 = dVar.b;
        f fVar4 = dVar.d;
        f fVar5 = dVar.e;
        float f = dVar.k;
        boolean z4 = gVar.E[i] == f.b.WRAP_CONTENT;
        if (i == 0) {
            int i6 = fVar5.l0;
            z = i6 == 0;
            z2 = i6 == 1;
            if (i6 == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            int i7 = fVar5.f39m0;
            z = i7 == 0;
            z2 = i7 == 1;
            if (i7 == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        boolean z5 = z2;
        boolean z6 = false;
        boolean z7 = z;
        ?? r8 = fVar;
        while (true) {
            Object obj = null;
            if (z6) {
                break;
            }
            e eVar4 = r8.C[i2];
            int i8 = (z4 || z3) ? 1 : 4;
            int iD = eVar4.d();
            e eVar5 = eVar4.d;
            if (eVar5 != null && r8 != fVar) {
                iD += eVar5.d();
            }
            int i9 = iD;
            if (!z3 || r8 == fVar || r8 == fVar3) {
                i4 = (z7 && z4) ? 4 : i8;
            } else {
                i4 = 6;
            }
            e eVar6 = eVar4.d;
            if (eVar6 != null) {
                if (r8 == fVar3) {
                    eVar.i(eVar4.j, eVar6.j, i9, 5);
                } else {
                    eVar.i(eVar4.j, eVar6.j, i9, 6);
                }
                eVar.e(eVar4.j, eVar4.d.j, i9, i4);
            } else {
                fVar5 = fVar5;
                z7 = z7;
            }
            if (z4) {
                if (r8.C() == 8 || r8.E[i] != f.b.MATCH_CONSTRAINT) {
                    i5 = 0;
                } else {
                    e[] eVarArr = r8.C;
                    i5 = 0;
                    eVar.i(eVarArr[i2 + 1].j, eVarArr[i2].j, 0, 5);
                }
                eVar.i(r8.C[i2].j, gVar.C[i2].j, i5, 6);
            }
            e eVar7 = r8.C[i2 + 1].d;
            if (eVar7 != null) {
                f fVar6 = eVar7.b;
                e eVar8 = fVar6.C[i2].d;
                if (eVar8 != null && eVar8.b == r8) {
                    obj = fVar6;
                }
            }
            if (obj != null) {
                r8 = obj;
                z6 = z6;
            } else {
                z6 = true;
            }
            f = f;
            z7 = z7;
            fVar5 = fVar5;
            r8 = r8;
        }
        f fVar7 = fVar5;
        float f2 = f;
        boolean z8 = z7;
        if (fVar4 != null) {
            int i10 = i2 + 1;
            e eVar9 = fVar2.C[i10].d;
            if (eVar9 != null) {
                e eVar10 = fVar4.C[i10];
                eVar.k(eVar10.j, eVar9.j, -eVar10.d(), 5);
            }
        }
        if (z4) {
            int i11 = i2 + 1;
            m.i iVar5 = gVar.C[i11].j;
            e eVar11 = fVar2.C[i11];
            eVar.i(iVar5, eVar11.j, eVar11.d(), 6);
        }
        ArrayList<f> arrayList = dVar.h;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f3 = (!dVar.f35n || dVar.f37p) ? f2 : dVar.j;
            float f4 = 0.0f;
            f fVar8 = null;
            int i12 = 0;
            float f5 = 0.0f;
            while (i12 < size) {
                f fVar9 = arrayList.get(i12);
                float f6 = fVar9.f45p0[i];
                if (f6 < f4) {
                    if (dVar.f37p) {
                        e[] eVarArr2 = fVar9.C;
                        eVar.e(eVarArr2[i2 + 1].j, eVarArr2[i2].j, 0, 4);
                    } else {
                        f6 = 1.0f;
                    }
                    arrayList = arrayList;
                    size = size;
                    i12++;
                    size = size;
                    arrayList = arrayList;
                    f4 = 0.0f;
                }
                if (f6 == 0.0f) {
                    e[] eVarArr3 = fVar9.C;
                    eVar.e(eVarArr3[i2 + 1].j, eVarArr3[i2].j, 0, 6);
                    arrayList = arrayList;
                    size = size;
                } else {
                    if (fVar8 != null) {
                        e[] eVarArr4 = fVar8.C;
                        m.i iVar6 = eVarArr4[i2].j;
                        int i13 = i2 + 1;
                        m.i iVar7 = eVarArr4[i13].j;
                        e[] eVarArr5 = fVar9.C;
                        m.i iVar8 = eVarArr5[i2].j;
                        m.i iVar9 = eVarArr5[i13].j;
                        m.b bVarS = eVar.s();
                        bVarS.k(f5, f3, f6, iVar6, iVar7, iVar8, iVar9);
                        eVar.d(bVarS);
                    }
                    fVar8 = fVar9;
                    f5 = f6;
                }
                i12++;
                size = size;
                arrayList = arrayList;
                f4 = 0.0f;
            }
        }
        if (fVar3 != null && (fVar3 == fVar4 || z3)) {
            e eVar12 = fVar.C[i2];
            int i14 = i2 + 1;
            e eVar13 = fVar2.C[i14];
            e eVar14 = eVar12.d;
            m.i iVar10 = eVar14 != null ? eVar14.j : null;
            e eVar15 = eVar13.d;
            m.i iVar11 = eVar15 != null ? eVar15.j : null;
            if (fVar3 == fVar4) {
                e[] eVarArr6 = fVar3.C;
                e eVar16 = eVarArr6[i2];
                eVar13 = eVarArr6[i14];
                eVar12 = eVar16;
            }
            if (iVar10 != null && iVar11 != null) {
                eVar.c(eVar12.j, iVar10, eVar12.d(), i == 0 ? fVar7.Z : fVar7.a0, iVar11, eVar13.j, eVar13.d(), 5);
            }
        } else if (z8 && fVar3 != null) {
            int i15 = dVar.j;
            boolean z9 = i15 > 0 && dVar.i == i15;
            f fVar10 = fVar3;
            f fVar11 = fVar10;
            while (fVar10 != null) {
                f fVar12 = fVar10.f46r0[i];
                while (fVar12 != null && fVar12.C() == 8) {
                    fVar12 = fVar12.f46r0[i];
                }
                if (fVar12 != null || fVar10 == fVar4) {
                    e eVar17 = fVar10.C[i2];
                    m.i iVar12 = eVar17.j;
                    e eVar18 = eVar17.d;
                    m.i iVar13 = eVar18 != null ? eVar18.j : null;
                    if (fVar11 != fVar10) {
                        iVar13 = fVar11.C[i2 + 1].j;
                    } else if (fVar10 == fVar3 && fVar11 == fVar10) {
                        e eVar19 = fVar.C[i2].d;
                        iVar13 = eVar19 != null ? eVar19.j : null;
                    }
                    int iD2 = eVar17.d();
                    int i16 = i2 + 1;
                    int iD3 = fVar10.C[i16].d();
                    if (fVar12 != null) {
                        eVar3 = fVar12.C[i2];
                        iVar3 = eVar3.j;
                        iVar4 = fVar10.C[i16].j;
                    } else {
                        eVar3 = fVar2.C[i16].d;
                        iVar3 = eVar3 != null ? eVar3.j : null;
                        iVar4 = fVar10.C[i16].j;
                    }
                    if (eVar3 != null) {
                        iD3 += eVar3.d();
                    }
                    if (fVar11 != null) {
                        iD2 += fVar11.C[i16].d();
                    }
                    if (iVar12 != null && iVar13 != null && iVar3 != null && iVar4 != null) {
                        if (fVar10 == fVar3) {
                            iD2 = fVar3.C[i2].d();
                        }
                        eVar.c(iVar12, iVar13, iD2, 0.5f, iVar3, iVar4, fVar10 == fVar4 ? fVar4.C[i16].d() : iD3, z9 ? 6 : 4);
                    }
                }
                if (fVar10.C() != 8) {
                    fVar11 = fVar10;
                }
                fVar10 = fVar12;
            }
        } else if (z5 && fVar3 != null) {
            int i17 = dVar.j;
            boolean z10 = i17 > 0 && dVar.i == i17;
            f fVar13 = fVar3;
            f fVar14 = fVar13;
            while (fVar13 != null) {
                f fVar15 = fVar13.f46r0[i];
                while (fVar15 != null && fVar15.C() == 8) {
                    fVar15 = fVar15.f46r0[i];
                }
                if (fVar13 != fVar3 && fVar13 != fVar4 && fVar15 != null) {
                    f fVar16 = fVar15 == fVar4 ? null : fVar15;
                    e eVar20 = fVar13.C[i2];
                    m.i iVar14 = eVar20.j;
                    e eVar21 = eVar20.d;
                    if (eVar21 != null) {
                        m.i iVar15 = eVar21.j;
                    }
                    int i18 = i2 + 1;
                    m.i iVar16 = fVar14.C[i18].j;
                    int iD4 = eVar20.d();
                    int iD5 = fVar13.C[i18].d();
                    if (fVar16 != null) {
                        eVar2 = fVar16.C[i2];
                        iVar2 = eVar2.j;
                        e eVar22 = eVar2.d;
                        iVar = eVar22 != null ? eVar22.j : null;
                    } else {
                        e eVar23 = fVar13.C[i18];
                        e eVar24 = eVar23.d;
                        m.i iVar17 = eVar24 != null ? eVar24.j : null;
                        iVar = eVar23.j;
                        eVar2 = eVar24;
                        iVar2 = iVar17;
                    }
                    if (eVar2 != null) {
                        iD5 += eVar2.d();
                    }
                    int i19 = iD5;
                    int iD6 = fVar14.C[i18].d() + iD4;
                    int i20 = z10 ? 6 : 4;
                    if (iVar14 != null && iVar16 != null && iVar2 != null && iVar != null) {
                        eVar.c(iVar14, iVar16, iD6, 0.5f, iVar2, iVar, i19, i20);
                    }
                    fVar15 = fVar16;
                }
                if (fVar13.C() != 8) {
                    fVar14 = fVar13;
                }
                fVar13 = fVar15;
            }
            e eVar25 = fVar3.C[i2];
            e eVar26 = fVar.C[i2].d;
            int i21 = i2 + 1;
            e eVar27 = fVar4.C[i21];
            e eVar28 = fVar2.C[i21].d;
            if (eVar26 == null) {
                i3 = 5;
            } else if (fVar3 != fVar4) {
                i3 = 5;
                eVar.e(eVar25.j, eVar26.j, eVar25.d(), 5);
            } else {
                i3 = 5;
                if (eVar28 != null) {
                    eVar.c(eVar25.j, eVar26.j, eVar25.d(), 0.5f, eVar27.j, eVar28.j, eVar27.d(), 5);
                }
            }
            if (eVar28 != null && fVar3 != fVar4) {
                eVar.e(eVar27.j, eVar28.j, -eVar27.d(), i3);
            }
        }
        if ((z8 || z5) && fVar3 != null) {
            e[] eVarArr7 = fVar3.C;
            e eVar29 = eVarArr7[i2];
            int i22 = i2 + 1;
            e eVar30 = fVar4.C[i22];
            e eVar31 = eVar29.d;
            m.i iVar18 = eVar31 != null ? eVar31.j : null;
            e eVar32 = eVar30.d;
            ?? r5 = eVar32 != null ? eVar32.j : 0;
            if (fVar2 != fVar4) {
                e eVar33 = fVar2.C[i22].d;
                r5 = eVar33 != null ? eVar33.j : null;
            }
            if (fVar3 == fVar4) {
                eVar30 = eVarArr7[i22];
            }
            if (iVar18 == null || r5 == 0) {
                return;
            }
            eVar.c(eVar29.j, iVar18, eVar29.d(), 0.5f, r5, eVar30.j, fVar4.C[i22].d(), 5);
        }
    }
}
