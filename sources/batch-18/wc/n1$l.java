package wc;

import core.request.result.TotalMovieListItem;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class n1$l extends kotlin.jvm.internal.l implements ee.l<List<TotalMovieListItem>, HashMap<String, TotalMovieListItem>> {
    final /* synthetic */ n1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    n1$l(n1 n1Var) {
        super(1);
        this.e = n1Var;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final HashMap<String, TotalMovieListItem> invoke(List<TotalMovieListItem> list) {
        String quality;
        kotlin.jvm.internal.k.f(list, "it");
        HashMap<String, TotalMovieListItem> map = new HashMap<>();
        HashMap map2 = new HashMap();
        for (TotalMovieListItem totalMovieListItem : list) {
            String quality2 = totalMovieListItem.getQuality();
            if (quality2 == null) {
                quality2 = "";
            }
            map2.put(quality2, totalMovieListItem);
            List movieList = totalMovieListItem.getMovieList();
            if (!(movieList == null || movieList.isEmpty()) && (quality = totalMovieListItem.getQuality()) != null) {
                int iHashCode = quality.hashCode();
                if (iHashCode != 1604548) {
                    if (iHashCode != 1688155) {
                        if (iHashCode == 46737913 && quality.equals("1080p")) {
                            map.put("1080p", totalMovieListItem);
                        }
                    } else if (quality.equals("720p")) {
                        map.put("720p", totalMovieListItem);
                    }
                } else if (quality.equals("480p")) {
                    map.put("480p", totalMovieListItem);
                }
            }
        }
        n1.wb(this.e, map2);
        return map;
    }
}
