package com.advertlib.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ReportResult {
    private final String message;
    private final String returnCode;

    public static /* synthetic */ ReportResult copy$default(ReportResult reportResult, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = reportResult.message;
        }
        if ((i & 2) != 0) {
            str2 = reportResult.returnCode;
        }
        return reportResult.copy(str, str2);
    }

    public final String component1() {
        return this.message;
    }

    public final String component2() {
        return this.returnCode;
    }

    public final ReportResult copy(String str, String str2) {
        k.f(str, "message");
        k.f(str2, "returnCode");
        return new ReportResult(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportResult)) {
            return false;
        }
        ReportResult reportResult = (ReportResult) obj;
        return k.a(this.message, reportResult.message) && k.a(this.returnCode, reportResult.returnCode);
    }

    public int hashCode() {
        return (this.message.hashCode() * 31) + this.returnCode.hashCode();
    }

    public String toString() {
        return "ReportResult(message=" + this.message + ", returnCode=" + this.returnCode + ')';
    }

    public ReportResult(String str, String str2) {
        k.f(str, "message");
        k.f(str2, "returnCode");
        this.message = str;
        this.returnCode = str2;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getReturnCode() {
        return this.returnCode;
    }
}
