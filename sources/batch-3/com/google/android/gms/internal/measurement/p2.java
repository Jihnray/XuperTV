package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class p2 extends m1 {
    private final r4.u a;

    @Override // com.google.android.gms.internal.measurement.n1
    public final int e() {
        return System.identityHashCode(this.a);
    }

    @Override // com.google.android.gms.internal.measurement.n1
    public final void j(String str, String str2, Bundle bundle, long j) {
        this.a.a(str, str2, bundle, j);
    }

    p2(r4.u uVar) {
        this.a = uVar;
    }
}
