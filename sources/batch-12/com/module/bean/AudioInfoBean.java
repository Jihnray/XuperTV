package com.module.bean;

import k2.a;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AudioInfoBean implements Comparable<AudioInfoBean> {
    private Integer audioPlayIndex;
    private final String contentId;
    private final String language;
    private final String quality;
    private final String transLanguage;

    public AudioInfoBean(String str, String str2, String str3, Integer num) {
        k.f(str, "contentId");
        k.f(str2, "quality");
        k.f(str3, "language");
        this.contentId = str;
        this.quality = str2;
        this.language = str3;
        this.audioPlayIndex = num;
        this.transLanguage = AudioInfoUtil.INSTANCE.getTranslateString(str3);
    }

    public static /* synthetic */ AudioInfoBean copy$default(AudioInfoBean audioInfoBean, String str, String str2, String str3, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = audioInfoBean.contentId;
        }
        if ((i & 2) != 0) {
            str2 = audioInfoBean.quality;
        }
        if ((i & 4) != 0) {
            str3 = audioInfoBean.language;
        }
        if ((i & 8) != 0) {
            num = audioInfoBean.audioPlayIndex;
        }
        return audioInfoBean.copy(str, str2, str3, num);
    }

    public final String component1() {
        return this.contentId;
    }

    public final String component2() {
        return this.quality;
    }

    public final String component3() {
        return this.language;
    }

    public final Integer component4() {
        return this.audioPlayIndex;
    }

    public final AudioInfoBean copy(String str, String str2, String str3, Integer num) {
        k.f(str, "contentId");
        k.f(str2, "quality");
        k.f(str3, "language");
        return new AudioInfoBean(str, str2, str3, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioInfoBean)) {
            return false;
        }
        AudioInfoBean audioInfoBean = (AudioInfoBean) obj;
        return k.a(this.contentId, audioInfoBean.contentId) && k.a(this.quality, audioInfoBean.quality) && k.a(this.language, audioInfoBean.language) && k.a(this.audioPlayIndex, audioInfoBean.audioPlayIndex);
    }

    public int hashCode() {
        int iHashCode = ((((this.contentId.hashCode() * 31) + this.quality.hashCode()) * 31) + this.language.hashCode()) * 31;
        Integer num = this.audioPlayIndex;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "AudioInfoBean(contentId=" + this.contentId + ", quality=" + this.quality + ", language=" + this.language + ", audioPlayIndex=" + this.audioPlayIndex + ')';
    }

    @Override // java.lang.Comparable
    public int compareTo(AudioInfoBean audioInfoBean) {
        k.f(audioInfoBean, "other");
        if (k.a(this.language, audioInfoBean.language)) {
            return 0;
        }
        for (String str : a.a.a().f()) {
            if (k.a(this.language, str)) {
                return -1;
            }
            if (k.a(audioInfoBean.language, str)) {
                return 1;
            }
        }
        return 0;
    }

    public final Integer getAudioPlayIndex() {
        return this.audioPlayIndex;
    }

    public final String getContentId() {
        return this.contentId;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final String getTransLanguage() {
        return this.transLanguage;
    }

    public final void setAudioPlayIndex(Integer num) {
        this.audioPlayIndex = num;
    }

    public /* synthetic */ AudioInfoBean(String str, String str2, String str3, Integer num, int i, g gVar) {
        this(str, str2, str3, (i & 8) != 0 ? null : num);
    }
}
