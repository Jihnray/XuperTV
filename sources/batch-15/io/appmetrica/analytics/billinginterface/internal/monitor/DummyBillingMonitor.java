package io.appmetrica.analytics.billinginterface.internal.monitor;

import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DummyBillingMonitor implements BillingMonitor {
    @Override // io.appmetrica.analytics.billinginterface.internal.config.BillingConfigChangedListener
    public void onBillingConfigChanged(BillingConfig billingConfig) {
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.monitor.BillingMonitor
    public void onSessionResumed() {
    }
}
