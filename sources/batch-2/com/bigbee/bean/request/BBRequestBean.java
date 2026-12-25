package com.bigbee.bean.request;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class BBRequestBean {
    private BBEventRequestBean data;

    public static /* synthetic */ BBRequestBean copy$default(BBRequestBean bBRequestBean, BBEventRequestBean bBEventRequestBean, int i, Object obj) {
        if ((i & 1) != 0) {
            bBEventRequestBean = bBRequestBean.data;
        }
        return bBRequestBean.copy(bBEventRequestBean);
    }

    public final BBEventRequestBean component1() {
        return this.data;
    }

    public final BBRequestBean copy(BBEventRequestBean bBEventRequestBean) {
        k.f(bBEventRequestBean, "data");
        return new BBRequestBean(bBEventRequestBean);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BBRequestBean) && k.a(this.data, ((BBRequestBean) obj).data);
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return "BBRequestBean(data=" + this.data + ')';
    }

    public BBRequestBean(BBEventRequestBean bBEventRequestBean) {
        k.f(bBEventRequestBean, "data");
        this.data = bBEventRequestBean;
    }

    public final BBEventRequestBean getData() {
        return this.data;
    }

    public final void setData(BBEventRequestBean bBEventRequestBean) {
        k.f(bBEventRequestBean, "<set-?>");
        this.data = bBEventRequestBean;
    }
}
