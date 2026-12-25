package io.appmetrica.analytics.impl;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class F1 implements InterfaceC0023ek {
    public static final E1 b = new E1();
    public static final int c = 1;
    public final s0 a;

    @Override // io.appmetrica.analytics.impl.InterfaceC0023ek
    public final void reportData(int i, Bundle bundle) {
        ((C1) this.a).a(bundle);
    }

    public F1(s0 s0Var) {
        this.a = s0Var;
    }
}
