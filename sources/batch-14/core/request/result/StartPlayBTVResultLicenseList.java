package core.request.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class StartPlayBTVResultLicenseList implements Serializable {
    private List<LicenseBTVData> licenseList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StartPlayBTVResultLicenseList copy$default(StartPlayBTVResultLicenseList startPlayBTVResultLicenseList, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = startPlayBTVResultLicenseList.licenseList;
        }
        return startPlayBTVResultLicenseList.copy(list);
    }

    public final List<LicenseBTVData> component1() {
        return this.licenseList;
    }

    public final StartPlayBTVResultLicenseList copy(List<LicenseBTVData> list) {
        return new StartPlayBTVResultLicenseList(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StartPlayBTVResultLicenseList) && k.a(this.licenseList, ((StartPlayBTVResultLicenseList) obj).licenseList);
    }

    public int hashCode() {
        List<LicenseBTVData> list = this.licenseList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "StartPlayBTVResultLicenseList(licenseList=" + this.licenseList + ')';
    }

    public final List<LicenseBTVData> getLicenseList() {
        return this.licenseList;
    }

    public final void setLicenseList(List<LicenseBTVData> list) {
        this.licenseList = list;
    }

    public StartPlayBTVResultLicenseList(List<LicenseBTVData> list) {
        this.licenseList = list;
    }
}
