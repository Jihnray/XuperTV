package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MosaicChannelBean {
    private Integer audioTrackInx;
    private String channelCode;
    private String language;

    public static /* synthetic */ MosaicChannelBean copy$default(MosaicChannelBean mosaicChannelBean, String str, Integer num, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mosaicChannelBean.language;
        }
        if ((i & 2) != 0) {
            num = mosaicChannelBean.audioTrackInx;
        }
        if ((i & 4) != 0) {
            str2 = mosaicChannelBean.channelCode;
        }
        return mosaicChannelBean.copy(str, num, str2);
    }

    public final String component1() {
        return this.language;
    }

    public final Integer component2() {
        return this.audioTrackInx;
    }

    public final String component3() {
        return this.channelCode;
    }

    public final MosaicChannelBean copy(String str, Integer num, String str2) {
        return new MosaicChannelBean(str, num, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MosaicChannelBean)) {
            return false;
        }
        MosaicChannelBean mosaicChannelBean = (MosaicChannelBean) obj;
        return k.a(this.language, mosaicChannelBean.language) && k.a(this.audioTrackInx, mosaicChannelBean.audioTrackInx) && k.a(this.channelCode, mosaicChannelBean.channelCode);
    }

    public int hashCode() {
        String str = this.language;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.audioTrackInx;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.channelCode;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "MosaicChannelBean(language=" + this.language + ", audioTrackInx=" + this.audioTrackInx + ", channelCode=" + this.channelCode + ')';
    }

    public final Integer getAudioTrackInx() {
        return this.audioTrackInx;
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final void setAudioTrackInx(Integer num) {
        this.audioTrackInx = num;
    }

    public final void setChannelCode(String str) {
        this.channelCode = str;
    }

    public final void setLanguage(String str) {
        this.language = str;
    }

    public MosaicChannelBean(String str, Integer num, String str2) {
        this.language = str;
        this.audioTrackInx = num;
        this.channelCode = str2;
    }
}
