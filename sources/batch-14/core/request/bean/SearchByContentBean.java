package core.request.bean;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SearchByContentBean implements Serializable {
    private String contentId;
    private int end;
    private String portalCode;
    private int rows;
    private int start;
    private String type;
    private String userId;
    private String userToken;

    public final String component1() {
        return this.userToken;
    }

    public final String component2() {
        return this.userId;
    }

    public final String component3() {
        return this.portalCode;
    }

    public final String component4() {
        return this.type;
    }

    public final String component5() {
        return this.contentId;
    }

    public final int component6() {
        return this.start;
    }

    public final int component7() {
        return this.end;
    }

    public final int component8() {
        return this.rows;
    }

    public final SearchByContentBean copy(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "type");
        k.f(str5, "contentId");
        return new SearchByContentBean(str, str2, str3, str4, str5, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchByContentBean)) {
            return false;
        }
        SearchByContentBean searchByContentBean = (SearchByContentBean) obj;
        return k.a(this.userToken, searchByContentBean.userToken) && k.a(this.userId, searchByContentBean.userId) && k.a(this.portalCode, searchByContentBean.portalCode) && k.a(this.type, searchByContentBean.type) && k.a(this.contentId, searchByContentBean.contentId) && this.start == searchByContentBean.start && this.end == searchByContentBean.end && this.rows == searchByContentBean.rows;
    }

    public int hashCode() {
        return (((((((((((((this.userToken.hashCode() * 31) + this.userId.hashCode()) * 31) + this.portalCode.hashCode()) * 31) + this.type.hashCode()) * 31) + this.contentId.hashCode()) * 31) + this.start) * 31) + this.end) * 31) + this.rows;
    }

    public String toString() {
        return "SearchByContentBean(userToken=" + this.userToken + ", userId=" + this.userId + ", portalCode=" + this.portalCode + ", type=" + this.type + ", contentId=" + this.contentId + ", start=" + this.start + ", end=" + this.end + ", rows=" + this.rows + ')';
    }

    public SearchByContentBean(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3) {
        k.f(str, "userToken");
        k.f(str2, "userId");
        k.f(str3, "portalCode");
        k.f(str4, "type");
        k.f(str5, "contentId");
        this.userToken = str;
        this.userId = str2;
        this.portalCode = str3;
        this.type = str4;
        this.contentId = str5;
        this.start = i;
        this.end = i2;
        this.rows = i3;
    }

    public final String getContentId() {
        return this.contentId;
    }

    public final int getEnd() {
        return this.end;
    }

    public final String getPortalCode() {
        return this.portalCode;
    }

    public final int getRows() {
        return this.rows;
    }

    public final int getStart() {
        return this.start;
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

    public final void setContentId(String str) {
        k.f(str, "<set-?>");
        this.contentId = str;
    }

    public final void setEnd(int i) {
        this.end = i;
    }

    public final void setPortalCode(String str) {
        k.f(str, "<set-?>");
        this.portalCode = str;
    }

    public final void setRows(int i) {
        this.rows = i;
    }

    public final void setStart(int i) {
        this.start = i;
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
