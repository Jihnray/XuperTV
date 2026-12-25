package com.google.android.gms.measurement.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class s implements Iterator {
    final Iterator a;
    final /* synthetic */ t b;

    s(t tVar) {
        this.b = tVar;
        this.a = tVar.a.keySet().iterator();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final String next() {
        return (String) this.a.next();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
