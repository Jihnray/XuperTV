package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.AdRevenueConstants;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fn extends kotlin.jvm.internal.l implements ee.a {
    public final /* synthetic */ gn a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn(gn gnVar) {
        super(0);
        this.a = gnVar;
    }

    public final Object invoke() {
        HashMap map = new HashMap();
        gn gnVar = this.a;
        String strA = gnVar.a.a();
        if (strA != null) {
        }
        String strA2 = gnVar.b.a();
        if (strA2 != null) {
            map.put(AdRevenueConstants.PLUGIN_SUPPORTED_SOURCES_KEY, strA2);
        }
        return map;
    }
}
