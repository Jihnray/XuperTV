package com.module.event;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetChildLiveDataSuccessEvent {
    private int columnId;
    private String parentType;

    public GetChildLiveDataSuccessEvent(int i, String str) {
        k.f(str, "parentType");
        this.columnId = i;
        this.parentType = str;
    }

    public final int getColumnId() {
        return this.columnId;
    }

    public final String getParentType() {
        return this.parentType;
    }

    public final void setColumnId(int i) {
        this.columnId = i;
    }

    public final void setParentType(String str) {
        k.f(str, "<set-?>");
        this.parentType = str;
    }
}
