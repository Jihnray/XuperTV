package av;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.Proxy;
import java.security.MessageDigest;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d1 {
    public static volatile Context i;
    public static final ExecutorService a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ExecutorService f220b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ScheduledExecutorService f221c = Executors.newSingleThreadScheduledExecutor();
    public static final Object d = new Object();
    public static final Object e = new Object();
    public static final Object f = new Object();
    public static final Object g = new Object();
    public static final HashMap h = new HashMap();
    public static volatile String j = "";
    public static volatile int k = -1;
    public static volatile String l = "";
    public static volatile String m = "";
    public static volatile String n = "";
    public static volatile boolean o = false;
    public static volatile boolean p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile boolean f222q = false;
    public static volatile boolean r = false;
    public static volatile long s = 0L;
    public static volatile long t = 0L;
    public static ScheduledFuture u = null;

    /* JADX WARN: Code duplicated, block: B:112:0x01fd */
    /* JADX WARN: Code duplicated, block: B:113:0x01ff */
    /* JADX WARN: Code duplicated, block: B:120:0x021d */
    /* JADX WARN: Code duplicated, block: B:122:0x0224 */
    /* JADX WARN: Code duplicated, block: B:125:0x0234 */
    /* JADX WARN: Code duplicated, block: B:128:0x0242 */
    /* JADX WARN: Code duplicated, block: B:131:0x0252 */
    /* JADX WARN: Code duplicated, block: B:135:0x0272 */
    /* JADX WARN: Code duplicated, block: B:137:0x028e */
    /* JADX WARN: Code duplicated, block: B:156:0x02e0 */
    /* JADX WARN: Code duplicated, block: B:183:0x0330 */
    /* JADX WARN: Code duplicated, block: B:185:0x0338 */
    /* JADX WARN: Code duplicated, block: B:186:0x0339 */
    /* JADX WARN: Code duplicated, block: B:188:0x035e */
    /* JADX WARN: Code duplicated, block: B:191:0x036c */
    /* JADX WARN: Code duplicated, block: B:201:0x0388 */
    /* JADX WARN: Code duplicated, block: B:209:0x03ad */
    /* JADX WARN: Code duplicated, block: B:213:0x03b9 */
    /* JADX WARN: Code duplicated, block: B:215:0x03bd */
    /* JADX WARN: Code duplicated, block: B:219:0x03c3 */
    /* JADX WARN: Code duplicated, block: B:220:0x03c5 */
    /* JADX WARN: Code duplicated, block: B:226:0x03db */
    /* JADX WARN: Code duplicated, block: B:228:0x03e1 */
    /* JADX WARN: Code duplicated, block: B:229:0x03e4 */
    /* JADX WARN: Code duplicated, block: B:232:0x03fb */
    /* JADX WARN: Code duplicated, block: B:233:0x03fc */
    /* JADX WARN: Code duplicated, block: B:239:0x0425 */
    /* JADX WARN: Code duplicated, block: B:241:0x0441 */
    /* JADX WARN: Code duplicated, block: B:246:0x0458 */
    /* JADX WARN: Code duplicated, block: B:271:0x04a8 */
    /* JADX WARN: Code duplicated, block: B:273:0x04b8 */
    /* JADX WARN: Code duplicated, block: B:275:0x04da */
    /* JADX WARN: Code duplicated, block: B:278:0x04e8 */
    /* JADX WARN: Code duplicated, block: B:289:0x04fc */
    /* JADX WARN: Code duplicated, block: B:291:0x0504 */
    /* JADX WARN: Code duplicated, block: B:292:0x0505 */
    /* JADX WARN: Code duplicated, block: B:294:0x052a */
    /* JADX WARN: Code duplicated, block: B:297:0x0538 */
    /* JADX WARN: Code duplicated, block: B:326:0x0540 */
    /* JADX WARN: Code duplicated, block: B:328:0x04f0 */
    /* JADX WARN: Code duplicated, block: B:332:0x0374 */
    /* JADX WARN: Code duplicated, block: B:344:0x04f8 */
    /* JADX WARN: Code duplicated, block: B:346:0x0548 */
    /* JADX WARN: Code duplicated, block: B:348:0x0567 */
    /* JADX WARN: Code duplicated, block: B:349:0x04a2 */
    /* JADX WARN: Code duplicated, block: B:367:0x03a5 */
    /* JADX WARN: Code duplicated, block: B:368:0x037c */
    /* JADX WARN: Code duplicated, block: B:370:0x020c */
    /* JADX WARN: Code duplicated, block: B:373:0x039e */
    /* JADX WARN: Code duplicated, block: B:98:0x01c0 */
    /* JADX WARN: Instruction removed from duplicated block: B:229:0x03e4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:233:0x03fc, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v2 */
    public static Proxy a(boolean z) {
        Proxy proxy;
        String strC;
        int i2;
        String strW;
        long j2;
        String strC2;
        String str;
        String str2;
        StringBuilder sb;
        Throwable th;
        JSONObject jSONObject;
        int iOptInt;
        String strB;
        Object obj;
        int iOptInt2;
        String strOptString;
        boolean z2;
        String str3;
        String str4;
        int i3;
        String strC3;
        Throwable th2;
        JSONObject jSONObject2;
        int iOptInt3;
        String strB2;
        Object obj2;
        String strB3;
        Object obj3;
        int iOptInt4;
        String strOptString2;
        String str5;
        synchronized (d) {
            try {
                if (o) {
                    return null;
                }
                if (!z && k > 0) {
                    l();
                    return new Proxy(Proxy.Type.SOCKS, new InetSocketAddress("127.0.0.1", k));
                }
                if (!z && t > System.currentTimeMillis() && !TextUtils.isEmpty(n)) {
                    return Proxy.NO_PROXY;
                }
                long j3 = 180000;
                if (z) {
                    if (!TextUtils.isEmpty(m)) {
                        h.put(m, Long.valueOf(System.currentTimeMillis() + 180000));
                    }
                    n.i(k());
                    m();
                }
                Context contextK = k();
                if (contextK == null || !b.l()) {
                    return null;
                }
                String packageName = contextK.getPackageName();
                String strE = e(contextK);
                long j4 = 0;
                ?? r14 = 0;
                if (z) {
                    proxy = null;
                    j3 = 180000;
                } else {
                    String strO = n.O(contextK);
                    proxy = null;
                    String strD = n.D(contextK);
                    Long l2 = !TextUtils.isEmpty(strD) ? (Long) h.get(strD) : null;
                    boolean z4 = l2 != null && l2.longValue() > System.currentTimeMillis();
                    if (!TextUtils.isEmpty(strO) && !z4) {
                        n.S(ua.c.c);
                        String str6 = n.k != null ? n.k : "";
                        if (TextUtils.isEmpty(str6)) {
                            str5 = "__reuse|" + strO;
                        } else {
                            str5 = "__reuse|" + strO + "|ks:" + str6;
                        }
                        System.currentTimeMillis();
                        try {
                            JSONObject jSONObject3 = new JSONObject(e1.a(packageName, strE, str5));
                            if (jSONObject3.optBoolean("o", false)) {
                                int iOptInt5 = jSONObject3.optInt("p", -1);
                                if (iOptInt5 > 0) {
                                    t = 0L;
                                    k = iOptInt5;
                                    l = jSONObject3.optString("r", "");
                                    m = jSONObject3.optString("i", "");
                                    n.c(jSONObject3);
                                    String strB4 = n.B();
                                    if (TextUtils.isEmpty(strB4)) {
                                        strB4 = jSONObject3.optString("k", "");
                                    }
                                    if (!TextUtils.isEmpty(strB4)) {
                                        n = strB4;
                                        n.g0(strB4);
                                        Object obj4 = f;
                                        synchronized (obj4) {
                                            obj4.notifyAll();
                                        }
                                    }
                                    System.currentTimeMillis();
                                    l();
                                    if (n.h0(contextK)) {
                                        n(contextK);
                                    }
                                    return new Proxy(Proxy.Type.SOCKS, new InetSocketAddress("127.0.0.1", iOptInt5));
                                }
                                throw th;
                            }
                            int iOptInt6 = jSONObject3.optInt("c", 0);
                            String strOptString3 = jSONObject3.optString("e", "unknown");
                            if (iOptInt6 == 403 || "forbidden".equals(strOptString3)) {
                                q();
                                return null;
                            }
                        } catch (Throwable th3) {
                            th3.getMessage();
                        }
                        n.i(contextK);
                    }
                }
                boolean z5 = n.a;
                n.S(ua.c.c);
                String strW2 = n.W(n.j);
                if ("client".equals(strW2) || "client_fallback".equals(strW2)) {
                    String strC4 = n.C();
                    if (TextUtils.isEmpty(strC4)) {
                        o(contextK);
                        if (!o) {
                            n.S(ua.c.c);
                            strW2 = n.W(n.j);
                            strC4 = n.C();
                            if (!"client".equals(strW2) || "client_fallback".equals(strW2)) {
                                strC = strC4;
                                i2 = 0;
                                boolean z6 = false;
                                strW = strW2;
                                while (true) {
                                    if (i2 < 2) {
                                        if (i2 > 0) {
                                            try {
                                                Thread.sleep(400L);
                                            } catch (InterruptedException unused) {
                                                Thread.currentThread().interrupt();
                                                j2 = j4;
                                            }
                                        }
                                        strC2 = c();
                                        n.S(ua.c.c);
                                        if (n.k != null) {
                                            str = n.k;
                                        } else {
                                            str = "";
                                        }
                                        str2 = str;
                                        j2 = j4;
                                        sb = new StringBuilder("__urban");
                                        if (!TextUtils.isEmpty(strC)) {
                                            sb.append("|uc:");
                                            sb.append(strC);
                                        }
                                        if (!TextUtils.isEmpty(str2)) {
                                            sb.append("|ks:");
                                            sb.append(str2);
                                        }
                                        if (!TextUtils.isEmpty(strC2)) {
                                            sb.append("|ex:");
                                            sb.append(strC2);
                                        }
                                        System.currentTimeMillis();
                                        try {
                                            jSONObject = new JSONObject(e1.a(packageName, strE, sb.toString()));
                                            if (jSONObject.optBoolean("o", r14)) {
                                                iOptInt = jSONObject.optInt("p", -1);
                                                if (iOptInt <= 0) {
                                                    t = j2;
                                                    k = iOptInt;
                                                    l = jSONObject.optString("r", "");
                                                    m = jSONObject.optString("i", "");
                                                    n.c(jSONObject);
                                                    strB = n.B();
                                                    if (TextUtils.isEmpty(strB)) {
                                                        strB = jSONObject.optString("k", "");
                                                    }
                                                    if (!TextUtils.isEmpty(strB)) {
                                                        n = strB;
                                                        n.g0(strB);
                                                        obj = f;
                                                        synchronized (obj) {
                                                            obj.notifyAll();
                                                        }
                                                    }
                                                    System.currentTimeMillis();
                                                    l();
                                                    if (n.h0(contextK)) {
                                                        n(contextK);
                                                    }
                                                    return new Proxy(Proxy.Type.SOCKS, new InetSocketAddress("127.0.0.1", iOptInt));
                                                }
                                            } else {
                                                iOptInt2 = jSONObject.optInt("c", r14);
                                                String strOptString4 = jSONObject.optString("e", "unknown");
                                                strOptString = jSONObject.optString("i", "");
                                                if (!TextUtils.isEmpty(strOptString)) {
                                                    h.put(strOptString, Long.valueOf(System.currentTimeMillis() + j3));
                                                }
                                                if (iOptInt2 != 403 || "forbidden".equals(strOptString4)) {
                                                    q();
                                                } else {
                                                    try {
                                                        if ("urban_cfg_missing".equals(strOptString4) && !z6) {
                                                            o(contextK);
                                                            if (!o) {
                                                                n.S(ua.c.c);
                                                                strW = n.W(n.j);
                                                                strC = n.C();
                                                                if (!"server".equals(strW) && !TextUtils.isEmpty(strC)) {
                                                                    z2 = true;
                                                                    z6 = true;
                                                                    if (!z2) {
                                                                    }
                                                                }
                                                                if (!"client".equals(strW)) {
                                                                }
                                                            }
                                                        } else if (i2 != 0 || z6 || strOptString4 == null || !strOptString4.startsWith("urban_local:")) {
                                                            z2 = false;
                                                            if (!z2) {
                                                                if (!"client".equals(strW)) {
                                                                }
                                                            }
                                                        } else {
                                                            c1 c1VarR = r(contextK);
                                                            if (!o) {
                                                                if (c1VarR.a) {
                                                                    n.S(ua.c.c);
                                                                    strW = n.W(n.j);
                                                                    strC = n.C();
                                                                    if (!"server".equals(strW) && !TextUtils.isEmpty(strC)) {
                                                                        z2 = true;
                                                                        z6 = true;
                                                                        if (!z2) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    z2 = false;
                                                                    z6 = true;
                                                                    if (!z2) {
                                                                    }
                                                                }
                                                                if (!"client".equals(strW)) {
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        z6 = true;
                                                        th.getMessage();
                                                    }
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            th.getMessage();
                                            i2++;
                                            j4 = j2;
                                            r14 = 0;
                                        }
                                        i2++;
                                        j4 = j2;
                                        r14 = 0;
                                    }
                                    j2 = j4;
                                    if (!"client".equals(strW)) {
                                    }
                                }
                            } else {
                                j2 = 0;
                            }
                            n.S(ua.c.c);
                            if (n.m != null) {
                                str3 = n.m;
                            } else {
                                str3 = "";
                            }
                            str4 = str3;
                            i3 = 0;
                            while (true) {
                                if (i3 < 2) {
                                    if (i3 > 0) {
                                        try {
                                            Thread.sleep(450L);
                                        } catch (InterruptedException unused2) {
                                            Thread.currentThread().interrupt();
                                        }
                                    }
                                    strC3 = c();
                                    if (i3 == 1) {
                                        if (TextUtils.isEmpty(strC3)) {
                                            strC3 = "__fb";
                                        } else {
                                            strC3 = strC3 + ",__fb";
                                        }
                                    }
                                    if (!TextUtils.isEmpty(str4)) {
                                        strC3 = strC3 + "|ep:" + str4;
                                    }
                                    System.currentTimeMillis();
                                    try {
                                        jSONObject2 = new JSONObject(e1.a(packageName, strE, strC3));
                                        try {
                                            if (jSONObject2.optBoolean("o", false)) {
                                                if ("ext".equals(jSONObject2.optString("m", ""))) {
                                                    k = -1;
                                                    l = "EXT";
                                                    m = "";
                                                    t = System.currentTimeMillis() + 300000;
                                                    n.c(jSONObject2);
                                                    strB3 = n.B();
                                                    if (TextUtils.isEmpty(strB3)) {
                                                        strB3 = jSONObject2.optString("k", "");
                                                    }
                                                    if (!TextUtils.isEmpty(strB3)) {
                                                        n = strB3;
                                                        n.g0(strB3);
                                                        obj3 = f;
                                                        synchronized (obj3) {
                                                            obj3.notifyAll();
                                                        }
                                                    }
                                                    return Proxy.NO_PROXY;
                                                }
                                                iOptInt3 = jSONObject2.optInt("p", -1);
                                                if (iOptInt3 > 0) {
                                                    t = j2;
                                                    k = iOptInt3;
                                                    l = jSONObject2.optString("r", "");
                                                    m = jSONObject2.optString("i", "");
                                                    n.c(jSONObject2);
                                                    strB2 = n.B();
                                                    if (TextUtils.isEmpty(strB2)) {
                                                        strB2 = jSONObject2.optString("k", "");
                                                    }
                                                    if (!TextUtils.isEmpty(strB2)) {
                                                        n = strB2;
                                                        n.g0(strB2);
                                                        obj2 = f;
                                                        synchronized (obj2) {
                                                            obj2.notifyAll();
                                                        }
                                                    }
                                                    System.currentTimeMillis();
                                                    l();
                                                    return new Proxy(Proxy.Type.SOCKS, new InetSocketAddress("127.0.0.1", iOptInt3));
                                                }
                                                th2 = th;
                                                th2.getMessage();
                                            } else {
                                                iOptInt4 = jSONObject2.optInt("c", 0);
                                                String strOptString5 = jSONObject2.optString("e", "unknown");
                                                strOptString2 = jSONObject2.optString("i", "");
                                                if (!TextUtils.isEmpty(strOptString2)) {
                                                    h.put(strOptString2, Long.valueOf(System.currentTimeMillis() + j3));
                                                }
                                                if (iOptInt4 != 503 || iOptInt4 == 403 || "service_disabled".equals(strOptString5) || "bad_signature".equals(strOptString5) || "invalid_signer".equals(strOptString5) || "invalid_dex".equals(strOptString5) || "invalid_manifest".equals(strOptString5) || "invalid_lib".equals(strOptString5) || "attestation_required".equals(strOptString5)) {
                                                    q();
                                                } else if (iOptInt4 != 502 || !"upstream_cooldown".equals(strOptString5)) {
                                                }
                                            }
                                        } catch (Throwable th6) {
                                            th2 = th6;
                                            th2.getMessage();
                                        }
                                    } catch (Throwable th7) {
                                        th2 = th7;
                                    }
                                    i3++;
                                }
                            }
                        }
                    } else {
                        if ("client".equals(strW2)) {
                        }
                        strC = strC4;
                        i2 = 0;
                        boolean z7 = false;
                        strW = strW2;
                        while (true) {
                            if (i2 < 2) {
                                if (i2 > 0) {
                                    try {
                                        Thread.sleep(400L);
                                    } catch (InterruptedException unused3) {
                                        Thread.currentThread().interrupt();
                                        j2 = j4;
                                    }
                                }
                                strC2 = c();
                                n.S(ua.c.c);
                                if (n.k != null) {
                                    str = n.k;
                                } else {
                                    str = "";
                                }
                                str2 = str;
                                j2 = j4;
                                sb = new StringBuilder("__urban");
                                if (!TextUtils.isEmpty(strC)) {
                                    sb.append("|uc:");
                                    sb.append(strC);
                                }
                                if (!TextUtils.isEmpty(str2)) {
                                    sb.append("|ks:");
                                    sb.append(str2);
                                }
                                if (!TextUtils.isEmpty(strC2)) {
                                    sb.append("|ex:");
                                    sb.append(strC2);
                                }
                                System.currentTimeMillis();
                                try {
                                    jSONObject = new JSONObject(e1.a(packageName, strE, sb.toString()));
                                    if (jSONObject.optBoolean("o", r14)) {
                                        iOptInt2 = jSONObject.optInt("c", r14);
                                        String strOptString6 = jSONObject.optString("e", "unknown");
                                        strOptString = jSONObject.optString("i", "");
                                        if (!TextUtils.isEmpty(strOptString)) {
                                            h.put(strOptString, Long.valueOf(System.currentTimeMillis() + j3));
                                        }
                                        if (iOptInt2 != 403) {
                                        }
                                        q();
                                    } else {
                                        iOptInt = jSONObject.optInt("p", -1);
                                        if (iOptInt <= 0) {
                                            t = j2;
                                            k = iOptInt;
                                            l = jSONObject.optString("r", "");
                                            m = jSONObject.optString("i", "");
                                            n.c(jSONObject);
                                            strB = n.B();
                                            if (TextUtils.isEmpty(strB)) {
                                                strB = jSONObject.optString("k", "");
                                            }
                                            if (!TextUtils.isEmpty(strB)) {
                                                n = strB;
                                                n.g0(strB);
                                                obj = f;
                                                synchronized (obj) {
                                                    obj.notifyAll();
                                                }
                                            }
                                            System.currentTimeMillis();
                                            l();
                                            if (n.h0(contextK)) {
                                                n(contextK);
                                            }
                                            return new Proxy(Proxy.Type.SOCKS, new InetSocketAddress("127.0.0.1", iOptInt));
                                        }
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    th.getMessage();
                                    i2++;
                                    j4 = j2;
                                    r14 = 0;
                                }
                                i2++;
                                j4 = j2;
                                r14 = 0;
                            }
                            j2 = j4;
                            if (!"client".equals(strW)) {
                                n.S(ua.c.c);
                                if (n.m != null) {
                                    str3 = n.m;
                                } else {
                                    str3 = "";
                                }
                                str4 = str3;
                                i3 = 0;
                                while (true) {
                                    if (i3 < 2) {
                                        if (i3 > 0) {
                                            try {
                                                Thread.sleep(450L);
                                            } catch (InterruptedException unused4) {
                                                Thread.currentThread().interrupt();
                                            }
                                        }
                                        strC3 = c();
                                        if (i3 == 1) {
                                            if (TextUtils.isEmpty(strC3)) {
                                                strC3 = "__fb";
                                            } else {
                                                strC3 = strC3 + ",__fb";
                                            }
                                        }
                                        if (!TextUtils.isEmpty(str4)) {
                                            strC3 = strC3 + "|ep:" + str4;
                                        }
                                        System.currentTimeMillis();
                                        try {
                                            jSONObject2 = new JSONObject(e1.a(packageName, strE, strC3));
                                            try {
                                                if (jSONObject2.optBoolean("o", false)) {
                                                    iOptInt4 = jSONObject2.optInt("c", 0);
                                                    String strOptString7 = jSONObject2.optString("e", "unknown");
                                                    strOptString2 = jSONObject2.optString("i", "");
                                                    if (!TextUtils.isEmpty(strOptString2)) {
                                                        h.put(strOptString2, Long.valueOf(System.currentTimeMillis() + j3));
                                                    }
                                                    if (iOptInt4 != 503) {
                                                    }
                                                    q();
                                                } else {
                                                    if ("ext".equals(jSONObject2.optString("m", ""))) {
                                                        k = -1;
                                                        l = "EXT";
                                                        m = "";
                                                        t = System.currentTimeMillis() + 300000;
                                                        n.c(jSONObject2);
                                                        strB3 = n.B();
                                                        if (TextUtils.isEmpty(strB3)) {
                                                            strB3 = jSONObject2.optString("k", "");
                                                        }
                                                        if (!TextUtils.isEmpty(strB3)) {
                                                            n = strB3;
                                                            n.g0(strB3);
                                                            obj3 = f;
                                                            synchronized (obj3) {
                                                                obj3.notifyAll();
                                                            }
                                                        }
                                                        return Proxy.NO_PROXY;
                                                    }
                                                    iOptInt3 = jSONObject2.optInt("p", -1);
                                                    if (iOptInt3 > 0) {
                                                        t = j2;
                                                        k = iOptInt3;
                                                        l = jSONObject2.optString("r", "");
                                                        m = jSONObject2.optString("i", "");
                                                        n.c(jSONObject2);
                                                        strB2 = n.B();
                                                        if (TextUtils.isEmpty(strB2)) {
                                                            strB2 = jSONObject2.optString("k", "");
                                                        }
                                                        if (!TextUtils.isEmpty(strB2)) {
                                                            n = strB2;
                                                            n.g0(strB2);
                                                            obj2 = f;
                                                            synchronized (obj2) {
                                                                obj2.notifyAll();
                                                            }
                                                        }
                                                        System.currentTimeMillis();
                                                        l();
                                                        return new Proxy(Proxy.Type.SOCKS, new InetSocketAddress("127.0.0.1", iOptInt3));
                                                    }
                                                    th2 = th6;
                                                    th2.getMessage();
                                                }
                                            } catch (Throwable th9) {
                                                th2 = th9;
                                                th2.getMessage();
                                            }
                                        } catch (Throwable th10) {
                                            th2 = th10;
                                        }
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    j2 = 0;
                    n.S(ua.c.c);
                    if (n.m != null) {
                        str3 = n.m;
                    } else {
                        str3 = "";
                    }
                    str4 = str3;
                    i3 = 0;
                    while (true) {
                        if (i3 < 2) {
                            if (i3 > 0) {
                                try {
                                    Thread.sleep(450L);
                                } catch (InterruptedException unused5) {
                                    Thread.currentThread().interrupt();
                                }
                            }
                            strC3 = c();
                            if (i3 == 1) {
                                if (TextUtils.isEmpty(strC3)) {
                                    strC3 = "__fb";
                                } else {
                                    strC3 = strC3 + ",__fb";
                                }
                            }
                            if (!TextUtils.isEmpty(str4)) {
                                strC3 = strC3 + "|ep:" + str4;
                            }
                            System.currentTimeMillis();
                            try {
                                jSONObject2 = new JSONObject(e1.a(packageName, strE, strC3));
                                try {
                                    if (jSONObject2.optBoolean("o", false)) {
                                        iOptInt4 = jSONObject2.optInt("c", 0);
                                        String strOptString8 = jSONObject2.optString("e", "unknown");
                                        strOptString2 = jSONObject2.optString("i", "");
                                        if (!TextUtils.isEmpty(strOptString2)) {
                                            h.put(strOptString2, Long.valueOf(System.currentTimeMillis() + j3));
                                        }
                                        if (iOptInt4 != 503) {
                                        }
                                        q();
                                    } else {
                                        if ("ext".equals(jSONObject2.optString("m", ""))) {
                                            k = -1;
                                            l = "EXT";
                                            m = "";
                                            t = System.currentTimeMillis() + 300000;
                                            n.c(jSONObject2);
                                            strB3 = n.B();
                                            if (TextUtils.isEmpty(strB3)) {
                                                strB3 = jSONObject2.optString("k", "");
                                            }
                                            if (!TextUtils.isEmpty(strB3)) {
                                                n = strB3;
                                                n.g0(strB3);
                                                obj3 = f;
                                                synchronized (obj3) {
                                                    obj3.notifyAll();
                                                }
                                            }
                                            return Proxy.NO_PROXY;
                                        }
                                        iOptInt3 = jSONObject2.optInt("p", -1);
                                        if (iOptInt3 > 0) {
                                            t = j2;
                                            k = iOptInt3;
                                            l = jSONObject2.optString("r", "");
                                            m = jSONObject2.optString("i", "");
                                            n.c(jSONObject2);
                                            strB2 = n.B();
                                            if (TextUtils.isEmpty(strB2)) {
                                                strB2 = jSONObject2.optString("k", "");
                                            }
                                            if (!TextUtils.isEmpty(strB2)) {
                                                n = strB2;
                                                n.g0(strB2);
                                                obj2 = f;
                                                synchronized (obj2) {
                                                    obj2.notifyAll();
                                                }
                                            }
                                            System.currentTimeMillis();
                                            l();
                                            return new Proxy(Proxy.Type.SOCKS, new InetSocketAddress("127.0.0.1", iOptInt3));
                                        }
                                        th2 = th9;
                                        th2.getMessage();
                                    }
                                } catch (Throwable th11) {
                                    th2 = th11;
                                    th2.getMessage();
                                }
                            } catch (Throwable th12) {
                                th2 = th12;
                            }
                            i3++;
                        }
                    }
                }
                return proxy;
            } catch (Throwable th13) {
                throw th13;
            }
        }
    }

    public static String b(long j2) {
        if (!TextUtils.isEmpty(n)) {
            return n;
        }
        long jMax = Math.max(0L, j2) + System.currentTimeMillis();
        synchronized (f) {
            while (TextUtils.isEmpty(n) && !o) {
                long jCurrentTimeMillis = jMax - System.currentTimeMillis();
                if (jCurrentTimeMillis <= 0) {
                    break;
                }
                try {
                    f.wait(jCurrentTimeMillis);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return n;
                }
            }
        }
        return n;
    }

    public static String c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : h.entrySet()) {
            if (entry.getValue() != null && ((Long) entry.getValue()).longValue() > jCurrentTimeMillis) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append((String) entry.getKey());
            }
        }
        return sb.toString();
    }

    public static void d() {
        synchronized (d) {
            try {
                t = 0L;
                if ("EXT".equals(l)) {
                    l = "";
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String e(Context context) {
        if (!TextUtils.isEmpty(j)) {
            return j;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            Signature[] apkContentsSigners = null;
            if (Build.VERSION.SDK_INT >= 28) {
                PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 134217728);
                SigningInfo signingInfo = packageInfo != null ? packageInfo.signingInfo : null;
                if (signingInfo != null) {
                    apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
                }
            } else {
                PackageInfo packageInfo2 = packageManager.getPackageInfo(packageName, 64);
                if (packageInfo2 != null) {
                    apkContentsSigners = packageInfo2.signatures;
                }
            }
            if (apkContentsSigners == null || apkContentsSigners.length <= 0) {
                return "";
            }
            if (apkContentsSigners[0] == null) {
                return "";
            }
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(apkContentsSigners[0].toByteArray());
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b8 : bArrDigest) {
                int i2 = b8 & 255;
                if (i2 < 16) {
                    sb.append('0');
                }
                sb.append(Integer.toHexString(i2));
            }
            j = sb.toString().toLowerCase();
            return j;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String f(Context context) {
        NetworkCapabilities networkCapabilities;
        if (g(context)) {
            return "VPN";
        }
        Context applicationContext = context != null ? context.getApplicationContext() : k();
        if (applicationContext == null) {
            return "OTHER";
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) applicationContext.getSystemService("connectivity");
            if (connectivityManager != null) {
                if (Build.VERSION.SDK_INT >= 23) {
                    Network activeNetwork = connectivityManager.getActiveNetwork();
                    if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
                        if (networkCapabilities.hasTransport(1)) {
                            return "WIFI";
                        }
                        if (networkCapabilities.hasTransport(0)) {
                            return "CELL";
                        }
                        if (networkCapabilities.hasTransport(3)) {
                            return "ETH";
                        }
                    }
                } else {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                        int type = activeNetworkInfo.getType();
                        if (type == 1) {
                            return "WIFI";
                        }
                        if (type == 0) {
                            return "CELL";
                        }
                        if (type == 9) {
                            return "ETH";
                        }
                    }
                }
            }
            return "OTHER";
        } catch (Throwable unused) {
            return "OTHER";
        }
    }

    public static boolean g(Context context) {
        String name;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        Context applicationContext = context != null ? context.getApplicationContext() : k();
        if (applicationContext != null && Build.VERSION.SDK_INT >= 23) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) applicationContext.getSystemService("connectivity");
                if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasTransport(4)) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
                return false;
            }
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (networkInterfaceNextElement != null && networkInterfaceNextElement.isUp() && (name = networkInterfaceNextElement.getName()) != null) {
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.startsWith("tun") || lowerCase.startsWith("tap") || lowerCase.startsWith("wg") || lowerCase.startsWith("ppp") || lowerCase.startsWith("ipsec") || lowerCase.startsWith("pptp") || lowerCase.startsWith("l2tp")) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable unused2) {
            return false;
        }
    }

    public static void h(Context context) {
        String str;
        if (context != null) {
            i = context.getApplicationContext();
        }
        if (!o && TextUtils.isEmpty(n)) {
            synchronized (e) {
                try {
                    if (o) {
                        return;
                    }
                    if (TextUtils.isEmpty(n)) {
                        Context contextK = k();
                        if (contextK != null && b.l()) {
                            String packageName = contextK.getPackageName();
                            String strE = e(contextK);
                            boolean z = n.a;
                            n.S(ua.c.c);
                            String str2 = n.k != null ? n.k : "";
                            if (TextUtils.isEmpty(str2)) {
                                str = "__local";
                            } else {
                                str = "__local|ks:" + str2;
                            }
                            try {
                                JSONObject jSONObject = new JSONObject(e1.a(packageName, strE, str));
                                if (!jSONObject.optBoolean("o", false)) {
                                    int iOptInt = jSONObject.optInt("c", 0);
                                    String strOptString = jSONObject.optString("e", "unknown");
                                    if (iOptInt == 403 || "invalid_signer".equals(strOptString) || "runtime_instrumented".equals(strOptString)) {
                                        q();
                                    }
                                    return;
                                }
                                n.c(jSONObject);
                                String strB = n.B();
                                if (TextUtils.isEmpty(strB)) {
                                    strB = jSONObject.optString("k", "");
                                }
                                if (!TextUtils.isEmpty(strB)) {
                                    n = strB;
                                    n.g0(strB);
                                    Object obj = f;
                                    synchronized (obj) {
                                        obj.notifyAll();
                                    }
                                }
                            } catch (Throwable th) {
                                th.getMessage();
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static void i(Context context) {
        if (context != null) {
            i = context.getApplicationContext();
        }
        a.execute(new k0(1));
    }

    public static void j() {
        synchronized (d) {
            try {
                if (!TextUtils.isEmpty(m)) {
                    h.put(m, Long.valueOf(System.currentTimeMillis() + 180000));
                }
                n.i(k());
                m();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Context k() {
        if (i != null) {
            return i;
        }
        try {
            Context context = ua.c.c;
            if (context == null) {
                return null;
            }
            i = context.getApplicationContext();
            return i;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void l() {
        ScheduledFuture scheduledFuture = u;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        u = f221c.schedule(new k0(4), 35000L, TimeUnit.MILLISECONDS);
    }

    public static void m() {
        ScheduledFuture scheduledFuture = u;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            u = null;
        }
        k = -1;
        l = "";
        m = "";
        if (b.l()) {
            try {
                b.b();
            } catch (Throwable unused) {
            }
        }
    }

    public static void n(Context context) {
        i = context.getApplicationContext();
        synchronized (g) {
            if (!p && !o) {
                p = true;
                f220b.execute(new k0(2));
            }
        }
    }

    public static void o(Context context) {
        i = context.getApplicationContext();
        if (o) {
            return;
        }
        Object obj = g;
        synchronized (obj) {
            if (!p) {
                p = true;
                try {
                    p();
                    synchronized (obj) {
                        p = false;
                        obj.notifyAll();
                    }
                    return;
                } catch (Throwable th) {
                    synchronized (g) {
                        p = false;
                        g.notifyAll();
                        throw th;
                    }
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis() + 8000;
            while (p) {
                long jCurrentTimeMillis2 = jCurrentTimeMillis - System.currentTimeMillis();
                if (jCurrentTimeMillis2 <= 0) {
                    break;
                }
                try {
                    g.wait(jCurrentTimeMillis2);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            if (!p && f222q) {
                boolean z = o;
            }
        }
    }

    public static boolean p() {
        Context contextK;
        String str;
        f222q = false;
        r = false;
        if (!o && (contextK = k()) != null && b.l()) {
            String strA = n.A();
            String strX = n.x();
            String packageName = contextK.getPackageName();
            String strE = e(contextK);
            n.S(ua.c.c);
            String str2 = n.m != null ? n.m : "";
            if (TextUtils.isEmpty(str2)) {
                str = "__cfg";
            } else {
                str = "__cfg|ep:" + str2;
            }
            System.currentTimeMillis();
            try {
                JSONObject jSONObject = new JSONObject(e1.a(packageName, strE, str));
                if (!jSONObject.optBoolean("o", false)) {
                    int iOptInt = jSONObject.optInt("c", 0);
                    String strOptString = jSONObject.optString("e", "unknown");
                    if (iOptInt != 503) {
                        if (iOptInt != 403) {
                            if (!"service_disabled".equals(strOptString)) {
                                if (!"bad_signature".equals(strOptString)) {
                                    if (!"invalid_signer".equals(strOptString)) {
                                        if (!"invalid_dex".equals(strOptString)) {
                                            if (!"invalid_manifest".equals(strOptString)) {
                                                if (!"invalid_lib".equals(strOptString)) {
                                                    if ("attestation_required".equals(strOptString)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    q();
                    return false;
                }
                n.c(jSONObject);
                String strB = n.B();
                if (TextUtils.isEmpty(strB)) {
                    strB = jSONObject.optString("k", "");
                }
                if (!TextUtils.isEmpty(strB)) {
                    n = strB;
                    n.g0(strB);
                    Object obj = f;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
                String strA2 = n.A();
                String strX2 = n.x();
                boolean z = !strA.equals(strA2);
                if (!strX.equals(strX2)) {
                    n.i(contextK);
                }
                r = z;
                f222q = !o;
                System.currentTimeMillis();
                return f222q;
            } catch (Throwable th) {
                th.getMessage();
                f222q = false;
                r = false;
            }
        }
        return false;
    }

    public static void q() {
        o = true;
        n = "";
        t = 0L;
        n.e = "";
        hb.b.a = "";
        n.f(k());
        Object obj = f;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    public static c1 r(Context context) throws Throwable {
        Throwable th;
        boolean zP;
        if (context != null) {
            i = context.getApplicationContext();
        }
        if (o) {
            return new c1(false);
        }
        Object obj = g;
        synchronized (obj) {
            if (p) {
                long jCurrentTimeMillis = System.currentTimeMillis() + 8000;
                while (p) {
                    long jCurrentTimeMillis2 = jCurrentTimeMillis - System.currentTimeMillis();
                    if (jCurrentTimeMillis2 <= 0) {
                        break;
                    }
                    try {
                        g.wait(jCurrentTimeMillis2);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return new c1(false);
                    }
                }
                if (!p && !o) {
                    return new c1(r);
                }
                return new c1(false);
            }
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            boolean z = n.a;
            n.S(ua.c.c);
            long j2 = n.P;
            if (s > 0 && jCurrentTimeMillis3 - s < j2) {
                return new c1(false);
            }
            s = jCurrentTimeMillis3;
            boolean z2 = true;
            p = true;
            try {
                zP = p();
                try {
                    if (zP) {
                        boolean z4 = o;
                    }
                    c1 c1Var = new c1(zP && !o && r);
                    synchronized (obj) {
                        try {
                            if (!zP || o) {
                                z2 = false;
                            }
                            f222q = z2;
                            p = false;
                            obj.notifyAll();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return c1Var;
                } catch (Throwable th3) {
                    th = th3;
                    Object obj2 = g;
                    synchronized (obj2) {
                        try {
                            if (!zP || o) {
                                z2 = false;
                            }
                            f222q = z2;
                            p = false;
                            obj2.notifyAll();
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                zP = false;
            }
        }
    }
}
