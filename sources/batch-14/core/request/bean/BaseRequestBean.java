package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class BaseRequestBean implements Serializable {
    private String data;
    private Integer len;

    public static /* synthetic */ BaseRequestBean copy$default(BaseRequestBean baseRequestBean, String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = baseRequestBean.data;
        }
        if ((i & 2) != 0) {
            num = baseRequestBean.len;
        }
        return baseRequestBean.copy(str, num);
    }

    public final String component1() {
        return this.data;
    }

    public final Integer component2() {
        return this.len;
    }

    public final BaseRequestBean copy(String str, Integer num) {
        return new BaseRequestBean(str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseRequestBean)) {
            return false;
        }
        BaseRequestBean baseRequestBean = (BaseRequestBean) obj;
        return k.a(this.data, baseRequestBean.data) && k.a(this.len, baseRequestBean.len);
    }

    public int hashCode() {
        String str = this.data;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.len;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "BaseRequestBean(data=" + this.data + ", len=" + this.len + ')';
    }

    public final String getData() {
        return this.data;
    }

    public final Integer getLen() {
        return this.len;
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setLen(Integer num) {
        this.len = num;
    }

    public BaseRequestBean(String str, Integer num) {
        this.data = str;
        this.len = num;
    }
}
