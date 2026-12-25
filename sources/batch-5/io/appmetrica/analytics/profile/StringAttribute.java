package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.Ci;
import io.appmetrica.analytics.impl.Mn;
import io.appmetrica.analytics.impl.Yk;
import io.appmetrica.analytics.impl.Ym;
import io.appmetrica.analytics.impl.Zm;
import io.appmetrica.analytics.impl.fo;
import io.appmetrica.analytics.impl.k2;
import io.appmetrica.analytics.impl.t4;
import io.appmetrica.analytics.impl.to;
import io.appmetrica.analytics.impl.u6;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class StringAttribute {
    private final Mn a;
    private final u6 b;

    public UserProfileUpdate<? extends fo> withValue(String str) {
        u6 u6Var = this.b;
        return new UserProfileUpdate<>(new Zm(u6Var.c, str, this.a, u6Var.a, new t4(u6Var.b)));
    }

    public UserProfileUpdate<? extends fo> withValueIfUndefined(String str) {
        u6 u6Var = this.b;
        return new UserProfileUpdate<>(new Zm(u6Var.c, str, this.a, u6Var.a, new Yk(u6Var.b)));
    }

    public UserProfileUpdate<? extends fo> withValueReset() {
        u6 u6Var = this.b;
        return new UserProfileUpdate<>(new Ci(0, u6Var.c, u6Var.a, u6Var.b));
    }

    StringAttribute(String str, Ym ym, to toVar, k2 k2Var) {
        this.b = new u6(str, toVar, k2Var);
        this.a = ym;
    }
}
