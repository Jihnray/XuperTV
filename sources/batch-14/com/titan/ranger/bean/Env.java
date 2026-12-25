package com.titan.ranger.bean;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Env {
    private String android_id;
    private String app;
    private String app_ver;
    private String communication_key;
    private String dev_id;
    private String params;
    private int titan_port;
    private String user_id;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Env(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this(str, str2, str3, str4, str5, str6, str7, 0, 128, null);
        k.f(str, "app");
        k.f(str2, "app_ver");
        k.f(str3, "user_id");
        k.f(str4, "dev_id");
        k.f(str5, "communication_key");
        k.f(str6, "params");
        k.f(str7, "android_id");
    }

    public final String component1() {
        return this.app;
    }

    public final String component2() {
        return this.app_ver;
    }

    public final String component3() {
        return this.user_id;
    }

    public final String component4() {
        return this.dev_id;
    }

    public final String component5() {
        return this.communication_key;
    }

    public final String component6() {
        return this.params;
    }

    public final String component7() {
        return this.android_id;
    }

    public final int component8() {
        return this.titan_port;
    }

    public final Env copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i) {
        k.f(str, "app");
        k.f(str2, "app_ver");
        k.f(str3, "user_id");
        k.f(str4, "dev_id");
        k.f(str5, "communication_key");
        k.f(str6, "params");
        k.f(str7, "android_id");
        return new Env(str, str2, str3, str4, str5, str6, str7, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Env)) {
            return false;
        }
        Env env = (Env) obj;
        return k.a(this.app, env.app) && k.a(this.app_ver, env.app_ver) && k.a(this.user_id, env.user_id) && k.a(this.dev_id, env.dev_id) && k.a(this.communication_key, env.communication_key) && k.a(this.params, env.params) && k.a(this.android_id, env.android_id) && this.titan_port == env.titan_port;
    }

    public int hashCode() {
        return (((((((((((((this.app.hashCode() * 31) + this.app_ver.hashCode()) * 31) + this.user_id.hashCode()) * 31) + this.dev_id.hashCode()) * 31) + this.communication_key.hashCode()) * 31) + this.params.hashCode()) * 31) + this.android_id.hashCode()) * 31) + this.titan_port;
    }

    public String toString() {
        return "Env(app=" + this.app + ", app_ver=" + this.app_ver + ", user_id=" + this.user_id + ", dev_id=" + this.dev_id + ", communication_key=" + this.communication_key + ", params=" + this.params + ", android_id=" + this.android_id + ", titan_port=" + this.titan_port + ')';
    }

    public Env(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i) {
        k.f(str, "app");
        k.f(str2, "app_ver");
        k.f(str3, "user_id");
        k.f(str4, "dev_id");
        k.f(str5, "communication_key");
        k.f(str6, "params");
        k.f(str7, "android_id");
        this.app = str;
        this.app_ver = str2;
        this.user_id = str3;
        this.dev_id = str4;
        this.communication_key = str5;
        this.params = str6;
        this.android_id = str7;
        this.titan_port = i;
    }

    public final String getAndroid_id() {
        return this.android_id;
    }

    public final String getApp() {
        return this.app;
    }

    public final String getApp_ver() {
        return this.app_ver;
    }

    public final String getCommunication_key() {
        return this.communication_key;
    }

    public final String getDev_id() {
        return this.dev_id;
    }

    public final String getParams() {
        return this.params;
    }

    public final int getTitan_port() {
        return this.titan_port;
    }

    public final String getUser_id() {
        return this.user_id;
    }

    public final void setAndroid_id(String str) {
        k.f(str, "<set-?>");
        this.android_id = str;
    }

    public final void setApp(String str) {
        k.f(str, "<set-?>");
        this.app = str;
    }

    public final void setApp_ver(String str) {
        k.f(str, "<set-?>");
        this.app_ver = str;
    }

    public final void setCommunication_key(String str) {
        k.f(str, "<set-?>");
        this.communication_key = str;
    }

    public final void setDev_id(String str) {
        k.f(str, "<set-?>");
        this.dev_id = str;
    }

    public final void setParams(String str) {
        k.f(str, "<set-?>");
        this.params = str;
    }

    public final void setTitan_port(int i) {
        this.titan_port = i;
    }

    public final void setUser_id(String str) {
        k.f(str, "<set-?>");
        this.user_id = str;
    }

    public /* synthetic */ Env(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, g gVar) {
        this(str, str2, str3, str4, str5, str6, str7, (i2 & 128) != 0 ? -1 : i);
    }
}
