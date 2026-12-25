package com.titans.entity;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum RangerPlayTag {
    LIVE("live"),
    VOD("vod"),
    RECORD("record");

    private String value;

    public final String getValue() {
        return this.value;
    }

    public final void setValue(String str) {
        k.f(str, "<set-?>");
        this.value = str;
    }

    RangerPlayTag(String str) {
        this.value = str;
    }
}
