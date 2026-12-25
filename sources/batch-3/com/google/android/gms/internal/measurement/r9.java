package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r9 extends o7 implements RandomAccess, s9 {
    private static final r9 c;
    public static final s9 d;
    private final List b;

    public r9() {
        this(10);
    }

    @Override // com.google.android.gms.internal.measurement.o7, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        e();
        if (collection instanceof s9) {
            collection = ((s9) collection).a();
        }
        boolean zAddAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    static {
        r9 r9Var = new r9(10);
        c = r9Var;
        r9Var.c();
        d = r9Var;
    }

    public r9(int i) {
        this.b = new ArrayList(i);
    }

    private static String h(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof e8 ? ((e8) obj).u(m9.b) : m9.h((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.measurement.s9
    public final List a() {
        return Collections.unmodifiableList(this.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        e();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public final String get(int i) {
        Object obj = this.b.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof e8) {
            e8 e8Var = (e8) obj;
            String strU = e8Var.u(m9.b);
            if (e8Var.o()) {
                this.b.set(i, strU);
            }
            return strU;
        }
        byte[] bArr = (byte[]) obj;
        String strH = m9.h(bArr);
        if (m9.i(bArr)) {
            this.b.set(i, strH);
        }
        return strH;
    }

    @Override // com.google.android.gms.internal.measurement.s9
    public final Object q(int i) {
        return this.b.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        e();
        return h(this.b.set(i, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // com.google.android.gms.internal.measurement.s9
    public final void C(e8 e8Var) {
        e();
        this.b.add(e8Var);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.o7, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        e();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.s9
    public final s9 g() {
        if (d()) {
            return new tb(this);
        }
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.l9
    public final /* bridge */ /* synthetic */ l9 j(int i) {
        if (i >= size()) {
            ArrayList arrayList = new ArrayList(i);
            arrayList.addAll(this.b);
            return new r9(arrayList);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.o7, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        e();
        Object objRemove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        return h(objRemove);
    }

    private r9(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // com.google.android.gms.internal.measurement.o7, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
