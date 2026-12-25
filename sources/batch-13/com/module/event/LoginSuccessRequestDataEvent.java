package com.module.event;

import core.request.result.LoginResult;
import kotlin.jvm.internal.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class LoginSuccessRequestDataEvent {
    private boolean getAuthInfoFromCache;
    private boolean isSwitchAccount;
    private LoginResult loginResult;

    public LoginSuccessRequestDataEvent() {
        this(false, false, null, 7, null);
    }

    public LoginSuccessRequestDataEvent(boolean z, boolean z2, LoginResult loginResult) {
        this.isSwitchAccount = z;
        this.getAuthInfoFromCache = z2;
        this.loginResult = loginResult;
    }

    public final boolean getGetAuthInfoFromCache() {
        return this.getAuthInfoFromCache;
    }

    public final LoginResult getLoginResult() {
        return this.loginResult;
    }

    public final boolean isSwitchAccount() {
        return this.isSwitchAccount;
    }

    public final void setGetAuthInfoFromCache(boolean z) {
        this.getAuthInfoFromCache = z;
    }

    public final void setLoginResult(LoginResult loginResult) {
        this.loginResult = loginResult;
    }

    public final void setSwitchAccount(boolean z) {
        this.isSwitchAccount = z;
    }

    public /* synthetic */ LoginSuccessRequestDataEvent(boolean z, boolean z2, LoginResult loginResult, int i, g gVar) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? null : loginResult);
    }
}
