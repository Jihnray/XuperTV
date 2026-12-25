package io.appmetrica.analytics.screenshot.impl;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class V {
    public final List a;

    public final void a(C0296l c0296l) {
        for (T t : this.a) {
            C0297m c0297m = null;
            if (c0296l != null) {
                C0296l c0296l2 = Boolean.valueOf(c0296l.a).booleanValue() ? c0296l : null;
                if (c0296l2 != null) {
                    c0297m = c0296l2.b;
                }
            }
            t.a(c0297m);
        }
    }

    public V(InterfaceC0293i interfaceC0293i) {
        this.a = interfaceC0293i.a();
    }
}
