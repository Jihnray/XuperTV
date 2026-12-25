package com.module.bean;

import java.util.List;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SourceBean {
    private final List<AudioInfoBean> audioInfoList;
    private final String audioTag;
    private final String contentId;
    private final boolean hasLicense;
    private int selectAudio;

    public SourceBean(String str, String str2, List<AudioInfoBean> list, boolean z, int i) {
        k.f(str, "contentId");
        k.f(str2, "audioTag");
        k.f(list, "audioInfoList");
        this.contentId = str;
        this.audioTag = str2;
        this.audioInfoList = list;
        this.hasLicense = z;
        this.selectAudio = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SourceBean copy$default(SourceBean sourceBean, String str, String str2, List list, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sourceBean.contentId;
        }
        if ((i2 & 2) != 0) {
            str2 = sourceBean.audioTag;
        }
        String str3 = str2;
        if ((i2 & 4) != 0) {
            list = sourceBean.audioInfoList;
        }
        List list2 = list;
        if ((i2 & 8) != 0) {
            z = sourceBean.hasLicense;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            i = sourceBean.selectAudio;
        }
        return sourceBean.copy(str, str3, list2, z2, i);
    }

    public final String component1() {
        return this.contentId;
    }

    public final String component2() {
        return this.audioTag;
    }

    public final List<AudioInfoBean> component3() {
        return this.audioInfoList;
    }

    public final boolean component4() {
        return this.hasLicense;
    }

    public final int component5() {
        return this.selectAudio;
    }

    public final SourceBean copy(String str, String str2, List<AudioInfoBean> list, boolean z, int i) {
        k.f(str, "contentId");
        k.f(str2, "audioTag");
        k.f(list, "audioInfoList");
        return new SourceBean(str, str2, list, z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SourceBean)) {
            return false;
        }
        SourceBean sourceBean = (SourceBean) obj;
        return k.a(this.contentId, sourceBean.contentId) && k.a(this.audioTag, sourceBean.audioTag) && k.a(this.audioInfoList, sourceBean.audioInfoList) && this.hasLicense == sourceBean.hasLicense && this.selectAudio == sourceBean.selectAudio;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public int hashCode() {
        int iHashCode = ((((this.contentId.hashCode() * 31) + this.audioTag.hashCode()) * 31) + this.audioInfoList.hashCode()) * 31;
        boolean z = this.hasLicense;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + this.selectAudio;
    }

    public String toString() {
        return "SourceBean(contentId=" + this.contentId + ", audioTag=" + this.audioTag + ", audioInfoList=" + this.audioInfoList + ", hasLicense=" + this.hasLicense + ", selectAudio=" + this.selectAudio + ')';
    }

    public final String getAllLangStr() {
        StringBuilder sb = new StringBuilder();
        List<AudioInfoBean> list = this.audioInfoList;
        int size = list.size() - 1;
        if (size >= 0) {
            int i = 0;
            while (true) {
                sb.append(list.get(i).getTransLanguage());
                if (i < this.audioInfoList.size() - 1) {
                    sb.append(" ");
                }
                if (i == size) {
                    break;
                }
                i++;
            }
        }
        String string = sb.toString();
        k.e(string, "sb.toString()");
        return string;
    }

    public final List<AudioInfoBean> getAudioInfoList() {
        return this.audioInfoList;
    }

    public final String getAudioTag() {
        return this.audioTag;
    }

    public final String getContentId() {
        return this.contentId;
    }

    public final boolean getHasLicense() {
        return this.hasLicense;
    }

    public final AudioInfoBean getSelectAduio() {
        int i = this.selectAudio;
        if (i < 0 || i >= this.audioInfoList.size()) {
            return null;
        }
        return this.audioInfoList.get(this.selectAudio);
    }

    public final int getSelectAudio() {
        return this.selectAudio;
    }

    public final void setSelectAudio(int i) {
        this.selectAudio = i;
    }

    public /* synthetic */ SourceBean(String str, String str2, List list, boolean z, int i, int i2, g gVar) {
        this(str, str2, list, (i2 & 8) != 0 ? true : z, (i2 & 16) != 0 ? 0 : i);
    }
}
