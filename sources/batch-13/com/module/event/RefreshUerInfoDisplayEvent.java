package com.module.event;

import kotlin.jvm.internal.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RefreshUerInfoDisplayEvent {
    private boolean userIdentityChanged;

    public RefreshUerInfoDisplayEvent() {
        this(false, 1, null);
    }

    public RefreshUerInfoDisplayEvent(boolean z) {
        this.userIdentityChanged = z;
    }

    public final boolean getUserIdentityChanged() {
        return this.userIdentityChanged;
    }

    public final void setUserIdentityChanged(boolean z) {
        this.userIdentityChanged = z;
    }

    public /* synthetic */ RefreshUerInfoDisplayEvent(boolean z, int i, g gVar) {
        this((i & 1) != 0 ? false : z);
    }
}
