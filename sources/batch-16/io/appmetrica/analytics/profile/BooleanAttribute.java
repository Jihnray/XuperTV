package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.C0126t4;
import io.appmetrica.analytics.impl.C0152u6;
import io.appmetrica.analytics.impl.Ci;
import io.appmetrica.analytics.impl.Y2;
import io.appmetrica.analytics.impl.Yk;
import io.appmetrica.analytics.impl.fo;
import io.appmetrica.analytics.impl.k2;
import io.appmetrica.analytics.impl.to;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class BooleanAttribute {
    private final C0152u6 a;

    public UserProfileUpdate<? extends fo> withValue(boolean z) {
        C0152u6 c0152u6 = this.a;
        return new UserProfileUpdate<>(new Y2(c0152u6.c, z, c0152u6.a, new C0126t4(c0152u6.b)));
    }

    public UserProfileUpdate<? extends fo> withValueIfUndefined(boolean z) {
        C0152u6 c0152u6 = this.a;
        return new UserProfileUpdate<>(new Y2(c0152u6.c, z, c0152u6.a, new Yk(c0152u6.b)));
    }

    public UserProfileUpdate<? extends fo> withValueReset() {
        C0152u6 c0152u6 = this.a;
        return new UserProfileUpdate<>(new Ci(3, c0152u6.c, c0152u6.a, c0152u6.b));
    }

    BooleanAttribute(String str, to toVar, k2 k2Var) {
        this.a = new C0152u6(str, toVar, k2Var);
    }
}
