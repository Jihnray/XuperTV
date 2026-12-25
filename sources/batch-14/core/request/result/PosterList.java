package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class PosterList implements Serializable {
    private String channelCode;
    private String fileType;
    private String fileUrl;

    public static /* synthetic */ PosterList copy$default(PosterList posterList, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = posterList.channelCode;
        }
        if ((i & 2) != 0) {
            str2 = posterList.fileType;
        }
        if ((i & 4) != 0) {
            str3 = posterList.fileUrl;
        }
        return posterList.copy(str, str2, str3);
    }

    public final String component1() {
        return this.channelCode;
    }

    public final String component2() {
        return this.fileType;
    }

    public final String component3() {
        return this.fileUrl;
    }

    public final PosterList copy(String str, String str2, String str3) {
        k.f(str2, "fileType");
        k.f(str3, "fileUrl");
        return new PosterList(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PosterList)) {
            return false;
        }
        PosterList posterList = (PosterList) obj;
        return k.a(this.channelCode, posterList.channelCode) && k.a(this.fileType, posterList.fileType) && k.a(this.fileUrl, posterList.fileUrl);
    }

    public int hashCode() {
        String str = this.channelCode;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.fileType.hashCode()) * 31) + this.fileUrl.hashCode();
    }

    public String toString() {
        return "PosterList(channelCode=" + this.channelCode + ", fileType=" + this.fileType + ", fileUrl=" + this.fileUrl + ')';
    }

    public PosterList(String str, String str2, String str3) {
        k.f(str2, "fileType");
        k.f(str3, "fileUrl");
        this.channelCode = str;
        this.fileType = str2;
        this.fileUrl = str3;
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final String getFileType() {
        return this.fileType;
    }

    public final String getFileUrl() {
        return this.fileUrl;
    }

    public final void setChannelCode(String str) {
        this.channelCode = str;
    }

    public final void setFileType(String str) {
        k.f(str, "<set-?>");
        this.fileType = str;
    }

    public final void setFileUrl(String str) {
        k.f(str, "<set-?>");
        this.fileUrl = str;
    }
}
