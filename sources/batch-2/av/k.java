package av;

import android.content.Context;
import android.text.TextUtils;
import com.dcs.bean.DomainInfo;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import okhttp3.ConnectionPool;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile OkHttpClient f241c;
    public static volatile OkHttpClient d;
    public static final MediaType a = MediaType.parse("application/json;charset=utf-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ExecutorService f240b = Executors.newCachedThreadPool();
    public static volatile int e = -1;

    /* JADX WARN: Code duplicated, block: B:207:0x03ad */
    /* JADX WARN: Code duplicated, block: B:209:0x03cc */
    /* JADX WARN: Code duplicated, block: B:210:0x03ce */
    /* JADX WARN: Code duplicated, block: B:297:0x0575 */
    /* JADX WARN: Code duplicated, block: B:298:0x057d */
    /* JADX WARN: Code duplicated, block: B:320:0x05cd */
    /* JADX WARN: Code duplicated, block: B:322:0x05e6 */
    /* JADX WARN: Code duplicated, block: B:323:0x05e8 */
    /* JADX WARN: Code duplicated, block: B:329:0x061e */
    /* JADX WARN: Code duplicated, block: B:403:? */
    /* JADX WARN: Code duplicated, block: B:404:? */
    public static void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, DomainInfo domainInfo, String str8, String str9, boolean z, zb.a aVar) throws Throwable {
        boolean zU;
        boolean z2;
        String str10;
        int i;
        h hVarD;
        int i2;
        String str11;
        String str12;
        DomainInfo domainInfo2;
        int i3;
        String str13;
        boolean z4;
        int i4;
        DomainInfo domainInfo3;
        String str14;
        String str15;
        boolean z5;
        String str16 = str3;
        String str17 = str5;
        boolean z6 = z;
        boolean z7 = n.a;
        if (TextUtils.isEmpty(str17)) {
            zU = false;
        } else {
            n.S(ua.c.c);
            zU = n.U(str17, n.I);
        }
        int i5 = 4;
        int i6 = 3;
        if (!zU) {
            if (d1.o) {
                aVar.c(str, 62, 0, "", null, "");
                return;
            }
            if (z6 && TextUtils.isEmpty(n.B())) {
                d1.h(ua.c.c);
                if (TextUtils.isEmpty(n.B())) {
                    String strB = d1.b(12000L);
                    if (!TextUtils.isEmpty(strB)) {
                        n.g0(strB);
                    }
                }
            }
            OkHttpClient okHttpClientG = g();
            boolean zEndsWith = str17.endsWith("/getSlbInfo");
            if (zEndsWith) {
                synchronized (l0.a) {
                    l0.w++;
                }
            }
            String str18 = str6;
            String str19 = str7;
            DomainInfo domainInfo4 = domainInfo;
            int i7 = 0;
            boolean z8 = false;
            boolean z9 = false;
            while (true) {
                if (i7 < 3) {
                    try {
                        j jVarL = l(domainInfo4, str16, str17);
                        if (jVarL != null) {
                            str18 = jVarL.f237b;
                            str19 = jVarL.f238c;
                            domainInfo4 = jVarL.a;
                        }
                        String str20 = str18;
                        DomainInfo domainInfo5 = domainInfo4;
                        String str21 = str19;
                        String strB0 = n.b0(str9);
                        if (l0.f && l0.l(str17)) {
                            strB0 = l0.q(str17, strB0);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Object obj = m.a;
                        if (str17.endsWith("getFavorite") || str17.endsWith("getSubscribe") || str17.endsWith("getItemData")) {
                            Context context = ua.c.c;
                            str10 = strB0;
                            String str22 = str17;
                            OkHttpClient okHttpClient = okHttpClientG;
                            g gVar = new g(str20, str22, str21, z, okHttpClient, domainInfo5, str8);
                            str20 = str20;
                            okHttpClientG = okHttpClient;
                            z6 = z;
                            str17 = str22;
                            m.d(context, str17, str10, gVar);
                        } else {
                            str10 = strB0;
                        }
                        String strE = e(str10, z6);
                        if (z6 && TextUtils.isEmpty(strE)) {
                            aVar.c(str, 62, 0, "", null, "");
                            if (!zEndsWith) {
                                return;
                            }
                        } else {
                            i iVarF = f(okHttpClientG, str20, str21, domainInfo5, str8, strE);
                            if (iVarF.f235c || (i = iVarF.a) == 0) {
                                z6 = z6;
                                if (i7 == 0 && !z8) {
                                    c1 c1VarR = d1.r(ua.c.c);
                                    if (d1.o) {
                                        aVar.c(str, 62, 0, "", null, "");
                                        if (!zEndsWith) {
                                            return;
                                        }
                                    } else if (c1VarR.a) {
                                        z8 = true;
                                    }
                                }
                                aVar.c(str, 62, 0, "", null, "");
                                if (!zEndsWith) {
                                    return;
                                }
                            } else if (i == 404 || i == 405) {
                                try {
                                    try {
                                        bc.m0.l.a().y(str, str2, str4, str17, str8 != null ? str8 : "", c3.c.a.c(str10), 60000, c3.k.a.b());
                                        if (!zEndsWith) {
                                            return;
                                        }
                                    } catch (Throwable unused) {
                                        hVarD = d(iVarF.f234b, z6);
                                        if (iVarF.a == 200) {
                                            if (l0.x()) {
                                                z9 = true;
                                            } else {
                                                z9 = true;
                                            }
                                            i7++;
                                            str16 = str3;
                                            z6 = z6;
                                            str18 = str20;
                                            str19 = str21;
                                            domainInfo4 = domainInfo5;
                                        }
                                        int iC = c(iVarF.a, hVarD.a, hVarD.f231b);
                                        if (i7 >= 2) {
                                        }
                                        i2 = iVarF.a;
                                        if (i2 != 200) {
                                            aVar.c(str, 0, i2, "", null, "");
                                            if (zEndsWith) {
                                                return;
                                            }
                                        } else {
                                            if (z2) {
                                                l0.p();
                                            }
                                            m.i(ua.c.c, str17, str10, hVarD.a);
                                            aVar.c(str, 0, 200, "", c3.c.a.c(hVarD.a), "");
                                            if (zEndsWith) {
                                                return;
                                            }
                                        }
                                    }
                                } catch (Throwable unused2) {
                                }
                            } else {
                                hVarD = d(iVarF.f234b, z6);
                                if (iVarF.a == 200 && z2 && !z9 && l0.A(str17, hVarD.a)) {
                                    if (l0.x()) {
                                        z9 = true;
                                    } else {
                                        z9 = true;
                                    }
                                }
                                int iC2 = c(iVarF.a, hVarD.a, hVarD.f231b);
                                if (i7 >= 2 && !z8 && (iC2 == 1 || iC2 == 2 || iC2 == 4)) {
                                    c1 c1VarR2 = d1.r(ua.c.c);
                                    if (d1.o) {
                                        aVar.c(str, 62, 0, "", null, "");
                                        if (!zEndsWith) {
                                            return;
                                        }
                                    } else if (c1VarR2.a) {
                                        z8 = true;
                                    }
                                }
                                i2 = iVarF.a;
                                if (i2 != 200) {
                                    aVar.c(str, 0, i2, "", null, "");
                                    if (zEndsWith) {
                                        return;
                                    }
                                } else {
                                    if (z2 && str17.endsWith("/getSlbInfo")) {
                                        l0.p();
                                    }
                                    m.i(ua.c.c, str17, str10, hVarD.a);
                                    aVar.c(str, 0, 200, "", c3.c.a.c(hVarD.a), "");
                                    if (zEndsWith) {
                                        return;
                                    }
                                }
                            }
                            i7++;
                            str16 = str3;
                            z6 = z6;
                            str18 = str20;
                            str19 = str21;
                            domainInfo4 = domainInfo5;
                        }
                    } catch (Throwable th) {
                        if (zEndsWith) {
                            l0.f();
                        }
                        throw th;
                    }
                } else if (!zEndsWith) {
                    return;
                }
                l0.f();
                return;
            }
        }
        if (d1.o) {
            aVar.c(str, 62, 0, "", null, "");
            return;
        }
        if (z6 && TextUtils.isEmpty(n.B())) {
            d1.h(ua.c.c);
            if (d1.o) {
                aVar.c(str, 62, 0, "", null, "");
                return;
            }
        }
        if ((d1.k > 0) || n.i0(ua.c.c)) {
            str11 = str6;
            str12 = str7;
            domainInfo2 = domainInfo;
            i3 = 0;
            str13 = null;
            z4 = false;
        } else {
            if (z6 && TextUtils.isEmpty(n.B())) {
                d1.h(ua.c.c);
            }
            if (d1.o) {
                aVar.c(str, 62, 0, "", null, "");
                return;
            }
            OkHttpClient okHttpClientG2 = g();
            String str23 = str6;
            String str24 = str7;
            DomainInfo domainInfo6 = domainInfo;
            int i8 = 0;
            z4 = false;
            while (true) {
                if (i8 >= 2) {
                    str11 = str23;
                    str12 = str24;
                    domainInfo2 = domainInfo6;
                } else {
                    j jVarL2 = l(domainInfo6, str16, str17);
                    if (jVarL2 != null) {
                        str23 = jVarL2.f237b;
                        str24 = jVarL2.f238c;
                        domainInfo6 = jVarL2.a;
                    }
                    str11 = str23;
                    str12 = str24;
                    domainInfo2 = domainInfo6;
                    if (!TextUtils.isEmpty(str11)) {
                        String strE2 = e(n.b0(str9), z6);
                        if (!z6 || !TextUtils.isEmpty(strE2)) {
                            i iVarF2 = f(okHttpClientG2, str11, str12, domainInfo2, str8, strE2);
                            if (!iVarF2.f235c && iVarF2.a != 0) {
                                h hVarD2 = d(iVarF2.f234b, z6);
                                int iC3 = c(iVarF2.a, hVarD2.a, hVarD2.f231b);
                                if (iC3 == 0 && iVarF2.a == 200) {
                                    if (!d1.g(ua.c.c)) {
                                        n.h(ua.c.c);
                                    }
                                    aVar.c(str, 0, 200, "", c3.c.a.c(hVarD2.a), "");
                                    return;
                                }
                                if (iC3 == 3) {
                                    str13 = i(hVarD2.a) ? hVarD2.a : null;
                                    i3 = 0;
                                } else {
                                    if (i8 == 0 && !z4 && (iC3 == 1 || iC3 == 2 || iC3 == 4)) {
                                        c1 c1VarR3 = d1.r(ua.c.c);
                                        if (d1.o) {
                                            aVar.c(str, 62, 0, "", null, "");
                                            return;
                                        }
                                        if (c1VarR3.a) {
                                            i8++;
                                            str23 = str11;
                                            str24 = str12;
                                            domainInfo6 = domainInfo2;
                                            z4 = true;
                                        } else {
                                            if (iVarF2.a == 200 && iC3 == 2 && i(hVarD2.a)) {
                                                if (!d1.g(ua.c.c)) {
                                                    n.h(ua.c.c);
                                                }
                                                aVar.c(str, 0, 200, "", c3.c.a.c(hVarD2.a), "");
                                                return;
                                            }
                                            z4 = true;
                                        }
                                    }
                                    i3 = iVarF2.a;
                                    if (i3 == 200) {
                                        str13 = i(hVarD2.a) ? hVarD2.a : null;
                                        i3 = 0;
                                        z5 = false;
                                    } else if (i3 == 403 || i3 == 451) {
                                        str13 = null;
                                    } else {
                                        str13 = null;
                                        z5 = false;
                                    }
                                }
                                z5 = true;
                            }
                            if (z5 && !d1.g(ua.c.c)) {
                                n.T(ua.c.c);
                            }
                        }
                    }
                }
                i3 = 0;
                str13 = null;
                z5 = false;
                if (z5) {
                    n.T(ua.c.c);
                }
            }
        }
        DomainInfo domainInfo7 = domainInfo2;
        int i9 = 0;
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            if (i9 < i5 && i10 < i6) {
                Proxy proxyA = d1.a(z10);
                if (proxyA != null) {
                    boolean z11 = proxyA == Proxy.NO_PROXY || proxyA.type() == Proxy.Type.DIRECT;
                    OkHttpClient okHttpClientH = h(proxyA);
                    if (okHttpClientH != null) {
                        j jVarL3 = l(domainInfo7, str16, str17);
                        if (jVarL3 != null) {
                            String str25 = jVarL3.f237b;
                            String str26 = jVarL3.f238c;
                            str14 = str25;
                            domainInfo3 = jVarL3.a;
                            str15 = str26;
                        } else {
                            domainInfo3 = domainInfo7;
                            str14 = str11;
                            str15 = str12;
                        }
                        if (!TextUtils.isEmpty(str14)) {
                            String strE3 = e(n.b0(str9), z6);
                            if (z6 && TextUtils.isEmpty(strE3)) {
                                aVar.c(str, 62, 0, "", null, "");
                                return;
                            }
                            i iVarF3 = f(okHttpClientH, str14, str15, domainInfo3, str8, strE3);
                            if (!iVarF3.f235c && iVarF3.a != 0) {
                                h hVarD3 = d(iVarF3.f234b, z6);
                                int iC4 = c(iVarF3.a, hVarD3.a, hVarD3.f231b);
                                if (iC4 == 0 && iVarF3.a == 200) {
                                    aVar.c(str, 0, 200, "", c3.c.a.c(hVarD3.a), "");
                                    return;
                                }
                                if (!z4 && (iC4 == 1 || iC4 == 2 || iC4 == 4)) {
                                    c1 c1VarR4 = d1.r(ua.c.c);
                                    if (d1.o) {
                                        aVar.c(str, 62, 0, "", null, "");
                                        return;
                                    } else if (c1VarR4.a) {
                                        z4 = true;
                                        z10 = false;
                                    } else {
                                        z4 = true;
                                    }
                                }
                                if (iVarF3.a == 200 && iC4 == 2 && i(hVarD3.a)) {
                                    aVar.c(str, 0, 200, "", c3.c.a.c(hVarD3.a), "");
                                    return;
                                }
                                i3 = iVarF3.a;
                                if (i3 == 200) {
                                    if (i(hVarD3.a)) {
                                        str13 = hVarD3.a;
                                    }
                                    if (z11) {
                                        d1.d();
                                        i4 = 0;
                                        if (!TextUtils.isEmpty(str13)) {
                                            aVar.c(str, 0, 200, "", c3.c.a.c(str13), "");
                                            return;
                                        } else {
                                            if (i4 != 0) {
                                            }
                                            aVar.c(str, 62, 0, "", null, "");
                                            return;
                                        }
                                    }
                                    d1.j();
                                    i10++;
                                    i3 = 0;
                                    z10 = true;
                                } else if (z11) {
                                    d1.d();
                                } else {
                                    d1.j();
                                    i10++;
                                    z10 = true;
                                }
                            } else {
                                if (z11) {
                                    d1.d();
                                    i4 = 0;
                                    if (!TextUtils.isEmpty(str13)) {
                                        aVar.c(str, 0, 200, "", c3.c.a.c(str13), "");
                                        return;
                                    } else if (i4 != 0 || i4 == 200) {
                                        aVar.c(str, 62, 0, "", null, "");
                                        return;
                                    } else {
                                        aVar.c(str, 0, i4, "", null, "");
                                        return;
                                    }
                                }
                                if (i9 >= 1 && !z4) {
                                    c1 c1VarR5 = d1.r(ua.c.c);
                                    if (d1.o) {
                                        aVar.c(str, 62, 0, "", null, "");
                                        return;
                                    } else if (c1VarR5.a) {
                                        i3 = 0;
                                        z4 = true;
                                        z10 = false;
                                    } else {
                                        z4 = true;
                                    }
                                }
                                d1.j();
                                i10++;
                                i3 = 0;
                                z10 = true;
                            }
                        } else if (!z11) {
                            d1.j();
                            i10++;
                            z10 = true;
                        }
                        i9++;
                        str11 = str14;
                        str12 = str15;
                        domainInfo7 = domainInfo3;
                        i5 = 4;
                        i6 = 3;
                    }
                }
            }
            i4 = i3;
            if (!TextUtils.isEmpty(str13)) {
                aVar.c(str, 0, 200, "", c3.c.a.c(str13), "");
                return;
            } else {
                if (i4 != 0) {
                }
                aVar.c(str, 62, 0, "", null, "");
                return;
            }
        }
    }

    public static String b(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        String strTrim = str2.trim();
        while (strTrim.endsWith("/")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        if (!strTrim.startsWith("http://") && !strTrim.startsWith("https://")) {
            strTrim = str.toLowerCase() + "://" + strTrim;
        }
        if (!str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        return strTrim.concat(str3);
    }

    public static int c(int i, String str, boolean z) {
        boolean zContains;
        boolean zContains2;
        if (z) {
            return 1;
        }
        boolean z2 = n.a;
        n.S(ua.c.c);
        if (n.U.contains(Integer.valueOf(i))) {
            return 2;
        }
        if (i == 200) {
            if (TextUtils.isEmpty(str)) {
                return 2;
            }
            String strTrim = str.trim();
            if (!strTrim.startsWith("{") || !strTrim.endsWith("}")) {
                return 2;
            }
            try {
                JSONObject jSONObject = new JSONObject(strTrim);
                if (!jSONObject.has("returnCode")) {
                    return 2;
                }
                String strTrim2 = jSONObject.optString("returnCode", "").trim();
                if (!"0".equals(strTrim2)) {
                    if (!TextUtils.isEmpty(strTrim2)) {
                        n.S(ua.c.c);
                        String lowerCase = strTrim2.trim().toLowerCase(Locale.US);
                        if (n.R.contains(lowerCase)) {
                            return 3;
                        }
                        if (lowerCase.indexOf("100024") >= 0) {
                            return 3;
                        }
                    }
                    String strOptString = jSONObject.optString("errorMessage", "");
                    Locale locale = Locale.US;
                    String lowerCase2 = strOptString.toLowerCase(locale);
                    if (!lowerCase2.contains("region") && !lowerCase2.contains("country") && !lowerCase2.contains("area")) {
                        if (TextUtils.isEmpty(strTrim2)) {
                            zContains = false;
                        } else {
                            n.S(ua.c.c);
                            zContains = n.S.contains(strTrim2.trim().toLowerCase(locale));
                        }
                        if (!zContains) {
                            if (TextUtils.isEmpty(strTrim2)) {
                                zContains2 = false;
                            } else {
                                n.S(ua.c.c);
                                zContains2 = n.T.contains(strTrim2.trim().toLowerCase(locale));
                            }
                            if (zContains2) {
                                return 4;
                            }
                            n.S(ua.c.c);
                            if (n.Q) {
                                return 2;
                            }
                        }
                    }
                    return 3;
                }
            } catch (Throwable unused) {
                return 2;
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0050 */
    public static h d(String str, boolean z) {
        String strG;
        if (!z) {
            if (str == null) {
                str = "";
            }
            return new h(str, false);
        }
        if (TextUtils.isEmpty(str)) {
            if (str == null) {
                str = "";
            }
            return new h(str, false);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Object objOpt = jSONObject.opt("data");
            if (!(objOpt instanceof String)) {
                return new h(str, false);
            }
            String strTrim = ((String) objOpt).trim();
            if (strTrim.isEmpty()) {
                return new h(str, false);
            }
            if (b.l()) {
                try {
                    strG = b.g(strTrim);
                    if (strG == null) {
                        strG = "";
                    }
                } catch (Throwable unused) {
                }
            } else {
                strG = "";
            }
            boolean z2 = true;
            if (TextUtils.isEmpty(strG)) {
                return new h(str, true);
            }
            String strOptString = jSONObject.isNull("returnCode") ? "" : jSONObject.optString("returnCode", "");
            String strOptString2 = jSONObject.isNull("errorMessage") ? null : jSONObject.optString("errorMessage", "");
            String strTrim2 = strG.trim();
            StringBuilder sb = new StringBuilder(strTrim2.length() + 128);
            sb.append("{\"returnCode\":");
            sb.append(JSONObject.quote(strOptString));
            sb.append(",\"errorMessage\":");
            if (strOptString2 == null) {
                sb.append("null");
            } else {
                sb.append(JSONObject.quote(strOptString2));
            }
            sb.append(",\"data\":");
            if ((strTrim2.startsWith("{") && strTrim2.endsWith("}")) || ((strTrim2.startsWith("[") && strTrim2.endsWith("]")) || "null".equals(strTrim2) || "true".equals(strTrim2) || "false".equals(strTrim2))) {
                sb.append(strTrim2);
            } else {
                if (!strTrim2.isEmpty()) {
                    int i = strTrim2.charAt(0) == '-' ? 1 : 0;
                    if (i < strTrim2.length()) {
                        while (i < strTrim2.length()) {
                            char cCharAt = strTrim2.charAt(i);
                            if ((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '.' || cCharAt == 'e' || cCharAt == 'E' || cCharAt == '+' || cCharAt == '-') {
                                i++;
                            }
                        }
                    }
                    z2 = false;
                    break;
                }
                z2 = false;
                break;
                if (z2) {
                    sb.append(strTrim2);
                } else {
                    sb.append(JSONObject.quote(strG));
                }
            }
            sb.append("}");
            return new h(sb.toString(), false);
        } catch (Throwable unused2) {
            return new h(str, false);
        }
    }

    public static String e(String str, boolean z) {
        if (!z) {
            return str != null ? str : "";
        }
        if (b.l()) {
            if (str == null) {
                str = "";
            }
            try {
                String strF = b.f(str);
                if (strF != null) {
                    return strF;
                }
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    public static i f(OkHttpClient okHttpClient, String str, String str2, DomainInfo domainInfo, String str3, String str4) {
        int i;
        boolean z;
        boolean z2 = true;
        String str5 = null;
        try {
            i iVarJ = j(okHttpClient, str, str3, str4);
            i = iVarJ.a;
            try {
                str5 = iVarJ.f234b;
                z = false;
            } catch (IOException | RuntimeException unused) {
                z = true;
            }
        } catch (IOException | RuntimeException unused2) {
            i = 0;
        }
        if ((z || i != 200) && !TextUtils.isEmpty(str2)) {
            if (domainInfo != null) {
                w2.a.a.v(domainInfo, "key_portal");
            }
            try {
                i iVarJ2 = j(okHttpClient, str2, str3, str4);
                i = iVarJ2.a;
                str5 = iVarJ2.f234b;
                z2 = false;
            } catch (IOException | RuntimeException unused3) {
            }
        } else {
            z2 = z;
        }
        return new i(i, str5, z2);
    }

    public static OkHttpClient g() {
        if (f241c == null) {
            synchronized (k.class) {
                try {
                    if (f241c == null) {
                        OkHttpClient.Builder builderProxy = new OkHttpClient.Builder().proxy(Proxy.NO_PROXY);
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        f241c = builderProxy.connectTimeout(8L, timeUnit).readTimeout(15L, timeUnit).writeTimeout(10L, timeUnit).connectionPool(new ConnectionPool(6, 5L, TimeUnit.MINUTES)).retryOnConnectionFailure(true).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f241c;
    }

    public static OkHttpClient h(Proxy proxy) {
        OkHttpClient okHttpClient;
        if (proxy == Proxy.NO_PROXY || proxy.type() == Proxy.Type.DIRECT) {
            return g();
        }
        int port = proxy.address() instanceof InetSocketAddress ? ((InetSocketAddress) proxy.address()).getPort() : -1;
        synchronized (k.class) {
            try {
                if (d == null || e != port) {
                    e = port;
                    OkHttpClient.Builder builderProxy = new OkHttpClient.Builder().proxy(proxy);
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    d = builderProxy.connectTimeout(6L, timeUnit).readTimeout(8L, timeUnit).writeTimeout(6L, timeUnit).connectionPool(new ConnectionPool(2, 1L, TimeUnit.MINUTES)).retryOnConnectionFailure(false).build();
                }
                okHttpClient = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return okHttpClient;
    }

    public static boolean i(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("{") && strTrim.endsWith("}")) {
            try {
                return new JSONObject(strTrim).has("returnCode");
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00af */
    /* JADX WARN: Code duplicated, block: B:67:0x0126 */
    public static i j(OkHttpClient okHttpClient, String str, String str2, String str3) {
        String str4;
        boolean z;
        String strE;
        Request.Builder builderUrl = new Request.Builder().url(str);
        boolean z2 = n.a;
        n.S(ua.c.c);
        String str5 = n.K;
        n.S(ua.c.c);
        String str6 = n.L;
        if (TextUtils.isEmpty(str2)) {
            str4 = "";
            z = false;
        } else {
            str4 = "";
            z = false;
            for (String str7 : str2.split("\r?\n")) {
                int iIndexOf = str7.indexOf(58);
                if (iIndexOf > 0) {
                    String strTrim = str7.substring(0, iIndexOf).trim();
                    String strTrim2 = str7.substring(iIndexOf + 1).trim();
                    if (!strTrim.isEmpty() && !"content-length".equalsIgnoreCase(strTrim) && !"host".equalsIgnoreCase(strTrim) && !"accept-encoding".equalsIgnoreCase(strTrim)) {
                        if (str5.equalsIgnoreCase(strTrim) || "X-Request-Trace".equalsIgnoreCase(strTrim)) {
                            builderUrl.header(str5, strTrim2);
                            str4 = strTrim2;
                        } else if (str6.equalsIgnoreCase(strTrim) || "X-Client-Meta".equalsIgnoreCase(strTrim)) {
                            z = true;
                        } else {
                            if ("apkVer".equalsIgnoreCase(strTrim)) {
                                strTrim2 = String.valueOf(n.p());
                            } else if ("spkgVer".equalsIgnoreCase(strTrim)) {
                                n.S(ua.c.c);
                                String strO = n.y;
                                if (TextUtils.isEmpty(strO)) {
                                    strO = n.o();
                                    if (!TextUtils.isEmpty(strO)) {
                                        strTrim2 = strO;
                                    }
                                } else {
                                    strTrim2 = strO;
                                }
                            }
                            builderUrl.header(strTrim, strTrim2);
                        }
                    }
                }
            }
        }
        HashMap mapU = n.u();
        if (!mapU.isEmpty()) {
            for (Map.Entry entry : mapU.entrySet()) {
                if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && entry.getValue() != null) {
                    builderUrl.header((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        if (z || !TextUtils.isEmpty(str4)) {
            if (str4 == null) {
                str4 = "";
            }
            if (b.l()) {
                try {
                    strE = b.e(str4);
                    if (strE == null) {
                        strE = "";
                    }
                } catch (Throwable unused) {
                }
            } else {
                strE = "";
            }
            if (!TextUtils.isEmpty(strE)) {
                builderUrl.header(str6, strE);
            }
        }
        builderUrl.post(RequestBody.create(a, str3));
        Response responseExecute = okHttpClient.newCall(builderUrl.build()).execute();
        try {
            int iCode = responseExecute.code();
            ResponseBody responseBodyBody = responseExecute.body();
            return new i(iCode, responseBodyBody != null ? responseBodyBody.string() : "", false);
        } finally {
            responseExecute.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a2 */
    /* JADX WARN: Code duplicated, block: B:153:0x024d */
    public static String k(String str, String str2, boolean z) {
        boolean z2;
        int i;
        String str3;
        boolean z4;
        int i2;
        if (!TextUtils.isEmpty(str) && !d1.o) {
            if (TextUtils.isEmpty(n.B())) {
                d1.h(ua.c.c);
                if (TextUtils.isEmpty(n.B())) {
                    String strB = d1.b(12000L);
                    if (!TextUtils.isEmpty(strB)) {
                        n.g0(strB);
                    }
                }
            }
            String strO = n.o();
            n.S(ua.c.c);
            String str4 = n.y;
            if (TextUtils.isEmpty(str4)) {
                str4 = strO;
            }
            StringBuilder sb = new StringBuilder("Content-type: application/json;charset=utf-8\napk: ");
            if (strO == null) {
                strO = "";
            }
            sb.append(strO);
            sb.append("\napkVer: ");
            sb.append(String.valueOf(n.p()));
            sb.append("\nspkgVer: ");
            if (str4 == null) {
                str4 = "";
            }
            sb.append(str4);
            sb.append("\n");
            n.S(ua.c.c);
            sb.append(n.K);
            sb.append(": ");
            sb.append(UUID.randomUUID().toString());
            sb.append("\n");
            n.S(ua.c.c);
            sb.append(n.L);
            sb.append(": \n");
            if (z) {
                sb.append("Cache-Control: no-store\n");
            }
            String string = sb.toString();
            String str5 = str2 != null ? str2 : "";
            DomainInfo domainInfo = null;
            if (d1.k <= 0 && !n.i0(ua.c.c)) {
                OkHttpClient okHttpClientG = g();
                int i3 = 0;
                z2 = false;
                while (true) {
                    if (i3 < 2) {
                        j jVarL = l(domainInfo, "https", str);
                        if (jVarL != null && !TextUtils.isEmpty(jVarL.f237b)) {
                            String strE = e(str5, true);
                            if (!TextUtils.isEmpty(strE)) {
                                int i4 = i3;
                                i = 200;
                                i iVarF = f(okHttpClientG, jVarL.f237b, jVarL.f238c, jVarL.a, string, strE);
                                if (iVarF.f235c || iVarF.a == 0) {
                                    str3 = "";
                                    z4 = false;
                                    if (z4 && !d1.g(ua.c.c)) {
                                        n.T(ua.c.c);
                                    }
                                } else {
                                    h hVarD = d(iVarF.f234b, true);
                                    int iC = c(iVarF.a, hVarD.a, hVarD.f231b);
                                    if (iC == 0 && iVarF.a == 200) {
                                        if (!d1.g(ua.c.c)) {
                                            n.h(ua.c.c);
                                        }
                                        return hVarD.a;
                                    }
                                    if (iC == 3) {
                                        str3 = i(hVarD.a) ? hVarD.a : "";
                                        z4 = true;
                                    } else {
                                        if (i4 == 0 && !z2 && (iC == 1 || iC == 2 || iC == 4)) {
                                            c1 c1VarR = d1.r(ua.c.c);
                                            if (!d1.o) {
                                                if (c1VarR.a) {
                                                    i3 = i4 + 1;
                                                    domainInfo = null;
                                                    z2 = true;
                                                } else {
                                                    if (iVarF.a == 200 && iC == 2 && i(hVarD.a)) {
                                                        return hVarD.a;
                                                    }
                                                    z2 = true;
                                                }
                                            }
                                        }
                                        int i5 = iVarF.a;
                                        z4 = i5 == 403 || i5 == 451;
                                        str3 = (i5 == 200 && i(hVarD.a)) ? hVarD.a : "";
                                    }
                                    if (z4) {
                                        n.T(ua.c.c);
                                    }
                                }
                            }
                        }
                    }
                    i = 200;
                    str3 = "";
                    z4 = false;
                    if (z4) {
                        n.T(ua.c.c);
                    }
                }
            } else {
                i = 200;
                str3 = "";
                z2 = false;
            }
            int i6 = 0;
            boolean z5 = false;
            int i7 = 4;
            for (int i8 = 0; i8 < i7 && i6 < 3; i8++) {
                Proxy proxyA = d1.a(z5);
                if (proxyA == null) {
                    break;
                }
                boolean z6 = proxyA == Proxy.NO_PROXY || proxyA.type() == Proxy.Type.DIRECT;
                OkHttpClient okHttpClientH = h(proxyA);
                if (okHttpClientH == null) {
                    break;
                }
                j jVarL2 = l(null, "https", str);
                if (jVarL2 == null || TextUtils.isEmpty(jVarL2.f237b)) {
                    i2 = i6;
                    i7 = 4;
                    if (z6) {
                        break;
                    }
                    d1.j();
                } else {
                    String strE2 = e(str5, true);
                    if (!TextUtils.isEmpty(strE2)) {
                        i2 = i6;
                        i iVarF2 = f(okHttpClientH, jVarL2.f237b, jVarL2.f238c, jVarL2.a, string, strE2);
                        if (iVarF2.f235c || iVarF2.a == 0) {
                            i7 = 4;
                            if (z6) {
                                d1.d();
                                return str3;
                            }
                            if (i8 >= 1 && !z2) {
                                c1 c1VarR2 = d1.r(ua.c.c);
                                if (!d1.o) {
                                    if (c1VarR2.a) {
                                        i6 = i2;
                                        z5 = false;
                                        z2 = true;
                                    } else {
                                        z2 = true;
                                    }
                                }
                            }
                            d1.j();
                        } else {
                            h hVarD2 = d(iVarF2.f234b, true);
                            int iC2 = c(iVarF2.a, hVarD2.a, hVarD2.f231b);
                            if (iC2 == 0 && iVarF2.a == i) {
                                return hVarD2.a;
                            }
                            if (z2) {
                                i7 = 4;
                            } else {
                                if (iC2 == 1 || iC2 == 2) {
                                    i7 = 4;
                                } else {
                                    i7 = 4;
                                    if (iC2 == 4) {
                                    }
                                }
                                c1 c1VarR3 = d1.r(ua.c.c);
                                if (!d1.o) {
                                    if (c1VarR3.a) {
                                        i6 = i2;
                                        z5 = false;
                                        z2 = true;
                                    } else {
                                        z2 = true;
                                    }
                                }
                            }
                            if (iVarF2.a == i && iC2 == 2 && i(hVarD2.a)) {
                                return hVarD2.a;
                            }
                            if (iVarF2.a == i && i(hVarD2.a)) {
                                str3 = hVarD2.a;
                            }
                            if (z6) {
                                d1.d();
                                return str3;
                            }
                            d1.j();
                        }
                    }
                }
                i6 = i2 + 1;
                z5 = true;
            }
            return str3;
        }
        return "";
    }

    public static j l(DomainInfo domainInfo, String str, String str2) {
        String str3 = "";
        if (str2.startsWith("http://") || str2.startsWith("https://")) {
            return new j(null, str2, "");
        }
        if (domainInfo == null) {
            domainInfo = w2.a.a.i();
        }
        DomainInfo domainInfoD0 = n.d0(domainInfo);
        if (domainInfoD0 == null) {
            return null;
        }
        String strB = b(str, domainInfoD0.getFirst(), str2);
        String strB2 = b(str, domainInfoD0.getSecond(), str2);
        if (TextUtils.isEmpty(strB)) {
            strB = strB2;
            strB2 = "";
        }
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        if (!TextUtils.isEmpty(strB2) && !strB2.equals(strB)) {
            str3 = strB2;
        }
        return new j(domainInfoD0, strB, str3);
    }

    public static ByteBuffer m(String str, ByteBuffer byteBuffer) {
        ByteBuffer byteBufferC;
        if (byteBuffer != null && !TextUtils.isEmpty(str) && l0.f && l0.l(str)) {
            try {
                c3.c cVar = c3.c.a;
                String strB = cVar.b(byteBuffer);
                byteBuffer.rewind();
                if (!TextUtils.isEmpty(strB)) {
                    String strQ = l0.q(str, strB);
                    if (!TextUtils.isEmpty(strQ) && !strQ.equals(strB) && (byteBufferC = cVar.c(strQ)) != null) {
                        return byteBufferC;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return byteBuffer;
    }

    public static boolean n(String str, String str2, String str3, String str4, String str5, String str6, zb.a aVar, String str7, ByteBuffer byteBuffer) {
        boolean zU;
        boolean zEquals;
        boolean zU2;
        if (aVar != null && !TextUtils.isEmpty(str5) && "portal".equals(str2) && "POST".equalsIgnoreCase(str4) && ("https".equalsIgnoreCase(str3) || "http".equalsIgnoreCase(str3))) {
            boolean z = n.a;
            if (TextUtils.isEmpty(str5)) {
                zU = false;
            } else {
                n.S(ua.c.c);
                zU = n.U(str5, n.J);
            }
            if (!zU && ((zEquals = "3des".equals(str6)) || TextUtils.isEmpty(str6))) {
                if (TextUtils.isEmpty(str5)) {
                    zU2 = false;
                } else {
                    n.S(ua.c.c);
                    zU2 = n.U(str5, n.I);
                }
                j jVarL = l(null, str3, str5);
                if (jVarL != null || zU2) {
                    String str8 = "";
                    if (byteBuffer != null) {
                        String strB = c3.c.a.b(byteBuffer);
                        byteBuffer.rewind();
                        if (strB != null) {
                            str8 = strB;
                        }
                    }
                    f240b.execute(new f(str, str2, str3, str4, str5, jVarL, str7, str8, zEquals, aVar));
                    return true;
                }
            }
        }
        return false;
    }
}
