package com.module.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FeedBackContactBean implements MultiItemEntity {
    private String contact;
    private String name;

    public static /* synthetic */ FeedBackContactBean copy$default(FeedBackContactBean feedBackContactBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = feedBackContactBean.contact;
        }
        if ((i & 2) != 0) {
            str2 = feedBackContactBean.name;
        }
        return feedBackContactBean.copy(str, str2);
    }

    public final String component1() {
        return this.contact;
    }

    public final String component2() {
        return this.name;
    }

    public final FeedBackContactBean copy(String str, String str2) {
        k.f(str, "contact");
        k.f(str2, "name");
        return new FeedBackContactBean(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedBackContactBean)) {
            return false;
        }
        FeedBackContactBean feedBackContactBean = (FeedBackContactBean) obj;
        return k.a(this.contact, feedBackContactBean.contact) && k.a(this.name, feedBackContactBean.name);
    }

    @Override // com.module.bean.MultiItemEntity
    public int getItemType() {
        return 2;
    }

    public int hashCode() {
        return (this.contact.hashCode() * 31) + this.name.hashCode();
    }

    public String toString() {
        return "FeedBackContactBean(contact=" + this.contact + ", name=" + this.name + ')';
    }

    public FeedBackContactBean(String str, String str2) {
        k.f(str, "contact");
        k.f(str2, "name");
        this.contact = str;
        this.name = str2;
    }

    public final String getContact() {
        return this.contact;
    }

    public final String getName() {
        return this.name;
    }

    public final void setContact(String str) {
        k.f(str, "<set-?>");
        this.contact = str;
    }

    public final void setName(String str) {
        k.f(str, "<set-?>");
        this.name = str;
    }
}
