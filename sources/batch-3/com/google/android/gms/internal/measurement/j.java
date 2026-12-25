package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class j implements q, m {
    protected final String a;
    protected final Map b = new HashMap();

    public abstract q b(w4 w4Var, List list);

    public final String c() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public q e() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final String f() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Double a() {
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        String str = this.a;
        if (str != null) {
            return str.equals(jVar.a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Boolean h() {
        return Boolean.TRUE;
    }

    public final int hashCode() {
        String str = this.a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.q
    public final Iterator i() {
        return k.b(this.b);
    }

    @Override // com.google.android.gms.internal.measurement.m
    public final boolean k(String str) {
        return this.b.containsKey(str);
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
        return "toString".equals(str) ? new u(this.a) : k.a(this, new u(str), w4Var, list);
    }

    @Override // com.google.android.gms.internal.measurement.m
    public final q o(String str) {
        return this.b.containsKey(str) ? (q) this.b.get(str) : q.N;
    }

    public j(String str) {
        this.a = str;
    }
}
