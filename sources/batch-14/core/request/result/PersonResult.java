package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class PersonResult {
    private PersonData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ PersonResult copy$default(PersonResult personResult, String str, String str2, PersonData personData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = personResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = personResult.errorMessage;
        }
        if ((i & 4) != 0) {
            personData = personResult.data;
        }
        return personResult.copy(str, str2, personData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final PersonData component3() {
        return this.data;
    }

    public final PersonResult copy(String str, String str2, PersonData personData) {
        k.f(str, "returnCode");
        return new PersonResult(str, str2, personData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PersonResult)) {
            return false;
        }
        PersonResult personResult = (PersonResult) obj;
        return k.a(this.returnCode, personResult.returnCode) && k.a(this.errorMessage, personResult.errorMessage) && k.a(this.data, personResult.data);
    }

    public int hashCode() {
        int iHashCode = this.returnCode.hashCode() * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        PersonData personData = this.data;
        return iHashCode2 + (personData != null ? personData.hashCode() : 0);
    }

    public String toString() {
        return "PersonResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public PersonResult(String str, String str2, PersonData personData) {
        k.f(str, "returnCode");
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = personData;
    }

    public final PersonData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(PersonData personData) {
        this.data = personData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        k.f(str, "<set-?>");
        this.returnCode = str;
    }
}
