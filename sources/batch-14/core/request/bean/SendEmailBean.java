package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SendEmailBean implements Serializable {
    private String buyerEmail;
    private String jumpType;
    private String lang;
    private String portalCode;
    private int remainingDays;
    private String userId;
    private String userType;

    public static /* synthetic */ SendEmailBean copy$default(SendEmailBean sendEmailBean, String str, String str2, String str3, String str4, String str5, int i, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sendEmailBean.buyerEmail;
        }
        if ((i2 & 2) != 0) {
            str2 = sendEmailBean.portalCode;
        }
        String str7 = str2;
        if ((i2 & 4) != 0) {
            str3 = sendEmailBean.userId;
        }
        String str8 = str3;
        if ((i2 & 8) != 0) {
            str4 = sendEmailBean.userType;
        }
        String str9 = str4;
        if ((i2 & 16) != 0) {
            str5 = sendEmailBean.lang;
        }
        String str10 = str5;
        if ((i2 & 32) != 0) {
            i = sendEmailBean.remainingDays;
        }
        int i3 = i;
        if ((i2 & 64) != 0) {
            str6 = sendEmailBean.jumpType;
        }
        return sendEmailBean.copy(str, str7, str8, str9, str10, i3, str6);
    }

    public final String component1() {
        return this.buyerEmail;
    }

    public final String component2() {
        return this.portalCode;
    }

    public final String component3() {
        return this.userId;
    }

    public final String component4() {
        return this.userType;
    }

    public final String component5() {
        return this.lang;
    }

    public final int component6() {
        return this.remainingDays;
    }

    public final String component7() {
        return this.jumpType;
    }

    public final SendEmailBean copy(String str, String str2, String str3, String str4, String str5, int i, String str6) {
        k.f(str, "buyerEmail");
        k.f(str2, "portalCode");
        k.f(str3, "userId");
        k.f(str4, "userType");
        k.f(str5, "lang");
        k.f(str6, "jumpType");
        return new SendEmailBean(str, str2, str3, str4, str5, i, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SendEmailBean)) {
            return false;
        }
        SendEmailBean sendEmailBean = (SendEmailBean) obj;
        return k.a(this.buyerEmail, sendEmailBean.buyerEmail) && k.a(this.portalCode, sendEmailBean.portalCode) && k.a(this.userId, sendEmailBean.userId) && k.a(this.userType, sendEmailBean.userType) && k.a(this.lang, sendEmailBean.lang) && this.remainingDays == sendEmailBean.remainingDays && k.a(this.jumpType, sendEmailBean.jumpType);
    }

    public int hashCode() {
        return (((((((((((this.buyerEmail.hashCode() * 31) + this.portalCode.hashCode()) * 31) + this.userId.hashCode()) * 31) + this.userType.hashCode()) * 31) + this.lang.hashCode()) * 31) + this.remainingDays) * 31) + this.jumpType.hashCode();
    }

    public String toString() {
        return "SendEmailBean(buyerEmail=" + this.buyerEmail + ", portalCode=" + this.portalCode + ", userId=" + this.userId + ", userType=" + this.userType + ", lang=" + this.lang + ", remainingDays=" + this.remainingDays + ", jumpType=" + this.jumpType + ')';
    }

    public SendEmailBean(String str, String str2, String str3, String str4, String str5, int i, String str6) {
        k.f(str, "buyerEmail");
        k.f(str2, "portalCode");
        k.f(str3, "userId");
        k.f(str4, "userType");
        k.f(str5, "lang");
        k.f(str6, "jumpType");
        this.buyerEmail = str;
        this.portalCode = str2;
        this.userId = str3;
        this.userType = str4;
        this.lang = str5;
        this.remainingDays = i;
        this.jumpType = str6;
    }

    public final String getBuyerEmail() {
        return this.buyerEmail;
    }

    public final String getJumpType() {
        return this.jumpType;
    }

    public final String getLang() {
        return this.lang;
    }

    public final String getPortalCode() {
        return this.portalCode;
    }

    public final int getRemainingDays() {
        return this.remainingDays;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserType() {
        return this.userType;
    }

    public final void setBuyerEmail(String str) {
        k.f(str, "<set-?>");
        this.buyerEmail = str;
    }

    public final void setJumpType(String str) {
        k.f(str, "<set-?>");
        this.jumpType = str;
    }

    public final void setLang(String str) {
        k.f(str, "<set-?>");
        this.lang = str;
    }

    public final void setPortalCode(String str) {
        k.f(str, "<set-?>");
        this.portalCode = str;
    }

    public final void setRemainingDays(int i) {
        this.remainingDays = i;
    }

    public final void setUserId(String str) {
        k.f(str, "<set-?>");
        this.userId = str;
    }

    public final void setUserType(String str) {
        k.f(str, "<set-?>");
        this.userType = str;
    }
}
