package nc;

import core.request.result.AssetList;
import core.request.result.RecommendList;
import java.util.List;
import kotlin.jvm.internal.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d {
    private int a;
    private int b;
    private List<RecommendList> c;
    private List<c> d;
    private List<AssetList> e;
    private boolean f;

    public d(int i, int i2, List<RecommendList> list, List<c> list2, List<AssetList> list3, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = list;
        this.d = list2;
        this.e = list3;
        this.f = z;
    }

    public final List<AssetList> a() {
        return this.e;
    }

    public final List<c> b() {
        return this.d;
    }

    public final int c() {
        return this.b;
    }

    public final int d() {
        return this.a;
    }

    public final List<RecommendList> e() {
        return this.c;
    }

    public final boolean f() {
        return this.f;
    }

    public final void g(List<AssetList> list) {
        this.e = list;
    }

    public final void h(int i) {
        this.a = i;
    }

    public final void i(boolean z) {
        this.f = z;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("HomeVodExtra(position=");
        sb2.append(this.a);
        sb2.append(", itemType=");
        sb2.append(this.b);
        sb2.append(", recommendData=");
        List<RecommendList> list = this.c;
        sb2.append(list != null ? Integer.valueOf(list.size()) : null);
        sb2.append(", childColumns=");
        sb2.append(this.d);
        sb2.append(", assetLists=");
        sb2.append(this.e);
        sb2.append(", showMock=");
        sb2.append(this.f);
        return sb2.toString();
    }

    public /* synthetic */ d(int i, int i2, List list, List list2, List list3, boolean z, int i3, g gVar) {
        this(i, i2, list, list2, (i3 & 16) != 0 ? null : list3, (i3 & 32) != 0 ? true : z);
    }
}
