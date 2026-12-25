package com.module.event;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ShowErrorMsgEvent {
    private String errorCode;
    private String uri;

    public ShowErrorMsgEvent(String str, String str2) {
        k.f(str, "errorCode");
        k.f(str2, "uri");
        this.errorCode = str;
        this.uri = str2;
    }

    public /* synthetic */ ShowErrorMsgEvent(String str, String str2, int i, g gVar) {
        this(str, (i & 2) != 0 ? "" : str2);
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getUri() {
        return this.uri;
    }

    public final void setErrorCode(String str) {
        k.f(str, "<set-?>");
        this.errorCode = str;
    }

    public final void setUri(String str) {
        k.f(str, "<set-?>");
        this.uri = str;
    }
}
