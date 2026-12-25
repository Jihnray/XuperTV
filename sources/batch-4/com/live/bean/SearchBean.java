package com.live.bean;

import core.request.result.Channel;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class SearchBean implements Comparable<SearchBean> {
    private Channel channel;
    private int i;
    private int pos;

    public SearchBean(int i, Channel channel, int i2) {
        k.f(channel, "channel");
        this.i = i;
        this.channel = channel;
        this.pos = i2;
    }

    @Override // java.lang.Comparable
    public int compareTo(SearchBean searchBean) {
        k.f(searchBean, "other");
        return this.i - searchBean.i;
    }

    public final Channel getChannel() {
        return this.channel;
    }

    public final int getI() {
        return this.i;
    }

    public final int getPos() {
        return this.pos;
    }

    public final void setChannel(Channel channel) {
        k.f(channel, "<set-?>");
        this.channel = channel;
    }

    public final void setI(int i) {
        this.i = i;
    }

    public final void setPos(int i) {
        this.pos = i;
    }

    public String toString() {
        return "SearchBean(i=" + this.i + ", channel=" + this.channel + ", pos=" + this.pos + ')';
    }
}
