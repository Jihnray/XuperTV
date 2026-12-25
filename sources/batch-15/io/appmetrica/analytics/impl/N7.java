package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfo;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class N7 {
    public final U a;
    public final b2 b;

    public N7(U u, b2 b2Var) {
        this.a = u;
        this.b = b2Var;
    }

    public final String a() {
        AdvertisingIdsHolder advertisingIdsHolder;
        byte[] bArrDigest;
        U u = this.a;
        Kn kn = new Kn(5, 500);
        synchronized (u) {
            try {
                u.a(kn, true).get();
            } catch (InterruptedException | ExecutionException unused) {
            }
            advertisingIdsHolder = u.k;
        }
        AdTrackingInfoResult yandex = advertisingIdsHolder.getYandex();
        if (!yandex.isValid()) {
            String id2 = this.b.getAppSetId().getId();
            if (id2 != null && id2.length() != 0) {
                try {
                    UUID.fromString(id2);
                    if (!kotlin.jvm.internal.k.a(id2, "00000000-0000-0000-0000-000000000000")) {
                        return me.l.m(id2, "-", "", false, 4, null);
                    }
                } catch (Throwable unused2) {
                }
            }
            return me.l.m(UUID.randomUUID().toString(), "-", "", false, 4, null).toLowerCase(Locale.US);
        }
        AdTrackingInfo adTrackingInfo = yandex.mAdTrackingInfo;
        kotlin.jvm.internal.k.c(adTrackingInfo);
        String str = adTrackingInfo.advId;
        kotlin.jvm.internal.k.c(str);
        try {
            bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes(me.d.b));
        } catch (NoSuchAlgorithmException unused3) {
            bArrDigest = new byte[0];
        }
        return StringUtils.toHexString(bArrDigest);
    }

    public N7() {
        this(oa.k().c(), oa.k().d());
    }
}
