package io.appmetrica.analytics.impl;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ue, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0159ue implements T8, InterfaceC0182ve {
    public final M6 a;
    public final AtomicLong b;

    @Override // io.appmetrica.analytics.impl.T8
    public final void a(List<Integer> list) {
        this.b.addAndGet(list.size());
    }

    @Override // io.appmetrica.analytics.impl.T8
    public final void b(List<Integer> list) {
        this.b.addAndGet(-list.size());
    }

    @Override // io.appmetrica.analytics.impl.T8
    public final void a() {
        this.b.set(this.a.b());
    }

    public final long b() {
        return this.b.get();
    }

    public C0159ue(M6 m6) {
        this.a = m6;
        this.b = new AtomicLong(m6.b());
        m6.a(this);
    }
}
