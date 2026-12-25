package com.request.bean;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SubtitleDownloadFinishEvent {
    private boolean isError;
    private String programId;

    public SubtitleDownloadFinishEvent(String str, boolean z) {
        k.f(str, "programId");
        this.programId = str;
        this.isError = z;
    }

    public /* synthetic */ SubtitleDownloadFinishEvent(String str, boolean z, int i, g gVar) {
        this(str, (i & 2) != 0 ? false : z);
    }

    public final String getProgramId() {
        return this.programId;
    }

    public final boolean isError() {
        return this.isError;
    }

    public final void setError(boolean z) {
        this.isError = z;
    }

    public final void setProgramId(String str) {
        k.f(str, "<set-?>");
        this.programId = str;
    }
}
