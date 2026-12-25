package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f implements Iterable, q, m {
    final SortedMap a;
    final Map b;

    public f() {
        this.a = new TreeMap();
        this.b = new TreeMap();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (r() != fVar.r()) {
            return false;
        }
        if (this.a.isEmpty()) {
            return fVar.a.isEmpty();
        }
        for (int iIntValue = ((Integer) this.a.firstKey()).intValue(); iIntValue <= ((Integer) this.a.lastKey()).intValue(); iIntValue++) {
            if (!s(iIntValue).equals(fVar.s(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new e(this);
    }

    public final boolean A(int i) {
        if (i >= 0 && i <= ((Integer) this.a.lastKey()).intValue()) {
            return this.a.containsKey(Integer.valueOf(i));
        }
        throw new IndexOutOfBoundsException("Out of bounds index: " + i);
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Double a() {
        if (this.a.size() == 1) {
            return s(0).a();
        }
        return this.a.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final q e() {
        f fVar = new f();
        for (Map.Entry entry : this.a.entrySet()) {
            if (entry.getValue() instanceof m) {
                fVar.a.put((Integer) entry.getKey(), (q) entry.getValue());
            } else {
                fVar.a.put((Integer) entry.getKey(), ((q) entry.getValue()).e());
            }
        }
        return fVar;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final String f() {
        return t(",");
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Boolean h() {
        return Boolean.TRUE;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Iterator i() {
        return new d(this, this.a.keySet().iterator(), this.b.keySet().iterator());
    }

    @Override // com.google.android.gms.internal.measurement.m
    public final boolean k(String str) {
        return "length".equals(str) || this.b.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.m
    public final void l(String str, q qVar) {
        if (qVar == null) {
            this.b.remove(str);
        } else {
            this.b.put(str, qVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final q m(String str, w4 w4Var, List list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? d0.a(str, this, w4Var, list) : k.a(this, new u(str), w4Var, list);
    }

    @Override // com.google.android.gms.internal.measurement.m
    public final q o(String str) {
        q qVar;
        if ("length".equals(str)) {
            return new i(Double.valueOf(r()));
        }
        return (!k(str) || (qVar = (q) this.b.get(str)) == null) ? q.N : qVar;
    }

    public final int p() {
        return this.a.size();
    }

    public final int r() {
        if (this.a.isEmpty()) {
            return 0;
        }
        return ((Integer) this.a.lastKey()).intValue() + 1;
    }

    public final String t(String str) {
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        StringBuilder sb = new StringBuilder();
        if (!this.a.isEmpty()) {
            for (int i = 0; i < r(); i++) {
                q qVarS = s(i);
                sb.append(str);
                if (!(qVarS instanceof v) && !(qVarS instanceof o)) {
                    sb.append(qVarS.f());
                }
            }
            sb.delete(0, str.length());
        }
        return sb.toString();
    }

    public final String toString() {
        return t(",");
    }

    public final Iterator u() {
        return this.a.keySet().iterator();
    }

    public final List v() {
        ArrayList arrayList = new ArrayList(r());
        for (int i = 0; i < r(); i++) {
            arrayList.add(s(i));
        }
        return arrayList;
    }

    public final void w() {
        this.a.clear();
    }

    public final void x(int i, q qVar) {
        if (i < 0) {
            throw new IllegalArgumentException("Invalid value index: " + i);
        }
        if (i >= r()) {
            z(i, qVar);
            return;
        }
        for (int iIntValue = ((Integer) this.a.lastKey()).intValue(); iIntValue >= i; iIntValue--) {
            SortedMap sortedMap = this.a;
            Integer numValueOf = Integer.valueOf(iIntValue);
            q qVar2 = (q) sortedMap.get(numValueOf);
            if (qVar2 != null) {
                z(iIntValue + 1, qVar2);
                this.a.remove(numValueOf);
            }
        }
        z(i, qVar);
    }

    public final void y(int i) {
        int iIntValue = ((Integer) this.a.lastKey()).intValue();
        if (i > iIntValue || i < 0) {
            return;
        }
        this.a.remove(Integer.valueOf(i));
        if (i == iIntValue) {
            SortedMap sortedMap = this.a;
            int i2 = i - 1;
            Integer numValueOf = Integer.valueOf(i2);
            if (sortedMap.containsKey(numValueOf) || i2 < 0) {
                return;
            }
            this.a.put(numValueOf, q.N);
            return;
        }
        while (true) {
            i++;
            if (i > ((Integer) this.a.lastKey()).intValue()) {
                return;
            }
            SortedMap sortedMap2 = this.a;
            Integer numValueOf2 = Integer.valueOf(i);
            q qVar = (q) sortedMap2.get(numValueOf2);
            if (qVar != null) {
                this.a.put(Integer.valueOf(i - 1), qVar);
                this.a.remove(numValueOf2);
            }
        }
    }

    @RequiresNonNull({"elements"})
    public final void z(int i, q qVar) {
        if (i > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException("Out of bounds index: " + i);
        }
        if (qVar == null) {
            this.a.remove(Integer.valueOf(i));
        } else {
            this.a.put(Integer.valueOf(i), qVar);
        }
    }

    public f(List list) {
        this();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                z(i, (q) list.get(i));
            }
        }
    }

    public final q s(int i) {
        q qVar;
        if (i < r()) {
            if (A(i) && (qVar = (q) this.a.get(Integer.valueOf(i))) != null) {
                return qVar;
            }
            return q.N;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }
}
