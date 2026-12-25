package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.ad;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class w9 {
    private String a;
    private boolean b;
    private com.google.android.gms.internal.measurement.e5 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BitSet f205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BitSet f206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f207f;
    private Map g;
    final /* synthetic */ b h;

    /* synthetic */ w9(b bVar, String str, r4.f0 f0Var) {
        this.h = bVar;
        this.a = str;
        this.b = true;
        this.f205d = new BitSet();
        this.f206e = new BitSet();
        this.f207f = new l.a();
        this.g = new l.a();
    }

    final com.google.android.gms.internal.measurement.k4 a(int i) {
        ArrayList arrayList;
        List listEmptyList;
        com.google.android.gms.internal.measurement.j4 j4VarZ = com.google.android.gms.internal.measurement.k4.z();
        j4VarZ.q(i);
        j4VarZ.t(this.b);
        com.google.android.gms.internal.measurement.e5 e5Var = this.c;
        if (e5Var != null) {
            j4VarZ.u(e5Var);
        }
        com.google.android.gms.internal.measurement.d5 d5VarD = com.google.android.gms.internal.measurement.e5.D();
        d5VarD.s(j9.H(this.f205d));
        d5VarD.u(j9.H(this.f206e));
        Map map = this.f207f;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            Iterator it = this.f207f.keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                Long l2 = (Long) this.f207f.get(Integer.valueOf(iIntValue));
                if (l2 != null) {
                    com.google.android.gms.internal.measurement.l4 l4VarA = com.google.android.gms.internal.measurement.m4.A();
                    l4VarA.s(iIntValue);
                    l4VarA.q(l2.longValue());
                    arrayList2.add((com.google.android.gms.internal.measurement.m4) l4VarA.n());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            d5VarD.q(arrayList);
        }
        Map map2 = this.g;
        if (map2 == null) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num : this.g.keySet()) {
                com.google.android.gms.internal.measurement.f5 f5VarB = com.google.android.gms.internal.measurement.g5.B();
                f5VarB.s(num.intValue());
                List list = (List) this.g.get(num);
                if (list != null) {
                    Collections.sort(list);
                    f5VarB.q(list);
                }
                arrayList3.add((com.google.android.gms.internal.measurement.g5) f5VarB.n());
            }
            listEmptyList = arrayList3;
        }
        d5VarD.t(listEmptyList);
        j4VarZ.s(d5VarD);
        return (com.google.android.gms.internal.measurement.k4) j4VarZ.n();
    }

    final void c(z9 z9Var) {
        int iA = z9Var.a();
        Boolean bool = z9Var.c;
        if (bool != null) {
            this.f206e.set(iA, bool.booleanValue());
        }
        Boolean bool2 = z9Var.d;
        if (bool2 != null) {
            this.f205d.set(iA, bool2.booleanValue());
        }
        if (z9Var.e != null) {
            Map map = this.f207f;
            Integer numValueOf = Integer.valueOf(iA);
            Long l2 = (Long) map.get(numValueOf);
            long jLongValue = z9Var.e.longValue() / 1000;
            if (l2 == null || jLongValue > l2.longValue()) {
                this.f207f.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (z9Var.f != null) {
            Map map2 = this.g;
            Integer numValueOf2 = Integer.valueOf(iA);
            List arrayList = (List) map2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.g.put(numValueOf2, arrayList);
            }
            if (z9Var.c()) {
                arrayList.clear();
            }
            ad.c();
            h hVarZ = ((j5) this.h).a.z();
            String str = this.a;
            b3 b3Var = c3.Y;
            if (hVarZ.B(str, b3Var) && z9Var.b()) {
                arrayList.clear();
            }
            ad.c();
            if (((j5) this.h).a.z().B(this.a, b3Var)) {
                Long lValueOf = Long.valueOf(z9Var.f.longValue() / 1000);
                if (!arrayList.contains(lValueOf)) {
                    arrayList.add(lValueOf);
                    return;
                }
                return;
            }
            arrayList.add(Long.valueOf(z9Var.f.longValue() / 1000));
        }
    }

    /* synthetic */ w9(b bVar, String str, com.google.android.gms.internal.measurement.e5 e5Var, BitSet bitSet, BitSet bitSet2, Map map, Map map2, r4.f0 f0Var) {
        this.h = bVar;
        this.a = str;
        this.f205d = bitSet;
        this.f206e = bitSet2;
        this.f207f = map;
        this.g = new l.a();
        for (Integer num : map2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) map2.get(num));
            this.g.put(num, arrayList);
        }
        this.b = false;
        this.c = e5Var;
    }
}
