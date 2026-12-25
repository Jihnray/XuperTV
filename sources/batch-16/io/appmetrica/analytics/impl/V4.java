package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class V4 extends U4 {
    @Override // io.appmetrica.analytics.impl.U4
    public final boolean b(int i) {
        return i < 113;
    }

    @Override // io.appmetrica.analytics.impl.U4
    public final void c() {
        Xe xe = this.a.c;
        try {
            Vk vk = new Vk(xe, "background");
            Long lA = vk.c.a(Vk.d);
            if (lA != null) {
                vk.a(Vk.d, Long.valueOf(TimeUnit.SECONDS.toMillis(lA.longValue())));
            }
            Long lA2 = vk.c.a(Vk.e);
            if (lA2 != null) {
                vk.a(Vk.e, Long.valueOf(TimeUnit.SECONDS.toMillis(lA2.longValue())));
            }
        } catch (Throwable unused) {
        }
        try {
            Vk vk2 = new Vk(xe, ia.g);
            Long lA3 = vk2.c.a(Vk.d);
            if (lA3 != null) {
                vk2.a(Vk.d, Long.valueOf(TimeUnit.SECONDS.toMillis(lA3.longValue())));
            }
            Long lA4 = vk2.c.a(Vk.e);
            if (lA4 != null) {
                vk2.a(Vk.e, Long.valueOf(TimeUnit.SECONDS.toMillis(lA4.longValue())));
            }
        } catch (Throwable unused2) {
        }
    }

    public V4(Y4 y4) {
        super(y4);
    }
}
