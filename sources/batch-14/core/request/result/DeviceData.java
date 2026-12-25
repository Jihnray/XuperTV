package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DeviceData {
    private final String deviceName;
    private boolean isSelected;
    private final String loginCountry;
    private final String loginTime;
    private final String loginType;
    private final String sn;

    public static /* synthetic */ DeviceData copy$default(DeviceData deviceData, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deviceData.deviceName;
        }
        if ((i & 2) != 0) {
            str2 = deviceData.loginCountry;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = deviceData.loginTime;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = deviceData.loginType;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = deviceData.sn;
        }
        return deviceData.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.deviceName;
    }

    public final String component2() {
        return this.loginCountry;
    }

    public final String component3() {
        return this.loginTime;
    }

    public final String component4() {
        return this.loginType;
    }

    public final String component5() {
        return this.sn;
    }

    public final DeviceData copy(String str, String str2, String str3, String str4, String str5) {
        k.f(str5, "sn");
        return new DeviceData(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceData)) {
            return false;
        }
        DeviceData deviceData = (DeviceData) obj;
        return k.a(this.deviceName, deviceData.deviceName) && k.a(this.loginCountry, deviceData.loginCountry) && k.a(this.loginTime, deviceData.loginTime) && k.a(this.loginType, deviceData.loginType) && k.a(this.sn, deviceData.sn);
    }

    public int hashCode() {
        String str = this.deviceName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.loginCountry;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.loginTime;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.loginType;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.sn.hashCode();
    }

    public String toString() {
        return "DeviceData(deviceName=" + this.deviceName + ", loginCountry=" + this.loginCountry + ", loginTime=" + this.loginTime + ", loginType=" + this.loginType + ", sn=" + this.sn + ')';
    }

    public DeviceData(String str, String str2, String str3, String str4, String str5) {
        k.f(str5, "sn");
        this.deviceName = str;
        this.loginCountry = str2;
        this.loginTime = str3;
        this.loginType = str4;
        this.sn = str5;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final String getLoginCountry() {
        return this.loginCountry;
    }

    public final String getLoginTime() {
        return this.loginTime;
    }

    public final String getLoginType() {
        return this.loginType;
    }

    public final String getSn() {
        return this.sn;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }
}
