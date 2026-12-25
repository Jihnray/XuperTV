package com.module.bean;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class TabBean {
    private int defaultIconResId;
    private String titleStr;

    public TabBean(String str, int i) {
        k.f(str, "titleStr");
        this.titleStr = str;
        this.defaultIconResId = i;
    }

    public static /* synthetic */ TabBean copy$default(TabBean tabBean, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = tabBean.titleStr;
        }
        if ((i2 & 2) != 0) {
            i = tabBean.defaultIconResId;
        }
        return tabBean.copy(str, i);
    }

    public final String component1() {
        return this.titleStr;
    }

    public final int component2() {
        return this.defaultIconResId;
    }

    public final TabBean copy(String str, int i) {
        k.f(str, "titleStr");
        return new TabBean(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TabBean)) {
            return false;
        }
        TabBean tabBean = (TabBean) obj;
        return k.a(this.titleStr, tabBean.titleStr) && this.defaultIconResId == tabBean.defaultIconResId;
    }

    public int hashCode() {
        return (this.titleStr.hashCode() * 31) + this.defaultIconResId;
    }

    public String toString() {
        return "TabBean(titleStr=" + this.titleStr + ", defaultIconResId=" + this.defaultIconResId + ')';
    }

    public /* synthetic */ TabBean(String str, int i, int i2, g gVar) {
        this(str, (i2 & 2) != 0 ? -1 : i);
    }

    public final int getDefaultIconResId() {
        return this.defaultIconResId;
    }

    public final String getTitleStr() {
        return this.titleStr;
    }

    public final void setDefaultIconResId(int i) {
        this.defaultIconResId = i;
    }

    public final void setTitleStr(String str) {
        k.f(str, "<set-?>");
        this.titleStr = str;
    }
}
