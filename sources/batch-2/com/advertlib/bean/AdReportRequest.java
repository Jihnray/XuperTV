package com.advertlib.bean;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class AdReportRequest {
    private List<AdReportBean> report_content;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdReportRequest copy$default(AdReportRequest adReportRequest, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = adReportRequest.report_content;
        }
        return adReportRequest.copy(list);
    }

    public final List<AdReportBean> component1() {
        return this.report_content;
    }

    public final AdReportRequest copy(List<AdReportBean> list) {
        k.f(list, "report_content");
        return new AdReportRequest(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AdReportRequest) && k.a(this.report_content, ((AdReportRequest) obj).report_content);
    }

    public int hashCode() {
        return this.report_content.hashCode();
    }

    public String toString() {
        return "AdReportRequest(report_content=" + this.report_content + ')';
    }

    public AdReportRequest(List<AdReportBean> list) {
        k.f(list, "report_content");
        this.report_content = list;
    }

    public final List<AdReportBean> getReport_content() {
        return this.report_content;
    }

    public final void setReport_content(List<AdReportBean> list) {
        k.f(list, "<set-?>");
        this.report_content = list;
    }
}
