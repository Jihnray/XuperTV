package com.advertlib.bean;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class AdvertResult {
    private List<AdvertPosition> ad_positions;
    private final Integer reporting_interval;
    private Long timestamp;
    private String user_group_id;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdvertResult copy$default(AdvertResult advertResult, String str, Long l, Integer num, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = advertResult.user_group_id;
        }
        if ((i & 2) != 0) {
            l = advertResult.timestamp;
        }
        if ((i & 4) != 0) {
            num = advertResult.reporting_interval;
        }
        if ((i & 8) != 0) {
            list = advertResult.ad_positions;
        }
        return advertResult.copy(str, l, num, list);
    }

    public final String component1() {
        return this.user_group_id;
    }

    public final Long component2() {
        return this.timestamp;
    }

    public final Integer component3() {
        return this.reporting_interval;
    }

    public final List<AdvertPosition> component4() {
        return this.ad_positions;
    }

    public final AdvertResult copy(String str, Long l, Integer num, List<AdvertPosition> list) {
        return new AdvertResult(str, l, num, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdvertResult)) {
            return false;
        }
        AdvertResult advertResult = (AdvertResult) obj;
        return k.a(this.user_group_id, advertResult.user_group_id) && k.a(this.timestamp, advertResult.timestamp) && k.a(this.reporting_interval, advertResult.reporting_interval) && k.a(this.ad_positions, advertResult.ad_positions);
    }

    public int hashCode() {
        String str = this.user_group_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.timestamp;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.reporting_interval;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<AdvertPosition> list = this.ad_positions;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "AdvertResult(user_group_id=" + this.user_group_id + ", timestamp=" + this.timestamp + ", reporting_interval=" + this.reporting_interval + ", ad_positions=" + this.ad_positions + ')';
    }

    public final List<AdvertPosition> getAd_positions() {
        return this.ad_positions;
    }

    public final Integer getReporting_interval() {
        return this.reporting_interval;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public final String getUser_group_id() {
        return this.user_group_id;
    }

    public final void setAd_positions(List<AdvertPosition> list) {
        this.ad_positions = list;
    }

    public final void setTimestamp(Long l) {
        this.timestamp = l;
    }

    public final void setUser_group_id(String str) {
        this.user_group_id = str;
    }

    public AdvertResult(String str, Long l, Integer num, List<AdvertPosition> list) {
        this.user_group_id = str;
        this.timestamp = l;
        this.reporting_interval = num;
        this.ad_positions = list;
    }
}
