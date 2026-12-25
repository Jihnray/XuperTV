package com.module.event;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class LockMonitorEvent {
    private boolean isLock;
    private Object lockedChannel;

    public final Object getLockedChannel() {
        return this.lockedChannel;
    }

    public final boolean isLock() {
        return this.isLock;
    }

    public final void setLock(boolean z) {
        this.isLock = z;
    }

    public final void setLockedChannel(Object obj) {
        this.lockedChannel = obj;
    }

    public LockMonitorEvent(Object obj, boolean z) {
        this.lockedChannel = obj;
        this.isLock = z;
    }
}
