package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.C0093rb;
import io.appmetrica.analytics.impl.C0152u6;
import io.appmetrica.analytics.impl.Hb;
import io.appmetrica.analytics.impl.R5;
import io.appmetrica.analytics.impl.fo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CounterAttribute {
    private final C0152u6 a;

    public UserProfileUpdate<? extends fo> withDelta(double d) {
        return new UserProfileUpdate<>(new R5(this.a.c, d));
    }

    CounterAttribute(String str, C0093rb c0093rb, Hb hb) {
        this.a = new C0152u6(str, c0093rb, hb);
    }
}
