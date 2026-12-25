package com.bigbee.bean.request;

import com.bigbee.db.IEventTransport;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class BaseRequestBean implements IEventTransport {
    protected String appVer;
    protected String eventId;
    protected String rangerVer;
    protected long startTime;
    protected String sysVer;

    public BaseRequestBean() {
    }

    public BaseRequestBean(String str, String str2, long j, String str3, String str4) {
        this.appVer = str;
        this.sysVer = str2;
        this.startTime = j;
        this.eventId = str3;
        this.rangerVer = str4;
    }
}
