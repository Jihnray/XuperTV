package core.request.bean;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class DeleteDevicesBean implements Serializable {
    private final List<String> delList;
    private final String token;
    private final String userId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeleteDevicesBean copy$default(DeleteDevicesBean deleteDevicesBean, List list, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = deleteDevicesBean.delList;
        }
        if ((i & 2) != 0) {
            str = deleteDevicesBean.token;
        }
        if ((i & 4) != 0) {
            str2 = deleteDevicesBean.userId;
        }
        return deleteDevicesBean.copy(list, str, str2);
    }

    public final List<String> component1() {
        return this.delList;
    }

    public final String component2() {
        return this.token;
    }

    public final String component3() {
        return this.userId;
    }

    public final DeleteDevicesBean copy(List<String> list, String str, String str2) {
        k.f(list, "delList");
        k.f(str, "token");
        k.f(str2, "userId");
        return new DeleteDevicesBean(list, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeleteDevicesBean)) {
            return false;
        }
        DeleteDevicesBean deleteDevicesBean = (DeleteDevicesBean) obj;
        return k.a(this.delList, deleteDevicesBean.delList) && k.a(this.token, deleteDevicesBean.token) && k.a(this.userId, deleteDevicesBean.userId);
    }

    public int hashCode() {
        return (((this.delList.hashCode() * 31) + this.token.hashCode()) * 31) + this.userId.hashCode();
    }

    public String toString() {
        return "DeleteDevicesBean(delList=" + this.delList + ", token=" + this.token + ", userId=" + this.userId + ')';
    }

    public DeleteDevicesBean(List<String> list, String str, String str2) {
        k.f(list, "delList");
        k.f(str, "token");
        k.f(str2, "userId");
        this.delList = list;
        this.token = str;
        this.userId = str2;
    }

    public final List<String> getDelList() {
        return this.delList;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getUserId() {
        return this.userId;
    }
}
