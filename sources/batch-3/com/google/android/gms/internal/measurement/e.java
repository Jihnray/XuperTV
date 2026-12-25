package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class e implements Iterator {
    private int a = 0;
    final /* synthetic */ f b;

    e(f fVar) {
        this.b = fVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.b.r();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.a < this.b.r()) {
            f fVar = this.b;
            int i = this.a;
            this.a = i + 1;
            return fVar.s(i);
        }
        throw new NoSuchElementException("Out of bounds index: " + this.a);
    }
}
