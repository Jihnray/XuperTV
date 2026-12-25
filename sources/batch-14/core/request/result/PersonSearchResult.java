package core.request.result;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class PersonSearchResult {
    private List<PersonDetailInfo> personList;
    private int totalSize;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PersonSearchResult copy$default(PersonSearchResult personSearchResult, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = personSearchResult.totalSize;
        }
        if ((i2 & 2) != 0) {
            list = personSearchResult.personList;
        }
        return personSearchResult.copy(i, list);
    }

    public final int component1() {
        return this.totalSize;
    }

    public final List<PersonDetailInfo> component2() {
        return this.personList;
    }

    public final PersonSearchResult copy(int i, List<PersonDetailInfo> list) {
        return new PersonSearchResult(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PersonSearchResult)) {
            return false;
        }
        PersonSearchResult personSearchResult = (PersonSearchResult) obj;
        return this.totalSize == personSearchResult.totalSize && k.a(this.personList, personSearchResult.personList);
    }

    public int hashCode() {
        int i = this.totalSize * 31;
        List<PersonDetailInfo> list = this.personList;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "PersonSearchResult(totalSize=" + this.totalSize + ", personList=" + this.personList + ')';
    }

    public final List<PersonDetailInfo> getPersonList() {
        return this.personList;
    }

    public final int getTotalSize() {
        return this.totalSize;
    }

    public final void setPersonList(List<PersonDetailInfo> list) {
        this.personList = list;
    }

    public final void setTotalSize(int i) {
        this.totalSize = i;
    }

    public PersonSearchResult(int i, List<PersonDetailInfo> list) {
        this.totalSize = i;
        this.personList = list;
    }
}
