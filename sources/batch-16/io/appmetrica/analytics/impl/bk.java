package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentModuleReporter;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleCounterReport;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bk implements ServiceComponentModuleReporter {
    public final Y4 a;
    public final C0165uk b;

    public bk(Y4 y4, C0165uk c0165uk) {
        this.a = y4;
        this.b = c0165uk;
    }

    public final void handleReport(ServiceModuleCounterReport serviceModuleCounterReport) {
        this.b.getClass();
        this.a.a(C0165uk.a(serviceModuleCounterReport));
    }

    public /* synthetic */ bk(Y4 y4, C0165uk c0165uk, int i, kotlin.jvm.internal.g gVar) {
        this(y4, (i & 2) != 0 ? new C0165uk() : c0165uk);
    }
}
