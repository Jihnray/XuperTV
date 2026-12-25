package com.module.event;

import kotlin.jvm.internal.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class GetLiveDataSuccessEvent {
    private int columnId;
    private String from;

    public GetLiveDataSuccessEvent(int i, String str) {
        this.columnId = i;
        this.from = str;
    }

    public /* synthetic */ GetLiveDataSuccessEvent(int i, String str, int i2, g gVar) {
        this(i, (i2 & 2) != 0 ? null : str);
    }

    public final int getColumnId() {
        return this.columnId;
    }

    public final String getFrom() {
        return this.from;
    }

    public final void setColumnId(int i) {
        this.columnId = i;
    }

    public final void setFrom(String str) {
        this.from = str;
    }
}
