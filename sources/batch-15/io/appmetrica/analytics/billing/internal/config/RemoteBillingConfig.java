package io.appmetrica.analytics.billing.internal.config;

import io.appmetrica.analytics.billing.impl.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RemoteBillingConfig {
    private final boolean a;
    private final BillingConfig b;

    public RemoteBillingConfig(boolean z, BillingConfig billingConfig) {
        this.a = z;
        this.b = billingConfig;
    }

    public final BillingConfig getConfig() {
        return this.b;
    }

    public final boolean getEnabled() {
        return this.a;
    }

    public String toString() {
        return "RemoteBillingConfig(enabled=" + this.a + ", config=" + this.b + ')';
    }

    public RemoteBillingConfig() {
        this(new t().a, new BillingConfig());
    }
}
