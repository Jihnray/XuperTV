package com.module.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RecordSubtitleInfoBean {
    private String subTitleLanguage;
    private int subtitleIndex;

    public static /* synthetic */ RecordSubtitleInfoBean copy$default(RecordSubtitleInfoBean recordSubtitleInfoBean, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = recordSubtitleInfoBean.subtitleIndex;
        }
        if ((i2 & 2) != 0) {
            str = recordSubtitleInfoBean.subTitleLanguage;
        }
        return recordSubtitleInfoBean.copy(i, str);
    }

    public final int component1() {
        return this.subtitleIndex;
    }

    public final String component2() {
        return this.subTitleLanguage;
    }

    public final RecordSubtitleInfoBean copy(int i, String str) {
        k.f(str, "subTitleLanguage");
        return new RecordSubtitleInfoBean(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecordSubtitleInfoBean)) {
            return false;
        }
        RecordSubtitleInfoBean recordSubtitleInfoBean = (RecordSubtitleInfoBean) obj;
        return this.subtitleIndex == recordSubtitleInfoBean.subtitleIndex && k.a(this.subTitleLanguage, recordSubtitleInfoBean.subTitleLanguage);
    }

    public int hashCode() {
        return (this.subtitleIndex * 31) + this.subTitleLanguage.hashCode();
    }

    public String toString() {
        return "RecordSubtitleInfoBean(subtitleIndex=" + this.subtitleIndex + ", subTitleLanguage=" + this.subTitleLanguage + ')';
    }

    public RecordSubtitleInfoBean(int i, String str) {
        k.f(str, "subTitleLanguage");
        this.subtitleIndex = i;
        this.subTitleLanguage = str;
    }

    public final String getSubTitleLanguage() {
        return this.subTitleLanguage;
    }

    public final int getSubtitleIndex() {
        return this.subtitleIndex;
    }

    public final void setSubTitleLanguage(String str) {
        k.f(str, "<set-?>");
        this.subTitleLanguage = str;
    }

    public final void setSubtitleIndex(int i) {
        this.subtitleIndex = i;
    }
}
