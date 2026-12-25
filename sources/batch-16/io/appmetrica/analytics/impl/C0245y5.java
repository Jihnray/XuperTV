package io.appmetrica.analytics.impl;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.y5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0245y5 implements G8, T8 {
    public final M6 a;
    public final Set b;
    public final AtomicLong c;

    @Override // io.appmetrica.analytics.impl.T8
    public final void a() {
        this.c.set(this.a.a(this.b));
    }

    public final boolean b() {
        return this.c.get() > 0;
    }

    @Override // io.appmetrica.analytics.impl.T8
    public final void b(List<Integer> list) {
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (this.b.contains(Integer.valueOf(((Number) it.next()).intValue())) && (i = i + 1) < 0) {
                    ud.j.k();
                }
            }
        }
        this.c.addAndGet(-i);
    }

    public C0245y5(M6 m6) {
        this.a = m6;
        Set setD = ud.f0.d(new Integer[]{Integer.valueOf(cb.EVENT_CLIENT_EXTERNAL_ATTRIBUTION.a()), Integer.valueOf(cb.EVENT_TYPE_APP_UPDATE.a()), Integer.valueOf(cb.EVENT_TYPE_FIRST_ACTIVATION.a()), Integer.valueOf(cb.EVENT_TYPE_INIT.a()), Integer.valueOf(cb.EVENT_TYPE_SEND_AD_REVENUE_EVENT.a()), Integer.valueOf(cb.EVENT_TYPE_SEND_ECOMMERCE_EVENT.a()), Integer.valueOf(cb.EVENT_TYPE_SEND_REFERRER.a()), Integer.valueOf(cb.EVENT_TYPE_SEND_REVENUE_EVENT.a())});
        this.b = setD;
        this.c = new AtomicLong(m6.a(setD));
        m6.a(this);
    }

    @Override // io.appmetrica.analytics.impl.T8
    public final void a(List<Integer> list) {
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (this.b.contains(Integer.valueOf(((Number) it.next()).intValue())) && (i = i + 1) < 0) {
                    ud.j.k();
                }
            }
        }
        this.c.addAndGet(i);
    }
}
