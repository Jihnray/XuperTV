package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceOrder;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.oe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0029oe extends ECommerceEvent {
    public static final int d = 6;
    public static final int e = 7;
    public final int a;
    public final C0073qe b;
    public final c8 c;

    public C0029oe(int i, ECommerceOrder eCommerceOrder) {
        this(i, new C0073qe(eCommerceOrder), new C0051pe());
    }

    public final String getPublicDescription() {
        return "order info";
    }

    public C0029oe(int i, C0073qe c0073qe, c8 c8Var) {
        this.a = i;
        this.b = c0073qe;
        this.c = c8Var;
    }

    public final c8 a() {
        return this.c;
    }

    public final List<Ei> toProto() {
        return (List) this.c.fromModel(this);
    }

    public final String toString() {
        return "OrderInfoEvent{eventType=" + this.a + ", order=" + this.b + ", converter=" + this.c + '}';
    }
}
