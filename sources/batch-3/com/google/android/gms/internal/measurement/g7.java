package com.google.android.gms.internal.measurement;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class g7 extends f7 {
    private final Object a;

    g7(Object obj) {
        this.a = obj;
    }

    @Override // com.google.android.gms.internal.measurement.f7
    public final Object a() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.f7
    public final boolean b() {
        return true;
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (obj instanceof g7) {
            return this.a.equals(((g7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.a + ")";
    }
}
