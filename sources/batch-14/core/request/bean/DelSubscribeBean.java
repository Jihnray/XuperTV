package core.request.bean;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DelSubscribeBean {
    private List<String> delList;
    private String userId;
    private String userToken;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DelSubscribeBean copy$default(DelSubscribeBean delSubscribeBean, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = delSubscribeBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = delSubscribeBean.userId;
        }
        if ((i & 4) != 0) {
            list = delSubscribeBean.delList;
        }
        return delSubscribeBean.copy(str, str2, list);
    }

    public final String component1() {
        return this.userToken;
    }

    public final String component2() {
        return this.userId;
    }

    public final List<String> component3() {
        return this.delList;
    }

    public final DelSubscribeBean copy(String str, String str2, List<String> list) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(list, "delList");
        return new DelSubscribeBean(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DelSubscribeBean)) {
            return false;
        }
        DelSubscribeBean delSubscribeBean = (DelSubscribeBean) obj;
        return k.a(this.userToken, delSubscribeBean.userToken) && k.a(this.userId, delSubscribeBean.userId) && k.a(this.delList, delSubscribeBean.delList);
    }

    public int hashCode() {
        return (((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.delList.hashCode();
    }

    public String toString() {
        return "DelSubscribeBean(userToken=" + this.userToken + ", userId=" + this.userId + ", delList=" + this.delList + ')';
    }

    public DelSubscribeBean(String str, String str2, List<String> list) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(list, "delList");
        this.userToken = str;
        this.userId = str2;
        this.delList = list;
    }

    public final List<String> getDelList() {
        return this.delList;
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

    public final void setUserId(String str) {
        k.f(str, "<set-?>");
        this.userId = str;
    }

    public final void setUserToken(String str) {
        k.f(str, "<set-?>");
        this.userToken = str;
    }
}
