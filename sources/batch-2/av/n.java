package av;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import com.dcs.bean.DomainInfo;
import core.request.result.ActiveData;
import core.request.result.ActiveResult;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n {
    public static volatile String A = "b700bce0-91c7-47df-a593-747ae941bf34";
    public static volatile String B = "59daecb0-e20c-4ecc-a0dd-6c6c36e66e91";
    public static volatile String C = "okwVTyAW";
    public static volatile String D = "ntFT65w6itH!lHCPw7D=@qnsFC5adD28";
    public static volatile String E = "*&@!6d5d-c483-4720-bb29-785b8f321c^%";
    public static volatile String F = "X501";
    public static volatile String G = "MMC,AJTD4R,";
    public static volatile String H = "Amlogic/franklin/franklin:11/RQ3A.211001.001/{hash}:user/release-keys";
    public static volatile String I = "/snToken,/active,/login,/getFree";
    public static volatile String J = "/getLiveData,/startPlayLive";
    public static volatile String K = "X-Request-Trace";
    public static volatile String L = "X-Client-Meta";
    public static volatile String M = "{trace}{key}";
    public static volatile String N = "{}";
    public static volatile String O = "{\"cooldown_sec\":300,\"sync_unknown_rc\":true,\"geo_rc\":[\"portal100024\",\"aaa100017\",\"aaa100018\"],\"non_retry_rc\":[\"portal100024\",\"aaa100017\",\"aaa100018\",\"portal100064\",\"portal100058\",\"portal100059\",\"portal100040\",\"portal100041\",\"portal100042\",\"portal100043\",\"portal100053\",\"portal100054\",\"portal100056\",\"portal100004\",\"aaa100002\",\"aaa100003\",\"aaa100004\",\"aaa100010\",\"aaa100011\",\"aaa100019\",\"aaa100022\",\"aaa100040\",\"aaa100041\",\"aaa100042\",\"aaa100044\",\"aaa100045\",\"aaa100048\",\"aaa100050\",\"aaa100055\",\"aaa100074\",\"aaa100076\",\"aaa100080\",\"aaa100082\",\"aaa100094\"],\"node_rc\":[\"portal100000\",\"portal400002\",\"500\",\"800\",\"1\"],\"sync_http\":[401,403,412,426]}";
    public static volatile long P = 300000;
    public static volatile boolean Q = true;
    public static volatile Set R = Z("[\"portal100024\",\"aaa100017\",\"aaa100018\"]");
    public static volatile Set S = Z("[\"portal100024\",\"aaa100017\",\"aaa100018\",\"portal100064\",\"portal100058\",\"portal100059\",\"portal100040\",\"portal100041\",\"portal100042\",\"portal100043\",\"portal100053\",\"portal100054\",\"portal100056\",\"portal100004\",\"aaa100002\",\"aaa100003\",\"aaa100004\",\"aaa100010\",\"aaa100011\",\"aaa100019\",\"aaa100022\",\"aaa100040\",\"aaa100041\",\"aaa100042\",\"aaa100044\",\"aaa100045\",\"aaa100048\",\"aaa100050\",\"aaa100055\",\"aaa100074\",\"aaa100076\",\"aaa100080\",\"aaa100082\",\"aaa100094\"]");
    public static volatile Set T = Z("[\"portal100000\",\"portal400002\",\"500\",\"800\",\"1\"]");
    public static volatile Set U = null;
    public static volatile JSONObject V = null;
    public static String W = null;
    public static String X = null;
    public static String Y = null;
    public static String Z = null;
    public static volatile boolean a = false;
    public static String a0 = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f250b = false;
    public static String b0 = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f251c = false;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static String f252c0 = null;
    public static volatile boolean d = false;
    public static String d0 = null;
    public static volatile String e = "";

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static String f253e0 = null;
    public static volatile String f = "";
    public static String f0 = null;
    public static volatile String g = "";
    public static String g0 = null;
    public static volatile int h = 24;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static String f254h0 = null;
    public static volatile int i = 360;
    public static String i0 = null;
    public static volatile String j = "client";

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static String f255j0 = null;
    public static volatile String k = "";
    public static String k0 = null;
    public static volatile String l = "";
    public static volatile String m = "";
    public static volatile String n = "";
    public static volatile long o = 0;
    public static volatile long p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile String f256q = "";
    public static volatile String r = "";
    public static volatile String s = "";
    public static volatile long t = 0;
    public static volatile String u = "";
    public static volatile String v = "5.2.0";
    public static volatile int w = 50200;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static volatile String f257x = "com.android.msandroid";
    public static volatile String y = "";
    public static volatile String z = "combrasiltvaslgklxckbcombrasiltv";

    static {
        Set setY;
        if (TextUtils.isEmpty("[401,403,412,426]")) {
            setY = Collections.EMPTY_SET;
        } else {
            try {
                setY = Y(new JSONArray("[401,403,412,426]"));
            } catch (Throwable unused) {
                setY = Collections.EMPTY_SET;
            }
        }
        U = setY;
        V = null;
        W = "";
        X = "";
        Y = "";
        Z = "";
        a0 = "";
        b0 = "";
        f252c0 = "";
        d0 = "";
        f253e0 = "";
        f0 = "";
        g0 = "";
        f254h0 = "";
        i0 = "";
        f255j0 = "";
        k0 = "";
    }

    public static String A() {
        S(ua.c.c);
        return B() + "|" + w + "|" + v + "|" + f257x + "|" + y + "|" + f + "|" + g + "|" + M + "|" + K + "|" + L + "|" + N + "|" + z + "|" + j + "|" + i + "|" + n;
    }

    public static String B() {
        if (!TextUtils.isEmpty(e)) {
            return e;
        }
        String str = hb.b.a;
        return str != null ? str : "";
    }

    public static String C() {
        S(ua.c.c);
        return l != null ? l : "";
    }

    public static synchronized String D(Context context) {
        try {
            S(context);
        } catch (Throwable th) {
            throw th;
        }
        return s != null ? s : "";
    }

    public static String E() {
        S(ua.c.c);
        return B;
    }

    public static String F() {
        S(ua.c.c);
        return D;
    }

    public static String G(Context context) {
        if (context == null) {
            context = ua.c.c;
        }
        l(context);
        return Y;
    }

    public static String H() {
        l(ua.c.c);
        return f0;
    }

    public static String I(Context context) {
        if (context == null) {
            context = ua.c.c;
        }
        l(context);
        return f253e0;
    }

    public static String J(Context context) {
        if (context == null) {
            context = ua.c.c;
        }
        l(context);
        return a0;
    }

    public static String K() {
        l(ua.c.c);
        return f252c0;
    }

    public static String L() {
        l(ua.c.c);
        return b0;
    }

    public static String M(Context context) {
        if (context == null) {
            context = ua.c.c;
        }
        l(context);
        return Z;
    }

    public static String N(Context context) {
        if (context == null) {
            context = ua.c.c;
        }
        l(context);
        return d0;
    }

    public static synchronized String O(Context context) {
        S(context);
        if (!TextUtils.isEmpty(r) && t > System.currentTimeMillis()) {
            return r;
        }
        return "";
    }

    public static boolean P(Context context) {
        String string = context.getSharedPreferences("config", 0).getString("user_name", "");
        return (TextUtils.isEmpty(string) || TextUtils.isEmpty(kd.c.b(string, r()))) ? false : true;
    }

    public static boolean Q(Context context) {
        String packageName = context.getPackageName();
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream("/proc/self/cmdline");
                try {
                    byte[] bArr = new byte[128];
                    int i2 = fileInputStream2.read(bArr);
                    if (i2 > 0) {
                        int i3 = 0;
                        while (i3 < i2 && bArr[i3] != 0) {
                            i3++;
                        }
                        String strTrim = new String(bArr, 0, i3, "UTF-8").trim();
                        if (!TextUtils.isEmpty(strTrim)) {
                            boolean zEquals = strTrim.equals(packageName);
                            try {
                                fileInputStream2.close();
                            } catch (Throwable unused) {
                            }
                            return zEquals;
                        }
                    }
                    fileInputStream2.close();
                    return true;
                } catch (Throwable unused2) {
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return true;
                }
            } catch (Throwable unused3) {
            }
        } catch (Throwable unused4) {
        }
    }

    public static String R(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String strTrim = jSONArray.optString(i2, "").trim();
            if (!strTrim.isEmpty()) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(strTrim);
            }
        }
        return sb.toString();
    }

    public static synchronized void S(Context context) {
        if (!f250b && context != null) {
            f250b = true;
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences("x5_remote_config", 0);
                f = sharedPreferences.getString("portal_host_1", "");
                g = sharedPreferences.getString("portal_host_2", "");
                v = V(sharedPreferences.getString("app_ver_name", "5.2.0"), "5.2.0");
                int i2 = sharedPreferences.getInt("app_ver_code", 50200);
                w = i2 > 0 ? i2 : 50200;
                f257x = V(sharedPreferences.getString("app_id", "com.android.msandroid"), "com.android.msandroid");
                y = sharedPreferences.getString("spkg_ver", "");
                z = V(sharedPreferences.getString("reserve1_key", "combrasiltvaslgklxckbcombrasiltv"), "combrasiltvaslgklxckbcombrasiltv");
                A = V(sharedPreferences.getString("cache_crypto_key", "b700bce0-91c7-47df-a593-747ae941bf34"), "b700bce0-91c7-47df-a593-747ae941bf34");
                B = V(sharedPreferences.getString("secondary_crypto_key", "59daecb0-e20c-4ecc-a0dd-6c6c36e66e91"), "59daecb0-e20c-4ecc-a0dd-6c6c36e66e91");
                C = V(sharedPreferences.getString("mac_des_key", "okwVTyAW"), "okwVTyAW");
                D = V(sharedPreferences.getString("sn_salt", "ntFT65w6itH!lHCPw7D=@qnsFC5adD28"), "ntFT65w6itH!lHCPw7D=@qnsFC5adD28");
                E = V(sharedPreferences.getString("domain_crypto_key", "*&@!6d5d-c483-4720-bb29-785b8f321c^%"), "*&@!6d5d-c483-4720-bb29-785b8f321c^%");
                F = V(sharedPreferences.getString("serial_prefix", "X501"), "X501");
                G = V(sharedPreferences.getString("disk_prefix", "MMC,AJTD4R,"), "MMC,AJTD4R,");
                H = V(sharedPreferences.getString("fingerprint_template", "Amlogic/franklin/franklin:11/RQ3A.211001.001/{hash}:user/release-keys"), "Amlogic/franklin/franklin:11/RQ3A.211001.001/{hash}:user/release-keys");
                I = V(sharedPreferences.getString("proxy_paths", "/snToken,/active,/login,/getFree"), "/snToken,/active,/login,/getFree");
                J = V(sharedPreferences.getString("ranger_paths", "/getLiveData,/startPlayLive"), "/getLiveData,/startPlayLive");
                K = V(sharedPreferences.getString("trace_header_name", "X-Request-Trace"), "X-Request-Trace");
                L = V(sharedPreferences.getString("meta_header_name", "X-Client-Meta"), "X-Client-Meta");
                M = V(sharedPreferences.getString("meta_format", "{trace}{key}"), "{trace}{key}");
                N = V(sharedPreferences.getString("extra_headers", "{}"), "{}");
                O = V(sharedPreferences.getString("recovery_policy_json", "{\"cooldown_sec\":300,\"sync_unknown_rc\":true,\"geo_rc\":[\"portal100024\",\"aaa100017\",\"aaa100018\"],\"non_retry_rc\":[\"portal100024\",\"aaa100017\",\"aaa100018\",\"portal100064\",\"portal100058\",\"portal100059\",\"portal100040\",\"portal100041\",\"portal100042\",\"portal100043\",\"portal100053\",\"portal100054\",\"portal100056\",\"portal100004\",\"aaa100002\",\"aaa100003\",\"aaa100004\",\"aaa100010\",\"aaa100011\",\"aaa100019\",\"aaa100022\",\"aaa100040\",\"aaa100041\",\"aaa100042\",\"aaa100044\",\"aaa100045\",\"aaa100048\",\"aaa100050\",\"aaa100055\",\"aaa100074\",\"aaa100076\",\"aaa100080\",\"aaa100082\",\"aaa100094\"],\"node_rc\":[\"portal100000\",\"portal400002\",\"500\",\"800\",\"1\"],\"sync_http\":[401,403,412,426]}"), "{\"cooldown_sec\":300,\"sync_unknown_rc\":true,\"geo_rc\":[\"portal100024\",\"aaa100017\",\"aaa100018\"],\"non_retry_rc\":[\"portal100024\",\"aaa100017\",\"aaa100018\",\"portal100064\",\"portal100058\",\"portal100059\",\"portal100040\",\"portal100041\",\"portal100042\",\"portal100043\",\"portal100053\",\"portal100054\",\"portal100056\",\"portal100004\",\"aaa100002\",\"aaa100003\",\"aaa100004\",\"aaa100010\",\"aaa100011\",\"aaa100019\",\"aaa100022\",\"aaa100040\",\"aaa100041\",\"aaa100042\",\"aaa100044\",\"aaa100045\",\"aaa100048\",\"aaa100050\",\"aaa100055\",\"aaa100074\",\"aaa100076\",\"aaa100080\",\"aaa100082\",\"aaa100094\"],\"node_rc\":[\"portal100000\",\"portal400002\",\"500\",\"800\",\"1\"],\"sync_http\":[401,403,412,426]}");
                b(O);
                int i3 = 24;
                int i4 = sharedPreferences.getInt("config_sync_ttl_hours", 24);
                if (i4 >= 1 && i4 <= 168) {
                    i3 = i4;
                }
                h = i3;
                int i5 = 360;
                int i6 = sharedPreferences.getInt("wg_lease_ttl_min", 360);
                if (i6 >= 15 && i6 <= 1440) {
                    i5 = i6;
                }
                i = i5;
                j = W(sharedPreferences.getString("lease_mode", "client"));
                k = sharedPreferences.getString("k_seal", "");
                l = sharedPreferences.getString("uc_seal", "");
                m = sharedPreferences.getString("ep_seal", "");
                n = sharedPreferences.getString("urban_sig", "");
                o = sharedPreferences.getLong("last_cfg_sync_ms", 0L);
                p = sharedPreferences.getLong("needs_vpn_until", 0L);
                f256q = sharedPreferences.getString("needs_vpn_net", "");
                r = sharedPreferences.getString("wg_lease_seal", "");
                s = sharedPreferences.getString("wg_lease_node", "");
                t = sharedPreferences.getLong("wg_lease_exp", 0L);
                u = sharedPreferences.getString("wg_lease_net", "");
                za.a.a = C;
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void T(Context context) {
        if (context == null) {
            context = ua.c.c;
        }
        S(context);
        String strF = d1.f(context);
        if ("VPN".equals(strF)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + 86400000;
        p = jCurrentTimeMillis;
        f256q = strF;
        if (context != null) {
            try {
                context.getSharedPreferences("x5_remote_config", 0).edit().putLong("needs_vpn_until", jCurrentTimeMillis).putString("needs_vpn_net", strF).apply();
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean U(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String[] strArrSplit = str2.split(",");
            for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                String str3 = strArrSplit[i2];
                String strTrim = str3 != null ? str3.trim() : "";
                if (!strTrim.isEmpty() && str.indexOf(strTrim) >= 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String V(String str, String str2) {
        if (str != null) {
            String strTrim = str.trim();
            if (!strTrim.isEmpty()) {
                return strTrim;
            }
        }
        return str2;
    }

    public static String W(String str) {
        if (TextUtils.isEmpty(str)) {
            return "client";
        }
        String lowerCase = str.trim().toLowerCase(Locale.US);
        return ("server".equals(lowerCase) || "client_fallback".equals(lowerCase) || "client".equals(lowerCase)) ? lowerCase : "client";
    }

    public static void X(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        String str = "";
        String str2 = "";
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String strTrim = jSONArray.optString(i2, "").trim();
            if (!strTrim.isEmpty()) {
                if (!str2.isEmpty()) {
                    if (!strTrim.equals(str2)) {
                        str = strTrim;
                        break;
                    }
                } else {
                    str2 = strTrim;
                }
            }
        }
        if (str2.isEmpty()) {
            return;
        }
        f = str2;
        if (!str.isEmpty()) {
            str2 = str;
        }
        g = str2;
    }

    public static Set Y(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            int iOptInt = jSONArray.optInt(i2, -1);
            if (iOptInt > 0) {
                hashSet.add(Integer.valueOf(iOptInt));
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public static Set Z(String str) {
        if (TextUtils.isEmpty(str)) {
            return Collections.EMPTY_SET;
        }
        try {
            return a0(new JSONArray(str));
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static void a() {
        if (!TextUtils.isEmpty(d0)) {
            f0("SERIAL", d0);
        }
        if (!TextUtils.isEmpty(g0)) {
            f0("DISPLAY", g0);
        }
        if (!TextUtils.isEmpty(f254h0)) {
            f0("HOST", f254h0);
        }
        if (!TextUtils.isEmpty(i0)) {
            f0("FINGERPRINT", i0);
        }
        if (!TextUtils.isEmpty(f255j0)) {
            f0("ID", f255j0);
        }
        if (TextUtils.isEmpty(k0)) {
            return;
        }
        f0("BOARD", k0);
        f0("DEVICE", k0);
        f0("PRODUCT", k0);
    }

    public static Set a0(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String lowerCase = jSONArray.optString(i2, "").trim().toLowerCase(Locale.US);
            if (!lowerCase.isEmpty()) {
                hashSet.add(lowerCase);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public static void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("cooldown_sec")) {
                int iOptInt = jSONObject.optInt("cooldown_sec", 300);
                if (iOptInt < 30) {
                    iOptInt = 30;
                } else if (iOptInt > 3600) {
                    iOptInt = 3600;
                }
                P = ((long) iOptInt) * 1000;
            }
            if (jSONObject.has("sync_unknown_rc")) {
                Q = jSONObject.optBoolean("sync_unknown_rc", true);
            }
            if (jSONObject.has("geo_rc")) {
                R = a0(jSONObject.optJSONArray("geo_rc"));
            }
            if (jSONObject.has("non_retry_rc")) {
                S = a0(jSONObject.optJSONArray("non_retry_rc"));
            }
            if (jSONObject.has("node_rc")) {
                T = a0(jSONObject.optJSONArray("node_rc"));
            }
            if (jSONObject.has("sync_http")) {
                U = Y(jSONObject.optJSONArray("sync_http"));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00b3 */
    public static String b0(String str) {
        if (!TextUtils.isEmpty(str)) {
            boolean z2 = false;
            if (str.charAt(0) == '{') {
                boolean z4 = true;
                boolean z5 = str.indexOf("\"appVersion\"") >= 0;
                boolean z6 = str.indexOf("\"reserve1\"") >= 0;
                boolean z7 = str.indexOf("\"appId\"") >= 0;
                if (!z5 && !z6 && !z7) {
                    return str;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (z5 && jSONObject.has("appVersion")) {
                        String strOptString = jSONObject.optString("appVersion", "");
                        String strQ = strOptString.indexOf(46) >= 0 ? q() : String.valueOf(p());
                        if (!strQ.equals(strOptString)) {
                            jSONObject.put("appVersion", strQ);
                            z2 = true;
                        }
                    }
                    if (z6 && jSONObject.has("reserve1")) {
                        String strT = t();
                        if (!TextUtils.isEmpty(strT) && !strT.equals(jSONObject.optString("reserve1", ""))) {
                            jSONObject.put("reserve1", strT);
                            z2 = true;
                        }
                    }
                    if (z7 && jSONObject.has("appId")) {
                        String strO = o();
                        if (TextUtils.isEmpty(strO) || strO.equals(jSONObject.optString("appId", ""))) {
                            z4 = z2;
                        } else {
                            jSONObject.put("appId", strO);
                        }
                    } else {
                        z4 = z2;
                    }
                    return z4 ? jSONObject.toString() : str;
                } catch (Throwable unused) {
                    return str;
                }
            }
        }
        return str != null ? str : "";
    }

    public static synchronized void c(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("m", "");
            boolean z2 = "ext".equals(strOptString) || "direct".equals(strOptString) || "reuse".equals(strOptString) || "urban".equals(strOptString) || "urban_ovpn".equals(strOptString) || "vpnlat".equals(strOptString);
            String strOptString2 = jSONObject.optString("k", jSONObject.optString("portal_key", ""));
            String strTrim = jSONObject.optString("ks", "").trim();
            if (!TextUtils.isEmpty(strTrim)) {
                k = strTrim;
            }
            String strTrim2 = jSONObject.optString("uc", "").trim();
            if (!TextUtils.isEmpty(strTrim2)) {
                l = strTrim2;
            }
            String strTrim3 = jSONObject.optString("ep", "").trim();
            if (!TextUtils.isEmpty(strTrim3)) {
                m = strTrim3;
            } else if (!z2) {
                m = "";
            }
            String strTrim4 = jSONObject.optString("ls", "").trim();
            if (!TextUtils.isEmpty(strTrim4)) {
                e0(ua.c.c, strTrim4, jSONObject.optString("i", "").trim());
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("h");
            if (!z2 || TextUtils.isEmpty(f)) {
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = jSONObject.optJSONArray("portal_hosts");
                }
                X(jSONArrayOptJSONArray);
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("x");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = jSONObject.optJSONObject("xuper_config");
            }
            if (jSONObjectOptJSONObject != null) {
                if (TextUtils.isEmpty(strOptString2)) {
                    strOptString2 = jSONObjectOptJSONObject.optString("portal_key", "");
                }
                X(jSONObjectOptJSONObject.optJSONArray("portal_hosts"));
                v = V(jSONObjectOptJSONObject.optString("app_ver_name", v), v);
                int iOptInt = jSONObjectOptJSONObject.optInt("app_ver_code", w);
                if (iOptInt > 0) {
                    w = iOptInt;
                }
                f257x = V(jSONObjectOptJSONObject.optString("app_id", f257x), f257x);
                if (jSONObjectOptJSONObject.has("spkg_ver")) {
                    y = jSONObjectOptJSONObject.optString("spkg_ver", "").trim();
                }
                z = V(jSONObjectOptJSONObject.optString("reserve1_key", z), z);
                A = V(jSONObjectOptJSONObject.optString("cache_crypto_key", A), A);
                B = V(jSONObjectOptJSONObject.optString("secondary_crypto_key", B), B);
                C = V(jSONObjectOptJSONObject.optString("mac_des_key", C), C);
                D = V(jSONObjectOptJSONObject.optString("sn_salt", D), D);
                E = V(jSONObjectOptJSONObject.optString("domain_crypto_key", E), E);
                String strV = V(jSONObjectOptJSONObject.optString("serial_prefix", F), F);
                String strV2 = V(jSONObjectOptJSONObject.optString("disk_prefix", G), G);
                String strV3 = V(jSONObjectOptJSONObject.optString("fingerprint_template", H), H);
                boolean z4 = (strV.equals(F) && strV2.equals(G) && strV3.equals(H)) ? false : true;
                F = strV;
                G = strV2;
                H = strV3;
                if (z4 && !TextUtils.isEmpty(W)) {
                    k();
                    a();
                }
                String strR = R(jSONObjectOptJSONObject.optJSONArray("proxy_paths"));
                if (!TextUtils.isEmpty(strR)) {
                    I = strR;
                }
                String strR2 = R(jSONObjectOptJSONObject.optJSONArray("ranger_paths"));
                if (!TextUtils.isEmpty(strR2)) {
                    J = strR2;
                }
                K = V(jSONObjectOptJSONObject.optString("trace_header_name", K), K);
                L = V(jSONObjectOptJSONObject.optString("meta_header_name", L), L);
                M = V(jSONObjectOptJSONObject.optString("meta_format", M), M);
                int iOptInt2 = jSONObjectOptJSONObject.optInt("config_sync_ttl_hours", h);
                if (iOptInt2 >= 1 && iOptInt2 <= 168) {
                    h = iOptInt2;
                }
                int iOptInt3 = jSONObjectOptJSONObject.optInt("wg_lease_ttl_min", i);
                if (iOptInt3 >= 15 && iOptInt3 <= 1440) {
                    i = iOptInt3;
                }
                if (jSONObjectOptJSONObject.has("lease_mode")) {
                    j = W(jSONObjectOptJSONObject.optString("lease_mode", j));
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("urban");
                if (jSONObjectOptJSONObject2 != null) {
                    n = String.valueOf(jSONObjectOptJSONObject2.toString().hashCode());
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("extra_headers");
                if (jSONObjectOptJSONObject3 != null) {
                    N = jSONObjectOptJSONObject3.toString();
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("recovery");
                if (jSONObjectOptJSONObject4 != null) {
                    O = jSONObjectOptJSONObject4.toString();
                    b(O);
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject.optJSONObject("notice");
                if (jSONObjectOptJSONObject5 != null) {
                    V = jSONObjectOptJSONObject5;
                }
            }
            if (!z2) {
                o = System.currentTimeMillis();
            }
            if (jSONObjectOptJSONObject != null || !z2 || !TextUtils.isEmpty(strTrim)) {
                c0(ua.c.c);
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                g0(strOptString2);
            }
            za.a.a = C;
            try {
                jd.a.updateRuntimeConfig(String.valueOf(w), t(), !TextUtils.isEmpty(y) ? y : f257x);
            } catch (Throwable unused) {
            }
            try {
                ea.i.refreshEnvForRuntimeConfig();
            } catch (Throwable unused2) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void c0(Context context) {
        if (context == null) {
            return;
        }
        try {
            context.getSharedPreferences("x5_remote_config", 0).edit().putString("portal_host_1", f).putString("portal_host_2", g).putString("app_ver_name", v).putInt("app_ver_code", w).putString("app_id", f257x).putString("spkg_ver", y).putString("reserve1_key", z).putString("cache_crypto_key", A).putString("secondary_crypto_key", B).putString("mac_des_key", C).putString("sn_salt", D).putString("domain_crypto_key", E).putString("serial_prefix", F).putString("disk_prefix", G).putString("fingerprint_template", H).putString("proxy_paths", I).putString("ranger_paths", J).putString("trace_header_name", K).putString("meta_header_name", L).putString("meta_format", M).putString("extra_headers", N).putString("recovery_policy_json", O).putInt("config_sync_ttl_hours", h).putInt("wg_lease_ttl_min", i).putString("lease_mode", j).putString("k_seal", k != null ? k : "").putString("uc_seal", l != null ? l : "").putString("ep_seal", m != null ? m : "").putString("urban_sig", n != null ? n : "").putLong("last_cfg_sync_ms", o).apply();
        } catch (Throwable unused) {
        }
    }

    public static Map d(Map map, Map map2) {
        HashMap map3 = new HashMap();
        if (map != null) {
            map3.putAll(map);
        }
        if (map2 != null) {
            map3.putAll(map2);
        }
        map3.put("apkVer", String.valueOf(p()));
        if (!TextUtils.isEmpty(y)) {
            map3.put("spkgVer", y);
        } else if (map3.containsKey("spkgVer") && !TextUtils.isEmpty(f257x)) {
            map3.put("spkgVer", f257x);
        }
        HashMap mapU = u();
        if (!mapU.isEmpty()) {
            map3.putAll(mapU);
        }
        String string = UUID.randomUUID().toString();
        String strB = B();
        if (TextUtils.isEmpty(strB) && Looper.myLooper() != Looper.getMainLooper()) {
            d1.h(ua.c.c);
            strB = B();
            if (TextUtils.isEmpty(strB)) {
                String strB2 = d1.b(6000L);
                if (!TextUtils.isEmpty(strB2)) {
                    g0(strB2);
                    strB = strB2;
                }
            }
        }
        S(ua.c.c);
        String str = K;
        S(ua.c.c);
        String str2 = L;
        map3.put(str, string);
        String str3 = "";
        if (!TextUtils.isEmpty(strB)) {
            if (string == null) {
                string = "";
            }
            if (b.l()) {
                try {
                    String strE = b.e(string);
                    if (strE != null) {
                        str3 = strE;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        map3.put(str2, str3);
        return map3;
    }

    public static DomainInfo d0(DomainInfo domainInfo) {
        S(ua.c.c);
        String str = f;
        String str2 = g;
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str2)) {
                str2 = str;
            }
            domainInfo = new DomainInfo(str, str2, 2);
        }
        return domainInfo;
    }

    public static void e(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        l(activity.getApplicationContext());
        ExecutorService executorService = j0.a;
        if (activity.isFinishing() || j0.f239b) {
            return;
        }
        j0.f239b = true;
        j0.a.execute(new a(activity, 4));
    }

    public static synchronized void e0(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (context == null) {
            context = ua.c.c;
        }
        S(context);
        String strF = d1.f(context);
        long jCurrentTimeMillis = System.currentTimeMillis() + (Math.max(15L, i) * 60000);
        r = str;
        if (str2 == null) {
            str2 = "";
        }
        s = str2;
        t = jCurrentTimeMillis;
        u = strF;
        if (context != null) {
            try {
                context.getSharedPreferences("x5_remote_config", 0).edit().putString("wg_lease_seal", r).putString("wg_lease_node", s).putLong("wg_lease_exp", t).putString("wg_lease_net", u).apply();
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void f(Context context) {
        if (context == null) {
            context = ua.c.c;
        }
        S(context);
        k = "";
        l = "";
        r = "";
        s = "";
        t = 0L;
        u = "";
        o = 0L;
        if (context != null) {
            try {
                context.getSharedPreferences("x5_remote_config", 0).edit().remove("k_seal").remove("uc_seal").remove("wg_lease_seal").remove("wg_lease_node").remove("wg_lease_exp").remove("wg_lease_net").remove("last_cfg_sync_ms").apply();
            } catch (Throwable unused) {
            }
        }
    }

    public static void f0(String str, String str2) {
        try {
            Field declaredField = Build.class.getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(null, str2);
        } catch (Throwable unused) {
        }
    }

    public static void g(Context context) {
        context.getSharedPreferences("x5_identity_prefs", 0).edit().clear().commit();
        context.getSharedPreferences("config", 0).edit().remove("portal_code").remove("first_active_time").remove("force_bind_days").remove("force_bind_not_email").commit();
        j(new File(context.getFilesDir(), "x5_cfg"));
        context.getSharedPreferences("cache.config", 0).edit().remove(za.a.b).remove(za.a.c).remove("KEY_SP_SN").remove("SP_SN_BACKUP").remove("key_device_id_magis").remove("key_sn_token_magis").remove("key_sn_token").remove("key_device_id").remove("key_sn_flag").remove("key_preinstall_flag").remove("key_sn_flag_magis").remove("key_preinstall_flag_magis").remove("key_user_id").remove("key_user_identity").remove("key_renew_flag").commit();
    }

    public static void g0(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        e = str;
        hb.b.c(str);
    }

    public static synchronized void h(Context context) {
        if (context == null) {
            context = ua.c.c;
        }
        S(context);
        p = 0L;
        f256q = "";
        if (context != null) {
            try {
                context.getSharedPreferences("x5_remote_config", 0).edit().remove("needs_vpn_until").remove("needs_vpn_net").apply();
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean h0(Context context) {
        S(context);
        return o <= 0 || System.currentTimeMillis() - o >= Math.max(1L, (long) h) * 3600000 || TextUtils.isEmpty(f) || TextUtils.isEmpty(k);
    }

    public static synchronized void i(Context context) {
        if (context == null) {
            context = ua.c.c;
        }
        S(context);
        r = "";
        s = "";
        t = 0L;
        u = "";
        if (context != null) {
            try {
                context.getSharedPreferences("x5_remote_config", 0).edit().remove("wg_lease_seal").remove("wg_lease_node").remove("wg_lease_exp").remove("wg_lease_net").apply();
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean i0(Context context) {
        if (context == null) {
            context = ua.c.c;
        }
        if (d1.g(context)) {
            return false;
        }
        if (context == null) {
            context = ua.c.c;
        }
        S(context);
        if (p > System.currentTimeMillis()) {
            String str = f256q;
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            String strF = d1.f(context);
            if (!"VPN".equals(strF)) {
                return str.equals(strF);
            }
        }
        return false;
    }

    public static void j(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                j(file2);
            }
        }
        file.delete();
    }

    public static boolean j0(cb.a aVar, ActiveResult activeResult) {
        ActiveData data;
        Context context;
        va.d activeViewForRotation;
        if (aVar != null && activeResult != null && "0".equals(activeResult.getReturnCode()) && (data = activeResult.getData()) != null && data.getRemainingDays() <= 0 && data.getExpRemainingDays() <= 0 && !"yes".equalsIgnoreCase(data.getGetFreeAuthFlag())) {
            eb.e0 e0Var = eb.e0.a;
            if (TextUtils.isEmpty(e0Var.y()) && !"1".equals(data.getHasPay()) && !"1".equals(data.getBindMail()) && !"1".equals(data.getBindMobile()) && TextUtils.isEmpty(data.getEmail()) && TextUtils.isEmpty(data.getMobile()) && !d && (context = ua.c.c) != null && (activeViewForRotation = aVar.getActiveViewForRotation()) != null) {
                synchronized (n.class) {
                    if (d) {
                        return false;
                    }
                    d = true;
                    a = false;
                    W = "";
                    X = "";
                    Y = "";
                    Z = "";
                    a0 = "";
                    b0 = "";
                    f252c0 = "";
                    d0 = "";
                    f253e0 = "";
                    f0 = "";
                    g0 = "";
                    f254h0 = "";
                    i0 = "";
                    f255j0 = "";
                    k0 = "";
                    g(context);
                    m2.h hVar = m2.h.a;
                    hVar.resetCacheForRotation();
                    e0Var.resetSessionForRotation();
                    eb.u.a.resetStaticCacheForRotation();
                    eb.f0.resetStaticCacheForRotation();
                    m2.k.resetStaticCacheForRotation();
                    jd.a aVar2 = jd.a.a;
                    aVar2.n("");
                    aVar2.m("");
                    ab.a.a.o(null);
                    l(context);
                    hVar.s();
                    new cb.a1(new s0(activeViewForRotation, aVar), "ioSchedulers").b(context);
                    return true;
                }
            }
        }
        return false;
    }

    public static void k() {
        String strReplace;
        if (TextUtils.isEmpty(W) || W.length() < 32) {
            return;
        }
        String str = W;
        X = str.substring(0, 8);
        Y = "a".concat(str.substring(0, 15)).toLowerCase();
        Z = n(str.substring(0, 10));
        a0 = n(str.substring(10, 20));
        String lowerCase = "02".concat(str.substring(20, 30)).toLowerCase();
        b0 = lowerCase;
        f252c0 = m(lowerCase);
        d0 = F + X + str.substring(8, 12);
        StringBuilder sb = new StringBuilder();
        sb.append(G);
        sb.append(str);
        f253e0 = sb.toString();
        f0 = "";
        g0 = "RQ3A.211001." + X;
        f254h0 = "abuild-" + X;
        String strV = V(H, "Amlogic/franklin/franklin:11/RQ3A.211001.001/{hash}:user/release-keys");
        if (strV.indexOf("{hash}") >= 0) {
            strReplace = strV.replace("{hash}", X);
        } else {
            strReplace = "Amlogic/franklin/franklin:11/RQ3A.211001.001/" + X + ":user/release-keys";
        }
        i0 = strReplace;
        f255j0 = "RQ3A.".concat(X.substring(0, 6));
        k0 = "franklin_".concat(X.substring(0, 4));
    }

    public static synchronized void l(Context context) {
        try {
            if (context != null) {
                S(context);
            }
            if (!a && context != null) {
                if (!f251c) {
                    f251c = true;
                    if (Q(context) && !P(context)) {
                        g(context);
                    }
                }
                SharedPreferences sharedPreferences = context.getSharedPreferences("x5_identity_prefs", 0);
                String string = sharedPreferences.getString("x5_seed", "");
                if (string == null || string.length() != 32) {
                    string = (UUID.randomUUID().toString().replace("-", "") + UUID.randomUUID().toString().replace("-", "")).substring(0, 32).toLowerCase();
                    sharedPreferences.edit().putString("x5_seed", string).commit();
                }
                W = string;
                k();
                a();
                a = true;
                if (Q(context)) {
                    boolean zI0 = i0(context);
                    boolean zH0 = h0(context);
                    d1.i = context.getApplicationContext();
                    Context contextK = d1.k();
                    if (contextK != null) {
                        d1.f220b.execute(new b1(contextK, zI0, zH0));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static String m(String str) {
        String lowerCase = str.toLowerCase();
        return lowerCase.substring(0, 2) + ":" + lowerCase.substring(2, 4) + ":" + lowerCase.substring(4, 6) + ":" + lowerCase.substring(6, 8) + ":" + lowerCase.substring(8, 10) + ":" + lowerCase.substring(10, 12);
    }

    public static String n(String str) {
        String lowerCase = str.toLowerCase();
        return "02:" + lowerCase.substring(0, 2) + ":" + lowerCase.substring(2, 4) + ":" + lowerCase.substring(4, 6) + ":" + lowerCase.substring(6, 8) + ":" + lowerCase.substring(8, 10);
    }

    public static String o() {
        S(ua.c.c);
        return f257x;
    }

    public static int p() {
        S(ua.c.c);
        return w;
    }

    public static String q() {
        S(ua.c.c);
        return v;
    }

    public static String r() {
        S(ua.c.c);
        return A;
    }

    public static String s() {
        S(ua.c.c);
        return E;
    }

    public static String t() {
        l(ua.c.c);
        if (TextUtils.isEmpty(b0)) {
            return "";
        }
        String str = b0;
        String strZ = z();
        if (b.l()) {
            if (str == null) {
                str = "";
            }
            if (strZ == null) {
                strZ = "";
            }
            try {
                String strH = b.h(str, strZ);
                if (strH != null) {
                    return strH;
                }
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    public static HashMap u() {
        HashMap map = new HashMap();
        String str = N;
        if (!TextUtils.isEmpty(str) && !"{}".equals(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.isEmpty(next)) {
                        map.put(next.trim(), jSONObject.optString(next, ""));
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return map;
    }

    public static String v() {
        S(ua.c.c);
        return C;
    }

    public static Pair w(Pair pair) {
        S(ua.c.c);
        String str = f;
        String str2 = g;
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str2)) {
                str2 = str;
            }
            pair = new Pair(str, str2);
        }
        return pair;
    }

    public static String x() {
        S(ua.c.c);
        return B() + "|" + f + "|" + g + "|" + n;
    }

    public static String y() {
        Context context = ua.c.c;
        if (context == null) {
            return "";
        }
        File file = new File(context.getFilesDir(), "x5_cfg");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getPath();
    }

    public static String z() {
        S(ua.c.c);
        return z;
    }
}
