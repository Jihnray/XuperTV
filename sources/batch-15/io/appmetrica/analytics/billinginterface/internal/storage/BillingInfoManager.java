package io.appmetrica.analytics.billinginterface.internal.storage;

import io.appmetrica.analytics.billinginterface.internal.BillingInfo;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface BillingInfoManager {
    BillingInfo get(String str);

    boolean isFirstInappCheckOccurred();

    void markFirstInappCheckOccurred();

    void update(Map<String, BillingInfo> map);
}
