package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.ResultReceiver;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.v4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0174v4 implements g4 {
    public final Context a;
    public final y4 b;
    public final ResultReceiver c;

    public final void a(Q5 q5, C0066q4 c0066q4) {
        this.b.a(c0066q4.b);
        this.b.a(q5, this);
    }

    public final y4 b() {
        return this.b;
    }

    public final Context c() {
        return this.a;
    }

    public final ResultReceiver d() {
        return this.c;
    }

    public C0174v4(Context context, y4 y4Var, C0066q4 c0066q4) {
        this.a = context;
        this.b = y4Var;
        this.c = c0066q4.c;
        y4Var.a(this);
    }

    public final void a(T3 t3) {
        C6.a(this.c, t3);
    }

    public final void a() {
        this.b.b(this);
    }
}
