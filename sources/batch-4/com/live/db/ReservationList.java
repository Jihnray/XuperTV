package com.live.db;

import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.k;
import me.j;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Table(name = "ReservationList")
public final class ReservationList {

    @Column(name = "channelCode")
    private String channelCode;

    @Column(name = "content")
    private String content;

    @Column(name = "date")
    private String date;

    @Column(name = "expireTime")
    private long expireTime;

    @Column(name = "fileUrl")
    private String fileUrl;

    @Column(isId = true, name = "id")
    private long id;

    @Column(name = "isNotified")
    private int isNotified;
    private boolean isPlaying;
    private boolean isReserve;

    @Column(name = "isRestore")
    private int isRestore;

    @Column(name = "name")
    private String name;

    @Column(name = "startTime")
    private String startTime;

    @Column(name = "time")
    private String time;

    public ReservationList() {
        this.isReserve = true;
        this.isRestore = 1;
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getDate() {
        return this.date;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final String getFileUrl() {
        return this.fileUrl;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final String getTime() {
        return this.time;
    }

    public final int isNotified() {
        return this.isNotified;
    }

    public final boolean isPlaying() {
        return this.isPlaying;
    }

    public final boolean isReserve() {
        return this.isReserve;
    }

    public final int isRestore() {
        return this.isRestore;
    }

    public final void setChannelCode(String str) {
        this.channelCode = str;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setDate(String str) {
        this.date = str;
    }

    public final void setExpireTime(long j) {
        this.expireTime = j;
    }

    public final void setFileUrl(String str) {
        this.fileUrl = str;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNotified(int i) {
        this.isNotified = i;
    }

    public final void setPlaying(boolean z) {
        this.isPlaying = z;
    }

    public final void setReserve(boolean z) {
        this.isReserve = z;
    }

    public final void setRestore(int i) {
        this.isRestore = i;
    }

    public final void setStartTime(String str) {
        this.startTime = str;
    }

    public final void setTime(String str) {
        this.time = str;
    }

    public String toString() {
        return "ReservationList{id=" + this.id + ", channelCode='" + this.channelCode + "', name='" + this.name + "', date='" + this.date + "', time='" + this.time + "', content='" + this.content + "', fileUrl='" + this.fileUrl + "', startTime='" + this.startTime + "', expireTime=" + this.expireTime + '}';
    }

    public ReservationList(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        List listE;
        List listE2;
        List listE3;
        List listE4;
        k.f(str, "channelCode");
        k.f(str2, "name");
        k.f(str3, "date");
        k.f(str4, "time");
        k.f(str5, "content");
        k.f(str6, "fileUrl");
        this.isReserve = true;
        this.channelCode = str;
        this.name = str2;
        this.date = str3;
        this.time = str4;
        this.content = str5;
        this.fileUrl = str6;
        this.isRestore = i;
        List listF = new j("-").f(str3, 0);
        if (!listF.isEmpty()) {
            ListIterator listIterator = listF.listIterator(listF.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (!(((String) listIterator.previous()).length() == 0)) {
                        listE = ud.j.P(listF, listIterator.nextIndex() + 1);
                        break;
                    }
                } else {
                    listE = ud.j.e();
                    break;
                }
            }
        } else {
            listE = ud.j.e();
            break;
        }
        String[] strArr = (String[]) listE.toArray(new String[0]);
        List listF2 = new j("-").f(str4, 0);
        if (!listF2.isEmpty()) {
            ListIterator listIterator2 = listF2.listIterator(listF2.size());
            while (true) {
                if (listIterator2.hasPrevious()) {
                    if (!(((String) listIterator2.previous()).length() == 0)) {
                        listE2 = ud.j.P(listF2, listIterator2.nextIndex() + 1);
                        break;
                    }
                } else {
                    listE2 = ud.j.e();
                    break;
                }
            }
        } else {
            listE2 = ud.j.e();
            break;
        }
        String[] strArr2 = (String[]) listE2.toArray(new String[0]);
        String str7 = strArr2[0];
        this.startTime = str7;
        k.c(str7);
        List listF3 = new j(":").f(str7, 0);
        if (!listF3.isEmpty()) {
            ListIterator listIterator3 = listF3.listIterator(listF3.size());
            while (true) {
                if (listIterator3.hasPrevious()) {
                    if (!(((String) listIterator3.previous()).length() == 0)) {
                        listE3 = ud.j.P(listF3, listIterator3.nextIndex() + 1);
                        break;
                    }
                } else {
                    listE3 = ud.j.e();
                    break;
                }
            }
        } else {
            listE3 = ud.j.e();
            break;
        }
        String[] strArr3 = (String[]) listE3.toArray(new String[0]);
        List listF4 = new j(":").f(strArr2[1], 0);
        if (!listF4.isEmpty()) {
            ListIterator listIterator4 = listF4.listIterator(listF4.size());
            while (true) {
                if (listIterator4.hasPrevious()) {
                    if (!(((String) listIterator4.previous()).length() == 0)) {
                        listE4 = ud.j.P(listF4, listIterator4.nextIndex() + 1);
                        break;
                    }
                } else {
                    listE4 = ud.j.e();
                    break;
                }
            }
        } else {
            listE4 = ud.j.e();
            break;
        }
        String[] strArr4 = (String[]) listE4.toArray(new String[0]);
        Integer numValueOf = Integer.valueOf(strArr3[0] + strArr3[1]);
        k.e(numValueOf, "valueOf(starts[0] + starts[1])");
        int iIntValue = numValueOf.intValue();
        Integer numValueOf2 = Integer.valueOf(strArr4[0] + strArr4[1]);
        k.e(numValueOf2, "valueOf(endTime[0] + endTime[1])");
        if (iIntValue > numValueOf2.intValue()) {
            Long lValueOf = Long.valueOf(strArr[0] + strArr[1] + strArr[2] + "24" + strArr4[1]);
            k.e(lValueOf, "valueOf(date1[0] + date1…te1[2] + 24 + endTime[1])");
            this.expireTime = lValueOf.longValue();
            return;
        }
        Long lValueOf2 = Long.valueOf(strArr[0] + strArr[1] + strArr[2] + strArr4[0] + strArr4[1]);
        k.e(lValueOf2, "valueOf(date1[0] + date1… endTime[0] + endTime[1])");
        this.expireTime = lValueOf2.longValue();
    }
}
