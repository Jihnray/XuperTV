package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AddFavoriteResult implements Serializable {
    private FavIdData data;
    private String errorMessage;
    private String returnCode;

    public static /* synthetic */ AddFavoriteResult copy$default(AddFavoriteResult addFavoriteResult, String str, String str2, FavIdData favIdData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = addFavoriteResult.returnCode;
        }
        if ((i & 2) != 0) {
            str2 = addFavoriteResult.errorMessage;
        }
        if ((i & 4) != 0) {
            favIdData = addFavoriteResult.data;
        }
        return addFavoriteResult.copy(str, str2, favIdData);
    }

    public final String component1() {
        return this.returnCode;
    }

    public final String component2() {
        return this.errorMessage;
    }

    public final FavIdData component3() {
        return this.data;
    }

    public final AddFavoriteResult copy(String str, String str2, FavIdData favIdData) {
        return new AddFavoriteResult(str, str2, favIdData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddFavoriteResult)) {
            return false;
        }
        AddFavoriteResult addFavoriteResult = (AddFavoriteResult) obj;
        return k.a(this.returnCode, addFavoriteResult.returnCode) && k.a(this.errorMessage, addFavoriteResult.errorMessage) && k.a(this.data, addFavoriteResult.data);
    }

    public int hashCode() {
        String str = this.returnCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        FavIdData favIdData = this.data;
        return iHashCode2 + (favIdData != null ? favIdData.hashCode() : 0);
    }

    public String toString() {
        return "AddFavoriteResult(returnCode=" + this.returnCode + ", errorMessage=" + this.errorMessage + ", data=" + this.data + ')';
    }

    public final FavIdData getData() {
        return this.data;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }

    public final void setData(FavIdData favIdData) {
        this.data = favIdData;
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public final void setReturnCode(String str) {
        this.returnCode = str;
    }

    public AddFavoriteResult(String str, String str2, FavIdData favIdData) {
        this.returnCode = str;
        this.errorMessage = str2;
        this.data = favIdData;
    }
}
