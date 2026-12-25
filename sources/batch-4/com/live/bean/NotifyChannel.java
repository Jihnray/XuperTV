package com.live.bean;

import core.request.result.Channel;
import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class NotifyChannel {
    private final ArrayList<Channel> channels;
    private final int playIndex;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NotifyChannel copy$default(NotifyChannel notifyChannel, int i, ArrayList arrayList, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = notifyChannel.playIndex;
        }
        if ((i2 & 2) != 0) {
            arrayList = notifyChannel.channels;
        }
        return notifyChannel.copy(i, arrayList);
    }

    public final int component1() {
        return this.playIndex;
    }

    public final ArrayList<Channel> component2() {
        return this.channels;
    }

    public final NotifyChannel copy(int i, ArrayList<Channel> arrayList) {
        k.f(arrayList, "channels");
        return new NotifyChannel(i, arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotifyChannel)) {
            return false;
        }
        NotifyChannel notifyChannel = (NotifyChannel) obj;
        return this.playIndex == notifyChannel.playIndex && k.a(this.channels, notifyChannel.channels);
    }

    public int hashCode() {
        return (this.playIndex * 31) + this.channels.hashCode();
    }

    public String toString() {
        return "NotifyChannel(playIndex=" + this.playIndex + ", channels=" + this.channels + ')';
    }

    public NotifyChannel(int i, ArrayList<Channel> arrayList) {
        k.f(arrayList, "channels");
        this.playIndex = i;
        this.channels = arrayList;
    }

    public final ArrayList<Channel> getChannels() {
        return this.channels;
    }

    public final int getPlayIndex() {
        return this.playIndex;
    }
}
