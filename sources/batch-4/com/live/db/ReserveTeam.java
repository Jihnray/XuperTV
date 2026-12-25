package com.live.db;

import kotlin.jvm.internal.k;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Table(name = "reserve_team")
public final class ReserveTeam {

    @Column(isId = true, name = "id")
    private long id;

    @Column(name = "gid")
    private String gid = "";

    @Column(name = "t_id")
    private String teamId = "";

    @Column(name = "t_name")
    private String name = "";

    @Column(name = "t_alias")
    private String alias = "";

    @Column(name = "t_logo")
    private String logo = "";

    public final String getAlias() {
        return this.alias;
    }

    public final String getGid() {
        return this.gid;
    }

    public final long getId() {
        return this.id;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTeamId() {
        return this.teamId;
    }

    public final void setAlias(String str) {
        k.f(str, "<set-?>");
        this.alias = str;
    }

    public final void setGid(String str) {
        k.f(str, "<set-?>");
        this.gid = str;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setLogo(String str) {
        k.f(str, "<set-?>");
        this.logo = str;
    }

    public final void setName(String str) {
        k.f(str, "<set-?>");
        this.name = str;
    }

    public final void setTeamId(String str) {
        k.f(str, "<set-?>");
        this.teamId = str;
    }

    public String toString() {
        return "ReserveTeam(id=" + this.id + ", gid='" + this.gid + "', teamId='" + this.teamId + "', name='" + this.name + "', alias='" + this.alias + "', logo='" + this.logo + "')";
    }
}
