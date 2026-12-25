package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.C0093rb;
import io.appmetrica.analytics.impl.C0126t4;
import io.appmetrica.analytics.impl.C0152u6;
import io.appmetrica.analytics.impl.Ci;
import io.appmetrica.analytics.impl.Hb;
import io.appmetrica.analytics.impl.Yk;
import io.appmetrica.analytics.impl.fo;
import io.appmetrica.analytics.impl.ge;
import io.appmetrica.analytics.impl.n4;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class NumberAttribute {
    private final C0152u6 a;

    public UserProfileUpdate<? extends fo> withValue(double d) {
        return new UserProfileUpdate<>(new ge(this.a.c, d, new C0093rb(), new C0126t4(new Hb(new n4(100)))));
    }

    public UserProfileUpdate<? extends fo> withValueIfUndefined(double d) {
        return new UserProfileUpdate<>(new ge(this.a.c, d, new C0093rb(), new Yk(new Hb(new n4(100)))));
    }

    public UserProfileUpdate<? extends fo> withValueReset() {
        return new UserProfileUpdate<>(new Ci(1, this.a.c, new C0093rb(), new Hb(new n4(100))));
    }

    NumberAttribute(String str, C0093rb c0093rb, Hb hb) {
        this.a = new C0152u6(str, c0093rb, hb);
    }
}
