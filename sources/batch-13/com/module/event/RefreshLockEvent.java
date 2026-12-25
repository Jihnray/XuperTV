package com.module.event;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RefreshLockEvent {
    private boolean isLocked;

    public final boolean isLocked() {
        return this.isLocked;
    }

    public final void setLocked(boolean z) {
        this.isLocked = z;
    }

    public RefreshLockEvent(boolean z) {
        this.isLocked = z;
    }
}
