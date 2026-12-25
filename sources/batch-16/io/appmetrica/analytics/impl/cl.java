package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceProduct;
import io.appmetrica.analytics.ecommerce.ECommerceScreen;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cl extends ECommerceEvent {
    public final If a;
    public final dj b;
    public final c8 c;

    public cl(ECommerceProduct eCommerceProduct, ECommerceScreen eCommerceScreen) {
        this(new If(eCommerceProduct), new dj(eCommerceScreen), new dl());
    }

    public final String getPublicDescription() {
        return "shown product card info";
    }

    public cl(If r1, dj djVar, c8 c8Var) {
        this.a = r1;
        this.b = djVar;
        this.c = c8Var;
    }

    public final c8 a() {
        return this.c;
    }

    public final List<Ei> toProto() {
        return (List) this.c.fromModel(this);
    }

    public final String toString() {
        return "ShownProductCardInfoEvent{product=" + this.a + ", screen=" + this.b + ", converter=" + this.c + '}';
    }
}
