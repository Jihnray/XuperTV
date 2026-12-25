package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class n8 implements hc {
    private final m8 a;

    @Override // com.google.android.gms.internal.measurement.hc
    public final void A(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.k(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).intValue();
            i3 += 4;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.l(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void B(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.m(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).doubleValue();
            i3 += 8;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.n(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void E(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.k(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).floatValue();
            i3 += 4;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.l(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void b(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.m(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).longValue();
            i3 += 8;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.n(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void c(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.j(i, (e8) list.get(i2));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class tmw3g7.w888ba$agw53h
    	at tmw3g7.w888ba.v3uzmn(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:17)
    	at k46qp3.vk34n7.mye8t4(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:3)
    	at jp2pm4.mye8t4.ur5k65(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:1)
    	at bnppd2.aq9rv5.apply(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-d1ed87cd91e60f5b38411ffc122dcacbfe6348ae6bd7c7f7ae094557116eb4fa:32)
     */
    @Override // com.google.android.gms.internal.measurement.hc
    public final void i(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.i(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).booleanValue();
            i3++;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.h(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void k(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.t(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA += m8.a(((Integer) list.get(i3)).intValue());
        }
        this.a.u(iA);
        while (i2 < list.size()) {
            this.a.u(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void l(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.k(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).intValue();
            i3 += 4;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.l(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void m(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.o(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iZ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZ += m8.z(((Integer) list.get(i3)).intValue());
        }
        this.a.u(iZ);
        while (i2 < list.size()) {
            this.a.p(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void o(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.o(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iZ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZ += m8.z(((Integer) list.get(i3)).intValue());
        }
        this.a.u(iZ);
        while (i2 < list.size()) {
            this.a.p(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void t(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.m(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).longValue();
            i3 += 8;
        }
        this.a.u(i3);
        while (i2 < list.size()) {
            this.a.n(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void w(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                m8 m8Var = this.a;
                int iIntValue = ((Integer) list.get(i2)).intValue();
                m8Var.t(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = ((Integer) list.get(i3)).intValue();
            iA += m8.a((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
        }
        this.a.u(iA);
        while (i2 < list.size()) {
            m8 m8Var2 = this.a;
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            m8Var2.u((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void x(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.v(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB += m8.b(((Long) list.get(i3)).longValue());
        }
        this.a.u(iB);
        while (i2 < list.size()) {
            this.a.w(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void z(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.v(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB += m8.b(((Long) list.get(i3)).longValue());
        }
        this.a.u(iB);
        while (i2 < list.size()) {
            this.a.w(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static n8 K(m8 m8Var) {
        n8 n8Var = m8Var.a;
        return n8Var != null ? n8Var : new n8(m8Var);
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void C(int i, long j) {
        this.a.v(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.hc
    @Deprecated
    public final void D(int i) {
        this.a.s(i, 3);
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void F(int i, Object obj, wa waVar) throws k8 {
        Object obj2 = (la) obj;
        j8 j8Var = (j8) this.a;
        j8Var.u((i << 3) | 2);
        n7 n7Var = (n7) obj2;
        int iG = n7Var.g();
        if (iG == -1) {
            iG = waVar.e(n7Var);
            n7Var.i(iG);
        }
        j8Var.u(iG);
        waVar.d(obj2, j8Var.a);
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void G(int i, long j) {
        this.a.m(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void H(int i, List list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                m8 m8Var = this.a;
                long jLongValue = ((Long) list.get(i2)).longValue();
                m8Var.v(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        this.a.s(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iB += m8.b((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        this.a.u(iB);
        while (i2 < list.size()) {
            m8 m8Var2 = this.a;
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            m8Var2.w((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void I(int i, long j) {
        this.a.v(i, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.measurement.hc
    @Deprecated
    public final void J(int i) {
        this.a.s(i, 4);
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void a(int i, int i2) {
        this.a.t(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void d(int i, int i2) {
        this.a.k(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void e(int i, boolean z) {
        this.a.i(i, z);
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void f(int i, int i2) {
        this.a.t(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void g(int i, String str) {
        this.a.r(i, str);
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void h(int i, long j) {
        this.a.v(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void j(int i, long j) {
        this.a.m(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void n(int i, int i2) {
        this.a.o(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void p(int i, int i2) {
        this.a.o(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void q(int i, e8 e8Var) {
        this.a.j(i, e8Var);
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void r(int i, List list) {
        int i2 = 0;
        if (!(list instanceof s9)) {
            while (i2 < list.size()) {
                this.a.r(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        s9 s9Var = (s9) list;
        while (i2 < list.size()) {
            Object objQ = s9Var.q(i2);
            if (objQ instanceof String) {
                this.a.r(i, (String) objQ);
            } else {
                this.a.j(i, (e8) objQ);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void s(int i, double d) {
        this.a.m(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void u(int i, int i2) {
        this.a.k(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void v(int i, float f) {
        this.a.k(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.measurement.hc
    public final void y(int i, Object obj, wa waVar) {
        m8 m8Var = this.a;
        m8Var.s(i, 3);
        waVar.d((la) obj, m8Var.a);
        m8Var.s(i, 4);
    }

    private n8(m8 m8Var) {
        m9.f(m8Var, "output");
        this.a = m8Var;
        m8Var.a = this;
    }
}
