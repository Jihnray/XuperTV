package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.ConfigProvider;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.zb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0272zb implements ConfigProvider {
    public final Y4 a;
    public final td.f b = td.g.a(new C0250yb(this));

    @Override // io.appmetrica.analytics.networktasks.internal.ConfigProvider
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final lh getConfig() {
        return (lh) this.b.getValue();
    }

    public C0272zb(Y4 y4) {
        this.a = y4;
    }
}
