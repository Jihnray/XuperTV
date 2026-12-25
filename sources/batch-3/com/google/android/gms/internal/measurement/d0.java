package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d0 {
    public static q a(String str, f fVar, w4 w4Var, List list) {
        String str2;
        byte b;
        String strF;
        double dMin;
        j jVar;
        switch (str.hashCode()) {
            case -1776922004:
                str2 = "toString";
                if (str.equals(str2)) {
                    b = 18;
                } else {
                    b = -1;
                }
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    str2 = "toString";
                    b = 0;
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    str2 = "toString";
                    b = 2;
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            case -934873754:
                if (str.equals("reduce")) {
                    b = 10;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            case -895859076:
                if (str.equals("splice")) {
                    b = 17;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            case -678635926:
                if (str.equals("forEach")) {
                    b = 3;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    b = 6;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            case -277637751:
                if (str.equals("unshift")) {
                    b = 19;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            case 107868:
                if (str.equals("map")) {
                    b = 7;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            case 111185:
                if (str.equals("pop")) {
                    b = 8;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            case 3267882:
                if (str.equals("join")) {
                    b = 5;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            case 3452698:
                if (str.equals("push")) {
                    b = 9;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            case 3536116:
                if (str.equals("some")) {
                    b = 15;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            case 3536286:
                if (str.equals("sort")) {
                    b = 16;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            case 96891675:
                if (str.equals("every")) {
                    str2 = "toString";
                    b = 1;
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            case 109407362:
                if (str.equals("shift")) {
                    b = 13;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b = 14;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            case 965561430:
                if (str.equals("reduceRight")) {
                    b = 11;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            case 1099846370:
                if (str.equals("reverse")) {
                    b = 12;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    b = 4;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                    b = -1;
                }
                break;
            default:
                str2 = "toString";
                b = -1;
                break;
        }
        double d = 0.0d;
        switch (b) {
            case 0:
                q qVarE = fVar.e();
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        q qVarB = w4Var.b((q) it.next());
                        if (qVarB instanceof h) {
                            throw new IllegalStateException("Failed evaluation of arguments");
                        }
                        f fVar2 = (f) qVarE;
                        int iR = fVar2.r();
                        if (qVarB instanceof f) {
                            f fVar3 = (f) qVarB;
                            Iterator itU = fVar3.u();
                            while (itU.hasNext()) {
                                Integer num = (Integer) itU.next();
                                fVar2.z(num.intValue() + iR, fVar3.s(num.intValue()));
                            }
                        } else {
                            fVar2.z(iR, qVarB);
                        }
                    }
                }
                return qVarE;
            case 1:
                x5.h("every", 1, list);
                q qVarB2 = w4Var.b((q) list.get(0));
                if (!(qVarB2 instanceof p)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (fVar.r() == 0) {
                    return q.S;
                }
                return b(fVar, w4Var, (p) qVarB2, Boolean.FALSE, Boolean.TRUE).r() != fVar.r() ? q.T : q.S;
            case 2:
                x5.h("filter", 1, list);
                q qVarB3 = w4Var.b((q) list.get(0));
                if (!(qVarB3 instanceof p)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (fVar.p() == 0) {
                    return new f();
                }
                q qVarE2 = fVar.e();
                f fVarB = b(fVar, w4Var, (p) qVarB3, null, Boolean.TRUE);
                f fVar4 = new f();
                Iterator itU2 = fVarB.u();
                while (itU2.hasNext()) {
                    fVar4.z(fVar4.r(), ((f) qVarE2).s(((Integer) itU2.next()).intValue()));
                }
                return fVar4;
            case 3:
                x5.h("forEach", 1, list);
                q qVarB4 = w4Var.b((q) list.get(0));
                if (!(qVarB4 instanceof p)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (fVar.p() == 0) {
                    return q.N;
                }
                b(fVar, w4Var, (p) qVarB4, null, null);
                return q.N;
            case 4:
                x5.j("indexOf", 2, list);
                q qVarB5 = q.N;
                if (!list.isEmpty()) {
                    qVarB5 = w4Var.b((q) list.get(0));
                }
                if (list.size() > 1) {
                    double dA = x5.a(w4Var.b((q) list.get(1)).a().doubleValue());
                    if (dA >= fVar.r()) {
                        return new i(Double.valueOf(-1.0d));
                    }
                    if (dA < 0.0d) {
                        double dR = fVar.r();
                        Double.isNaN(dR);
                        d = dR + dA;
                    } else {
                        d = dA;
                    }
                }
                Iterator itU3 = fVar.u();
                while (itU3.hasNext()) {
                    int iIntValue = ((Integer) itU3.next()).intValue();
                    double d2 = iIntValue;
                    if (d2 >= d && x5.l(fVar.s(iIntValue), qVarB5)) {
                        return new i(Double.valueOf(d2));
                    }
                }
                return new i(Double.valueOf(-1.0d));
            case 5:
                x5.j("join", 1, list);
                if (fVar.r() == 0) {
                    return q.U;
                }
                if (list.isEmpty()) {
                    strF = ",";
                } else {
                    q qVarB6 = w4Var.b((q) list.get(0));
                    strF = ((qVarB6 instanceof o) || (qVarB6 instanceof v)) ? BuildConfig.FLAVOR : qVarB6.f();
                }
                return new u(fVar.t(strF));
            case 6:
                x5.j("lastIndexOf", 2, list);
                q qVarB7 = q.N;
                if (!list.isEmpty()) {
                    qVarB7 = w4Var.b((q) list.get(0));
                }
                double dR2 = fVar.r() - 1;
                if (list.size() > 1) {
                    q qVarB8 = w4Var.b((q) list.get(1));
                    dR2 = Double.isNaN(qVarB8.a().doubleValue()) ? fVar.r() - 1 : x5.a(qVarB8.a().doubleValue());
                    if (dR2 < 0.0d) {
                        double dR3 = fVar.r();
                        Double.isNaN(dR3);
                        dR2 += dR3;
                    }
                }
                if (dR2 < 0.0d) {
                    return new i(Double.valueOf(-1.0d));
                }
                for (int iMin = (int) Math.min(fVar.r(), dR2); iMin >= 0; iMin--) {
                    if (fVar.A(iMin) && x5.l(fVar.s(iMin), qVarB7)) {
                        return new i(Double.valueOf(iMin));
                    }
                }
                return new i(Double.valueOf(-1.0d));
            case 7:
                x5.h("map", 1, list);
                q qVarB9 = w4Var.b((q) list.get(0));
                if (qVarB9 instanceof p) {
                    return fVar.r() == 0 ? new f() : b(fVar, w4Var, (p) qVarB9, null, null);
                }
                throw new IllegalArgumentException("Callback should be a method");
            case 8:
                x5.h("pop", 0, list);
                int iR2 = fVar.r();
                if (iR2 == 0) {
                    return q.N;
                }
                int i = iR2 - 1;
                q qVarS = fVar.s(i);
                fVar.y(i);
                return qVarS;
            case 9:
                if (!list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        fVar.z(fVar.r(), w4Var.b((q) it2.next()));
                    }
                }
                return new i(Double.valueOf(fVar.r()));
            case 10:
                return c(fVar, w4Var, list, true);
            case 11:
                return c(fVar, w4Var, list, false);
            case 12:
                x5.h("reverse", 0, list);
                int iR3 = fVar.r();
                if (iR3 != 0) {
                    for (int i2 = 0; i2 < iR3 / 2; i2++) {
                        if (fVar.A(i2)) {
                            q qVarS2 = fVar.s(i2);
                            fVar.z(i2, null);
                            int i3 = (iR3 - 1) - i2;
                            if (fVar.A(i3)) {
                                fVar.z(i2, fVar.s(i3));
                            }
                            fVar.z(i3, qVarS2);
                        }
                    }
                }
                return fVar;
            case 13:
                x5.h("shift", 0, list);
                if (fVar.r() == 0) {
                    return q.N;
                }
                q qVarS3 = fVar.s(0);
                fVar.y(0);
                return qVarS3;
            case 14:
                x5.j("slice", 2, list);
                if (list.isEmpty()) {
                    return fVar.e();
                }
                double dR4 = fVar.r();
                double dA2 = x5.a(w4Var.b((q) list.get(0)).a().doubleValue());
                if (dA2 < 0.0d) {
                    Double.isNaN(dR4);
                    dMin = Math.max(dA2 + dR4, 0.0d);
                } else {
                    dMin = Math.min(dA2, dR4);
                }
                if (list.size() == 2) {
                    double dA3 = x5.a(w4Var.b((q) list.get(1)).a().doubleValue());
                    if (dA3 < 0.0d) {
                        Double.isNaN(dR4);
                        dR4 = Math.max(dR4 + dA3, 0.0d);
                    } else {
                        dR4 = Math.min(dR4, dA3);
                    }
                }
                f fVar5 = new f();
                for (int i4 = (int) dMin; i4 < dR4; i4++) {
                    fVar5.z(fVar5.r(), fVar.s(i4));
                }
                return fVar5;
            case 15:
                x5.h("some", 1, list);
                q qVarB10 = w4Var.b((q) list.get(0));
                if (!(qVarB10 instanceof j)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (fVar.r() == 0) {
                    return q.T;
                }
                j jVar2 = (j) qVarB10;
                Iterator itU4 = fVar.u();
                while (itU4.hasNext()) {
                    int iIntValue2 = ((Integer) itU4.next()).intValue();
                    if (fVar.A(iIntValue2) && jVar2.b(w4Var, Arrays.asList(fVar.s(iIntValue2), new i(Double.valueOf(iIntValue2)), fVar)).h().booleanValue()) {
                        return q.S;
                    }
                }
                return q.T;
            case 16:
                x5.j("sort", 1, list);
                if (fVar.r() >= 2) {
                    List listV = fVar.v();
                    if (list.isEmpty()) {
                        jVar = null;
                    } else {
                        q qVarB11 = w4Var.b((q) list.get(0));
                        if (!(qVarB11 instanceof j)) {
                            throw new IllegalArgumentException("Comparator should be a method");
                        }
                        jVar = (j) qVarB11;
                    }
                    Collections.sort(listV, new c0(jVar, w4Var));
                    fVar.w();
                    Iterator it3 = listV.iterator();
                    int i5 = 0;
                    while (it3.hasNext()) {
                        fVar.z(i5, (q) it3.next());
                        i5++;
                    }
                }
                return fVar;
            case 17:
                if (list.isEmpty()) {
                    return new f();
                }
                int iA = (int) x5.a(w4Var.b((q) list.get(0)).a().doubleValue());
                if (iA < 0) {
                    iA = Math.max(0, iA + fVar.r());
                } else if (iA > fVar.r()) {
                    iA = fVar.r();
                }
                int iR4 = fVar.r();
                f fVar6 = new f();
                if (list.size() > 1) {
                    int iMax = Math.max(0, (int) x5.a(w4Var.b((q) list.get(1)).a().doubleValue()));
                    if (iMax > 0) {
                        for (int i6 = iA; i6 < Math.min(iR4, iA + iMax); i6++) {
                            fVar6.z(fVar6.r(), fVar.s(iA));
                            fVar.y(iA);
                        }
                    }
                    if (list.size() > 2) {
                        for (int i7 = 2; i7 < list.size(); i7++) {
                            q qVarB12 = w4Var.b((q) list.get(i7));
                            if (qVarB12 instanceof h) {
                                throw new IllegalArgumentException("Failed to parse elements to add");
                            }
                            fVar.x((iA + i7) - 2, qVarB12);
                        }
                    }
                } else {
                    while (iA < iR4) {
                        fVar6.z(fVar6.r(), fVar.s(iA));
                        fVar.z(iA, null);
                        iA++;
                    }
                }
                return fVar6;
            case 18:
                x5.h(str2, 0, list);
                return new u(fVar.t(","));
            case 19:
                if (!list.isEmpty()) {
                    f fVar7 = new f();
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        q qVarB13 = w4Var.b((q) it4.next());
                        if (qVarB13 instanceof h) {
                            throw new IllegalStateException("Argument evaluation failed");
                        }
                        fVar7.z(fVar7.r(), qVarB13);
                    }
                    int iR5 = fVar7.r();
                    Iterator itU5 = fVar.u();
                    while (itU5.hasNext()) {
                        Integer num2 = (Integer) itU5.next();
                        fVar7.z(num2.intValue() + iR5, fVar.s(num2.intValue()));
                    }
                    fVar.w();
                    Iterator itU6 = fVar7.u();
                    while (itU6.hasNext()) {
                        Integer num3 = (Integer) itU6.next();
                        fVar.z(num3.intValue(), fVar7.s(num3.intValue()));
                    }
                }
                return new i(Double.valueOf(fVar.r()));
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    private static f b(f fVar, w4 w4Var, j jVar, Boolean bool, Boolean bool2) {
        f fVar2 = new f();
        Iterator itU = fVar.u();
        while (itU.hasNext()) {
            int iIntValue = ((Integer) itU.next()).intValue();
            if (fVar.A(iIntValue)) {
                q qVarB = jVar.b(w4Var, Arrays.asList(fVar.s(iIntValue), new i(Double.valueOf(iIntValue)), fVar));
                if (qVarB.h().equals(bool)) {
                    return fVar2;
                }
                if (bool2 == null || qVarB.h().equals(bool2)) {
                    fVar2.z(iIntValue, qVarB);
                }
            }
        }
        return fVar2;
    }

    private static q c(f fVar, w4 w4Var, List list, boolean z) {
        q qVarB;
        x5.i("reduce", 1, list);
        x5.j("reduce", 2, list);
        q qVarB2 = w4Var.b((q) list.get(0));
        if (!(qVarB2 instanceof j)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (list.size() == 2) {
            qVarB = w4Var.b((q) list.get(1));
            if (qVarB instanceof h) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (fVar.r() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            qVarB = null;
        }
        j jVar = (j) qVarB2;
        int iR = fVar.r();
        int i = z ? 0 : iR - 1;
        int i2 = z ? iR - 1 : 0;
        int i3 = true == z ? 1 : -1;
        if (qVarB == null) {
            qVarB = fVar.s(i);
            i += i3;
        }
        while ((i2 - i) * i3 >= 0) {
            if (fVar.A(i)) {
                qVarB = jVar.b(w4Var, Arrays.asList(qVarB, fVar.s(i), new i(Double.valueOf(i)), fVar));
                if (qVarB instanceof h) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i += i3;
            } else {
                i += i3;
            }
        }
        return qVarB;
    }
}
