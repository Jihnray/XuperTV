package md;

import io.appmetrica.analytics.billing.impl.j;
import io.appmetrica.analytics.billinginterface.internal.ProductInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ j a;
    public final /* synthetic */ ProductInfo b;

    public /* synthetic */ a(j jVar, ProductInfo productInfo) {
        this.a = jVar;
        this.b = productInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j.a(this.a, this.b);
    }
}
