package com.bigbee.bean;

import p0.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ServerTime {
    private long timestamp;

    public static /* synthetic */ ServerTime copy$default(ServerTime serverTime, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = serverTime.timestamp;
        }
        return serverTime.copy(j);
    }

    public final long component1() {
        return this.timestamp;
    }

    public final ServerTime copy(long j) {
        return new ServerTime(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ServerTime) && this.timestamp == ((ServerTime) obj).timestamp;
    }

    public int hashCode() {
        return a.a(this.timestamp);
    }

    public String toString() {
        return "ServerTime(timestamp=" + this.timestamp + ')';
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public ServerTime(long j) {
        this.timestamp = j;
    }
}
