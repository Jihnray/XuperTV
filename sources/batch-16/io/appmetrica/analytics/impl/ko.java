package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceConfiguration;
import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceProvider;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ko implements lm {
    public final UtilityServiceProvider a;

    public final void a(gm gmVar) {
        this.a.updateConfiguration(new UtilityServiceConfiguration(gmVar.v, gmVar.u));
    }

    public ko(UtilityServiceProvider utilityServiceProvider) {
        this.a = utilityServiceProvider;
    }
}
