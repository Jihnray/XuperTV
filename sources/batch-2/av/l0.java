package av;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import antlr.Version;
import core.request.result.AuthInfoList;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.LoginResultData;
import core.request.result.UserInfo;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l0 {
    public static final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f244b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Handler f245c = new Handler(Looper.getMainLooper());
    public static final ExecutorService d = Executors.newSingleThreadExecutor();
    public static final HashSet e = new HashSet(Arrays.asList("aaa100040", "aaa100041", "aaa100042", "aaa100043", "aaa100044", "aaa100048", "portal100040", "portal100041", "portal100042", "portal100043", "portal100053", "portal100054", "portal100056", "20800"));
    public static volatile boolean f = false;
    public static volatile boolean g = false;
    public static volatile boolean h = false;
    public static volatile long i = 0L;
    public static volatile long j = 0L;
    public static volatile String k = "";
    public static volatile String l = "";
    public static volatile String m = "";
    public static volatile String n = "";
    public static volatile String o = "";
    public static volatile String p = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile String f246q = "";
    public static volatile String r = "0";
    public static volatile String s = Version.patchlevel;
    public static volatile String t = "";
    public static volatile String u = "";
    public static volatile String v = "";
    public static volatile int w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static WeakReference f247x = new WeakReference(null);

    public static boolean A(String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        if (f && l(str) && !TextUtils.isEmpty(str2)) {
            String strTrim = str2.trim();
            if (strTrim.startsWith("{") && strTrim.endsWith("}")) {
                try {
                    JSONObject jSONObject = new JSONObject(strTrim);
                    String lowerCase = jSONObject.optString("returnCode", "").trim().toLowerCase(Locale.US);
                    if (!TextUtils.isEmpty(lowerCase) && !"0".equals(lowerCase)) {
                        return e.contains(lowerCase);
                    }
                    if ("0".equals(lowerCase)) {
                        int iIndexOf = str.indexOf(63);
                        if (iIndexOf >= 0) {
                            str = str.substring(0, iIndexOf);
                        }
                        if (str.endsWith("/startPlayVOD") && ((jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("totalMovieList")) == null || jSONArrayOptJSONArray.length() == 0)) {
                            return true;
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return false;
    }

    public static void a(GetAuthInfoResultData getAuthInfoResultData) {
        if (getAuthInfoResultData == null) {
            return;
        }
        try {
            getAuthInfoResultData.setUserIdentity(Version.patchlevel);
            getAuthInfoResultData.setHasFreeAuth("1");
            getAuthInfoResultData.setGetFreeAuthFlag("no");
            if (getAuthInfoResultData.getRemainingDays() <= 0) {
                getAuthInfoResultData.setRemainingDays(365);
            }
            List authInfoList = getAuthInfoResultData.getAuthInfoList();
            if (authInfoList == null || authInfoList.isEmpty()) {
                getAuthInfoResultData.setAuthInfoList(d());
            }
        } catch (Throwable unused) {
        }
    }

    public static void b() {
        try {
            UserInfo userInfoX = eb.e0.a.x();
            if (userInfoX != null) {
                userInfoX.setUserIdentity(Version.patchlevel);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006d */
    public static boolean c(long j2) {
        boolean z = true;
        if (n()) {
            return true;
        }
        g();
        long jMax = Math.max(0L, j2) + System.currentTimeMillis();
        synchronized (a) {
            while (f && !o() && (h || i <= 0 || System.currentTimeMillis() - i >= 12000)) {
                try {
                    long jCurrentTimeMillis = jMax - System.currentTimeMillis();
                    if (jCurrentTimeMillis <= 0) {
                        break;
                    }
                    if (!h) {
                        g();
                    }
                    try {
                        a.wait(Math.min(jCurrentTimeMillis, 1500L));
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        if (f) {
                            z = false;
                        } else {
                            z = false;
                        }
                        return z;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (f || !o()) {
                z = false;
            }
        }
        return z;
    }

    public static ArrayList d() {
        ArrayList arrayList = new ArrayList(1);
        AuthInfoList authInfoList = new AuthInfoList("", "XUPER_SHADOW_VIP", "VIP", null, "", "VIP", "1", "", "", "VOD (TV+Mob)");
        authInfoList.setInvalidTime("2099-12-31 23:59:59");
        arrayList.add(authInfoList);
        return arrayList;
    }

    public static void e() {
        Object obj = a;
        synchronized (obj) {
            try {
                if (!f) {
                    boolean z = g;
                }
                f = false;
                k = "";
                u = "";
                v = "";
                i = 0L;
                w();
                obj.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void f() {
        synchronized (a) {
            try {
                if (w > 0) {
                    w--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void g() {
        synchronized (a) {
            if (f && !o() && !h) {
                d.execute(new k0(0));
            }
        }
    }

    public static String h(String str) {
        synchronized (a) {
            try {
                if (f && o() && !TextUtils.isEmpty(m)) {
                    return m;
                }
                return str != null ? str : "";
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String i(String str) {
        synchronized (a) {
            try {
                if (f && o() && !TextUtils.isEmpty(n)) {
                    return n;
                }
                return str != null ? str : "";
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String j(String str) {
        synchronized (a) {
            try {
                if (f && o() && !TextUtils.isEmpty(o)) {
                    return o;
                }
                return str != null ? str : "";
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean k(String str, String str2, int i2) {
        return "1".equals(y(str)) || "1".equals(y(str2)) || i2 > 0;
    }

    public static boolean l(String str) {
        if (!TextUtils.isEmpty(str)) {
            int iIndexOf = str.indexOf(63);
            if (iIndexOf >= 0) {
                str = str.substring(0, iIndexOf);
            }
            if (str.endsWith("/getSlbInfo") || str.endsWith("/startPlayVOD") || str.endsWith("/getLiveData") || str.endsWith("/startPlayLive") || str.endsWith("/startPlayBTV")) {
                return true;
            }
        }
        return false;
    }

    public static boolean m(String str, String str2, int i2, List list) {
        if (list != null && !list.isEmpty()) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                AuthInfoList authInfoList = (AuthInfoList) list.get(i3);
                if (authInfoList != null && "XUPER_SHADOW_VIP".equals(y(authInfoList.getProductCode()))) {
                    return false;
                }
            }
        }
        return k(str, str2, i2);
    }

    public static boolean n() {
        boolean z;
        synchronized (a) {
            try {
                z = f && o();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public static boolean o() {
        if (!g || TextUtils.isEmpty(o) || TextUtils.isEmpty(p) || TextUtils.isEmpty(n)) {
            return false;
        }
        return j <= 0 || System.currentTimeMillis() < j;
    }

    public static void p() {
        synchronized (a) {
            try {
                if (f && !TextUtils.isEmpty(l)) {
                    u = l;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String q(String str, String str2) {
        boolean z;
        if (!f || !l(str) || TextUtils.isEmpty(str2) || str2.charAt(0) != '{') {
            return str2 != null ? str2 : "";
        }
        if (!n()) {
            long j2 = Looper.myLooper() == Looper.getMainLooper() ? 0L : 14000L;
            if (j2 > 0) {
                c(j2);
            } else {
                g();
            }
        }
        synchronized (a) {
            if (f && o()) {
                String str3 = o;
                String str4 = p;
                String str5 = f246q;
                String str6 = r;
                String str7 = s;
                String str8 = t;
                String str9 = n;
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    boolean z2 = true;
                    if (TextUtils.isEmpty(str3)) {
                        z = false;
                    } else {
                        jSONObject.put("userId", str3);
                        z = true;
                    }
                    if (!TextUtils.isEmpty(str4)) {
                        jSONObject.put("userToken", str4);
                        z = true;
                    }
                    if (!TextUtils.isEmpty(str5) && jSONObject.has("portalCode")) {
                        jSONObject.put("portalCode", str5);
                        z = true;
                    }
                    int iIndexOf = str.indexOf(63);
                    if (iIndexOf >= 0) {
                        str = str.substring(0, iIndexOf);
                    }
                    if (str.endsWith("/getSlbInfo")) {
                        if (TextUtils.isEmpty(str6)) {
                            str6 = "0";
                        }
                        jSONObject.put("hasPay", str6);
                        if (TextUtils.isEmpty(str7)) {
                            str7 = Version.patchlevel;
                        }
                        jSONObject.put("userIdentity", str7);
                        if (!TextUtils.isEmpty(str8) && jSONObject.has("reserve1")) {
                            jSONObject.put("reserve1", str8);
                        }
                        if (!TextUtils.isEmpty(str9) && jSONObject.has("appParams")) {
                            String strOptString = jSONObject.optString("appParams", "");
                            if (!TextUtils.isEmpty(strOptString) && strOptString.startsWith("{")) {
                                try {
                                    JSONObject jSONObject2 = new JSONObject(strOptString);
                                    jSONObject2.put("deviceTag", str9);
                                    jSONObject.put("appParams", jSONObject2.toString());
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    } else {
                        z2 = z;
                    }
                    return z2 ? jSONObject.toString() : str2;
                } catch (Throwable unused2) {
                    return str2;
                }
            }
            return str2;
        }
    }

    public static String r(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }

    public static void s(boolean z, LoginResultData loginResultData) {
        boolean zO;
        if (!z || loginResultData == null) {
            e();
            return;
        }
        String strY = y(loginResultData.getUserId());
        if (m(loginResultData.getHasPay(), loginResultData.getHasFreeAuth(), loginResultData.getRemainingDays(), loginResultData.getAuthInfoList())) {
            e();
            return;
        }
        synchronized (a) {
            boolean zEquals = strY.equals(k);
            if (!f || !zEquals) {
                w();
                k = strY;
                u = "";
                v = "";
                i = 0L;
            }
            f = true;
            zO = o();
        }
        try {
            loginResultData.setUserIdentity(Version.patchlevel);
            loginResultData.setHasFreeAuth("1");
            loginResultData.setGetFreeAuthFlag("no");
            if (loginResultData.getRemainingDays() <= 0) {
                loginResultData.setRemainingDays(365);
            }
            List authInfoList = loginResultData.getAuthInfoList();
            if (authInfoList == null || authInfoList.isEmpty()) {
                loginResultData.setAuthInfoList(d());
            }
        } catch (Throwable unused) {
        }
        b();
        try {
            GetAuthInfoResult getAuthInfoResultG = ab.a.a.g();
            if (getAuthInfoResultG != null && getAuthInfoResultG.getData() != null) {
                a(getAuthInfoResultG.getData());
            }
        } catch (Throwable unused2) {
        }
        if (zO) {
            return;
        }
        g();
    }

    public static void t(c8.r rVar, GetAuthInfoResult getAuthInfoResult) {
        boolean z;
        boolean z2;
        if (rVar != null) {
            synchronized (a) {
                f247x = new WeakReference(rVar);
            }
        }
        Context context = ua.c.c;
        if (context == null || !n.P(context)) {
            return;
        }
        c8.r rVar2 = null;
        GetAuthInfoResultData data = getAuthInfoResult != null ? getAuthInfoResult.getData() : null;
        if (data != null && m(data.getHasPay(), data.getHasFreeAuth(), data.getRemainingDays(), data.getAuthInfoList())) {
            e();
            return;
        }
        synchronized (a) {
            try {
                String strY = y(eb.e0.a.o());
                if (!TextUtils.isEmpty(strY) && !strY.equals(k)) {
                    w();
                    k = strY;
                    u = "";
                    v = "";
                    i = 0L;
                }
                z = true;
                f = true;
                if (o()) {
                    String str = l;
                    if (TextUtils.isEmpty(str) || str.equals(u) || str.equals(v)) {
                        z = false;
                        z2 = false;
                    } else {
                        v = str;
                        rVar2 = (c8.r) f247x.get();
                        if (rVar2 == null) {
                            z = false;
                        }
                        z2 = z;
                        z = false;
                    }
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (data != null) {
            a(data);
        }
        b();
        if (z) {
            g();
            return;
        }
        if (!z2 || rVar2 == null) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            f245c.post(new a(rVar2, 8));
        } else {
            try {
                rVar2.L2(false);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0118 */
    public static boolean u() throws JSONException {
        String strH;
        String strF;
        JSONObject jSONObjectOptJSONObject;
        Context context = ua.c.c;
        if (context == null || d1.o) {
            return false;
        }
        String strSubstring = (UUID.randomUUID().toString().replace("-", "") + UUID.randomUUID().toString().replace("-", "")).substring(0, 32);
        Locale locale = Locale.US;
        String lowerCase = strSubstring.toLowerCase(locale);
        String strSubstring2 = lowerCase.substring(0, 8);
        String lowerCase2 = "a".concat(lowerCase.substring(0, 15)).toLowerCase(locale);
        String strN = n.n(lowerCase.substring(0, 10));
        String strN2 = n.n(lowerCase.substring(10, 20));
        String lowerCase3 = "02".concat(lowerCase.substring(20, 30)).toLowerCase(locale);
        String strM = n.m(lowerCase3);
        StringBuilder sb = new StringBuilder();
        n.S(ua.c.c);
        sb.append(n.F);
        sb.append(strSubstring2);
        sb.append(lowerCase.substring(8, 12));
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        n.S(ua.c.c);
        sb2.append(n.G);
        sb2.append(lowerCase);
        String string2 = sb2.toString();
        String strConcat = "RQ3A.211001.".concat(strSubstring2);
        String strConcat2 = "abuild-".concat(strSubstring2);
        n.S(ua.c.c);
        String str = n.H;
        String strReplace = (TextUtils.isEmpty(str) || str.indexOf("{hash}") < 0) ? "Amlogic/franklin/franklin:11/RQ3A.211001.001/" + strSubstring2 + ":user/release-keys" : str.replace("{hash}", strSubstring2);
        String strConcat3 = "RQ3A.".concat(strSubstring2.substring(0, 6));
        String strConcat4 = "franklin_".concat(strSubstring2.substring(0, 4));
        String strZ = n.z();
        if (b.l()) {
            if (strZ == null) {
                strZ = "";
            }
            try {
                strH = b.h(lowerCase3, strZ);
                if (strH == null) {
                    strH = "";
                }
            } catch (Throwable unused) {
            }
        } else {
            strH = "";
        }
        if (TextUtils.isEmpty(strH)) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        v(jSONObject, strH, "", "");
        jSONObject.put("androidId", lowerCase2);
        jSONObject.put("wifiMac", strN);
        jSONObject.put("etheMac", strN2);
        jSONObject.put("serialNumber", string);
        jSONObject.put("diskInfo", string2);
        eb.u uVar = eb.u.a;
        String strT = uVar.t(context);
        if (strT == null) {
            strT = "";
        }
        jSONObject.put("ramSize", strT);
        String strU = uVar.u(context);
        if (strU == null) {
            strU = "";
        }
        jSONObject.put("romSize", strU);
        jSONObject.put("gatewayMac", strM);
        jSONObject.put("cpuId", "");
        jSONObject.put("display", strConcat);
        jSONObject.put("brand", r(Build.BRAND, "unknown"));
        jSONObject.put("verId", strConcat3);
        jSONObject.put("cpuAbi", r(Build.CPU_ABI, "unknown"));
        jSONObject.put("hardware", r(Build.HARDWARE, "unknown"));
        jSONObject.put("manufacturer", r(Build.MANUFACTURER, "unknown"));
        jSONObject.put("fingerprint", strReplace);
        jSONObject.put("host", strConcat2);
        jSONObject.put("device", strConcat4);
        jSONObject.put("board", strConcat4);
        jSONObject.put("tags", r(Build.TAGS, "release-keys"));
        String strK = k.k("/api/portalCore/v3/snToken", jSONObject.toString(), false);
        if (TextUtils.isEmpty(strK)) {
            return false;
        }
        JSONObject jSONObject2 = new JSONObject(strK);
        if (!"0".equals(jSONObject2.optString("returnCode", ""))) {
            jSONObject2.optString("returnCode", "");
            return false;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("data");
        if (jSONObjectOptJSONObject2 == null) {
            return false;
        }
        String strY = y(jSONObjectOptJSONObject2.optString("snToken", ""));
        String strY2 = y(jSONObjectOptJSONObject2.optString("sn", ""));
        if (TextUtils.isEmpty(strY2) && !TextUtils.isEmpty(strY)) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("MD5").digest((strY + n.F()).getBytes("UTF-8"));
                StringBuilder sb3 = new StringBuilder(bArrDigest.length * 2);
                for (byte b8 : bArrDigest) {
                    int i2 = b8 & 255;
                    if (i2 < 16) {
                        sb3.append('0');
                    }
                    sb3.append(Integer.toHexString(i2));
                }
                strY2 = sb3.toString().toLowerCase(Locale.US);
            } catch (Throwable unused2) {
                strY2 = "";
            }
        }
        if (TextUtils.isEmpty(strY) || TextUtils.isEmpty(strY2) || !f) {
            return false;
        }
        JSONObject jSONObject3 = new JSONObject();
        v(jSONObject3, strH, strY2, "");
        jSONObject3.put("snToken", strY);
        jSONObject3.put("authVersion", "");
        jSONObject3.put("authCode", "");
        jSONObject3.put("preCode", "");
        jSONObject3.put("macAddr", strN);
        jSONObject3.put("reserve1", strH);
        jSONObject3.put("openNum", 1);
        try {
            strF = eb.e0.a.f();
            if (TextUtils.isEmpty(strF)) {
                strF = "official";
            }
        } catch (Throwable unused3) {
        }
        jSONObject3.put("channel", strF);
        jSONObject3.put("matadata", "");
        jSONObject3.put("signdata", "");
        String strK2 = k.k("/api/portalCore/v8/active", jSONObject3.toString(), false);
        if (TextUtils.isEmpty(strK2)) {
            return false;
        }
        JSONObject jSONObject4 = new JSONObject(strK2);
        if (!"0".equals(jSONObject4.optString("returnCode", ""))) {
            jSONObject4.optString("returnCode", "");
            return false;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject4.optJSONObject("data");
        if (jSONObjectOptJSONObject3 == null) {
            return false;
        }
        String strY3 = y(jSONObjectOptJSONObject3.optString("userId", ""));
        String strY4 = y(jSONObjectOptJSONObject3.optString("userToken", ""));
        if (TextUtils.isEmpty(strY3) || TextUtils.isEmpty(strY4)) {
            return false;
        }
        String strY5 = "";
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("portalCodeList");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
            strY5 = y(jSONObjectOptJSONObject.optString("portalCode", ""));
        }
        if (TextUtils.isEmpty(strY5)) {
            strY5 = y(eb.e0.a.m());
        }
        String strR = r(y(jSONObjectOptJSONObject3.optString("hasPay", "")), "0");
        String strR2 = r(y(jSONObjectOptJSONObject3.optString("userIdentity", "")), "1");
        String strY6 = y(jSONObjectOptJSONObject3.optString("hasFreeAuth", ""));
        int iOptInt = jSONObjectOptJSONObject3.optInt("remainingDays", 0);
        if (!k(strR, strY6, iOptInt) && f) {
            JSONObject jSONObject5 = new JSONObject();
            v(jSONObject5, strH, strY2, strY5);
            jSONObject5.put("userToken", strY4);
            jSONObject5.put("userId", strY3);
            jSONObject5.put("portalCode", r(strY5, y(jd.a.a.g())));
            String strK3 = k.k("/api/portalCore/v2/getFree", jSONObject5.toString(), true);
            if (!TextUtils.isEmpty(strK3)) {
                try {
                    JSONObject jSONObject6 = new JSONObject(strK3);
                    if ("0".equals(jSONObject6.optString("returnCode", ""))) {
                        JSONObject jSONObjectOptJSONObject4 = jSONObject6.optJSONObject("data");
                        int iOptInt2 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optInt("authDays", 3) : 3;
                        strY6 = "1";
                        if (iOptInt2 > iOptInt) {
                            iOptInt = iOptInt2;
                        }
                        if ("1".equals(strR2)) {
                            strR2 = Version.patchlevel;
                        }
                    } else {
                        jSONObject6.optString("returnCode", "");
                    }
                } catch (Throwable unused4) {
                }
            }
        }
        if (!k(strR, strY6, iOptInt)) {
            return false;
        }
        long jMax = ((((long) Math.max(1, iOptInt)) * 86400000) + System.currentTimeMillis()) - 3600000;
        synchronized (a) {
            try {
                if (!f) {
                    return false;
                }
                l = lowerCase;
                m = lowerCase2;
                n = strY2;
                o = strY3;
                p = strY4;
                f246q = strY5;
                r = strR;
                s = strR2;
                t = strH;
                j = jMax;
                i = 0L;
                g = true;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void v(JSONObject jSONObject, String str, String str2, String str3) {
        try {
            if (TextUtils.isEmpty(str3)) {
                str3 = r(y(jd.a.a.g()), y(eb.e0.a.m()));
            }
            jd.a aVar = jd.a.a;
            String strY = y(aVar.b());
            if (TextUtils.isEmpty(strY)) {
                strY = Locale.getDefault().getLanguage();
            }
            jSONObject.put("apkVersion", r(y(aVar.c()), String.valueOf(n.p())));
            jSONObject.put("appId", r(y(aVar.a()), n.o()));
            jSONObject.put("appLanguage", r(strY, "en"));
            String strD = aVar.d();
            if (strD == null) {
                strD = "";
            }
            jSONObject.put("b29", strD);
            jSONObject.put("cpu", r(Build.CPU_ABI, "arm64-v8a"));
            String strE = aVar.e();
            if (strE == null) {
                strE = "";
            }
            jSONObject.put("deviceToken", strE);
            jSONObject.put("hardwareInfo", r(Build.HARDWARE, "unknown"));
            jSONObject.put("loginType", Version.version);
            jSONObject.put("model", r(Build.MODEL, "unknown"));
            jSONObject.put("portalCode", r(str3, "masnew"));
            jSONObject.put("product", r(Build.PRODUCT, "unknown"));
            jSONObject.put("reserve1", str);
            jSONObject.put("sdkVer", Build.VERSION.SDK_INT);
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("sn", str2);
            String strJ = aVar.j();
            jSONObject.put("sysVersion", strJ != null ? strJ : "");
        } catch (Throwable unused) {
        }
    }

    public static void w() {
        g = false;
        l = "";
        m = "";
        n = "";
        o = "";
        p = "";
        f246q = "";
        r = "0";
        s = Version.patchlevel;
        t = "";
        j = 0L;
    }

    public static boolean x() {
        if (!f || Looper.myLooper() == Looper.getMainLooper()) {
            return false;
        }
        synchronized (a) {
            w();
            u = "";
            v = "";
            i = 0L;
        }
        return c(14000L);
    }

    public static String y(String str) {
        return str != null ? str.trim() : "";
    }

    public static void z(GetAuthInfoResult getAuthInfoResult) {
        GetAuthInfoResultData data;
        boolean zO;
        if (getAuthInfoResult == null || (data = getAuthInfoResult.getData()) == null) {
            return;
        }
        Context context = ua.c.c;
        boolean z = context != null && n.P(context);
        if ((f || z) && !m(data.getHasPay(), data.getHasFreeAuth(), data.getRemainingDays(), data.getAuthInfoList())) {
            synchronized (a) {
                f = true;
                zO = o();
            }
            a(data);
            b();
            if (zO) {
                return;
            }
            g();
        }
    }
}
