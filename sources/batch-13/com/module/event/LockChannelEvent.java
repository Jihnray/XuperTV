package com.module.event;

import core.request.result.Channel;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class LockChannelEvent {
    private Channel channel;

    public LockChannelEvent(Channel channel) {
        k.f(channel, "channel");
        this.channel = channel;
    }

    public final Channel getChannel() {
        return this.channel;
    }

    public final void setChannel(Channel channel) {
        k.f(channel, "<set-?>");
        this.channel = channel;
    }
}
