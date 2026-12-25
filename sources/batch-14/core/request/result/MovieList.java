package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MovieList implements Serializable {
    private String audioInfo;
    private String audioType;
    private String bitRateType;
    private String contentId;
    private String encodeFormat;
    private List<LicenseData> licenseList;
    private String quality;
    private String screenFormat;
    private String terminalType;
    private String type;
    private String videoFormat;
    private String videoType;
    private String volume;

    public MovieList(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List<LicenseData> list, String str12) {
        this.contentId = str;
        this.terminalType = str2;
        this.type = str3;
        this.audioType = str4;
        this.videoType = str5;
        this.screenFormat = str6;
        this.encodeFormat = str7;
        this.videoFormat = str8;
        this.bitRateType = str9;
        this.quality = str10;
        this.audioInfo = str11;
        this.licenseList = list;
        this.volume = str12;
    }

    public final String component1() {
        return this.contentId;
    }

    public final String component10() {
        return this.quality;
    }

    public final String component11() {
        return this.audioInfo;
    }

    public final List<LicenseData> component12() {
        return this.licenseList;
    }

    public final String component13() {
        return this.volume;
    }

    public final String component2() {
        return this.terminalType;
    }

    public final String component3() {
        return this.type;
    }

    public final String component4() {
        return this.audioType;
    }

    public final String component5() {
        return this.videoType;
    }

    public final String component6() {
        return this.screenFormat;
    }

    public final String component7() {
        return this.encodeFormat;
    }

    public final String component8() {
        return this.videoFormat;
    }

    public final String component9() {
        return this.bitRateType;
    }

    public final MovieList copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List<LicenseData> list, String str12) {
        return new MovieList(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, list, str12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MovieList)) {
            return false;
        }
        MovieList movieList = (MovieList) obj;
        return k.a(this.contentId, movieList.contentId) && k.a(this.terminalType, movieList.terminalType) && k.a(this.type, movieList.type) && k.a(this.audioType, movieList.audioType) && k.a(this.videoType, movieList.videoType) && k.a(this.screenFormat, movieList.screenFormat) && k.a(this.encodeFormat, movieList.encodeFormat) && k.a(this.videoFormat, movieList.videoFormat) && k.a(this.bitRateType, movieList.bitRateType) && k.a(this.quality, movieList.quality) && k.a(this.audioInfo, movieList.audioInfo) && k.a(this.licenseList, movieList.licenseList) && k.a(this.volume, movieList.volume);
    }

    public int hashCode() {
        String str = this.contentId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.terminalType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.audioType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.videoType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.screenFormat;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.encodeFormat;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.videoFormat;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.bitRateType;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.quality;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.audioInfo;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        List<LicenseData> list = this.licenseList;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        String str12 = this.volume;
        return iHashCode12 + (str12 != null ? str12.hashCode() : 0);
    }

    public String toString() {
        return "MovieList(contentId=" + this.contentId + ", terminalType=" + this.terminalType + ", type=" + this.type + ", audioType=" + this.audioType + ", videoType=" + this.videoType + ", screenFormat=" + this.screenFormat + ", encodeFormat=" + this.encodeFormat + ", videoFormat=" + this.videoFormat + ", bitRateType=" + this.bitRateType + ", quality=" + this.quality + ", audioInfo=" + this.audioInfo + ", licenseList=" + this.licenseList + ", volume=" + this.volume + ')';
    }

    public final String getAudioInfo() {
        return this.audioInfo;
    }

    public final String getAudioType() {
        return this.audioType;
    }

    public final String getBitRateType() {
        return this.bitRateType;
    }

    public final String getContentId() {
        return this.contentId;
    }

    public final String getEncodeFormat() {
        return this.encodeFormat;
    }

    public final List<LicenseData> getLicenseList() {
        return this.licenseList;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final String getScreenFormat() {
        return this.screenFormat;
    }

    public final String getTerminalType() {
        return this.terminalType;
    }

    public final String getType() {
        return this.type;
    }

    public final String getVideoFormat() {
        return this.videoFormat;
    }

    public final String getVideoType() {
        return this.videoType;
    }

    public final String getVolume() {
        return this.volume;
    }

    public final void setAudioInfo(String str) {
        this.audioInfo = str;
    }

    public final void setAudioType(String str) {
        this.audioType = str;
    }

    public final void setBitRateType(String str) {
        this.bitRateType = str;
    }

    public final void setContentId(String str) {
        this.contentId = str;
    }

    public final void setEncodeFormat(String str) {
        this.encodeFormat = str;
    }

    public final void setLicenseList(List<LicenseData> list) {
        this.licenseList = list;
    }

    public final void setQuality(String str) {
        this.quality = str;
    }

    public final void setScreenFormat(String str) {
        this.screenFormat = str;
    }

    public final void setTerminalType(String str) {
        this.terminalType = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setVideoFormat(String str) {
        this.videoFormat = str;
    }

    public final void setVideoType(String str) {
        this.videoType = str;
    }

    public final void setVolume(String str) {
        this.volume = str;
    }
}
