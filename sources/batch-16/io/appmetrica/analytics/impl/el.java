package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceProduct;
import io.appmetrica.analytics.ecommerce.ECommerceReferrer;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class el extends ECommerceEvent {
    public final If a;
    public final C0255yg b;
    public final c8 c;

    public el(ECommerceProduct eCommerceProduct, ECommerceReferrer eCommerceReferrer) {
        this(new If(eCommerceProduct), eCommerceReferrer == null ? null : new C0255yg(eCommerceReferrer), new fl());
    }

    public final String getPublicDescription() {
        return "shown product details info";
    }

    public final c8 a() {
        return this.c;
    }

    public final List<Ei> toProto() {
        return (List) this.c.fromModel(this);
    }

    public final String toString() {
        return "ShownProductDetailInfoEvent{product=" + this.a + ", referrer=" + this.b + ", converter=" + this.c + '}';
    }

    public el(If r1, C0255yg c0255yg, c8 c8Var) {
        this.a = r1;
        this.b = c0255yg;
        this.c = c8Var;
    }
}
