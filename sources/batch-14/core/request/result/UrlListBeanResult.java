package core.request.result;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class UrlListBeanResult implements Serializable {
    private String tag;
    private String url;

    public static /* synthetic */ UrlListBeanResult copy$default(UrlListBeanResult urlListBeanResult, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = urlListBeanResult.tag;
        }
        if ((i & 2) != 0) {
            str2 = urlListBeanResult.url;
        }
        return urlListBeanResult.copy(str, str2);
    }

    public final String component1() {
        return this.tag;
    }

    public final String component2() {
        return this.url;
    }

    public final UrlListBeanResult copy(String str, String str2) {
        k.f(str, "tag");
        k.f(str2, "url");
        return new UrlListBeanResult(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UrlListBeanResult)) {
            return false;
        }
        UrlListBeanResult urlListBeanResult = (UrlListBeanResult) obj;
        return k.a(this.tag, urlListBeanResult.tag) && k.a(this.url, urlListBeanResult.url);
    }

    public int hashCode() {
        return (this.tag.hashCode() * 31) + this.url.hashCode();
    }

    public String toString() {
        return "UrlListBeanResult(tag=" + this.tag + ", url=" + this.url + ')';
    }

    public UrlListBeanResult(String str, String str2) {
        k.f(str, "tag");
        k.f(str2, "url");
        this.tag = str;
        this.url = str2;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setTag(String str) {
        k.f(str, "<set-?>");
        this.tag = str;
    }

    public final void setUrl(String str) {
        k.f(str, "<set-?>");
        this.url = str;
    }
}
