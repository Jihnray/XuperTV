package com.dcs.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class URLInfo {
    private String host_alias;
    private String url;

    public static /* synthetic */ URLInfo copy$default(URLInfo uRLInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uRLInfo.host_alias;
        }
        if ((i & 2) != 0) {
            str2 = uRLInfo.url;
        }
        return uRLInfo.copy(str, str2);
    }

    public final String component1() {
        return this.host_alias;
    }

    public final String component2() {
        return this.url;
    }

    public final URLInfo copy(String str, String str2) {
        k.f(str, "host_alias");
        k.f(str2, "url");
        return new URLInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof URLInfo)) {
            return false;
        }
        URLInfo uRLInfo = (URLInfo) obj;
        return k.a(this.host_alias, uRLInfo.host_alias) && k.a(this.url, uRLInfo.url);
    }

    public int hashCode() {
        return (this.host_alias.hashCode() * 31) + this.url.hashCode();
    }

    public String toString() {
        return "URLInfo(host_alias=" + this.host_alias + ", url=" + this.url + ')';
    }

    public URLInfo(String str, String str2) {
        k.f(str, "host_alias");
        k.f(str2, "url");
        this.host_alias = str;
        this.url = str2;
    }

    public final String getHost_alias() {
        return this.host_alias;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setHost_alias(String str) {
        k.f(str, "<set-?>");
        this.host_alias = str;
    }

    public final void setUrl(String str) {
        k.f(str, "<set-?>");
        this.url = str;
    }
}
