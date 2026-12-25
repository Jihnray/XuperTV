package org.model.notice;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class NoteInner {
    private List<String> channels;
    private long duration;
    private String info;

    public List<String> getChannels() {
        return this.channels;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getInfo() {
        return this.info;
    }

    public void setChannels(List<String> list) {
        this.channels = list;
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    public void setInfo(String str) {
        this.info = str;
    }

    public String toString() {
        return "NoteInner{info='" + this.info + "', duration=" + this.duration + ", channels=" + this.channels + '}';
    }
}
