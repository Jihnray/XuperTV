package com.live.bean;

import core.request.result.EpgProgram;
import java.util.ArrayList;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class InfoBarBean {
    private String channelCode;
    private ArrayList<String> definitions;
    private boolean faved;
    private String index;
    private ArrayList<EpgProgram> infoBarEpgs;
    private boolean locked;
    private String name;
    private String postUrl;
    private int process;
    private String supportVideoType;
    private String videoQuality;

    public InfoBarBean(String str, String str2, String str3, String str4, boolean z, boolean z2, int i, ArrayList<EpgProgram> arrayList, ArrayList<String> arrayList2, String str5, String str6) {
        k.f(str, "index");
        k.f(arrayList, "infoBarEpgs");
        k.f(arrayList2, "definitions");
        k.f(str5, "videoQuality");
        this.index = str;
        this.name = str2;
        this.channelCode = str3;
        this.postUrl = str4;
        this.faved = z;
        this.locked = z2;
        this.process = i;
        this.infoBarEpgs = arrayList;
        this.definitions = arrayList2;
        this.videoQuality = str5;
        this.supportVideoType = str6;
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final ArrayList<String> getDefinitions() {
        return this.definitions;
    }

    public final boolean getFaved() {
        return this.faved;
    }

    public final String getIndex() {
        return this.index;
    }

    public final ArrayList<EpgProgram> getInfoBarEpgs() {
        return this.infoBarEpgs;
    }

    public final boolean getLocked() {
        return this.locked;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPostUrl() {
        return this.postUrl;
    }

    public final int getProcess() {
        return this.process;
    }

    public final String getSupportVideoType() {
        return this.supportVideoType;
    }

    public final String getVideoQuality() {
        return this.videoQuality;
    }

    public final void setChannelCode(String str) {
        this.channelCode = str;
    }

    public final void setDefinitions(ArrayList<String> arrayList) {
        k.f(arrayList, "<set-?>");
        this.definitions = arrayList;
    }

    public final void setFaved(boolean z) {
        this.faved = z;
    }

    public final void setIndex(String str) {
        k.f(str, "<set-?>");
        this.index = str;
    }

    public final void setInfoBarEpgs(ArrayList<EpgProgram> arrayList) {
        k.f(arrayList, "<set-?>");
        this.infoBarEpgs = arrayList;
    }

    public final void setLocked(boolean z) {
        this.locked = z;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPostUrl(String str) {
        this.postUrl = str;
    }

    public final void setProcess(int i) {
        this.process = i;
    }

    public final void setSupportVideoType(String str) {
        this.supportVideoType = str;
    }

    public final void setVideoQuality(String str) {
        k.f(str, "<set-?>");
        this.videoQuality = str;
    }

    public /* synthetic */ InfoBarBean(String str, String str2, String str3, String str4, boolean z, boolean z2, int i, ArrayList arrayList, ArrayList arrayList2, String str5, String str6, int i2, g gVar) {
        this(str, str2, str3, str4, z, z2, (i2 & 64) != 0 ? 0 : i, (i2 & 128) != 0 ? new ArrayList() : arrayList, (i2 & 256) != 0 ? new ArrayList() : arrayList2, (i2 & 512) != 0 ? "HD" : str5, str6);
    }
}
