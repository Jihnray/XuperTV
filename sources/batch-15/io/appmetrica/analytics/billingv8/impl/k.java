package io.appmetrica.analytics.billingv8.impl;

import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PurchasesResponseListener;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k implements PurchasesResponseListener {
    public final UtilsProvider a;
    public final ee.a b;
    public final List c;
    public final List d;
    public final d e;
    public final n f;

    public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
        this.a.getWorkerExecutor().execute(new j(this, billingResult, list));
    }

    public k(UtilsProvider utilsProvider, ee.a aVar, List list, List list2, d dVar, n nVar) {
        this.a = utilsProvider;
        this.b = aVar;
        this.c = list;
        this.d = list2;
        this.e = dVar;
        this.f = nVar;
    }
}
