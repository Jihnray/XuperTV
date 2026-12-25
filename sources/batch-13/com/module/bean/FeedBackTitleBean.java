package com.module.bean;

import core.request.result.FeedBackContactData;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FeedBackTitleBean implements MultiItemEntity {
    private String logo;
    private String name;

    public FeedBackTitleBean(String str, String str2) {
        k.f(str, "name");
        this.name = str;
        this.logo = str2;
    }

    public static /* synthetic */ FeedBackTitleBean copy$default(FeedBackTitleBean feedBackTitleBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = feedBackTitleBean.name;
        }
        if ((i & 2) != 0) {
            str2 = feedBackTitleBean.logo;
        }
        return feedBackTitleBean.copy(str, str2);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.logo;
    }

    public final FeedBackTitleBean copy(String str, String str2) {
        k.f(str, "name");
        return new FeedBackTitleBean(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedBackTitleBean)) {
            return false;
        }
        FeedBackTitleBean feedBackTitleBean = (FeedBackTitleBean) obj;
        return k.a(this.name, feedBackTitleBean.name) && k.a(this.logo, feedBackTitleBean.logo);
    }

    @Override // com.module.bean.MultiItemEntity
    public int getItemType() {
        return 1;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        String str = this.logo;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FeedBackTitleBean(name=" + this.name + ", logo=" + this.logo + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedBackTitleBean(FeedBackContactData feedBackContactData) {
        this(feedBackContactData.getName(), feedBackContactData.getLogo());
        k.f(feedBackContactData, "data");
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getName() {
        return this.name;
    }

    public final void setLogo(String str) {
        this.logo = str;
    }

    public final void setName(String str) {
        k.f(str, "<set-?>");
        this.name = str;
    }
}
