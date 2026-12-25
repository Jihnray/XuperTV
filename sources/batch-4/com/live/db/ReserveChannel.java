package com.live.db;

import kotlin.jvm.internal.k;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Table(name = "reserve_channel")
public final class ReserveChannel {

    @Column(isId = true, name = "id")
    private long id;

    @Column(name = "gid")
    private String gid = "";

    @Column(name = "c_code")
    private String code = "";

    @Column(name = "c_name")
    private String name = "";

    public final String getCode() {
        return this.code;
    }

    public final String getGid() {
        return this.gid;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final void setCode(String str) {
        k.f(str, "<set-?>");
        this.code = str;
    }

    public final void setGid(String str) {
        k.f(str, "<set-?>");
        this.gid = str;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setName(String str) {
        k.f(str, "<set-?>");
        this.name = str;
    }

    public String toString() {
        return "ReserveChannel(id='" + this.id + "', gid='" + this.gid + "', code='" + this.code + "', name='" + this.name + "')";
    }
}
