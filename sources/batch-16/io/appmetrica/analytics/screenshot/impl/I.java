package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class I implements InterfaceC0293i {
    public final ClientContext a;
    public final U b;

    @Override // io.appmetrica.analytics.screenshot.impl.InterfaceC0293i
    public final List<T> a() {
        return ud.j.h(new T[]{new C0305v(this.a, this.b), new g0(this.a, this.b)});
    }

    public I(ClientContext clientContext, U u) {
        this.a = clientContext;
        this.b = u;
    }
}
