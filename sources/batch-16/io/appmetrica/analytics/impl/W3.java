package io.appmetrica.analytics.impl;

import android.content.Context;
import android.util.SparseArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class W3 extends Kc {
    public final We a;

    public W3(Context context) {
        this(new We(c4.l().c(context).b(context)));
    }

    public final void a(int i) {
        this.a.c(i);
    }

    public final int b() {
        return (int) this.a.a(-1L);
    }

    public final SparseArray<Jc> c() {
        return new SparseArray<>();
    }

    public W3(We we) {
        this.a = we;
    }
}
