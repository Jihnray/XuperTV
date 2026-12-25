package r0;

import com.advertlib.bean.AdInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import kotlin.jvm.internal.k;
import me.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d implements c {
    private final String a = d.class.getSimpleName();
    private final HashMap<String, List<String>> b = new HashMap<>();
    private AdInfo c;

    @Override // r0.c
    public List<AdInfo> a(String str, List<AdInfo> list, String str2) {
        k.f(str, "adType");
        k.f(list, "adInfos");
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!(str2 == null || str2.length() == 0)) {
            String str3 = str + str2;
            List<String> arrayList2 = this.b.get(str3);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
                this.b.put(str3, arrayList2);
            }
            ArrayList arrayList3 = new ArrayList();
            for (AdInfo adInfo : list) {
                if (l.h(str2, adInfo.getMedia_type(), true)) {
                    arrayList3.add(adInfo);
                    if (!arrayList2.contains(adInfo.getAd_id())) {
                        arrayList.add(adInfo);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(arrayList3);
                arrayList2.clear();
                if (this.c != null && arrayList.size() > 1) {
                    AdInfo adInfo2 = this.c;
                    k.c(adInfo2);
                    arrayList.remove(adInfo2);
                    AdInfo adInfo3 = this.c;
                    k.c(adInfo3);
                    arrayList2.add(adInfo3.getAd_id());
                }
            }
        } else {
            if (list.size() == 1) {
                return list;
            }
            List<String> arrayList4 = this.b.get(str);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList<>();
                this.b.put(str, arrayList4);
            }
            for (AdInfo adInfo4 : list) {
                if (!arrayList4.contains(adInfo4.getAd_id())) {
                    arrayList.add(adInfo4);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(list);
                arrayList4.clear();
                if (this.c != null && arrayList.size() > 1) {
                    AdInfo adInfo5 = this.c;
                    k.c(adInfo5);
                    arrayList.remove(adInfo5);
                    AdInfo adInfo6 = this.c;
                    k.c(adInfo6);
                    arrayList4.add(adInfo6.getAd_id());
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @Override // r0.c
    public AdInfo b(String str, List<AdInfo> list, String str2) {
        List<String> arrayList;
        k.f(str, "adType");
        k.f(list, "adInfos");
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (!(str2 == null || str2.length() == 0)) {
            String str3 = str + str2;
            List<String> arrayList3 = this.b.get(str3);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList<>();
                this.b.put(str3, arrayList3);
            }
            ArrayList arrayList4 = new ArrayList();
            for (AdInfo adInfo : list) {
                if (l.h(str2, adInfo.getMedia_type(), true)) {
                    arrayList4.add(adInfo);
                    if (!arrayList3.contains(adInfo.getAd_id())) {
                        arrayList2.add(adInfo);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(arrayList4);
                arrayList3.clear();
                if (this.c != null && arrayList2.size() > 1) {
                    AdInfo adInfo2 = this.c;
                    k.c(adInfo2);
                    arrayList2.remove(adInfo2);
                    AdInfo adInfo3 = this.c;
                    k.c(adInfo3);
                    arrayList3.add(adInfo3.getAd_id());
                }
            }
            arrayList = arrayList3;
        } else {
            if (list.size() == 1) {
                return list.get(0);
            }
            arrayList = this.b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.b.put(str, arrayList);
            }
            for (AdInfo adInfo4 : list) {
                if (!arrayList.contains(adInfo4.getAd_id())) {
                    arrayList2.add(adInfo4);
                }
            }
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(list);
                arrayList.clear();
                if (this.c != null && arrayList2.size() > 1) {
                    AdInfo adInfo5 = this.c;
                    k.c(adInfo5);
                    arrayList2.remove(adInfo5);
                    AdInfo adInfo6 = this.c;
                    k.c(adInfo6);
                    arrayList.add(adInfo6.getAd_id());
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        AdInfo adInfo7 = (AdInfo) arrayList2.get(new Random().nextInt(arrayList2.size()));
        arrayList.add(adInfo7.getAd_id());
        this.c = adInfo7;
        return adInfo7;
    }

    @Override // r0.c
    public void c(AdInfo adInfo) {
        k.f(adInfo, "adInfo");
        this.c = adInfo;
    }
}
