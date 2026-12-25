package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ConfigCenterRequestBean implements Serializable {
    private String groupName;
    private String moduleName;

    public static /* synthetic */ ConfigCenterRequestBean copy$default(ConfigCenterRequestBean configCenterRequestBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = configCenterRequestBean.moduleName;
        }
        if ((i & 2) != 0) {
            str2 = configCenterRequestBean.groupName;
        }
        return configCenterRequestBean.copy(str, str2);
    }

    public final String component1() {
        return this.moduleName;
    }

    public final String component2() {
        return this.groupName;
    }

    public final ConfigCenterRequestBean copy(String str, String str2) {
        k.f(str, "moduleName");
        k.f(str2, "groupName");
        return new ConfigCenterRequestBean(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigCenterRequestBean)) {
            return false;
        }
        ConfigCenterRequestBean configCenterRequestBean = (ConfigCenterRequestBean) obj;
        return k.a(this.moduleName, configCenterRequestBean.moduleName) && k.a(this.groupName, configCenterRequestBean.groupName);
    }

    public int hashCode() {
        return (this.moduleName.hashCode() * 31) + this.groupName.hashCode();
    }

    public String toString() {
        return "ConfigCenterRequestBean(moduleName=" + this.moduleName + ", groupName=" + this.groupName + ')';
    }

    public ConfigCenterRequestBean(String str, String str2) {
        k.f(str, "moduleName");
        k.f(str2, "groupName");
        this.moduleName = str;
        this.groupName = str2;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final String getModuleName() {
        return this.moduleName;
    }

    public final void setGroupName(String str) {
        k.f(str, "<set-?>");
        this.groupName = str;
    }

    public final void setModuleName(String str) {
        k.f(str, "<set-?>");
        this.moduleName = str;
    }
}
