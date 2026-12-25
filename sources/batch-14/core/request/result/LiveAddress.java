package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class LiveAddress implements Serializable {
    private String AVFormat;
    private String cdnType;
    private String license;
    private String playCode;
    private String quality;
    private String tag;

    public static /* synthetic */ LiveAddress copy$default(LiveAddress liveAddress, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = liveAddress.playCode;
        }
        if ((i & 2) != 0) {
            str2 = liveAddress.cdnType;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = liveAddress.quality;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = liveAddress.license;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = liveAddress.AVFormat;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = liveAddress.tag;
        }
        return liveAddress.copy(str, str7, str8, str9, str10, str6);
    }

    public final String component1() {
        return this.playCode;
    }

    public final String component2() {
        return this.cdnType;
    }

    public final String component3() {
        return this.quality;
    }

    public final String component4() {
        return this.license;
    }

    public final String component5() {
        return this.AVFormat;
    }

    public final String component6() {
        return this.tag;
    }

    public final LiveAddress copy(String str, String str2, String str3, String str4, String str5, String str6) {
        k.f(str4, "license");
        k.f(str6, "tag");
        return new LiveAddress(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveAddress)) {
            return false;
        }
        LiveAddress liveAddress = (LiveAddress) obj;
        return k.a(this.playCode, liveAddress.playCode) && k.a(this.cdnType, liveAddress.cdnType) && k.a(this.quality, liveAddress.quality) && k.a(this.license, liveAddress.license) && k.a(this.AVFormat, liveAddress.AVFormat) && k.a(this.tag, liveAddress.tag);
    }

    public int hashCode() {
        String str = this.playCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cdnType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.quality;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.license.hashCode()) * 31;
        String str4 = this.AVFormat;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.tag.hashCode();
    }

    public String toString() {
        return "LiveAddress(playCode=" + this.playCode + ", cdnType=" + this.cdnType + ", quality=" + this.quality + ", license=" + this.license + ", AVFormat=" + this.AVFormat + ", tag=" + this.tag + ')';
    }

    public LiveAddress(String str, String str2, String str3, String str4, String str5, String str6) {
        k.f(str4, "license");
        k.f(str6, "tag");
        this.playCode = str;
        this.cdnType = str2;
        this.quality = str3;
        this.license = str4;
        this.AVFormat = str5;
        this.tag = str6;
    }

    public final String getAVFormat() {
        return this.AVFormat;
    }

    public final String getCdnType() {
        return this.cdnType;
    }

    public final String getLicense() {
        return this.license;
    }

    public final String getPlayCode() {
        return this.playCode;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final String getTag() {
        return this.tag;
    }

    public final void setAVFormat(String str) {
        this.AVFormat = str;
    }

    public final void setCdnType(String str) {
        this.cdnType = str;
    }

    public final void setLicense(String str) {
        k.f(str, "<set-?>");
        this.license = str;
    }

    public final void setPlayCode(String str) {
        this.playCode = str;
    }

    public final void setQuality(String str) {
        this.quality = str;
    }

    public final void setTag(String str) {
        k.f(str, "<set-?>");
        this.tag = str;
    }
}
