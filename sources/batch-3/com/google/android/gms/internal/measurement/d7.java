package com.google.android.gms.internal.measurement;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class d7 extends f7 {
    static final d7 a = new d7();

    private d7() {
    }

    @Override // com.google.android.gms.internal.measurement.f7
    public final boolean b() {
        return false;
    }

    public final boolean equals(@CheckForNull Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }

    @Override // com.google.android.gms.internal.measurement.f7
    public final Object a() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }
}
