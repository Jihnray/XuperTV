package com.dcs.bean;

import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class Business {
    private String business_entry;
    private ArrayList<URLInfo> details;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Business copy$default(Business business, String str, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            str = business.business_entry;
        }
        if ((i & 2) != 0) {
            arrayList = business.details;
        }
        return business.copy(str, arrayList);
    }

    public final String component1() {
        return this.business_entry;
    }

    public final ArrayList<URLInfo> component2() {
        return this.details;
    }

    public final Business copy(String str, ArrayList<URLInfo> arrayList) {
        k.f(str, "business_entry");
        k.f(arrayList, "details");
        return new Business(str, arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Business)) {
            return false;
        }
        Business business = (Business) obj;
        return k.a(this.business_entry, business.business_entry) && k.a(this.details, business.details);
    }

    public int hashCode() {
        return (this.business_entry.hashCode() * 31) + this.details.hashCode();
    }

    public String toString() {
        return "Business(business_entry=" + this.business_entry + ", details=" + this.details + ')';
    }

    public Business(String str, ArrayList<URLInfo> arrayList) {
        k.f(str, "business_entry");
        k.f(arrayList, "details");
        this.business_entry = str;
        this.details = arrayList;
    }

    public final String getBusiness_entry() {
        return this.business_entry;
    }

    public final ArrayList<URLInfo> getDetails() {
        return this.details;
    }

    public final void setBusiness_entry(String str) {
        k.f(str, "<set-?>");
        this.business_entry = str;
    }

    public final void setDetails(ArrayList<URLInfo> arrayList) {
        k.f(arrayList, "<set-?>");
        this.details = arrayList;
    }
}
