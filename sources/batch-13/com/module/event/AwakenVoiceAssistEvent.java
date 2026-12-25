package com.module.event;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AwakenVoiceAssistEvent {
    private final int commad;
    private String type;
    private String voiceMsg;

    public AwakenVoiceAssistEvent(int i, String str, String str2) {
        k.f(str, "voiceMsg");
        k.f(str2, "type");
        this.commad = i;
        this.voiceMsg = str;
        this.type = str2;
    }

    public final int getCommad() {
        return this.commad;
    }

    public final String getType() {
        return this.type;
    }

    public final String getVoiceMsg() {
        return this.voiceMsg;
    }

    public final void setType(String str) {
        k.f(str, "<set-?>");
        this.type = str;
    }

    public final void setVoiceMsg(String str) {
        k.f(str, "<set-?>");
        this.voiceMsg = str;
    }
}
