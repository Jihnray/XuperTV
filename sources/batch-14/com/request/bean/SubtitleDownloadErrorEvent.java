package com.request.bean;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SubtitleDownloadErrorEvent {
    private String errorMessage;
    private String programId;

    public SubtitleDownloadErrorEvent(String str, String str2) {
        k.f(str, "programId");
        k.f(str2, "errorMessage");
        this.programId = str;
        this.errorMessage = str2;
    }

    public /* synthetic */ SubtitleDownloadErrorEvent(String str, String str2, int i, g gVar) {
        this(str, (i & 2) != 0 ? "" : str2);
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getProgramId() {
        return this.programId;
    }

    public final void setErrorMessage(String str) {
        k.f(str, "<set-?>");
        this.errorMessage = str;
    }

    public final void setProgramId(String str) {
        k.f(str, "<set-?>");
        this.programId = str;
    }
}
