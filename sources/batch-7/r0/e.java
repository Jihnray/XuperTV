package r0;

import android.content.Context;
import com.advertlib.bean.AdInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.k;
import me.l;
import u0.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e {
    private final String a = e.class.getSimpleName();
    private final HashMap<String, List<String>> b = new HashMap<>();
    private AdInfo c;

    public final List<AdInfo> a(Context context, String str, List<AdInfo> list, String str2, String str3, long j, boolean z, String str4) {
        k.f(context, "context");
        k.f(str, "adType");
        k.f(list, "adInfos");
        k.f(str3, "userIdentity");
        k.f(str4, "hasPay");
        ArrayList<AdInfo> arrayListC = g.a.c(context, str, list, str3, j, z, str4);
        if (arrayListC == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!(str2 == null || str2.length() == 0)) {
            String str5 = str + str2;
            List<String> arrayList2 = this.b.get(str5);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
                this.b.put(str5, arrayList2);
            }
            ArrayList arrayList3 = new ArrayList();
            for (AdInfo adInfo : arrayListC) {
                if (l.h(str2, adInfo.getMedia_type(), true)) {
                    k.e(adInfo, "item");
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
            if (arrayListC.size() == 1) {
                return arrayListC;
            }
            List<String> arrayList4 = this.b.get(str);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList<>();
                this.b.put(str, arrayList4);
            }
            for (AdInfo adInfo4 : arrayListC) {
                if (!arrayList4.contains(adInfo4.getAd_id())) {
                    k.e(adInfo4, "item");
                    arrayList.add(adInfo4);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(arrayListC);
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

    public final void b(AdInfo adInfo) {
        k.f(adInfo, "adInfo");
        this.c = adInfo;
    }
}
