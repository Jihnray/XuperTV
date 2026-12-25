package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class u7 extends w7 {
    private int a = 0;
    private final int b;
    final /* synthetic */ e8 c;

    u7(e8 e8Var) {
        this.c = e8Var;
        this.b = e8Var.h();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.b;
    }

    @Override // com.google.android.gms.internal.measurement.y7
    public final byte b() {
        int i = this.a;
        if (i >= this.b) {
            throw new NoSuchElementException();
        }
        this.a = i + 1;
        return this.c.f(i);
    }
}
