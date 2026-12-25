package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class U3 {
    public final Bm a;
    public final U b;

    public final T3 a(HashMap map) {
        AdvertisingIdsHolder advertisingIdsHolderA;
        gm gmVarE = this.a.e();
        U u = this.b;
        synchronized (u) {
            advertisingIdsHolderA = u.a(new Yd());
        }
        return new T3(T3.a(gmVarE.d), T3.a(gmVarE.a), T3.a(gmVarE.b), T3.a(gmVarE.j), T3.a(gmVarE.i), T3.a(hb.a(Gm.a(gmVarE.k))), T3.a(hb.a(map)), new IdentifiersResult(advertisingIdsHolderA.getGoogle().mAdTrackingInfo == null ? null : advertisingIdsHolderA.getGoogle().mAdTrackingInfo.advId, advertisingIdsHolderA.getGoogle().mStatus, advertisingIdsHolderA.getGoogle().mErrorExplanation), new IdentifiersResult(advertisingIdsHolderA.getHuawei().mAdTrackingInfo == null ? null : advertisingIdsHolderA.getHuawei().mAdTrackingInfo.advId, advertisingIdsHolderA.getHuawei().mStatus, advertisingIdsHolderA.getHuawei().mErrorExplanation), new IdentifiersResult(advertisingIdsHolderA.getYandex().mAdTrackingInfo == null ? null : advertisingIdsHolderA.getYandex().mAdTrackingInfo.advId, advertisingIdsHolderA.getYandex().mStatus, advertisingIdsHolderA.getYandex().mErrorExplanation), T3.a(hb.a(gmVarE.h)), Jn.a(), gmVarE.o + ((long) gmVarE.z.a), T3.a(gmVarE.n.f), new Bundle());
    }

    public U3(Bm bm, U u) {
        this.a = bm;
        this.b = u;
    }
}
