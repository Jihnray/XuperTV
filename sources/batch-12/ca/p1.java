package ca;

import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import core.request.result.AssetData;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p1 {
    public static final p1 a;
    private static final String b;
    private static final SimpleDateFormat c;
    private static final SimpleDateFormat d;
    private static String e;
    private static long f;

    public interface a {
        public static final C0001a a = C0001a.a;

        /* JADX INFO: renamed from: ca.p1$a$a, reason: collision with other inner class name */
        public static final class C0001a {
            static final /* synthetic */ C0001a a = new C0001a();
            private static final String b = "CH_PAUSE_AD";
            private static final String c = "CH_PAUSE_AD_SHOWTIME";

            private C0001a() {
            }

            public final String a() {
                return b;
            }

            public final String b() {
                return c;
            }
        }
    }

    public interface b {
        public static final a a = a.a;

        public static final class a {
            static final /* synthetic */ a a = new a();
            private static final String b = "CH_PLAY_LIVE";
            private static final String c = "CH_FAV_LIVE";
            private static final String d = "RESERVATION";

            private a() {
            }

            public final String a() {
                return c;
            }

            public final String b() {
                return d;
            }
        }
    }

    public interface c {
        public static final a a = a.a;

        public static final class a {
            static final /* synthetic */ a a = new a();
            private static final String b = "CH_PLAY_VOD";
            private static final String c = "CH_FAV_VOD";
            private static final String d = "CH_SUBSCRIBE_VOD";
            private static final String e = "CH_PLAY_RANK";
            private static final String f = "CH_PLAY_FREE";
            private static final String g = "CH_PLAY_TOPIC";
            private static final String h = "CH_PLAY_RECOMMEND";
            private static final String i = "CH_PLAY";

            private a() {
            }

            public final String a() {
                return c;
            }

            public final String b() {
                return i;
            }

            public final String c() {
                return f;
            }

            public final String d() {
                return h;
            }

            public final String e() {
                return g;
            }

            public final String f() {
                return b;
            }

            public final String g() {
                return d;
            }
        }
    }

    public interface d {
        public static final a a = a.a;

        public static final class a {
            static final /* synthetic */ a a = new a();
            private static final String b = "startTime";
            private static final String c = "sn";
            private static final String d = "channelID";
            private static final String e = "channelName";
            private static final String f = "channelNameEpisode";
            private static final String g = "topicChannelName";
            private static final String h = "adShowTime";
            private static final String i = "RESERVATION_time";
            private static final String j = "serveIP";
            private static final String k = "userId";
            private static final String l = "apkVersion";
            private static final String m = "deviceModel";
            private static final String n = "sysVersion";
            private static final String o = "msg";
            private static final String p = "player";
            private static final String q = "mediaCodec";
            private static final String r = "subscribe_status";
            private static final String s = "thumbnailShow";
            private static final String t = "thumbnailName";
            private static final String u = "searchType";
            private static final String v = "patch_result";
            private static final String w = "patch_cost_time";
            private static final String x = "patch_exception";
            private static final String y = "patch_old_version";
            private static final String z = "download_exception";

            private a() {
            }

            public final String a() {
                return h;
            }

            public final String b() {
                return l;
            }

            public final String c() {
                return d;
            }

            public final String d() {
                return e;
            }

            public final String e() {
                return m;
            }

            public final String f() {
                return q;
            }

            public final String g() {
                return p;
            }

            public final String h() {
                return i;
            }

            public final String i() {
                return u;
            }

            public final String j() {
                return c;
            }

            public final String k() {
                return b;
            }

            public final String l() {
                return r;
            }

            public final String m() {
                return n;
            }

            public final String n() {
                return k;
            }
        }
    }

    private p1() {
    }

    static {
        p1 p1Var = new p1();
        a = p1Var;
        b = p1Var.getClass().getSimpleName();
        c = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        d = new SimpleDateFormat("yyyy-MM-dd");
        e = "";
    }

    public final void A() {
        Bundle bundle = new Bundle();
        d.a aVar = d.a;
        bundle.putString(aVar.k(), d.format(new Date()));
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        bundle.putString(strJ, e0Var.v());
        bundle.putString(aVar.n(), e0Var.o());
        String strB = aVar.b();
        ua.c.a aVar2 = ua.c.b;
        bundle.putInt(strB, m2.c.l(aVar2.a()));
        bundle.putString(aVar.e(), Build.MODEL);
        bundle.putString(aVar.m(), Build.VERSION.RELEASE);
        FirebaseAnalytics.getInstance(aVar2.a()).a("EVENT_CLICK_FILTER", bundle);
    }

    public final void B() {
        Bundle bundle = new Bundle();
        d.a aVar = d.a;
        bundle.putString(aVar.k(), d.format(new Date()));
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        bundle.putString(strJ, e0Var.v());
        bundle.putString(aVar.n(), e0Var.o());
        String strB = aVar.b();
        ua.c.a aVar2 = ua.c.b;
        bundle.putInt(strB, m2.c.l(aVar2.a()));
        bundle.putString(aVar.e(), Build.MODEL);
        bundle.putString(aVar.m(), Build.VERSION.RELEASE);
        FirebaseAnalytics.getInstance(aVar2.a()).a("EVENT_CLICK_HOME_SEARCH", bundle);
    }

    public final void C(Exception exc) {
        kotlin.jvm.internal.k.f(exc, "exception");
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strK = aVar.k();
        String str = c.format(new Date());
        kotlin.jvm.internal.k.e(str, "sDateFormat.format(Date())");
        map.put(strK, str);
        map.put(aVar.j(), eb.e0.a.v());
        map.put(aVar.b(), String.valueOf(m2.c.l(ua.c.b.a())));
        String strE = aVar.e();
        String str2 = Build.MODEL;
        kotlin.jvm.internal.k.e(str2, "MODEL");
        map.put(strE, str2);
        Throwable cause = exc.getCause();
        Exception cause2 = exc;
        if (cause != null) {
            cause2 = exc.getCause();
        }
        String stackTraceString = Log.getStackTraceString(cause2);
        kotlin.jvm.internal.k.e(stackTraceString, "if (exception.cause != n…ackTraceString(exception)");
        if (stackTraceString.length() > 50) {
            stackTraceString = stackTraceString.substring(0, 50);
            kotlin.jvm.internal.k.e(stackTraceString, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        map.put("extra", stackTraceString);
    }

    public final void D() {
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strK = aVar.k();
        String str = c.format(new Date());
        kotlin.jvm.internal.k.e(str, "sDateFormat.format(Date())");
        map.put(strK, str);
        map.put(aVar.b(), String.valueOf(m2.c.l(ua.c.b.a())));
        String str2 = Build.FINGERPRINT;
        if (str2 == null) {
            str2 = "unknown";
        }
        map.put("finger_print", str2);
        String strE = aVar.e();
        String str3 = Build.MODEL;
        kotlin.jvm.internal.k.e(str3, "MODEL");
        map.put(strE, str3);
        String strE2 = eb.f0.e();
        kotlin.jvm.internal.k.e(strE2, "getSerial()");
        map.put("B29", strE2);
    }

    public final void E(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "setting");
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder();
        eb.e0 e0Var = eb.e0.a;
        sb.append(e0Var.o());
        sb.append('_');
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        map.put("type", sb.toString());
        d.a aVar = d.a;
        String strB = aVar.b();
        ua.c.a aVar2 = ua.c.b;
        map.put(strB, String.valueOf(m2.c.l(aVar2.a())));
        map.put(aVar.n(), e0Var.o());
        map.put(aVar.j(), e0Var.v());
        Bundle bundle = new Bundle();
        bundle.putString("type", e0Var.o() + '_' + str + '_' + str2);
        bundle.putString(aVar.b(), String.valueOf(m2.c.l(aVar2.a())));
        bundle.putString(aVar.n(), e0Var.o());
        bundle.putString(aVar.j(), e0Var.v());
        FirebaseAnalytics.getInstance(aVar2.a()).a("EVENT_CLICK_QUALITY_SETTING", bundle);
    }

    public final void F(String str, int i) {
        kotlin.jvm.internal.k.f(str, "keyword");
        Bundle bundle = new Bundle();
        d.a aVar = d.a;
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        bundle.putString(strJ, e0Var.v());
        bundle.putString(aVar.n(), e0Var.o());
        bundle.putString(aVar.k(), d.format(new Date()));
        String strB = aVar.b();
        ua.c.a aVar2 = ua.c.b;
        bundle.putInt(strB, m2.c.l(aVar2.a()));
        bundle.putString("search_keyword", str);
        bundle.putInt("search_entrance", i);
        FirebaseAnalytics.getInstance(aVar2.a()).a("EVENT_SEARCH_NO_RESULT", bundle);
    }

    public final void G(boolean z) {
        Bundle bundle = new Bundle();
        d.a aVar = d.a;
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        bundle.putString(strJ, e0Var.v());
        bundle.putString(aVar.n(), e0Var.o());
        String strB = aVar.b();
        ua.c.a aVar2 = ua.c.b;
        bundle.putString(strB, String.valueOf(m2.c.l(aVar2.a())));
        bundle.putString(aVar.e(), Build.MODEL);
        bundle.putString(aVar.m(), Build.VERSION.RELEASE);
        bundle.putString(aVar.l(), z ? "subscribe" : "unsubscibe");
        FirebaseAnalytics.getInstance(aVar2.a()).a("EVENT_MATCH_SUBSCRIBE", bundle);
    }

    public final void H(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "programId");
        kotlin.jvm.internal.k.f(str2, "errorMessage");
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strK = aVar.k();
        SimpleDateFormat simpleDateFormat = c;
        String str3 = simpleDateFormat.format(new Date());
        kotlin.jvm.internal.k.e(str3, "sDateFormat.format(Date())");
        map.put(strK, str3);
        String strE = aVar.e();
        String str4 = Build.MODEL;
        kotlin.jvm.internal.k.e(str4, "MODEL");
        map.put(strE, str4);
        String strB = aVar.b();
        ua.c.a aVar2 = ua.c.b;
        map.put(strB, String.valueOf(m2.c.l(aVar2.a())));
        String strM = aVar.m();
        String str5 = Build.VERSION.RELEASE;
        kotlin.jvm.internal.k.e(str5, "RELEASE");
        map.put(strM, str5);
        String strN = aVar.n();
        eb.e0 e0Var = eb.e0.a;
        map.put(strN, e0Var.o());
        map.put("programId", str);
        map.put("subtitle_download_error", str + '_' + e0Var.o() + '_' + str2 + '_' + simpleDateFormat.format(new Date()));
        Bundle bundle = new Bundle();
        bundle.putString(aVar.k(), simpleDateFormat.format(new Date()));
        bundle.putString(aVar.e(), str4);
        bundle.putString(aVar.b(), String.valueOf(m2.c.l(aVar2.a())));
        bundle.putString(aVar.m(), str5);
        bundle.putString(aVar.n(), e0Var.o());
        bundle.putString("programId", str);
        bundle.putString("subtitle_download_error", str + '_' + e0Var.o() + '_' + str2 + '_' + simpleDateFormat.format(new Date()));
        FirebaseAnalytics.getInstance(aVar2.a()).a("EVENT_SUBTITLE_DOWNLOAD_FAILD", bundle);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void I(String str) {
        kotlin.jvm.internal.k.f(str, "type");
        Bundle bundle = new Bundle();
        d.a aVar = d.a;
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        bundle.putString(strJ, e0Var.v());
        bundle.putString(aVar.n(), e0Var.o());
        String strB = aVar.b();
        ua.c.a aVar2 = ua.c.b;
        bundle.putString(strB, String.valueOf(m2.c.l(aVar2.a())));
        bundle.putString(aVar.e(), Build.MODEL);
        bundle.putString(aVar.m(), Build.VERSION.RELEASE);
        String strI = aVar.i();
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    str = "Movies";
                }
                break;
            case 50:
                if (str.equals("2")) {
                    str = "Series";
                }
                break;
            case 51:
                if (str.equals("3")) {
                    str = "Cast";
                }
                break;
        }
        bundle.putString(strI, str);
        FirebaseAnalytics.getInstance(aVar2.a()).a("EVENT_MATCH_SEARCH_TYPE", bundle);
    }

    public final void J(String str) {
        kotlin.jvm.internal.k.f(str, "sn");
        FirebaseAnalytics.getInstance(ua.c.b.a()).b(str);
    }

    public final void K(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        e = str;
    }

    public final void a(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "eventKey");
        kotlin.jvm.internal.k.f(str2, "name");
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strK = aVar.k();
        String str3 = c.format(new Date());
        kotlin.jvm.internal.k.e(str3, "sDateFormat.format(Date())");
        map.put(strK, str3);
        map.put(aVar.j(), eb.e0.a.v());
        map.put(aVar.d(), str2);
        if (!kotlin.jvm.internal.k.a(str, a.a.b())) {
            f = System.currentTimeMillis();
        } else {
            map.put(aVar.a(), String.valueOf((System.currentTimeMillis() - f) / ((long) 1000)));
        }
    }

    public final void b(String str, String str2, String str3, String str4, String str5) {
        kotlin.jvm.internal.k.f(str, "userId");
        kotlin.jvm.internal.k.f(str2, "apkVersion");
        kotlin.jvm.internal.k.f(str3, "deviceModel");
        kotlin.jvm.internal.k.f(str4, "sysVersion");
        kotlin.jvm.internal.k.f(str5, "eventId");
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strK = aVar.k();
        String str6 = c.format(new Date());
        kotlin.jvm.internal.k.e(str6, "sDateFormat.format(Date())");
        map.put(strK, str6);
        map.put(aVar.n(), str);
        map.put(aVar.b(), str2);
        map.put(aVar.e(), str3);
        map.put(aVar.m(), str4);
    }

    public final void c(String str, AssetData assetData) {
        kotlin.jvm.internal.k.f(str, "eventKey");
        kotlin.jvm.internal.k.f(assetData, "assetData");
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strK = aVar.k();
        String str2 = c.format(new Date());
        kotlin.jvm.internal.k.e(str2, "sDateFormat.format(Date())");
        map.put(strK, str2);
        map.put(aVar.j(), eb.e0.a.v());
        map.put(aVar.c(), assetData.getContentId());
        String strD = aVar.d();
        String name = assetData.getName();
        if (name == null) {
            name = "";
        }
        map.put(strD, name);
    }

    public final void d(String str, String str2, String str3, long j) {
        kotlin.jvm.internal.k.f(str, "eventKey");
        kotlin.jvm.internal.k.f(str2, "channelCode");
        kotlin.jvm.internal.k.f(str3, "name");
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strK = aVar.k();
        String str4 = c.format(new Date());
        kotlin.jvm.internal.k.e(str4, "sDateFormat.format(Date())");
        map.put(strK, str4);
        map.put(aVar.j(), eb.e0.a.v());
        map.put(aVar.c(), str2);
        map.put(aVar.d(), str3);
    }

    public final void e(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "eventKey");
        kotlin.jvm.internal.k.f(str2, "name");
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strH = aVar.h();
        String str3 = c.format(new Date());
        kotlin.jvm.internal.k.e(str3, "sDateFormat.format(Date())");
        map.put(strH, str3);
        map.put(aVar.j(), eb.e0.a.v());
        map.put(aVar.d(), str2);
    }

    public final void f(String str) {
        kotlin.jvm.internal.k.f(str, "player");
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strK = aVar.k();
        String str2 = c.format(new Date());
        kotlin.jvm.internal.k.e(str2, "sDateFormat.format(Date())");
        map.put(strK, str2);
        map.put(aVar.n(), eb.e0.a.o());
        map.put(aVar.b(), String.valueOf(m2.c.l(ua.c.b.a())));
        String strE = aVar.e();
        String str3 = Build.MODEL;
        kotlin.jvm.internal.k.e(str3, "MODEL");
        map.put(strE, str3);
        String strM = aVar.m();
        String str4 = Build.VERSION.RELEASE;
        kotlin.jvm.internal.k.e(str4, "RELEASE");
        map.put(strM, str4);
        map.put(aVar.g(), str);
    }

    public final void g(String str, AssetData assetData) {
        kotlin.jvm.internal.k.f(str, "eventKey");
        kotlin.jvm.internal.k.f(assetData, "assetData");
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strK = aVar.k();
        String str2 = c.format(new Date());
        kotlin.jvm.internal.k.e(str2, "sDateFormat.format(Date())");
        map.put(strK, str2);
        map.put(aVar.j(), eb.e0.a.v());
        map.put(aVar.c(), assetData.getContentId());
        String strD = aVar.d();
        String name = assetData.getName();
        if (name == null) {
            name = "";
        }
        map.put(strD, name);
    }

    public final void h(List<List<String>> list) {
        kotlin.jvm.internal.k.f(list, "codecInfo");
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strK = aVar.k();
        String str = c.format(new Date());
        kotlin.jvm.internal.k.e(str, "sDateFormat.format(Date())");
        map.put(strK, str);
        map.put(aVar.n(), eb.e0.a.o());
        map.put(aVar.b(), String.valueOf(m2.c.l(ua.c.b.a())));
        String strE = aVar.e();
        String str2 = Build.MODEL;
        kotlin.jvm.internal.k.e(str2, "MODEL");
        map.put(strE, str2);
        String strM = aVar.m();
        String str3 = Build.VERSION.RELEASE;
        kotlin.jvm.internal.k.e(str3, "RELEASE");
        map.put(strM, str3);
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        int i = 0;
        while (true) {
            map.put(d.a.f() + i, list.get(i).toString());
            if (i == size) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void i() {
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strK = aVar.k();
        String str = c.format(new Date());
        kotlin.jvm.internal.k.e(str, "sDateFormat.format(Date())");
        map.put(strK, str);
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        map.put(strJ, e0Var.v());
        map.put(aVar.n(), e0Var.o());
        map.put(aVar.b(), String.valueOf(m2.c.l(ua.c.b.a())));
        String strE = aVar.e();
        String str2 = Build.MODEL;
        kotlin.jvm.internal.k.e(str2, "MODEL");
        map.put(strE, str2);
        String strM = aVar.m();
        String str3 = Build.VERSION.RELEASE;
        kotlin.jvm.internal.k.e(str3, "RELEASE");
        map.put(strM, str3);
    }

    public final void j(int i) {
        Bundle bundle = new Bundle();
        d.a aVar = d.a;
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        bundle.putString(strJ, e0Var.v());
        bundle.putString(aVar.n(), e0Var.o());
        bundle.putString(aVar.k(), d.format(new Date()));
        String strB = aVar.b();
        ua.c.a aVar2 = ua.c.b;
        bundle.putInt(strB, m2.c.l(aVar2.a()));
        bundle.putInt("filter_type", i);
        FirebaseAnalytics.getInstance(aVar2.a()).a("EVENT_CLICK_FILTER_CONDITION", bundle);
    }

    public final void k(int i) {
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strK = aVar.k();
        String str = c.format(new Date());
        kotlin.jvm.internal.k.e(str, "sDateFormat.format(Date())");
        map.put(strK, str);
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        map.put(strJ, e0Var.v());
        map.put(aVar.n(), e0Var.o());
        map.put(aVar.b(), String.valueOf(m2.c.l(ua.c.b.a())));
        String strE = aVar.e();
        String str2 = Build.MODEL;
        kotlin.jvm.internal.k.e(str2, "MODEL");
        map.put(strE, str2);
        String strM = aVar.m();
        String str3 = Build.VERSION.RELEASE;
        kotlin.jvm.internal.k.e(str3, "RELEASE");
        map.put(strM, str3);
        map.put("filter_type", String.valueOf(i));
    }

    public final void l(boolean z) {
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strK = aVar.k();
        String str = c.format(new Date());
        kotlin.jvm.internal.k.e(str, "sDateFormat.format(Date())");
        map.put(strK, str);
        map.put(aVar.b(), String.valueOf(m2.c.l(ua.c.b.a())));
        map.put("force_bind_type", z ? "bindNow" : "later");
        String strE = aVar.e();
        String str2 = Build.MODEL;
        kotlin.jvm.internal.k.e(str2, "MODEL");
        map.put(strE, str2);
    }

    public final void m() {
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strK = aVar.k();
        String str = c.format(new Date());
        kotlin.jvm.internal.k.e(str, "sDateFormat.format(Date())");
        map.put(strK, str);
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        map.put(strJ, e0Var.v());
        map.put(aVar.n(), e0Var.o());
        map.put(aVar.b(), String.valueOf(m2.c.l(ua.c.b.a())));
        String strE = aVar.e();
        String str2 = Build.MODEL;
        kotlin.jvm.internal.k.e(str2, "MODEL");
        map.put(strE, str2);
        String strM = aVar.m();
        String str3 = Build.VERSION.RELEASE;
        kotlin.jvm.internal.k.e(str3, "RELEASE");
        map.put(strM, str3);
    }

    public final void n(int i) {
        Bundle bundle = new Bundle();
        d.a aVar = d.a;
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        bundle.putString(strJ, e0Var.v());
        bundle.putString(aVar.n(), e0Var.o());
        bundle.putString(aVar.k(), d.format(new Date()));
        String strB = aVar.b();
        ua.c.a aVar2 = ua.c.b;
        bundle.putInt(strB, m2.c.l(aVar2.a()));
        bundle.putInt("entrance", i);
        FirebaseAnalytics.getInstance(aVar2.a()).a("EVENT_CLICK_HOME_MENU", bundle);
    }

    public final void o() {
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strK = aVar.k();
        String str = c.format(new Date());
        kotlin.jvm.internal.k.e(str, "sDateFormat.format(Date())");
        map.put(strK, str);
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        map.put(strJ, e0Var.v());
        map.put(aVar.n(), e0Var.o());
        map.put(aVar.b(), String.valueOf(m2.c.l(ua.c.b.a())));
        String strE = aVar.e();
        String str2 = Build.MODEL;
        kotlin.jvm.internal.k.e(str2, "MODEL");
        map.put(strE, str2);
        String strM = aVar.m();
        String str3 = Build.VERSION.RELEASE;
        kotlin.jvm.internal.k.e(str3, "RELEASE");
        map.put(strM, str3);
    }

    public final void p(String str) {
        kotlin.jvm.internal.k.f(str, "type");
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        map.put(strJ, e0Var.v());
        map.put(aVar.n(), e0Var.o());
        String strB = aVar.b();
        ua.c.a aVar2 = ua.c.b;
        map.put(strB, String.valueOf(m2.c.l(aVar2.a())));
        String strE = aVar.e();
        String str2 = Build.MODEL;
        kotlin.jvm.internal.k.e(str2, "MODEL");
        map.put(strE, str2);
        map.put("extra", str);
        Bundle bundle = new Bundle();
        bundle.putString(aVar.j(), e0Var.v());
        bundle.putString(aVar.n(), e0Var.o());
        bundle.putString(aVar.b(), String.valueOf(m2.c.l(aVar2.a())));
        bundle.putString(aVar.e(), str2);
        bundle.putString("extra", str);
        FirebaseAnalytics.getInstance(aVar2.a()).a("EVENT_CLICK_INVITE_FRIEND_AD", bundle);
    }

    public final void q() {
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strK = aVar.k();
        String str = c.format(new Date());
        kotlin.jvm.internal.k.e(str, "sDateFormat.format(Date())");
        map.put(strK, str);
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        map.put(strJ, e0Var.v());
        map.put(aVar.n(), e0Var.o());
        map.put(aVar.b(), String.valueOf(m2.c.l(ua.c.b.a())));
        String strE = aVar.e();
        String str2 = Build.MODEL;
        kotlin.jvm.internal.k.e(str2, "MODEL");
        map.put(strE, str2);
        String strM = aVar.m();
        String str3 = Build.VERSION.RELEASE;
        kotlin.jvm.internal.k.e(str3, "RELEASE");
        map.put(strM, str3);
    }

    public final void r(String str) {
        kotlin.jvm.internal.k.f(str, "channelName");
        Bundle bundle = new Bundle();
        d.a aVar = d.a;
        bundle.putString(aVar.k(), d.format(new Date()));
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        bundle.putString(strJ, e0Var.v());
        bundle.putString(aVar.n(), e0Var.o());
        String strB = aVar.b();
        ua.c.a aVar2 = ua.c.b;
        bundle.putInt(strB, m2.c.l(aVar2.a()));
        bundle.putString(aVar.d(), str);
        FirebaseAnalytics.getInstance(aVar2.a()).a("EVENT_CLICK_PARENT_LOCK", bundle);
    }

    public final void s(String str, String str2, int i) {
        kotlin.jvm.internal.k.f(str, "event");
        kotlin.jvm.internal.k.f(str2, "keyword");
        Bundle bundle = new Bundle();
        d.a aVar = d.a;
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        bundle.putString(strJ, e0Var.v());
        bundle.putString(aVar.n(), e0Var.o());
        bundle.putString(aVar.k(), d.format(new Date()));
        String strB = aVar.b();
        ua.c.a aVar2 = ua.c.b;
        bundle.putInt(strB, m2.c.l(aVar2.a()));
        bundle.putString("search_keyword", str2);
        bundle.putInt("search_entrance", i);
        FirebaseAnalytics.getInstance(aVar2.a()).a(str, bundle);
    }

    public final void t(boolean z, String str) {
        kotlin.jvm.internal.k.f(str, "selectedAudio");
        Bundle bundle = new Bundle();
        d.a aVar = d.a;
        bundle.putString(aVar.k(), d.format(new Date()));
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        bundle.putString(strJ, e0Var.v());
        bundle.putString(aVar.n(), e0Var.o());
        String strB = aVar.b();
        ua.c.a aVar2 = ua.c.b;
        bundle.putInt(strB, m2.c.l(aVar2.a()));
        bundle.putBoolean("state", z);
        bundle.putString("extra", str);
        FirebaseAnalytics.getInstance(aVar2.a()).a("EVENT_CLICK_VOD_SUBTITLE_SWITCH", bundle);
    }

    public final void u() {
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strK = aVar.k();
        String str = c.format(new Date());
        kotlin.jvm.internal.k.e(str, "sDateFormat.format(Date())");
        map.put(strK, str);
        map.put(aVar.j(), eb.e0.a.v());
        map.put(aVar.b(), String.valueOf(m2.c.l(ua.c.b.a())));
    }

    public final void v(String str) {
        kotlin.jvm.internal.k.f(str, "type");
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strK = aVar.k();
        String str2 = c.format(new Date());
        kotlin.jvm.internal.k.e(str2, "sDateFormat.format(Date())");
        map.put(strK, str2);
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        map.put(strJ, e0Var.v());
        map.put(aVar.n(), e0Var.o());
        map.put(aVar.b(), String.valueOf(m2.c.l(ua.c.b.a())));
        String strE = aVar.e();
        String str3 = Build.MODEL;
        kotlin.jvm.internal.k.e(str3, "MODEL");
        map.put(strE, str3);
        String strM = aVar.m();
        String str4 = Build.VERSION.RELEASE;
        kotlin.jvm.internal.k.e(str4, "RELEASE");
        map.put(strM, str4);
        map.put("extra", str);
    }

    public final void w(String str, int i) {
        kotlin.jvm.internal.k.f(str, "keyword");
        Bundle bundle = new Bundle();
        d.a aVar = d.a;
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        bundle.putString(strJ, e0Var.v());
        bundle.putString(aVar.n(), e0Var.o());
        bundle.putString(aVar.k(), d.format(new Date()));
        String strB = aVar.b();
        ua.c.a aVar2 = ua.c.b;
        bundle.putInt(strB, m2.c.l(aVar2.a()));
        bundle.putString("search_keyword", str);
        bundle.putInt("search_entrance", i);
        FirebaseAnalytics.getInstance(aVar2.a()).a("EVENT_ENTER_VOD_DETAIL_ON_SEARCH", bundle);
    }

    public final void x(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        map.put(strJ, e0Var.v());
        map.put(aVar.n(), e0Var.o());
        String strB = aVar.b();
        ua.c.a aVar2 = ua.c.b;
        map.put(strB, String.valueOf(m2.c.l(aVar2.a())));
        String strE = aVar.e();
        String str3 = Build.MODEL;
        kotlin.jvm.internal.k.e(str3, "MODEL");
        map.put(strE, str3);
        map.put("mosaicoSubChannelCode", str);
        map.put("mosaicoChannelCode", str2);
        Bundle bundle = new Bundle();
        bundle.putString(aVar.j(), e0Var.v());
        bundle.putString(aVar.n(), e0Var.o());
        bundle.putString(aVar.b(), String.valueOf(m2.c.l(aVar2.a())));
        bundle.putString(aVar.e(), str3);
        bundle.putString("mosaicoSubChannelCode", str);
        bundle.putString("mosaicoChannelCode", str2);
        FirebaseAnalytics.getInstance(aVar2.a()).a("EVENT_MOSAICO_BACK_CLICK", bundle);
    }

    public final void y(String str) {
        if (str == null) {
            return;
        }
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        map.put(strJ, e0Var.v());
        map.put(aVar.n(), e0Var.o());
        String strB = aVar.b();
        ua.c.a aVar2 = ua.c.b;
        map.put(strB, String.valueOf(m2.c.l(aVar2.a())));
        String strE = aVar.e();
        String str2 = Build.MODEL;
        kotlin.jvm.internal.k.e(str2, "MODEL");
        map.put(strE, str2);
        map.put("channelCode", str);
        Bundle bundle = new Bundle();
        bundle.putString(aVar.j(), e0Var.v());
        bundle.putString(aVar.n(), e0Var.o());
        bundle.putString(aVar.b(), String.valueOf(m2.c.l(aVar2.a())));
        bundle.putString(aVar.e(), str2);
        bundle.putString("channelCode", str);
        FirebaseAnalytics.getInstance(aVar2.a()).a("EVENT_MOSAICO_CHANNEL_CLICK", bundle);
    }

    public final void z(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        HashMap map = new HashMap();
        d.a aVar = d.a;
        String strJ = aVar.j();
        eb.e0 e0Var = eb.e0.a;
        map.put(strJ, e0Var.v());
        map.put(aVar.n(), e0Var.o());
        String strB = aVar.b();
        ua.c.a aVar2 = ua.c.b;
        map.put(strB, String.valueOf(m2.c.l(aVar2.a())));
        String strE = aVar.e();
        String str3 = Build.MODEL;
        kotlin.jvm.internal.k.e(str3, "MODEL");
        map.put(strE, str3);
        map.put("mosaicoSubChannelCode", str);
        map.put("mosaicoChannelCode", str2);
        Bundle bundle = new Bundle();
        bundle.putString(aVar.j(), e0Var.v());
        bundle.putString(aVar.n(), e0Var.o());
        bundle.putString(aVar.b(), String.valueOf(m2.c.l(aVar2.a())));
        bundle.putString(aVar.e(), str3);
        bundle.putString("mosaicoSubChannelCode", str);
        bundle.putString("mosaicoChannelCode", str2);
        FirebaseAnalytics.getInstance(aVar2.a()).a("EVENT_MOSAICO_ITEM_CLICK", bundle);
    }
}
