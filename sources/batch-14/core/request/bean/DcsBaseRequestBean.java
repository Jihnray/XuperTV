package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DcsBaseRequestBean implements Serializable {
    private String data;
    private int len;

    public static /* synthetic */ DcsBaseRequestBean copy$default(DcsBaseRequestBean dcsBaseRequestBean, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dcsBaseRequestBean.data;
        }
        if ((i2 & 2) != 0) {
            i = dcsBaseRequestBean.len;
        }
        return dcsBaseRequestBean.copy(str, i);
    }

    public final String component1() {
        return this.data;
    }

    public final int component2() {
        return this.len;
    }

    public final DcsBaseRequestBean copy(String str, int i) {
        k.f(str, "data");
        return new DcsBaseRequestBean(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DcsBaseRequestBean)) {
            return false;
        }
        DcsBaseRequestBean dcsBaseRequestBean = (DcsBaseRequestBean) obj;
        return k.a(this.data, dcsBaseRequestBean.data) && this.len == dcsBaseRequestBean.len;
    }

    public int hashCode() {
        return (this.data.hashCode() * 31) + this.len;
    }

    public String toString() {
        return "DcsBaseRequestBean(data=" + this.data + ", len=" + this.len + ')';
    }

    public DcsBaseRequestBean(String str, int i) {
        k.f(str, "data");
        this.data = str;
        this.len = i;
    }

    public final String getData() {
        return this.data;
    }

    public final int getLen() {
        return this.len;
    }

    public final void setData(String str) {
        k.f(str, "<set-?>");
        this.data = str;
    }

    public final void setLen(int i) {
        this.len = i;
    }
}
