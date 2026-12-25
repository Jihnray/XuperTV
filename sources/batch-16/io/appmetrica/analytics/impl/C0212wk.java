package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentModuleConfig;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentModuleReporter;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleReporterComponentContext;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.wk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0212wk implements ServiceModuleReporterComponentContext {
    public final bk a;
    public final ak b;

    public final ak a() {
        return this.b;
    }

    public final bk b() {
        return this.a;
    }

    public final ServiceComponentModuleConfig getConfig() {
        return this.b;
    }

    public final ServiceComponentModuleReporter getReporter() {
        return this.a;
    }

    public C0212wk(Y4 y4, C0044p4 c0044p4) {
        this.a = new bk(y4, null, 2, null);
        this.b = new ak(c0044p4);
    }
}
