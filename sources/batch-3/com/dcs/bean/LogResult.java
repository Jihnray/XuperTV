package com.dcs.bean;

import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class LogResult {
    private ArrayList<Business> global;
    private ArrayList<Business> group;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LogResult copy$default(LogResult logResult, ArrayList arrayList, ArrayList arrayList2, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = logResult.global;
        }
        if ((i & 2) != 0) {
            arrayList2 = logResult.group;
        }
        return logResult.copy(arrayList, arrayList2);
    }

    public final ArrayList<Business> component1() {
        return this.global;
    }

    public final ArrayList<Business> component2() {
        return this.group;
    }

    public final LogResult copy(ArrayList<Business> arrayList, ArrayList<Business> arrayList2) {
        return new LogResult(arrayList, arrayList2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogResult)) {
            return false;
        }
        LogResult logResult = (LogResult) obj;
        return k.a(this.global, logResult.global) && k.a(this.group, logResult.group);
    }

    public int hashCode() {
        ArrayList<Business> arrayList = this.global;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        ArrayList<Business> arrayList2 = this.group;
        return iHashCode + (arrayList2 != null ? arrayList2.hashCode() : 0);
    }

    public String toString() {
        return "LogResult(global=" + this.global + ", group=" + this.group + ')';
    }

    public final ArrayList<Business> getGlobal() {
        return this.global;
    }

    public final ArrayList<Business> getGroup() {
        return this.group;
    }

    public final void setGlobal(ArrayList<Business> arrayList) {
        this.global = arrayList;
    }

    public final void setGroup(ArrayList<Business> arrayList) {
        this.group = arrayList;
    }

    public LogResult(ArrayList<Business> arrayList, ArrayList<Business> arrayList2) {
        this.global = arrayList;
        this.group = arrayList2;
    }
}
