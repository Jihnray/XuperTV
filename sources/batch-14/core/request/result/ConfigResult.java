package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ConfigResult {
    private int code;
    private ConfigData data;
    private String msg;

    public static /* synthetic */ ConfigResult copy$default(ConfigResult configResult, int i, String str, ConfigData configData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = configResult.code;
        }
        if ((i2 & 2) != 0) {
            str = configResult.msg;
        }
        if ((i2 & 4) != 0) {
            configData = configResult.data;
        }
        return configResult.copy(i, str, configData);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.msg;
    }

    public final ConfigData component3() {
        return this.data;
    }

    public final ConfigResult copy(int i, String str, ConfigData configData) {
        return new ConfigResult(i, str, configData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigResult)) {
            return false;
        }
        ConfigResult configResult = (ConfigResult) obj;
        return this.code == configResult.code && k.a(this.msg, configResult.msg) && k.a(this.data, configResult.data);
    }

    public int hashCode() {
        int i = this.code * 31;
        String str = this.msg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        ConfigData configData = this.data;
        return iHashCode + (configData != null ? configData.hashCode() : 0);
    }

    public String toString() {
        return "ConfigResult(code=" + this.code + ", msg=" + this.msg + ", data=" + this.data + ')';
    }

    public final int getCode() {
        return this.code;
    }

    public final ConfigData getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setData(ConfigData configData) {
        this.data = configData;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public ConfigResult(int i, String str, ConfigData configData) {
        this.code = i;
        this.msg = str;
        this.data = configData;
    }
}
