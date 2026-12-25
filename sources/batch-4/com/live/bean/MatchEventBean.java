package com.live.bean;

import core.request.result.TeamEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class MatchEventBean implements Comparable<MatchEventBean> {
    private List<TeamEvent> ATeamEventList;
    private List<TeamEvent> BTeamEventList;
    private String eventTime;

    public MatchEventBean(String str) {
        k.f(str, "eventTime");
        this.eventTime = str;
        this.ATeamEventList = new ArrayList();
        this.BTeamEventList = new ArrayList();
    }

    @Override // java.lang.Comparable
    public int compareTo(MatchEventBean matchEventBean) {
        k.f(matchEventBean, "other");
        try {
            if (Integer.parseInt(this.eventTime) > Integer.parseInt(matchEventBean.eventTime)) {
                return 1;
            }
            if (Integer.parseInt(this.eventTime) < Integer.parseInt(matchEventBean.eventTime)) {
                return -1;
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    public final List<TeamEvent> getATeamEventList() {
        return this.ATeamEventList;
    }

    public final List<TeamEvent> getBTeamEventList() {
        return this.BTeamEventList;
    }

    public final String getEventTime() {
        return this.eventTime;
    }

    public final void setATeamEventList(List<TeamEvent> list) {
        k.f(list, "<set-?>");
        this.ATeamEventList = list;
    }

    public final void setBTeamEventList(List<TeamEvent> list) {
        k.f(list, "<set-?>");
        this.BTeamEventList = list;
    }

    public final void setEventTime(String str) {
        k.f(str, "<set-?>");
        this.eventTime = str;
    }
}
