package com.google.android.gms.measurement.internal;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.ce;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class d5 implements Callable {
    final /* synthetic */ v a;
    final /* synthetic */ String b;
    final /* synthetic */ i5 c;

    d5(i5 i5Var, v vVar, String str) {
        this.c = i5Var;
        this.a = vVar;
        this.b = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        m9 m9Var;
        String str;
        r rVarC;
        long j;
        byte[] bArr;
        g9 g9Var;
        this.c.a.e();
        t6 t6VarD0 = this.c.a.d0();
        v vVar = this.a;
        String str2 = this.b;
        t6VarD0.h();
        q4.t();
        a4.n.i(vVar);
        a4.n.e(str2);
        if (!((j5) t6VarD0).a.z().B(str2, c3.U)) {
            ((j5) t6VarD0).a.b().q().b("Generating ScionPayload disabled. packageName", str2);
            return new byte[0];
        }
        if (!"_iap".equals(vVar.a) && !"_iapx".equals(vVar.a)) {
            ((j5) t6VarD0).a.b().q().c("Generating a payload for this event is not available. package_name, event_name", str2, vVar.a);
            return null;
        }
        com.google.android.gms.internal.measurement.v4 v4VarY = com.google.android.gms.internal.measurement.x4.y();
        t6VarD0.b.W().e0();
        try {
            m5 m5VarR = t6VarD0.b.W().R(str2);
            if (m5VarR == null) {
                ((j5) t6VarD0).a.b().q().b("Log and bundle not available. package_name", str2);
                bArr = new byte[0];
                g9Var = t6VarD0.b;
            } else {
                if (m5VarR.J()) {
                    com.google.android.gms.internal.measurement.y4 y4VarL1 = com.google.android.gms.internal.measurement.z4.L1();
                    y4VarL1.Z(1);
                    y4VarL1.U("android");
                    if (!TextUtils.isEmpty(m5VarR.d0())) {
                        y4VarL1.u(m5VarR.d0());
                    }
                    if (!TextUtils.isEmpty(m5VarR.f0())) {
                        y4VarL1.y((String) a4.n.i(m5VarR.f0()));
                    }
                    if (!TextUtils.isEmpty(m5VarR.g0())) {
                        y4VarL1.z((String) a4.n.i(m5VarR.g0()));
                    }
                    if (m5VarR.L() != -2147483648L) {
                        y4VarL1.A((int) m5VarR.L());
                    }
                    y4VarL1.Q(m5VarR.W());
                    y4VarL1.J(m5VarR.U());
                    String strI0 = m5VarR.i0();
                    String strB0 = m5VarR.b0();
                    if (!TextUtils.isEmpty(strI0)) {
                        y4VarL1.O(strI0);
                    } else if (!TextUtils.isEmpty(strB0)) {
                        y4VarL1.t(strB0);
                    }
                    r4.b bVarV = t6VarD0.b.V(str2);
                    y4VarL1.G(m5VarR.T());
                    if (((j5) t6VarD0).a.o() && ((j5) t6VarD0).a.z().C(y4VarL1.l0()) && bVarV.i(r4.a.b) && !TextUtils.isEmpty(null)) {
                        y4VarL1.I(null);
                    }
                    y4VarL1.F(bVarV.h());
                    if (bVarV.i(r4.a.b) && m5VarR.I()) {
                        Pair pairN = t6VarD0.b.e0().n(m5VarR.d0(), bVarV);
                        if (m5VarR.I() && !TextUtils.isEmpty((CharSequence) pairN.first)) {
                            try {
                                y4VarL1.a0(t6.e((String) pairN.first, Long.toString(vVar.f190d)));
                                Object obj = pairN.second;
                                if (obj != null) {
                                    y4VarL1.S(((Boolean) obj).booleanValue());
                                }
                            } catch (SecurityException e8) {
                                ((j5) t6VarD0).a.b().q().b("Resettable device id encryption failed", e8.getMessage());
                                bArr = new byte[0];
                                g9Var = t6VarD0.b;
                            }
                        }
                    }
                    ((j5) t6VarD0).a.A().k();
                    y4VarL1.H(Build.MODEL);
                    ((j5) t6VarD0).a.A().k();
                    y4VarL1.T(Build.VERSION.RELEASE);
                    y4VarL1.f0((int) ((j5) t6VarD0).a.A().p());
                    y4VarL1.j0(((j5) t6VarD0).a.A().q());
                    try {
                        if (bVarV.i(r4.a.c) && m5VarR.e0() != null) {
                            y4VarL1.v(t6.e((String) a4.n.i(m5VarR.e0()), Long.toString(vVar.f190d)));
                        }
                        if (!TextUtils.isEmpty(m5VarR.h0())) {
                            y4VarL1.N((String) a4.n.i(m5VarR.h0()));
                        }
                        String strD0 = m5VarR.d0();
                        List listC0 = t6VarD0.b.W().c0(strD0);
                        Iterator it = listC0.iterator();
                        do {
                            if (!it.hasNext()) {
                                m9Var = null;
                                break;
                            }
                            m9Var = (m9) it.next();
                        } while (!"_lte".equals(m9Var.c));
                        if (m9Var == null || m9Var.f111e == null) {
                            m9 m9Var2 = new m9(strD0, "auto", "_lte", ((j5) t6VarD0).a.c().currentTimeMillis(), 0L);
                            listC0.add(m9Var2);
                            t6VarD0.b.W().x(m9Var2);
                        }
                        j9 j9VarG0 = t6VarD0.b.g0();
                        ((j5) j9VarG0).a.b().v().a("Checking account type status for ad personalization signals");
                        if (((j5) j9VarG0).a.A().s()) {
                            String strD1 = m5VarR.d0();
                            a4.n.i(strD1);
                            if (m5VarR.I() && j9VarG0.b.a0().B(strD1)) {
                                ((j5) j9VarG0).a.b().q().a("Turning off ad personalization due to account type");
                                Iterator it2 = listC0.iterator();
                                while (it2.hasNext()) {
                                    if ("_npa".equals(((m9) it2.next()).c)) {
                                        it2.remove();
                                        break;
                                    }
                                }
                                listC0.add(new m9(strD1, "auto", "_npa", ((j5) j9VarG0).a.c().currentTimeMillis(), 1L));
                            }
                        }
                        com.google.android.gms.internal.measurement.i5[] i5VarArr = new com.google.android.gms.internal.measurement.i5[listC0.size()];
                        for (int i = 0; i < listC0.size(); i++) {
                            com.google.android.gms.internal.measurement.h5 h5VarB = com.google.android.gms.internal.measurement.i5.B();
                            h5VarB.y(((m9) listC0.get(i)).c);
                            h5VarB.z(((m9) listC0.get(i)).f110d);
                            t6VarD0.b.g0().K(h5VarB, ((m9) listC0.get(i)).f111e);
                            i5VarArr[i] = (com.google.android.gms.internal.measurement.i5) h5VarB.n();
                        }
                        y4VarL1.y0(Arrays.asList(i5VarArr));
                        n3 n3VarB = n3.b(vVar);
                        ((j5) t6VarD0).a.N().z(n3VarB.f112d, t6VarD0.b.W().Q(str2));
                        ((j5) t6VarD0).a.N().A(n3VarB, ((j5) t6VarD0).a.z().n(str2));
                        Bundle bundle = n3VarB.f112d;
                        bundle.putLong("_c", 1L);
                        ((j5) t6VarD0).a.b().q().a("Marking in-app purchase as real-time");
                        bundle.putLong("_r", 1L);
                        bundle.putString("_o", vVar.c);
                        if (((j5) t6VarD0).a.N().T(y4VarL1.l0())) {
                            ((j5) t6VarD0).a.N().C(bundle, "_dbg", 1L);
                            ((j5) t6VarD0).a.N().C(bundle, "_r", 1L);
                        }
                        r rVarV = t6VarD0.b.W().V(str2, vVar.a);
                        if (rVarV == null) {
                            str = null;
                            rVarC = new r(str2, vVar.a, 0L, 0L, 0L, vVar.f190d, 0L, null, null, null, null);
                            j = 0;
                        } else {
                            str = null;
                            long j2 = rVarV.f160f;
                            rVarC = rVarV.c(vVar.f190d);
                            j = j2;
                        }
                        t6VarD0.b.W().q(rVarC);
                        q qVar = new q(((j5) t6VarD0).a, vVar.c, str2, vVar.a, vVar.f190d, j, bundle);
                        com.google.android.gms.internal.measurement.n4 n4VarC = com.google.android.gms.internal.measurement.o4.C();
                        n4VarC.G(qVar.f143d);
                        n4VarC.B(qVar.b);
                        n4VarC.F(qVar.f144e);
                        s sVar = new s(qVar.f145f);
                        while (sVar.hasNext()) {
                            String next = sVar.next();
                            com.google.android.gms.internal.measurement.r4 r4VarC = com.google.android.gms.internal.measurement.s4.C();
                            r4VarC.C(next);
                            Object objM = qVar.f145f.m(next);
                            if (objM != null) {
                                t6VarD0.b.g0().J(r4VarC, objM);
                                n4VarC.v(r4VarC);
                            }
                        }
                        y4VarL1.z0(n4VarC);
                        com.google.android.gms.internal.measurement.a5 a5VarY = com.google.android.gms.internal.measurement.c5.y();
                        com.google.android.gms.internal.measurement.p4 p4VarY = com.google.android.gms.internal.measurement.q4.y();
                        p4VarY.q(rVarC.c);
                        p4VarY.s(vVar.a);
                        a5VarY.q(p4VarY);
                        y4VarL1.W(a5VarY);
                        y4VarL1.u0(t6VarD0.b.T().m(m5VarR.d0(), Collections.emptyList(), y4VarL1.p0(), Long.valueOf(n4VarC.t()), Long.valueOf(n4VarC.t())));
                        if (n4VarC.K()) {
                            y4VarL1.e0(n4VarC.t());
                            y4VarL1.K(n4VarC.t());
                        }
                        long jX = m5VarR.X();
                        if (jX != 0) {
                            y4VarL1.X(jX);
                        }
                        long jZ = m5VarR.Z();
                        if (jZ != 0) {
                            y4VarL1.Y(jZ);
                        } else if (jX != 0) {
                            y4VarL1.Y(jX);
                        }
                        String strB = m5VarR.b();
                        ce.c();
                        if (((j5) t6VarD0).a.z().B(str, c3.t0) && strB != null) {
                            y4VarL1.d0(strB);
                        }
                        m5VarR.e();
                        y4VarL1.B((int) m5VarR.Y());
                        ((j5) t6VarD0).a.z().q();
                        y4VarL1.h0(73000L);
                        y4VarL1.g0(((j5) t6VarD0).a.c().currentTimeMillis());
                        y4VarL1.c0(true);
                        if (((j5) t6VarD0).a.z().B(str, c3.B0)) {
                            t6VarD0.b.h(y4VarL1.l0(), y4VarL1);
                        }
                        v4VarY.q(y4VarL1);
                        m5VarR.C(y4VarL1.s0());
                        m5VarR.z(y4VarL1.r0());
                        t6VarD0.b.W().p(m5VarR);
                        t6VarD0.b.W().o();
                        t6VarD0.b.W().f0();
                        try {
                            return t6VarD0.b.g0().O(((com.google.android.gms.internal.measurement.x4) v4VarY.n()).j());
                        } catch (IOException e9) {
                            ((j5) t6VarD0).a.b().r().c("Data loss. Failed to bundle and serialize. appId", m3.z(str2), e9);
                            return str;
                        }
                    } catch (SecurityException e10) {
                        ((j5) t6VarD0).a.b().q().b("app instance id encryption failed", e10.getMessage());
                        byte[] bArr2 = new byte[0];
                        t6VarD0.b.W().f0();
                        return bArr2;
                    }
                }
                ((j5) t6VarD0).a.b().q().b("Log and bundle disabled. package_name", str2);
                bArr = new byte[0];
                g9Var = t6VarD0.b;
            }
            g9Var.W().f0();
            return bArr;
        } catch (Throwable th) {
            t6VarD0.b.W().f0();
            throw th;
        }
    }
}
