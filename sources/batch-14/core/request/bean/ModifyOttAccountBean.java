package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ModifyOttAccountBean implements Serializable {
    private String email;
    private String mobile;
    private String newPassword;
    private String password;
    private String tel;
    private String userId;
    private String userToken;

    public static /* synthetic */ ModifyOttAccountBean copy$default(ModifyOttAccountBean modifyOttAccountBean, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = modifyOttAccountBean.userToken;
        }
        if ((i & 2) != 0) {
            str2 = modifyOttAccountBean.userId;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = modifyOttAccountBean.password;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = modifyOttAccountBean.newPassword;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = modifyOttAccountBean.email;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = modifyOttAccountBean.mobile;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = modifyOttAccountBean.tel;
        }
        return modifyOttAccountBean.copy(str, str8, str9, str10, str11, str12, str7);
    }

    public final String component1() {
        return this.userToken;
    }

    public final String component2() {
        return this.userId;
    }

    public final String component3() {
        return this.password;
    }

    public final String component4() {
        return this.newPassword;
    }

    public final String component5() {
        return this.email;
    }

    public final String component6() {
        return this.mobile;
    }

    public final String component7() {
        return this.tel;
    }

    public final ModifyOttAccountBean copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        return new ModifyOttAccountBean(str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModifyOttAccountBean)) {
            return false;
        }
        ModifyOttAccountBean modifyOttAccountBean = (ModifyOttAccountBean) obj;
        return k.a(this.userToken, modifyOttAccountBean.userToken) && k.a(this.userId, modifyOttAccountBean.userId) && k.a(this.password, modifyOttAccountBean.password) && k.a(this.newPassword, modifyOttAccountBean.newPassword) && k.a(this.email, modifyOttAccountBean.email) && k.a(this.mobile, modifyOttAccountBean.mobile) && k.a(this.tel, modifyOttAccountBean.tel);
    }

    public int hashCode() {
        int iHashCode = ((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31;
        String str = this.password;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.newPassword;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.email;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mobile;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tel;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "ModifyOttAccountBean(userToken=" + this.userToken + ", userId=" + this.userId + ", password=" + this.password + ", newPassword=" + this.newPassword + ", email=" + this.email + ", mobile=" + this.mobile + ", tel=" + this.tel + ')';
    }

    public ModifyOttAccountBean(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        this.userToken = str;
        this.userId = str2;
        this.password = str3;
        this.newPassword = str4;
        this.email = str5;
        this.mobile = str6;
        this.tel = str7;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getNewPassword() {
        return this.newPassword;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getTel() {
        return this.tel;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final void setEmail(String str) {
        this.email = str;
    }

    public final void setMobile(String str) {
        this.mobile = str;
    }

    public final void setNewPassword(String str) {
        this.newPassword = str;
    }

    public final void setPassword(String str) {
        this.password = str;
    }

    public final void setTel(String str) {
        this.tel = str;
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
