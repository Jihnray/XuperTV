package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CustomerServiceBean {
    private final String appId;

    public static /* synthetic */ CustomerServiceBean copy$default(CustomerServiceBean customerServiceBean, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customerServiceBean.appId;
        }
        return customerServiceBean.copy(str);
    }

    public final String component1() {
        return this.appId;
    }

    public final CustomerServiceBean copy(String str) {
        k.f(str, "appId");
        return new CustomerServiceBean(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CustomerServiceBean) && k.a(this.appId, ((CustomerServiceBean) obj).appId);
    }

    public int hashCode() {
        return this.appId.hashCode();
    }

    public String toString() {
        return "CustomerServiceBean(appId=" + this.appId + ')';
    }

    public CustomerServiceBean(String str) {
        k.f(str, "appId");
        this.appId = str;
    }

    public final String getAppId() {
        return this.appId;
    }
}
