package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SubTitleFileList implements Serializable {
    private boolean downloadError;
    private boolean downloadFinished;
    private String fileType;
    private String md5;
    private String url;

    public SubTitleFileList(String str, String str2, String str3, boolean z, boolean z2) {
        this.url = str;
        this.fileType = str2;
        this.md5 = str3;
        this.downloadFinished = z;
        this.downloadError = z2;
    }

    public static /* synthetic */ SubTitleFileList copy$default(SubTitleFileList subTitleFileList, String str, String str2, String str3, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = subTitleFileList.url;
        }
        if ((i & 2) != 0) {
            str2 = subTitleFileList.fileType;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = subTitleFileList.md5;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            z = subTitleFileList.downloadFinished;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = subTitleFileList.downloadError;
        }
        return subTitleFileList.copy(str, str4, str5, z3, z2);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.fileType;
    }

    public final String component3() {
        return this.md5;
    }

    public final boolean component4() {
        return this.downloadFinished;
    }

    public final boolean component5() {
        return this.downloadError;
    }

    public final SubTitleFileList copy(String str, String str2, String str3, boolean z, boolean z2) {
        return new SubTitleFileList(str, str2, str3, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubTitleFileList)) {
            return false;
        }
        SubTitleFileList subTitleFileList = (SubTitleFileList) obj;
        return k.a(this.url, subTitleFileList.url) && k.a(this.fileType, subTitleFileList.fileType) && k.a(this.md5, subTitleFileList.md5) && this.downloadFinished == subTitleFileList.downloadFinished && this.downloadError == subTitleFileList.downloadError;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.fileType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.md5;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        boolean z = this.downloadFinished;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode3 + r1) * 31;
        boolean z2 = this.downloadError;
        return i + (z2 ? 1 : z2);
    }

    public String toString() {
        return "SubTitleFileList(url=" + this.url + ", fileType=" + this.fileType + ", md5=" + this.md5 + ", downloadFinished=" + this.downloadFinished + ", downloadError=" + this.downloadError + ')';
    }

    public final boolean getDownloadError() {
        return this.downloadError;
    }

    public final boolean getDownloadFinished() {
        return this.downloadFinished;
    }

    public final String getFileType() {
        return this.fileType;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setDownloadError(boolean z) {
        this.downloadError = z;
    }

    public final void setDownloadFinished(boolean z) {
        this.downloadFinished = z;
    }

    public final void setFileType(String str) {
        this.fileType = str;
    }

    public final void setMd5(String str) {
        this.md5 = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public /* synthetic */ SubTitleFileList(String str, String str2, String str3, boolean z, boolean z2, int i, g gVar) {
        this(str, str2, str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
    }
}
