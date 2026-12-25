package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.event.CounterReportApi;
import io.appmetrica.analytics.modulesapi.internal.service.event.ModuleEventServiceHandlerReporter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Wc implements ModuleEventServiceHandlerReporter {
    public final boolean a;
    public final l9 b;
    public final Q5 c;

    @Override // io.appmetrica.analytics.modulesapi.internal.service.event.ModuleEventServiceHandlerReporter
    public final boolean isMain() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.event.ModuleEventServiceHandlerReporter
    public final void report(CounterReportApi counterReportApi) {
        Q5 q5D = Q5.d(this.c);
        q5D.d = counterReportApi.getType();
        q5D.e = counterReportApi.getCustomType();
        q5D.setName(counterReportApi.getName());
        String value = counterReportApi.getValue();
        if (value != null) {
            q5D.setValue(value);
        }
        byte[] valueBytes = counterReportApi.getValueBytes();
        if (valueBytes != null) {
            q5D.setValueBytes(valueBytes);
        }
        q5D.g = counterReportApi.getBytesTruncated();
        l9 l9Var = this.b;
        l9Var.a(q5D, Sk.a(l9Var.c.b(q5D), q5D.i));
    }

    public Wc(boolean z, l9 l9Var, Q5 q5) {
        this.a = z;
        this.b = l9Var;
        this.c = q5;
    }
}
