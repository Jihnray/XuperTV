package core.request.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DelFavoriteBean implements Serializable {
    private List<String> delList;
    private String type;
    private String userId;
    private String userToken;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DelFavoriteBean copy$default(DelFavoriteBean delFavoriteBean, List list, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = delFavoriteBean.delList;
        }
        if ((i & 2) != 0) {
            str = delFavoriteBean.userToken;
        }
        if ((i & 4) != 0) {
            str2 = delFavoriteBean.userId;
        }
        if ((i & 8) != 0) {
            str3 = delFavoriteBean.type;
        }
        return delFavoriteBean.copy(list, str, str2, str3);
    }

    public final List<String> component1() {
        return this.delList;
    }

    public final String component2() {
        return this.userToken;
    }

    public final String component3() {
        return this.userId;
    }

    public final String component4() {
        return this.type;
    }

    public final DelFavoriteBean copy(List<String> list, String str, String str2, String str3) {
        k.f(list, "delList");
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "type");
        return new DelFavoriteBean(list, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DelFavoriteBean)) {
            return false;
        }
        DelFavoriteBean delFavoriteBean = (DelFavoriteBean) obj;
        return k.a(this.delList, delFavoriteBean.delList) && k.a(this.userToken, delFavoriteBean.userToken) && k.a(this.userId, delFavoriteBean.userId) && k.a(this.type, delFavoriteBean.type);
    }

    public int hashCode() {
        return (((((this.delList.hashCode() * 31) + this.userToken.hashCode()) * 31) + this.userId.hashCode()) * 31) + this.type.hashCode();
    }

    public String toString() {
        return "DelFavoriteBean(delList=" + this.delList + ", userToken=" + this.userToken + ", userId=" + this.userId + ", type=" + this.type + ')';
    }

    public DelFavoriteBean(List<String> list, String str, String str2, String str3) {
        k.f(list, "delList");
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "type");
        this.delList = list;
        this.userToken = str;
        this.userId = str2;
        this.type = str3;
    }

    public final List<String> getDelList() {
        return this.delList;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final void setDelList(List<String> list) {
        k.f(list, "<set-?>");
        this.delList = list;
    }

    public final void setType(String str) {
        k.f(str, "<set-?>");
        this.type = str;
    }

    public final void setUserId(String str) {
        k.f(str, "<set-?>");
        this.userId = str;
    }

    public final void setUserToken(String str) {
        k.f(str, "<set-?>");
        this.userToken = str;
    }
}
