package com.titans.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AudioTrack {
    private String lang;
    private int trackId;

    public static /* synthetic */ AudioTrack copy$default(AudioTrack audioTrack, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = audioTrack.trackId;
        }
        if ((i2 & 2) != 0) {
            str = audioTrack.lang;
        }
        return audioTrack.copy(i, str);
    }

    public final int component1() {
        return this.trackId;
    }

    public final String component2() {
        return this.lang;
    }

    public final AudioTrack copy(int i, String str) {
        k.f(str, "lang");
        return new AudioTrack(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioTrack)) {
            return false;
        }
        AudioTrack audioTrack = (AudioTrack) obj;
        return this.trackId == audioTrack.trackId && k.a(this.lang, audioTrack.lang);
    }

    public int hashCode() {
        return (this.trackId * 31) + this.lang.hashCode();
    }

    public String toString() {
        return "AudioTrack(trackId=" + this.trackId + ", lang=" + this.lang + ')';
    }

    public AudioTrack(int i, String str) {
        k.f(str, "lang");
        this.trackId = i;
        this.lang = str;
    }

    public final String getLang() {
        return this.lang;
    }

    public final int getTrackId() {
        return this.trackId;
    }

    public final void setLang(String str) {
        k.f(str, "<set-?>");
        this.lang = str;
    }

    public final void setTrackId(int i) {
        this.trackId = i;
    }
}
