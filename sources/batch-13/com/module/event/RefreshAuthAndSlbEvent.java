package com.module.event;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RefreshAuthAndSlbEvent {
    private final AuthAndSlbRefreshSource source;

    public RefreshAuthAndSlbEvent(AuthAndSlbRefreshSource authAndSlbRefreshSource) {
        k.f(authAndSlbRefreshSource, "source");
        this.source = authAndSlbRefreshSource;
    }

    public final AuthAndSlbRefreshSource getSource() {
        return this.source;
    }
}
