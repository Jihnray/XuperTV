package u0;

import android.content.Context;
import com.advertlib.bean.AdInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g {
    public static final g a = new g();
    private static Integer b;

    private g() {
    }

    public final boolean d(boolean z, long j, long j2) {
        return z && j == j2 && j != 0;
    }

    public final AdInfo a(Context context, String str, AdInfo adInfo, String str2, long j, boolean z, String str3) {
        k.f(context, "context");
        k.f(str, "adType");
        k.f(adInfo, "adInfo");
        k.f(str2, "userIdentity");
        k.f(str3, "hasPay");
        Integer identityFrequency = adInfo.getIdentityFrequency(str2, str3);
        if (identityFrequency != null && identityFrequency.intValue() == 0) {
            return null;
        }
        long jLongValue = ((Number) f.a.b(context, str, adInfo.getAd_id(), 0L)).longValue();
        if (identityFrequency == null || (j - jLongValue <= identityFrequency.intValue() * 60 * 60 * 1000 && !d(z, jLongValue, j))) {
            return null;
        }
        return adInfo;
    }

    public final int b(Context context) {
        k.f(context, "context");
        if (b == null) {
            b = Integer.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 64).versionCode);
        }
        Integer num = b;
        k.c(num);
        return num.intValue();
    }

    public final ArrayList<AdInfo> c(Context context, String str, List<AdInfo> list, String str2, long j, boolean z, String str3) {
        k.f(context, "context");
        k.f(str, "adType");
        k.f(str2, "userIdentity");
        k.f(str3, "hasPay");
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList<AdInfo> arrayList = new ArrayList<>();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AdInfo adInfoA = a.a(context, str, (AdInfo) it.next(), str2, j, z, str3);
            if (adInfoA != null) {
                arrayList.add(adInfoA);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }
}
