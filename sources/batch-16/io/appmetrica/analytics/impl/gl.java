package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceScreen;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gl extends ECommerceEvent {
    public final dj a;
    public final c8 b;

    public gl(ECommerceScreen eCommerceScreen) {
        this(new dj(eCommerceScreen), new hl());
    }

    public final String getPublicDescription() {
        return "shown screen info";
    }

    public gl(dj djVar, c8 c8Var) {
        this.a = djVar;
        this.b = c8Var;
    }

    public final c8 a() {
        return this.b;
    }

    public final List<Ei> toProto() {
        return (List) this.b.fromModel(this);
    }

    public final String toString() {
        return "ShownScreenInfoEvent{screen=" + this.a + ", converter=" + this.b + '}';
    }
}
