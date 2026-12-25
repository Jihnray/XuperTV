package com.bigbee.bean.request;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class Device {
    private boolean alive;
    private String casting_product;
    private String discovery_product;
    private String model;
    private String model_number;
    private String name;
    private String udn;

    public static /* synthetic */ Device copy$default(Device device, String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = device.name;
        }
        if ((i & 2) != 0) {
            str2 = device.udn;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = device.model;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = device.model_number;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = device.casting_product;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = device.discovery_product;
        }
        String str11 = str6;
        if ((i & 64) != 0) {
            z = device.alive;
        }
        return device.copy(str, str7, str8, str9, str10, str11, z);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.udn;
    }

    public final String component3() {
        return this.model;
    }

    public final String component4() {
        return this.model_number;
    }

    public final String component5() {
        return this.casting_product;
    }

    public final String component6() {
        return this.discovery_product;
    }

    public final boolean component7() {
        return this.alive;
    }

    public final Device copy(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        k.f(str, "name");
        k.f(str2, "udn");
        k.f(str3, "model");
        k.f(str4, "model_number");
        k.f(str5, "casting_product");
        k.f(str6, "discovery_product");
        return new Device(str, str2, str3, str4, str5, str6, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Device)) {
            return false;
        }
        Device device = (Device) obj;
        return k.a(this.name, device.name) && k.a(this.udn, device.udn) && k.a(this.model, device.model) && k.a(this.model_number, device.model_number) && k.a(this.casting_product, device.casting_product) && k.a(this.discovery_product, device.discovery_product) && this.alive == device.alive;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    public int hashCode() {
        int iHashCode = ((((((((((this.name.hashCode() * 31) + this.udn.hashCode()) * 31) + this.model.hashCode()) * 31) + this.model_number.hashCode()) * 31) + this.casting_product.hashCode()) * 31) + this.discovery_product.hashCode()) * 31;
        boolean z = this.alive;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public String toString() {
        return "Device(name=" + this.name + ", udn=" + this.udn + ", model=" + this.model + ", model_number=" + this.model_number + ", casting_product=" + this.casting_product + ", discovery_product=" + this.discovery_product + ", alive=" + this.alive + ')';
    }

    public Device(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        k.f(str, "name");
        k.f(str2, "udn");
        k.f(str3, "model");
        k.f(str4, "model_number");
        k.f(str5, "casting_product");
        k.f(str6, "discovery_product");
        this.name = str;
        this.udn = str2;
        this.model = str3;
        this.model_number = str4;
        this.casting_product = str5;
        this.discovery_product = str6;
        this.alive = z;
    }

    public final boolean getAlive() {
        return this.alive;
    }

    public final String getCasting_product() {
        return this.casting_product;
    }

    public final String getDiscovery_product() {
        return this.discovery_product;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getModel_number() {
        return this.model_number;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUdn() {
        return this.udn;
    }

    public final void setAlive(boolean z) {
        this.alive = z;
    }

    public final void setCasting_product(String str) {
        k.f(str, "<set-?>");
        this.casting_product = str;
    }

    public final void setDiscovery_product(String str) {
        k.f(str, "<set-?>");
        this.discovery_product = str;
    }

    public final void setModel(String str) {
        k.f(str, "<set-?>");
        this.model = str;
    }

    public final void setModel_number(String str) {
        k.f(str, "<set-?>");
        this.model_number = str;
    }

    public final void setName(String str) {
        k.f(str, "<set-?>");
        this.name = str;
    }

    public final void setUdn(String str) {
        k.f(str, "<set-?>");
        this.udn = str;
    }
}
