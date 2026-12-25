package com.module.bean;

import java.util.List;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DefinitionBean {
    private final String quality;
    private int selectSourceIndex;
    private final List<SourceBean> sourceList;

    public DefinitionBean(String str, List<SourceBean> list, int i) {
        k.f(str, "quality");
        k.f(list, "sourceList");
        this.quality = str;
        this.sourceList = list;
        this.selectSourceIndex = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DefinitionBean copy$default(DefinitionBean definitionBean, String str, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = definitionBean.quality;
        }
        if ((i2 & 2) != 0) {
            list = definitionBean.sourceList;
        }
        if ((i2 & 4) != 0) {
            i = definitionBean.selectSourceIndex;
        }
        return definitionBean.copy(str, list, i);
    }

    public final String component1() {
        return this.quality;
    }

    public final List<SourceBean> component2() {
        return this.sourceList;
    }

    public final int component3() {
        return this.selectSourceIndex;
    }

    public final DefinitionBean copy(String str, List<SourceBean> list, int i) {
        k.f(str, "quality");
        k.f(list, "sourceList");
        return new DefinitionBean(str, list, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DefinitionBean)) {
            return false;
        }
        DefinitionBean definitionBean = (DefinitionBean) obj;
        return k.a(this.quality, definitionBean.quality) && k.a(this.sourceList, definitionBean.sourceList) && this.selectSourceIndex == definitionBean.selectSourceIndex;
    }

    public int hashCode() {
        return (((this.quality.hashCode() * 31) + this.sourceList.hashCode()) * 31) + this.selectSourceIndex;
    }

    public String toString() {
        return "DefinitionBean(quality=" + this.quality + ", sourceList=" + this.sourceList + ", selectSourceIndex=" + this.selectSourceIndex + ')';
    }

    public final String getQuality() {
        return this.quality;
    }

    public final SourceBean getSelectSource() {
        return this.sourceList.get(this.selectSourceIndex);
    }

    public final int getSelectSourceIndex() {
        return this.selectSourceIndex;
    }

    public final List<SourceBean> getSourceList() {
        return this.sourceList;
    }

    public final void setSelectSourceIndex(int i) {
        this.selectSourceIndex = i;
    }

    public /* synthetic */ DefinitionBean(String str, List list, int i, int i2, g gVar) {
        this(str, list, (i2 & 4) != 0 ? 0 : i);
    }
}
