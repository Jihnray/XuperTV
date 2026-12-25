package com.dcs.bean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ExtraData {
    private boolean tdc;

    public static /* synthetic */ ExtraData copy$default(ExtraData extraData, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = extraData.tdc;
        }
        return extraData.copy(z);
    }

    public final boolean component1() {
        return this.tdc;
    }

    public final ExtraData copy(boolean z) {
        return new ExtraData(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ExtraData) && this.tdc == ((ExtraData) obj).tdc;
    }

    public int hashCode() {
        boolean z = this.tdc;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    public String toString() {
        return "ExtraData(tdc=" + this.tdc + ')';
    }

    public final boolean getTdc() {
        return this.tdc;
    }

    public final void setTdc(boolean z) {
        this.tdc = z;
    }

    public ExtraData(boolean z) {
        this.tdc = z;
    }
}
