package com.bigbee.bean.request;

import java.util.ArrayList;
import kotlin.jvm.internal.k;
import p0.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class CastDeviceDiscovery {
    private String cast_ver;
    private ArrayList<Device> devices;
    private long duration;
    private boolean isConnectToWifi;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CastDeviceDiscovery copy$default(CastDeviceDiscovery castDeviceDiscovery, String str, long j, ArrayList arrayList, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = castDeviceDiscovery.cast_ver;
        }
        if ((i & 2) != 0) {
            j = castDeviceDiscovery.duration;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            arrayList = castDeviceDiscovery.devices;
        }
        ArrayList arrayList2 = arrayList;
        if ((i & 8) != 0) {
            z = castDeviceDiscovery.isConnectToWifi;
        }
        return castDeviceDiscovery.copy(str, j2, arrayList2, z);
    }

    public final String component1() {
        return this.cast_ver;
    }

    public final long component2() {
        return this.duration;
    }

    public final ArrayList<Device> component3() {
        return this.devices;
    }

    public final boolean component4() {
        return this.isConnectToWifi;
    }

    public final CastDeviceDiscovery copy(String str, long j, ArrayList<Device> arrayList, boolean z) {
        k.f(str, "cast_ver");
        k.f(arrayList, "devices");
        return new CastDeviceDiscovery(str, j, arrayList, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CastDeviceDiscovery)) {
            return false;
        }
        CastDeviceDiscovery castDeviceDiscovery = (CastDeviceDiscovery) obj;
        return k.a(this.cast_ver, castDeviceDiscovery.cast_ver) && this.duration == castDeviceDiscovery.duration && k.a(this.devices, castDeviceDiscovery.devices) && this.isConnectToWifi == castDeviceDiscovery.isConnectToWifi;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = ((((this.cast_ver.hashCode() * 31) + a.a(this.duration)) * 31) + this.devices.hashCode()) * 31;
        boolean z = this.isConnectToWifi;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public String toString() {
        return "CastDeviceDiscovery(cast_ver=" + this.cast_ver + ", duration=" + this.duration + ", devices=" + this.devices + ", isConnectToWifi=" + this.isConnectToWifi + ')';
    }

    public CastDeviceDiscovery(String str, long j, ArrayList<Device> arrayList, boolean z) {
        k.f(str, "cast_ver");
        k.f(arrayList, "devices");
        this.cast_ver = str;
        this.duration = j;
        this.devices = arrayList;
        this.isConnectToWifi = z;
    }

    public final String getCast_ver() {
        return this.cast_ver;
    }

    public final ArrayList<Device> getDevices() {
        return this.devices;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final boolean isConnectToWifi() {
        return this.isConnectToWifi;
    }

    public final void setCast_ver(String str) {
        k.f(str, "<set-?>");
        this.cast_ver = str;
    }

    public final void setConnectToWifi(boolean z) {
        this.isConnectToWifi = z;
    }

    public final void setDevices(ArrayList<Device> arrayList) {
        k.f(arrayList, "<set-?>");
        this.devices = arrayList;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }
}
