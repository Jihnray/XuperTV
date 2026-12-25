package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AreaCodeData {
    private String areaCode;

    public static /* synthetic */ AreaCodeData copy$default(AreaCodeData areaCodeData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = areaCodeData.areaCode;
        }
        return areaCodeData.copy(str);
    }

    public final String component1() {
        return this.areaCode;
    }

    public final AreaCodeData copy(String str) {
        k.f(str, "areaCode");
        return new AreaCodeData(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AreaCodeData) && k.a(this.areaCode, ((AreaCodeData) obj).areaCode);
    }

    public int hashCode() {
        return this.areaCode.hashCode();
    }

    public String toString() {
        return "AreaCodeData(areaCode=" + this.areaCode + ')';
    }

    public AreaCodeData(String str) {
        k.f(str, "areaCode");
        this.areaCode = str;
    }

    public final String getAreaCode() {
        return this.areaCode;
    }

    public final void setAreaCode(String str) {
        k.f(str, "<set-?>");
        this.areaCode = str;
    }
}
