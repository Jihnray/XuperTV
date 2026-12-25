package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FilterInfo implements Serializable {
    private String key;
    private String value;

    public static /* synthetic */ FilterInfo copy$default(FilterInfo filterInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = filterInfo.key;
        }
        if ((i & 2) != 0) {
            str2 = filterInfo.value;
        }
        return filterInfo.copy(str, str2);
    }

    public final String component1() {
        return this.key;
    }

    public final String component2() {
        return this.value;
    }

    public final FilterInfo copy(String str, String str2) {
        k.f(str, "key");
        k.f(str2, "value");
        return new FilterInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterInfo)) {
            return false;
        }
        FilterInfo filterInfo = (FilterInfo) obj;
        return k.a(this.key, filterInfo.key) && k.a(this.value, filterInfo.value);
    }

    public int hashCode() {
        return (this.key.hashCode() * 31) + this.value.hashCode();
    }

    public String toString() {
        return "FilterInfo(key=" + this.key + ", value=" + this.value + ')';
    }

    public FilterInfo(String str, String str2) {
        k.f(str, "key");
        k.f(str2, "value");
        this.key = str;
        this.value = str2;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getValue() {
        return this.value;
    }

    public final void setKey(String str) {
        k.f(str, "<set-?>");
        this.key = str;
    }

    public final void setValue(String str) {
        k.f(str, "<set-?>");
        this.value = str;
    }
}
