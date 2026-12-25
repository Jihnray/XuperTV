package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.BlockingExecutor;
import io.appmetrica.analytics.coreutils.internal.network.UserAgent;
import io.appmetrica.analytics.networktasks.BuildConfig;
import io.appmetrica.analytics.networktasks.internal.AESRSARequestBodyEncrypter;
import io.appmetrica.analytics.networktasks.internal.AllHostsExponentialBackoffPolicy;
import io.appmetrica.analytics.networktasks.internal.DefaultResponseValidityChecker;
import io.appmetrica.analytics.networktasks.internal.ExponentialBackoffDataHolder;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Wd {
    public static final Wd a = new Wd();
    public static final LinkedHashMap b = new LinkedHashMap();
    public static final String c = UserAgent.getFor("io.appmetrica.analytics", BuildConfig.VERSION_NAME, BuildConfig.BUILD_NUMBER);

    public final synchronized ExponentialBackoffDataHolder a(Ud ud) {
        Object exponentialBackoffDataHolder;
        LinkedHashMap linkedHashMap = b;
        exponentialBackoffDataHolder = linkedHashMap.get(ud);
        if (exponentialBackoffDataHolder == null) {
            exponentialBackoffDataHolder = new ExponentialBackoffDataHolder(new C0227xa(C0026oa.I.y(), ud), ud.name());
            linkedHashMap.put(ud, exponentialBackoffDataHolder);
        }
        return (ExponentialBackoffDataHolder) exponentialBackoffDataHolder;
    }

    public static final NetworkTask a(Y4 y4) {
        AESRSARequestBodyEncrypter aESRSARequestBodyEncrypter = new AESRSARequestBodyEncrypter();
        ah ahVar = new ah(aESRSARequestBodyEncrypter);
        C0272zb c0272zb = new C0272zb(y4);
        return new NetworkTask(new BlockingExecutor(), new q5(y4.a), new AllHostsExponentialBackoffPolicy(a.a(Ud.REPORT)), new C0185vh(y4, ahVar, c0272zb, new FullUrlFormer(ahVar, c0272zb), new RequestDataHolder(), new ResponseDataHolder(new DefaultResponseValidityChecker()), y4.i(), y4.p(), y4.u(), aESRSARequestBodyEncrypter), ud.j.b(new lo()), c);
    }
}
