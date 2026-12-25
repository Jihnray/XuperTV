package core.request.result;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class HomeData {
    private static final int TYPE_RCM = 0;
    private String alias;
    private List<AssetList> assetList;
    private String code;
    private int columnId;
    private ArrayList<ChildColumn> columnList;
    private ArrayList<Channel> liveList;
    private ArrayList<Match> matchList;
    private String name;
    private ArrayList<RecommendList> rcmList;
    private int viewType;
    public static final Companion Companion = new Companion(null);
    private static final int TYPE_ITEM = 1;
    private static final int TYPE_COLUMN = 2;
    private static final int TYPE_MATCH = 3;
    private static final int TYPE_LIVE_STREAM = 4;
    private static final int TYPE_BACK_TOP = 5;

    public HomeData(int i, String str, String str2, String str3, List<AssetList> list) {
        k.f(str, "code");
        k.f(str2, "name");
        k.f(str3, "alias");
        k.f(list, "assetList");
        this.columnId = i;
        this.code = str;
        this.name = str2;
        this.alias = str3;
        this.assetList = list;
        this.viewType = TYPE_ITEM;
        this.rcmList = new ArrayList<>();
        this.columnList = new ArrayList<>();
        this.matchList = new ArrayList<>();
        this.liveList = new ArrayList<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeData copy$default(HomeData homeData, int i, String str, String str2, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = homeData.columnId;
        }
        if ((i2 & 2) != 0) {
            str = homeData.code;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = homeData.name;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            str3 = homeData.alias;
        }
        String str6 = str3;
        if ((i2 & 16) != 0) {
            list = homeData.assetList;
        }
        return homeData.copy(i, str4, str5, str6, list);
    }

    public final int component1() {
        return this.columnId;
    }

    public final String component2() {
        return this.code;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.alias;
    }

    public final List<AssetList> component5() {
        return this.assetList;
    }

    public final HomeData copy(int i, String str, String str2, String str3, List<AssetList> list) {
        k.f(str, "code");
        k.f(str2, "name");
        k.f(str3, "alias");
        k.f(list, "assetList");
        return new HomeData(i, str, str2, str3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeData)) {
            return false;
        }
        HomeData homeData = (HomeData) obj;
        return this.columnId == homeData.columnId && k.a(this.code, homeData.code) && k.a(this.name, homeData.name) && k.a(this.alias, homeData.alias) && k.a(this.assetList, homeData.assetList);
    }

    public int hashCode() {
        return (((((((this.columnId * 31) + this.code.hashCode()) * 31) + this.name.hashCode()) * 31) + this.alias.hashCode()) * 31) + this.assetList.hashCode();
    }

    public String toString() {
        return "HomeData(columnId=" + this.columnId + ", code=" + this.code + ", name=" + this.name + ", alias=" + this.alias + ", assetList=" + this.assetList + ')';
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final int getTYPE_BACK_TOP() {
            return HomeData.TYPE_BACK_TOP;
        }

        public final int getTYPE_COLUMN() {
            return HomeData.TYPE_COLUMN;
        }

        public final int getTYPE_ITEM() {
            return HomeData.TYPE_ITEM;
        }

        public final int getTYPE_LIVE_STREAM() {
            return HomeData.TYPE_LIVE_STREAM;
        }

        public final int getTYPE_MATCH() {
            return HomeData.TYPE_MATCH;
        }

        public final int getTYPE_RCM() {
            return HomeData.TYPE_RCM;
        }
    }

    public final String getAlias() {
        return this.alias;
    }

    public final List<AssetList> getAssetList() {
        return this.assetList;
    }

    public final String getCode() {
        return this.code;
    }

    public final int getColumnId() {
        return this.columnId;
    }

    public final ArrayList<ChildColumn> getColumnList() {
        return this.columnList;
    }

    public final ArrayList<Channel> getLiveList() {
        return this.liveList;
    }

    public final ArrayList<Match> getMatchList() {
        return this.matchList;
    }

    public final String getName() {
        return this.name;
    }

    public final ArrayList<RecommendList> getRcmList() {
        return this.rcmList;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public final void setAlias(String str) {
        k.f(str, "<set-?>");
        this.alias = str;
    }

    public final void setAssetList(List<AssetList> list) {
        k.f(list, "<set-?>");
        this.assetList = list;
    }

    public final void setCode(String str) {
        k.f(str, "<set-?>");
        this.code = str;
    }

    public final void setColumnId(int i) {
        this.columnId = i;
    }

    public final void setColumnList(ArrayList<ChildColumn> arrayList) {
        k.f(arrayList, "<set-?>");
        this.columnList = arrayList;
    }

    public final void setLiveList(ArrayList<Channel> arrayList) {
        k.f(arrayList, "<set-?>");
        this.liveList = arrayList;
    }

    public final void setMatchList(ArrayList<Match> arrayList) {
        k.f(arrayList, "<set-?>");
        this.matchList = arrayList;
    }

    public final void setName(String str) {
        k.f(str, "<set-?>");
        this.name = str;
    }

    public final void setRcmList(ArrayList<RecommendList> arrayList) {
        k.f(arrayList, "<set-?>");
        this.rcmList = arrayList;
    }

    public final void setViewType(int i) {
        this.viewType = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeData(int i, ArrayList<RecommendList> arrayList) {
        this(-1, "", "", "", new ArrayList());
        k.f(arrayList, "rcmList");
        this.viewType = i;
        this.rcmList = arrayList;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeData(ArrayList<ChildColumn> arrayList) {
        this(-1, "", "", "", new ArrayList());
        k.f(arrayList, "columnList");
        this.viewType = TYPE_COLUMN;
        this.columnList = arrayList;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeData(int i, List<Match> list) {
        this(-1, "", "", "", new ArrayList());
        k.f(list, "matchList");
        this.viewType = i;
        this.matchList = (ArrayList) list;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeData(List<Channel> list) {
        this(-1, "", "", "", new ArrayList());
        k.f(list, "liveList");
        this.viewType = TYPE_LIVE_STREAM;
        this.liveList = (ArrayList) list;
    }
}
