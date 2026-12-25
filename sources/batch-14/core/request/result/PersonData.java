package core.request.result;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class PersonData {
    private List<PersonDetailInfo> actorDisplayList;
    private List<PersonDetailInfo> directorList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PersonData copy$default(PersonData personData, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = personData.directorList;
        }
        if ((i & 2) != 0) {
            list2 = personData.actorDisplayList;
        }
        return personData.copy(list, list2);
    }

    public final List<PersonDetailInfo> component1() {
        return this.directorList;
    }

    public final List<PersonDetailInfo> component2() {
        return this.actorDisplayList;
    }

    public final PersonData copy(List<PersonDetailInfo> list, List<PersonDetailInfo> list2) {
        return new PersonData(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PersonData)) {
            return false;
        }
        PersonData personData = (PersonData) obj;
        return k.a(this.directorList, personData.directorList) && k.a(this.actorDisplayList, personData.actorDisplayList);
    }

    public int hashCode() {
        List<PersonDetailInfo> list = this.directorList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<PersonDetailInfo> list2 = this.actorDisplayList;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "PersonData(directorList=" + this.directorList + ", actorDisplayList=" + this.actorDisplayList + ')';
    }

    public final List<PersonDetailInfo> getActorDisplayList() {
        return this.actorDisplayList;
    }

    public final List<PersonDetailInfo> getDirectorList() {
        return this.directorList;
    }

    public final void setActorDisplayList(List<PersonDetailInfo> list) {
        this.actorDisplayList = list;
    }

    public final void setDirectorList(List<PersonDetailInfo> list) {
        this.directorList = list;
    }

    public PersonData(List<PersonDetailInfo> list, List<PersonDetailInfo> list2) {
        this.directorList = list;
        this.actorDisplayList = list2;
    }
}
