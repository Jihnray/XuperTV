package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SlbDesResult implements Serializable {
    private String data;
    private int len;

    public static /* synthetic */ SlbDesResult copy$default(SlbDesResult slbDesResult, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = slbDesResult.data;
        }
        if ((i2 & 2) != 0) {
            i = slbDesResult.len;
        }
        return slbDesResult.copy(str, i);
    }

    public final String component1() {
        return this.data;
    }

    public final int component2() {
        return this.len;
    }

    public final SlbDesResult copy(String str, int i) {
        return new SlbDesResult(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SlbDesResult)) {
            return false;
        }
        SlbDesResult slbDesResult = (SlbDesResult) obj;
        return k.a(this.data, slbDesResult.data) && this.len == slbDesResult.len;
    }

    public int hashCode() {
        String str = this.data;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.len;
    }

    public String toString() {
        return "SlbDesResult(data=" + this.data + ", len=" + this.len + ')';
    }

    public final String getData() {
        return this.data;
    }

    public final int getLen() {
        return this.len;
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setLen(int i) {
        this.len = i;
    }

    public SlbDesResult(String str, int i) {
        this.data = str;
        this.len = i;
    }
}
