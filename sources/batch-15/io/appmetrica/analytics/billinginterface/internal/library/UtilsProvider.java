package io.appmetrica.analytics.billinginterface.internal.library;

import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoManager;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoSender;
import io.appmetrica.analytics.billinginterface.internal.update.UpdatePolicy;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface UtilsProvider {
    BillingInfoManager getBillingInfoManager();

    BillingInfoSender getBillingInfoSender();

    Executor getUiExecutor();

    UpdatePolicy getUpdatePolicy();

    Executor getWorkerExecutor();
}
