package com.module.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FeedBackTimeBean implements MultiItemEntity {
    private String time;

    public static /* synthetic */ FeedBackTimeBean copy$default(FeedBackTimeBean feedBackTimeBean, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = feedBackTimeBean.time;
        }
        return feedBackTimeBean.copy(str);
    }

    public final String component1() {
        return this.time;
    }

    public final FeedBackTimeBean copy(String str) {
        k.f(str, "time");
        return new FeedBackTimeBean(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FeedBackTimeBean) && k.a(this.time, ((FeedBackTimeBean) obj).time);
    }

    @Override // com.module.bean.MultiItemEntity
    public int getItemType() {
        return 3;
    }

    public int hashCode() {
        return this.time.hashCode();
    }

    public String toString() {
        return "FeedBackTimeBean(time=" + this.time + ')';
    }

    public FeedBackTimeBean(String str) {
        k.f(str, "time");
        this.time = str;
    }

    public final String getTime() {
        return this.time;
    }

    public final void setTime(String str) {
        k.f(str, "<set-?>");
        this.time = str;
    }
}
