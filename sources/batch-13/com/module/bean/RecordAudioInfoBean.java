package com.module.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RecordAudioInfoBean {
    private String audio;
    private int audioIndex;
    private int sourceIndex;

    public static /* synthetic */ RecordAudioInfoBean copy$default(RecordAudioInfoBean recordAudioInfoBean, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = recordAudioInfoBean.sourceIndex;
        }
        if ((i3 & 2) != 0) {
            str = recordAudioInfoBean.audio;
        }
        if ((i3 & 4) != 0) {
            i2 = recordAudioInfoBean.audioIndex;
        }
        return recordAudioInfoBean.copy(i, str, i2);
    }

    public final int component1() {
        return this.sourceIndex;
    }

    public final String component2() {
        return this.audio;
    }

    public final int component3() {
        return this.audioIndex;
    }

    public final RecordAudioInfoBean copy(int i, String str, int i2) {
        k.f(str, "audio");
        return new RecordAudioInfoBean(i, str, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecordAudioInfoBean)) {
            return false;
        }
        RecordAudioInfoBean recordAudioInfoBean = (RecordAudioInfoBean) obj;
        return this.sourceIndex == recordAudioInfoBean.sourceIndex && k.a(this.audio, recordAudioInfoBean.audio) && this.audioIndex == recordAudioInfoBean.audioIndex;
    }

    public int hashCode() {
        return (((this.sourceIndex * 31) + this.audio.hashCode()) * 31) + this.audioIndex;
    }

    public String toString() {
        return "RecordAudioInfoBean(sourceIndex=" + this.sourceIndex + ", audio=" + this.audio + ", audioIndex=" + this.audioIndex + ')';
    }

    public RecordAudioInfoBean(int i, String str, int i2) {
        k.f(str, "audio");
        this.sourceIndex = i;
        this.audio = str;
        this.audioIndex = i2;
    }

    public final String getAudio() {
        return this.audio;
    }

    public final int getAudioIndex() {
        return this.audioIndex;
    }

    public final int getSourceIndex() {
        return this.sourceIndex;
    }

    public final void setAudio(String str) {
        k.f(str, "<set-?>");
        this.audio = str;
    }

    public final void setAudioIndex(int i) {
        this.audioIndex = i;
    }

    public final void setSourceIndex(int i) {
        this.sourceIndex = i;
    }
}
