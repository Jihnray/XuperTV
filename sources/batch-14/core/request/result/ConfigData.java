package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ConfigData {
    private String config;

    public static /* synthetic */ ConfigData copy$default(ConfigData configData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = configData.config;
        }
        return configData.copy(str);
    }

    public final String component1() {
        return this.config;
    }

    public final ConfigData copy(String str) {
        return new ConfigData(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ConfigData) && k.a(this.config, ((ConfigData) obj).config);
    }

    public int hashCode() {
        String str = this.config;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "ConfigData(config=" + this.config + ')';
    }

    public final String getConfig() {
        return this.config;
    }

    public final void setConfig(String str) {
        this.config = str;
    }

    public ConfigData(String str) {
        this.config = str;
    }
}
