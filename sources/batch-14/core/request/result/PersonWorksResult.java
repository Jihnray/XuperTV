package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class PersonWorksResult {
    private PersonWorksData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ PersonWorksResult copy$default(PersonWorksResult personWorksResult, String str, String str2, PersonWorksData personWorksData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = personWorksResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = personWorksResult.errorMessage;
        }
        if ((i & 4) != 0) {
            personWorksData = personWorksResult.data;
        }
        return personWorksResult.copy(str, str2, personWorksData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final PersonWorksData component3() {
        return this.data;
    }

    public final PersonWorksResult copy(String str, String str2, PersonWorksData personWorksData) {
        k.f(str, "returnCode");
        return new PersonWorksResult(str, str2, personWorksData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PersonWorksResult)) {
            return false;
        }
        PersonWorksResult personWorksResult = (PersonWorksResult) obj;
        return k.a(this.returnCode, personWorksResult.returnCode) && k.a(this.errorMessage, personWorksResult.errorMessage) && k.a(this.data, personWorksResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        PersonWorksData personWorksData = this.data;
        return iHashCode2 + (personWorksData != null ? personWorksData.hashCode() : 0);
    }

    public String toString() {
        return "PersonWorksResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public PersonWorksResult(String str, String str2, PersonWorksData personWorksData) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = personWorksData;
    }

    public final PersonWorksData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(PersonWorksData personWorksData) {
        this.data = personWorksData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
