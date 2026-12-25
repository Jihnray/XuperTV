package ca;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i {
    public static final i a = new i();

    private i() {
    }

    public final void a(double d, double d2, double d3, double d4, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        kotlin.jvm.internal.k.f(str, "detectType");
        kotlin.jvm.internal.k.f(str2, "pingType");
        kotlin.jvm.internal.k.f(str3, "mECode");
        kotlin.jvm.internal.k.f(str4, "mCode");
        kotlin.jvm.internal.k.f(str5, "title");
        kotlin.jvm.internal.k.f(str6, "pingHost");
        kotlin.jvm.internal.k.f(str7, "pingMsg");
        kotlin.jvm.internal.k.f(str8, "host");
        kotlin.jvm.internal.k.f(str9, "bussType");
        kotlin.jvm.internal.k.f(str10, "cdnType");
        kotlin.jvm.internal.k.f(str11, "mTransId");
        HashMap map = new HashMap();
        map.put("mCode", str4);
        map.put("title", str5);
        map.put("host", str8);
        map.put("cdnType", str10);
        map.put("bussType", str9);
        map.put("pingHost", str6);
        map.put("pingMsg", str7);
        map.put("minTime", Double.valueOf(d));
        map.put("maxTime", Double.valueOf(d2));
        map.put("aveTime", Double.valueOf(d3));
        map.put("sucRate", Double.valueOf(d4));
        map.put("detectType", str);
        map.put("pingType", str2);
        map.put("transId", str11);
        map.put("eCode", str3);
        z0.d.b(z0.d.a, "app_net_detect", map, SystemClock.elapsedRealtime(), 0L, false, false, 56, null);
    }

    public final void b(String str, String str2, String str3, int i) {
        kotlin.jvm.internal.k.f(str, "searchWords");
        kotlin.jvm.internal.k.f(str2, "title");
        kotlin.jvm.internal.k.f(str3, "actorName");
        HashMap map = new HashMap();
        map.put("title", str2);
        map.put("searchWords", str);
        map.put("actorName", str3);
        map.put("position", Integer.valueOf(i));
        z0.d.b(z0.d.a, "app_search_result_click", map, SystemClock.elapsedRealtime(), 0L, false, false, 56, null);
    }

    public final void c(String str, String str2, String str3, long j, int i, String str4, Long l, String str5) {
        kotlin.jvm.internal.k.f(str, "eCode");
        kotlin.jvm.internal.k.f(str2, "uri");
        kotlin.jvm.internal.k.f(str3, "host");
        i2.b.b("BBReportOther", "URI: " + str2 + "host : " + str3, new Object[0]);
        String strA = c3.d.a(str3, c3.d.a);
        HashMap map = new HashMap();
        map.put("eCode", str);
        map.put("uri", str2);
        kotlin.jvm.internal.k.e(strA, "desHost");
        map.put("host|DES", strA);
        map.put("duration", Long.valueOf(j));
        map.put("resumeCount", Integer.valueOf(i));
        if (str4 != null) {
            map.put("filePath", str4);
        }
        if (l != null) {
            map.put("fileSize", Long.valueOf(l.longValue()));
        }
        if (str5 != null) {
            map.put("apkMd5", str5);
        }
        Long lB = s1.b();
        kotlin.jvm.internal.k.e(lB, "getAvailableInternalMemorySize()");
        map.put("availableSize", lB);
        z0.d.b(z0.d.a, "app_update", map, SystemClock.elapsedRealtime(), 0L, false, false, 56, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0062 */
    public final void d(String str, String str2, int i, String str3, long j) {
        int i2;
        kotlin.jvm.internal.k.f(str, "searchWords");
        kotlin.jvm.internal.k.f(str2, "title");
        if (TextUtils.isEmpty(str) || j < 0 || i < 0 || TextUtils.isEmpty(str3)) {
            return;
        }
        if (str3 != null) {
            switch (str3) {
                case "voice/search/live":
                    i2 = 3;
                    break;
                case "voice/search/app/vod":
                    i2 = 2;
                    break;
                case "voice/search/vod":
                    i2 = 4;
                    break;
                case "voice/search/app/live":
                    i2 = 1;
                    break;
                default:
                    i2 = 0;
                    break;
            }
        } else {
            i2 = 0;
        }
        if (i2 <= 0) {
            return;
        }
        HashMap map = new HashMap();
        map.put("title", str2);
        map.put("searchWords", str);
        map.put("position", Integer.valueOf(i));
        map.put("jumpType", Integer.valueOf(i2));
        map.put("processTime", Long.valueOf(SystemClock.elapsedRealtime() - j));
        z0.d.b(z0.d.a, "app_voice_search_result_click", map, SystemClock.elapsedRealtime(), 0L, false, false, 56, null);
    }
}
