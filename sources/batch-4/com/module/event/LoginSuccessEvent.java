package com.module.event;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class LoginSuccessEvent {
    private String userId;
    private String userSn;

    public LoginSuccessEvent(String str, String str2) {
        k.f(str, "userId");
        k.f(str2, "userSn");
        this.userId = str;
        this.userSn = str2;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getUserSn() {
        return this.userSn;
    }

    public final void setUserId(String str) {
        k.f(str, "<set-?>");
        this.userId = str;
    }

    public final void setUserSn(String str) {
        k.f(str, "<set-?>");
        this.userSn = str;
    }
}
