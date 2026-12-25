package com.live.db;

import kotlin.jvm.internal.k;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Table(name = "PlaybackPositionModel")
public final class PlaybackPositionModel {

    @Column(isId = true, name = "code")
    private String code;

    @Column(name = "position")
    private String position;

    public PlaybackPositionModel() {
        this.position = "";
    }

    public final String getCode() {
        return this.code;
    }

    public final String getPosition() {
        return this.position;
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setPosition(String str) {
        k.f(str, "<set-?>");
        this.position = str;
    }

    public String toString() {
        return "PlaybackPositionModel(code=" + this.code + ", position='" + this.position + "')";
    }

    public PlaybackPositionModel(String str, String str2) {
        k.f(str, "code");
        k.f(str2, "position");
        this.code = str;
        this.position = str2;
    }
}
