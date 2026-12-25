package com.google.android.gms.measurement;

import a4.n;
import android.os.Bundle;
import com.google.android.gms.measurement.internal.p6;
import com.google.android.gms.measurement.internal.q4;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class b extends e {
    private final q4 a;
    private final p6 b;

    public b(q4 q4Var) {
        super(null);
        n.i(q4Var);
        this.a = q4Var;
        this.b = q4Var.I();
    }

    @Override // r4.w
    public final String a() {
        return this.b.V();
    }

    @Override // r4.w
    public final int b(String str) {
        this.b.Q(str);
        return 25;
    }

    @Override // r4.w
    public final long c() {
        return this.a.N().r0();
    }

    @Override // r4.w
    public final List d(String str, String str2) {
        return this.b.Z(str, str2);
    }

    @Override // r4.w
    public final Map e(String str, String str2, boolean z) {
        return this.b.a0(str, str2, z);
    }

    @Override // r4.w
    public final String f() {
        return this.b.W();
    }

    @Override // r4.w
    public final void g(Bundle bundle) {
        this.b.D(bundle);
    }

    @Override // r4.w
    public final void h(String str, String str2, Bundle bundle) {
        this.b.r(str, str2, bundle);
    }

    @Override // r4.w
    public final void i(String str) {
        this.a.y().l(str, this.a.c().elapsedRealtime());
    }

    @Override // r4.w
    public final String j() {
        return this.b.X();
    }

    @Override // r4.w
    public final String k() {
        return this.b.V();
    }

    @Override // r4.w
    public final void l(String str, String str2, Bundle bundle) {
        this.a.I().o(str, str2, bundle);
    }

    @Override // r4.w
    public final void m(String str) {
        this.a.y().m(str, this.a.c().elapsedRealtime());
    }
}
