package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.C0126t4;
import io.appmetrica.analytics.impl.C0152u6;
import io.appmetrica.analytics.impl.Hb;
import io.appmetrica.analytics.impl.Xm;
import io.appmetrica.analytics.impl.Ym;
import io.appmetrica.analytics.impl.Zk;
import io.appmetrica.analytics.impl.b8;
import io.appmetrica.analytics.impl.fo;
import io.appmetrica.analytics.impl.n4;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class FirstPartyDataTelegramLoginSha256Attribute {
    private final C0152u6 a = new C0152u6("appmetrica_1pd_telegram_sha256", new b8(), new Hb(new n4(100)));
    private final Zk b;

    public UserProfileUpdate<? extends fo> withTelegramLoginValues(String... strArr) {
        return withTelegramLoginValues(Arrays.asList(strArr));
    }

    public UserProfileUpdate<? extends fo> withTelegramLoginValues(Iterable<String> iterable) {
        String str = this.a.c;
        ArrayList arrayListA = this.b.a(iterable);
        Ym ym = new Ym(200, "First party data telegram logins attribute", PublicLogger.getAnonymousInstance());
        C0152u6 c0152u6 = this.a;
        return new UserProfileUpdate<>(new Xm(str, arrayListA, 10, ym, c0152u6.a, new C0126t4(c0152u6.b)));
    }

    FirstPartyDataTelegramLoginSha256Attribute(Zk zk) {
        this.b = zk;
    }
}
