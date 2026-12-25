package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d {
    public final BillingClient a;
    public final LinkedHashSet b = new LinkedHashSet();

    public final void a(Object obj) {
        this.b.remove(obj);
        if (this.b.size() == 0) {
            this.a.endConnection();
        }
    }

    public d(BillingClient billingClient) {
        this.a = billingClient;
    }
}
