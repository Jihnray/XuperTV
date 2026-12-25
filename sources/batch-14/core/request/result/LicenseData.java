package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class LicenseData {
    private String license;
    private String tag;

    public static /* synthetic */ LicenseData copy$default(LicenseData licenseData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = licenseData.tag;
        }
        if ((i & 2) != 0) {
            str2 = licenseData.license;
        }
        return licenseData.copy(str, str2);
    }

    public final String component1() {
        return this.tag;
    }

    public final String component2() {
        return this.license;
    }

    public final LicenseData copy(String str, String str2) {
        k.f(str, "tag");
        k.f(str2, "license");
        return new LicenseData(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LicenseData)) {
            return false;
        }
        LicenseData licenseData = (LicenseData) obj;
        return k.a(this.tag, licenseData.tag) && k.a(this.license, licenseData.license);
    }

    public int hashCode() {
        return (this.tag.hashCode() * 31) + this.license.hashCode();
    }

    public String toString() {
        return "LicenseData(tag=" + this.tag + ", license=" + this.license + ')';
    }

    public LicenseData(String str, String str2) {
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
