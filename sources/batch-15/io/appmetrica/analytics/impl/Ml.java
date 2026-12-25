package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.StartupParamsCallback;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Ml extends HashMap {
    public Ml() {
        put(Kl.UNKNOWN, StartupParamsCallback.Reason.UNKNOWN);
        put(Kl.NETWORK, StartupParamsCallback.Reason.NETWORK);
        put(Kl.PARSE, StartupParamsCallback.Reason.INVALID_RESPONSE);
    }
}
