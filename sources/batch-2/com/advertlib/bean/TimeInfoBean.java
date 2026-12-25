package com.advertlib.bean;

import android.os.SystemClock;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class TimeInfoBean {
    private final long localTime;
    private final long sysTime;

    public static /* synthetic */ long getCurrTime$default(TimeInfoBean timeInfoBean, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = SystemClock.elapsedRealtime();
        }
        return timeInfoBean.getCurrTime(j);
    }

    public final long getCurrTime(long j) {
        return this.sysTime + (j - this.localTime);
    }

    public final long getSysTime() {
        return this.sysTime;
    }

    public TimeInfoBean(long j, long j2) {
        this.sysTime = j;
        this.localTime = j2;
    }
}
