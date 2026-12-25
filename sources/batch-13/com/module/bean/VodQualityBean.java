package com.module.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class VodQualityBean extends QualityBean {
    private boolean isAuth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VodQualityBean(String str, String str2, boolean z, boolean z2) {
        super(str, str2, z);
        k.f(str, "display");
        k.f(str2, "value");
        this.isAuth = z2;
    }

    public final boolean isAuth() {
        return this.isAuth;
    }

    public final void setAuth(boolean z) {
        this.isAuth = z;
    }
}
