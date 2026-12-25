package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tb extends AbstractList implements RandomAccess, s9 {
    private final s9 a;

    @Override // com.google.android.gms.internal.measurement.s9
    public final s9 g() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.s9
    public final void C(e8 e8Var) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.measurement.s9
    public final List a() {
        return this.a.a();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return ((r9) this.a).get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new sb(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new rb(this, i);
    }

    @Override // com.google.android.gms.internal.measurement.s9
    public final Object q(int i) {
        return this.a.q(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    public tb(s9 s9Var) {
        this.a = s9Var;
    }
}
