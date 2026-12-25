package core.request.result;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class PersonWorksData {
    private List<PersonWorksInfo> itemList;
    private int totalSize;
    private String version;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PersonWorksData copy$default(PersonWorksData personWorksData, String str, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = personWorksData.version;
        }
        if ((i2 & 2) != 0) {
            i = personWorksData.totalSize;
        }
        if ((i2 & 4) != 0) {
            list = personWorksData.itemList;
        }
        return personWorksData.copy(str, i, list);
    }

    public final String component1() {
        return this.version;
    }

    public final int component2() {
        return this.totalSize;
    }

    public final List<PersonWorksInfo> component3() {
        return this.itemList;
    }

    public final PersonWorksData copy(String str, int i, List<PersonWorksInfo> list) {
        return new PersonWorksData(str, i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PersonWorksData)) {
            return false;
        }
        PersonWorksData personWorksData = (PersonWorksData) obj;
        return k.a(this.version, personWorksData.version) && this.totalSize == personWorksData.totalSize && k.a(this.itemList, personWorksData.itemList);
    }

    public int hashCode() {
        String str = this.version;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.totalSize) * 31;
        List<PersonWorksInfo> list = this.itemList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "PersonWorksData(version=" + this.version + ", totalSize=" + this.totalSize + ", itemList=" + this.itemList + ')';
    }

    public final List<PersonWorksInfo> getItemList() {
        return this.itemList;
    }

    public final int getTotalSize() {
        return this.totalSize;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setItemList(List<PersonWorksInfo> list) {
        this.itemList = list;
    }

    public final void setTotalSize(int i) {
        this.totalSize = i;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public PersonWorksData(String str, int i, List<PersonWorksInfo> list) {
        this.version = str;
        this.totalSize = i;
        this.itemList = list;
    }
}
