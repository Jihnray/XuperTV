package com.module.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ColumnPosterBean {
    private int columnId;
    private String iconUrl;
    private String logoUrl;
    private String stageUrl;

    public static /* synthetic */ ColumnPosterBean copy$default(ColumnPosterBean columnPosterBean, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = columnPosterBean.columnId;
        }
        if ((i2 & 2) != 0) {
            str = columnPosterBean.logoUrl;
        }
        if ((i2 & 4) != 0) {
            str2 = columnPosterBean.stageUrl;
        }
        if ((i2 & 8) != 0) {
            str3 = columnPosterBean.iconUrl;
        }
        return columnPosterBean.copy(i, str, str2, str3);
    }

    public final int component1() {
        return this.columnId;
    }

    public final String component2() {
        return this.logoUrl;
    }

    public final String component3() {
        return this.stageUrl;
    }

    public final String component4() {
        return this.iconUrl;
    }

    public final ColumnPosterBean copy(int i, String str, String str2, String str3) {
        k.f(str, "logoUrl");
        k.f(str2, "stageUrl");
        k.f(str3, "iconUrl");
        return new ColumnPosterBean(i, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColumnPosterBean)) {
            return false;
        }
        ColumnPosterBean columnPosterBean = (ColumnPosterBean) obj;
        return this.columnId == columnPosterBean.columnId && k.a(this.logoUrl, columnPosterBean.logoUrl) && k.a(this.stageUrl, columnPosterBean.stageUrl) && k.a(this.iconUrl, columnPosterBean.iconUrl);
    }

    public int hashCode() {
        return (((((this.columnId * 31) + this.logoUrl.hashCode()) * 31) + this.stageUrl.hashCode()) * 31) + this.iconUrl.hashCode();
    }

    public String toString() {
        return "ColumnPosterBean(columnId=" + this.columnId + ", logoUrl=" + this.logoUrl + ", stageUrl=" + this.stageUrl + ", iconUrl=" + this.iconUrl + ')';
    }

    public ColumnPosterBean(int i, String str, String str2, String str3) {
        k.f(str, "logoUrl");
        k.f(str2, "stageUrl");
        k.f(str3, "iconUrl");
        this.columnId = i;
        this.logoUrl = str;
        this.stageUrl = str2;
        this.iconUrl = str3;
    }

    public final int getColumnId() {
        return this.columnId;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getStageUrl() {
        return this.stageUrl;
    }

    public final void setColumnId(int i) {
        this.columnId = i;
    }

    public final void setIconUrl(String str) {
        k.f(str, "<set-?>");
        this.iconUrl = str;
    }

    public final void setLogoUrl(String str) {
        k.f(str, "<set-?>");
        this.logoUrl = str;
    }

    public final void setStageUrl(String str) {
        k.f(str, "<set-?>");
        this.stageUrl = str;
    }
}
