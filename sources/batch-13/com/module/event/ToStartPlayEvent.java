package com.module.event;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ToStartPlayEvent {
    private String parentType;

    public ToStartPlayEvent(String str) {
        k.f(str, "parentType");
        this.parentType = str;
    }

    public final String getParentType() {
        return this.parentType;
    }

    public final void setParentType(String str) {
        k.f(str, "<set-?>");
        this.parentType = str;
    }
}
