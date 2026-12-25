package core.request.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetInviteCodeBean {
    private String tk;
    private String uid;

    public static /* synthetic */ GetInviteCodeBean copy$default(GetInviteCodeBean getInviteCodeBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getInviteCodeBean.uid;
        }
        if ((i & 2) != 0) {
            str2 = getInviteCodeBean.tk;
        }
        return getInviteCodeBean.copy(str, str2);
    }

    public final String component1() {
        return this.uid;
    }

    public final String component2() {
        return this.tk;
    }

    public final GetInviteCodeBean copy(String str, String str2) {
        k.f(str, "uid");
        k.f(str2, "tk");
        return new GetInviteCodeBean(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetInviteCodeBean)) {
            return false;
        }
        GetInviteCodeBean getInviteCodeBean = (GetInviteCodeBean) obj;
        return k.a(this.uid, getInviteCodeBean.uid) && k.a(this.tk, getInviteCodeBean.tk);
    }

    public int hashCode() {
        return (this.uid.hashCode() * 31) + this.tk.hashCode();
    }

    public String toString() {
        return "GetInviteCodeBean(uid=" + this.uid + ", tk=" + this.tk + ')';
    }

    public GetInviteCodeBean(String str, String str2) {
        k.f(str, "uid");
        k.f(str2, "tk");
        this.uid = str;
        this.tk = str2;
    }

    public final String getTk() {
        return this.tk;
    }

    public final String getUid() {
        return this.uid;
    }

    public final void setTk(String str) {
        k.f(str, "<set-?>");
        this.tk = str;
    }

    public final void setUid(String str) {
        k.f(str, "<set-?>");
        this.uid = str;
    }
}
