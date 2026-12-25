package core.request.result;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DevicesListData {
    private final List<DeviceData> deviceList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DevicesListData copy$default(DevicesListData devicesListData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = devicesListData.deviceList;
        }
        return devicesListData.copy(list);
    }

    public final List<DeviceData> component1() {
        return this.deviceList;
    }

    public final DevicesListData copy(List<DeviceData> list) {
        k.f(list, "deviceList");
        return new DevicesListData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DevicesListData) && k.a(this.deviceList, ((DevicesListData) obj).deviceList);
    }

    public int hashCode() {
        return this.deviceList.hashCode();
    }

    public String toString() {
        return "DevicesListData(deviceList=" + this.deviceList + ')';
    }

    public DevicesListData(List<DeviceData> list) {
        k.f(list, "deviceList");
        this.deviceList = list;
    }

    public final List<DeviceData> getDeviceList() {
        return this.deviceList;
    }
}
