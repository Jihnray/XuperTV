package com.titan.thumbnail;

import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ThumbnailResult {
    private int combine_hn;
    private int combine_wn;
    private List<CombineData> combines;
    private int height;
    private String name;
    private int nb_snapshots;
    private String source_url;
    private int width;

    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.width;
    }

    public final int component3() {
        return this.height;
    }

    public final int component4() {
        return this.combine_wn;
    }

    public final int component5() {
        return this.combine_hn;
    }

    public final int component6() {
        return this.nb_snapshots;
    }

    public final String component7() {
        return this.source_url;
    }

    public final List<CombineData> component8() {
        return this.combines;
    }

    public final ThumbnailResult copy(String str, int i, int i2, int i3, int i4, int i5, String str2, List<CombineData> list) {
        k.f(str, "name");
        return new ThumbnailResult(str, i, i2, i3, i4, i5, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThumbnailResult)) {
            return false;
        }
        ThumbnailResult thumbnailResult = (ThumbnailResult) obj;
        return k.a(this.name, thumbnailResult.name) && this.width == thumbnailResult.width && this.height == thumbnailResult.height && this.combine_wn == thumbnailResult.combine_wn && this.combine_hn == thumbnailResult.combine_hn && this.nb_snapshots == thumbnailResult.nb_snapshots && k.a(this.source_url, thumbnailResult.source_url) && k.a(this.combines, thumbnailResult.combines);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.name.hashCode() * 31) + this.width) * 31) + this.height) * 31) + this.combine_wn) * 31) + this.combine_hn) * 31) + this.nb_snapshots) * 31;
        String str = this.source_url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<CombineData> list = this.combines;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ThumbnailResult(name=" + this.name + ", width=" + this.width + ", height=" + this.height + ", combine_wn=" + this.combine_wn + ", combine_hn=" + this.combine_hn + ", nb_snapshots=" + this.nb_snapshots + ", source_url=" + this.source_url + ", combines=" + this.combines + ')';
    }

    public ThumbnailResult(String str, int i, int i2, int i3, int i4, int i5, String str2, List<CombineData> list) {
        k.f(str, "name");
        this.name = str;
        this.width = i;
        this.height = i2;
        this.combine_wn = i3;
        this.combine_hn = i4;
        this.nb_snapshots = i5;
        this.source_url = str2;
        this.combines = list;
    }

    public final int getCombine_hn() {
        return this.combine_hn;
    }

    public final int getCombine_wn() {
        return this.combine_wn;
    }

    public final List<CombineData> getCombines() {
        return this.combines;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getName() {
        return this.name;
    }

    public final int getNb_snapshots() {
        return this.nb_snapshots;
    }

    public final String getSource_url() {
        return this.source_url;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setCombine_hn(int i) {
        this.combine_hn = i;
    }

    public final void setCombine_wn(int i) {
        this.combine_wn = i;
    }

    public final void setCombines(List<CombineData> list) {
        this.combines = list;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setName(String str) {
        k.f(str, "<set-?>");
        this.name = str;
    }

    public final void setNb_snapshots(int i) {
        this.nb_snapshots = i;
    }

    public final void setSource_url(String str) {
        this.source_url = str;
    }

    public final void setWidth(int i) {
        this.width = i;
    }
}
