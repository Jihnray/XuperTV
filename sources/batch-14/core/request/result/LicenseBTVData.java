package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class LicenseBTVData {
    private String license;
    private String tag;

    public static /* synthetic */ LicenseBTVData copy$default(LicenseBTVData licenseBTVData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = licenseBTVData.tag;
        }
        if ((i & 2) != 0) {
            str2 = licenseBTVData.license;
        }
        return licenseBTVData.copy(str, str2);
    }

    public final String component1() {
        return this.tag;
    }

    public final String component2() {
        return this.license;
    }

    public final LicenseBTVData copy(String str, String str2) {
        k.f(str, "tag");
        k.f(str2, "license");
        return new LicenseBTVData(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LicenseBTVData)) {
            return false;
        }
        LicenseBTVData licenseBTVData = (LicenseBTVData) obj;
        return k.a(this.tag, licenseBTVData.tag) && k.a(this.license, licenseBTVData.license);
    }

    public int hashCode() {
        return (this.tag.hashCode() * 31) + this.license.hashCode();
    }

    public String toString() {
        return "LicenseBTVData(tag=" + this.tag + ", license=" + this.license + ')';
    }

    public LicenseBTVData(String str, String str2) {
        k.f(str, "tag");
        k.f(str2, "license");
        this.tag = str;
        this.license = str2;
    }

    public final String getLicense() {
        return this.license;
    }

    public final String getTag() {
        return this.tag;
    }

    public final void setLicense(String str) {
        k.f(str, "<set-?>");
        this.license = str;
    }

    public final void setTag(String str) {
        k.f(str, "<set-?>");
        this.tag = str;
    }
}
