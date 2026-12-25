package g7;

import android.text.TextUtils;
import core.request.result.Channel;
import core.request.result.ChildColumn;
import core.request.result.FavIdDataItem;
import core.request.result.FavoriteList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w {
    public static final w a = new w();
    private static int b = 2;
    private static final HashMap<String, FavoriteList> c = new HashMap<>();
    private static List<FavoriteList> d;

    private w() {
    }

    public final void h() {
        b = 2;
        c.clear();
        List<FavoriteList> list = d;
        if (list != null) {
            list.clear();
        }
    }

    public final void a(FavIdDataItem favIdDataItem, String str) {
        if (favIdDataItem == null) {
            return;
        }
        FavoriteList favoriteList = new FavoriteList(favIdDataItem.getFavoriteId(), favIdDataItem.getContentId(), "", null, null, null, null, 0, 0, null, null, 0.0f, null, null, null, 0, 0, null, null, null, null, str, null, 6291448, null);
        HashMap<String, FavoriteList> map = c;
        if (map.get(favIdDataItem.getContentId()) == null) {
            String contentId = favIdDataItem.getContentId();
            if (contentId == null) {
                contentId = "";
            }
            map.put(contentId, favoriteList);
            if (d == null) {
                d = new ArrayList();
            }
            List<FavoriteList> list = d;
            if (list != null) {
                list.add(0, favoriteList);
            }
        }
    }

    public final FavoriteList c(Channel channel) {
        if (channel == null) {
            return null;
        }
        HashMap<String, FavoriteList> map = c;
        if (map.size() == 0) {
            return null;
        }
        return map.get(channel.getChannelCode());
    }

    public final List<Channel> d() {
        List<Channel> arrayList;
        List<FavoriteList> list;
        ArrayList arrayList2 = new ArrayList();
        f fVar = f.a;
        List<Channel> listJ = fVar.j(fVar.o());
        if (fVar.p() != null) {
            ChildColumn childColumnP = fVar.p();
            kotlin.jvm.internal.k.c(childColumnP);
            arrayList = fVar.j(childColumnP.getId());
        } else {
            arrayList = new ArrayList<>();
        }
        if (listJ != null && (list = d) != null && arrayList != null && list != null) {
            for (FavoriteList favoriteList : list) {
                if (!kotlin.jvm.internal.k.a(favoriteList.getSupportVideoType(), "av1")) {
                    for (Channel channel : listJ) {
                        if (kotlin.jvm.internal.k.a(favoriteList.getContentId(), channel.getChannelCode())) {
                            channel.setFav(true);
                            arrayList2.add(channel);
                            break;
                        }
                    }
                } else {
                    for (Channel channel2 : arrayList) {
                        if (kotlin.jvm.internal.k.a(favoriteList.getContentId(), channel2.getChannelCode())) {
                            channel2.setFav(true);
                            arrayList2.add(channel2);
                            break;
                        }
                    }
                }
            }
        }
        return arrayList2;
    }

    public final int e() {
        return b;
    }

    public final void f(List<Channel> list) {
        if (c.size() == 0 || list == null) {
            return;
        }
        for (Channel channel : list) {
            channel.setFav(c.get(channel.getChannelCode()) != null);
        }
    }

    public final boolean g(String channelCode) {
        kotlin.jvm.internal.k.f(channelCode, "channelCode");
        HashMap<String, FavoriteList> map = c;
        return (map.size() == 0 || map.get(channelCode) == null) ? false : true;
    }

    public final void i(List<FavoriteList> list) {
        c.clear();
        List<FavoriteList> list2 = d;
        d = list;
        if (list != null) {
            for (FavoriteList favoriteList : list) {
                if (!TextUtils.isEmpty(favoriteList.getContentId())) {
                    HashMap<String, FavoriteList> map = c;
                    String contentId = favoriteList.getContentId();
                    kotlin.jvm.internal.k.c(contentId);
                    map.put(contentId, favoriteList);
                }
            }
        }
        if (list2 != null) {
            for (FavoriteList favoriteList2 : list2) {
                HashMap<String, FavoriteList> map2 = c;
                if (map2.get(favoriteList2.getContentId()) == null) {
                    List<FavoriteList> list3 = d;
                    if (list3 != null) {
                        list3.add(favoriteList2);
                    }
                    String contentId2 = favoriteList2.getContentId();
                    kotlin.jvm.internal.k.c(contentId2);
                    map2.put(contentId2, favoriteList2);
                }
            }
            list2.clear();
        }
    }

    public final void j(int i8) {
        b = i8;
    }

    public final void b(String str) {
        FavoriteList favoriteList;
        List<FavoriteList> list;
        if (!TextUtils.isEmpty(str) && (favoriteList = (FavoriteList) kotlin.jvm.internal.a0.c(c).remove(str)) != null && (list = d) != null) {
            list.remove(favoriteList);
        }
    }
}
