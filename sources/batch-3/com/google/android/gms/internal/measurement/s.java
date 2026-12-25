package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class s implements Iterator {
    private int a = 0;
    final /* synthetic */ u b;

    s(u uVar) {
        this.b = uVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.b.a.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i = this.a;
        if (i >= this.b.a.length()) {
            throw new NoSuchElementException();
        }
        this.a = i + 1;
        return new u(String.valueOf(i));
    }
}
