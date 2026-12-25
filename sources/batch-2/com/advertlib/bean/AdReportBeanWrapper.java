package com.advertlib.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class AdReportBeanWrapper {
    private final AdReportBean bean;
    private final int id;

    public static /* synthetic */ AdReportBeanWrapper copy$default(AdReportBeanWrapper adReportBeanWrapper, int i, AdReportBean adReportBean, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = adReportBeanWrapper.id;
        }
        if ((i2 & 2) != 0) {
            adReportBean = adReportBeanWrapper.bean;
        }
        return adReportBeanWrapper.copy(i, adReportBean);
    }

    public final int component1() {
        return this.id;
    }

    public final AdReportBean component2() {
        return this.bean;
    }

    public final AdReportBeanWrapper copy(int i, AdReportBean adReportBean) {
        k.f(adReportBean, "bean");
        return new AdReportBeanWrapper(i, adReportBean);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdReportBeanWrapper)) {
            return false;
        }
        AdReportBeanWrapper adReportBeanWrapper = (AdReportBeanWrapper) obj;
        return this.id == adReportBeanWrapper.id && k.a(this.bean, adReportBeanWrapper.bean);
    }

    public int hashCode() {
        return (this.id * 31) + this.bean.hashCode();
    }

    public String toString() {
        return "AdReportBeanWrapper(id=" + this.id + ", bean=" + this.bean + ')';
    }

    public AdReportBeanWrapper(int i, AdReportBean adReportBean) {
        k.f(adReportBean, "bean");
        this.id = i;
        this.bean = adReportBean;
    }

    public final AdReportBean getBean() {
        return this.bean;
    }

    public final int getId() {
        return this.id;
    }
}
