package w2;

import android.content.Context;
import bc.m0;
import com.dcs.bean.Business;
import com.dcs.bean.DomainInfo;
import com.dcs.bean.LogResult;
import com.dcs.bean.N1Random;
import com.dcs.bean.URLInfo;
import com.dcs.bean.V1Result;
import com.google.gson.Gson;
import com.titan.ranger.bean.Service;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Dns;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    private static String A;
    private static String B;
    private static String C;
    private static String D;
    private static ArrayList<String> E;
    private static ArrayList<String> F;
    private static String G;
    private static Dns H;
    private static String I;
    private static String J;
    private static String K;
    private static String L;
    private static final ConcurrentHashMap<String, Object> M;
    public static final a a;
    private static final String b;
    public static Context c;
    private static td.l<String, String> d;
    private static Boolean e;
    private static String f;
    private static String g;
    private static String h;
    private static String i;
    private static String j;
    private static String k;
    private static String l;
    private static String m;
    private static String n;
    private static String o;
    private static String p;
    private static String q;
    private static String r;
    private static String s;
    private static String t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static String f6u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static String f7v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static String f8w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static String f9x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static String f10y;
    private static String z;

    /* JADX INFO: renamed from: w2.a$a, reason: collision with other inner class name */
    static final class C0011a extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final C0011a e = new C0011a();

        C0011a() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final b e = new b();

        b() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final c e = new c();

        c() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final d e = new d();

        d() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final e e = new e();

        e() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class f extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final f e = new f();

        f() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class g extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final g e = new g();

        g() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class h extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final h e = new h();

        h() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class i extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final i e = new i();

        i() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class j extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final j e = new j();

        j() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class k extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final k e = new k();

        k() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class l extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final l e = new l();

        l() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class m extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final m e = new m();

        m() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class n extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final n e = new n();

        n() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class o extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final o e = new o();

        o() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class p extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final p e = new p();

        p() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class q extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final q e = new q();

        q() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class r extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final r e = new r();

        r() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class s extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final s e = new s();

        s() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class t extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final t e = new t();

        t() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class u extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final u e = new u();

        u() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class v extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final v e = new v();

        v() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    static final class w extends kotlin.jvm.internal.l implements ee.l<URLInfo, CharSequence> {
        public static final w e = new w();

        w() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CharSequence invoke(URLInfo uRLInfo) {
            kotlin.jvm.internal.k.f(uRLInfo, "urlInfo");
            return uRLInfo.getUrl();
        }
    }

    private a() {
    }

    static {
        a aVar = new a();
        a = aVar;
        b = aVar.getClass().getSimpleName();
        d = new td.l<>("", "");
        f = "";
        g = "";
        h = "";
        i = "";
        j = "";
        k = "";
        l = "";
        m = "";
        n = "";
        o = "";
        p = "";
        q = "";
        r = "";
        s = "";
        t = "";
        f6u = "";
        f7v = "";
        f8w = "";
        f9x = "";
        f10y = "";
        z = "";
        A = "";
        B = "";
        C = "";
        D = "";
        E = new ArrayList<>();
        F = new ArrayList<>();
        G = "";
        K = "";
        L = "";
        M = new ConcurrentHashMap<>();
    }

    public final void A(V1Result v1Result) {
        LogResult logResult;
        kotlin.jvm.internal.k.f(v1Result, "v1Result");
        String log = v1Result.getLog();
        if (log == null || log.length() == 0) {
            return;
        }
        c3.h.a.c("log", v1Result.getLog());
        String log2 = v1Result.getLog();
        if (!(log2.length() > 0) || (logResult = (LogResult) new Gson().fromJson(log2, LogResult.class)) == null) {
            return;
        }
        B(logResult);
    }

    public final void B(LogResult logResult) {
        String str;
        String str2;
        String str3;
        String str4;
        kotlin.jvm.internal.k.f(logResult, "logResult");
        ArrayList group = logResult.getGroup();
        String str5 = "app-download";
        String str6 = "ads";
        if (group == null || group.isEmpty()) {
            str = "ads";
        } else {
            ArrayList group2 = logResult.getGroup();
            kotlin.jvm.internal.k.c(group2);
            Iterator it = group2.iterator();
            while (it.hasNext()) {
                Business business = (Business) it.next();
                Iterator it2 = it;
                String business_entry = business.getBusiness_entry();
                switch (business_entry.hashCode()) {
                    case -2060497896:
                        str4 = str6;
                        if (business_entry.equals("subtitle")) {
                            p = ud.j.G(business.getDetails(), "|", null, null, 0, null, l.e, 30, null);
                            continue;
                        }
                        it = it2;
                        str6 = str4;
                        break;
                    case -1281194706:
                        str4 = str6;
                        if (business_entry.equals("check-update")) {
                            l = ud.j.G(business.getDetails(), "|", null, null, 0, null, h.e, 30, null);
                            continue;
                        }
                        it = it2;
                        str6 = str4;
                        break;
                    case -1039690024:
                        str4 = str6;
                        if (business_entry.equals("notice")) {
                            j = ud.j.G(business.getDetails(), "|", null, null, 0, null, f.e, 30, null);
                            continue;
                        }
                        it = it2;
                        str6 = str4;
                        break;
                    case -982480788:
                        str4 = str6;
                        if (business_entry.equals("portal")) {
                            m = ud.j.G(business.getDetails(), "|", null, null, 0, null, i.e, 30, null);
                            continue;
                        }
                        it = it2;
                        str6 = str4;
                        break;
                    case -982450867:
                        str4 = str6;
                        if (business_entry.equals("poster")) {
                            o = ud.j.G(business.getDetails(), "|", null, null, 0, null, k.e, 30, null);
                            continue;
                        }
                        it = it2;
                        str6 = str4;
                        break;
                    case -182358563:
                        str4 = str6;
                        if (business_entry.equals("p2p_proxy")) {
                            s = ud.j.G(business.getDetails(), "|", null, null, 0, null, c.e, 30, null);
                            continue;
                        }
                        it = it2;
                        str6 = str4;
                        break;
                    case 96432:
                        if (business_entry.equals(str6)) {
                            h = ud.j.G(business.getDetails(), "|", null, null, 0, null, d.e, 30, null);
                        }
                        break;
                    case 99284:
                        if (business_entry.equals("dcs")) {
                            n = ud.j.G(business.getDetails(), "|", null, null, 0, null, j.e, 30, null);
                        }
                        break;
                    case 100636:
                        if (business_entry.equals("epg")) {
                            i = ud.j.G(business.getDetails(), "|", null, null, 0, null, e.e, 30, null);
                        }
                        break;
                    case 114675:
                        if (business_entry.equals("tdc")) {
                            k = ud.j.G(business.getDetails(), "|", null, null, 0, null, g.e, 30, null);
                        }
                        break;
                    case 109413500:
                        if (business_entry.equals("short")) {
                            q = ud.j.G(business.getDetails(), "|", null, null, 0, null, C0011a.e, 30, null);
                        }
                        break;
                    case 1403102900:
                        if (business_entry.equals("app-download")) {
                            r = ud.j.G(business.getDetails(), "|", null, null, 0, null, b.e, 30, null);
                        }
                        break;
                }
                str4 = str6;
                it = it2;
                str6 = str4;
            }
            str = str6;
            h = me.l.f0(new me.j("https?://").e(h, "")).toString();
            i = me.l.f0(new me.j("https?://").e(i, "")).toString();
            j = me.l.f0(new me.j("https?://").e(j, "")).toString();
            k = me.l.f0(new me.j("https?://").e(k, "")).toString();
            l = me.l.f0(new me.j("https?://").e(l, "")).toString();
            m = me.l.f0(new me.j("https?://").e(m, "")).toString();
            n = me.l.f0(new me.j("https?://").e(n, "")).toString();
            o = me.l.f0(new me.j("https?://").e(o, "")).toString();
            p = me.l.f0(new me.j("https?://").e(p, "")).toString();
            q = me.l.f0(new me.j("https?://").e(q, "")).toString();
            r = me.l.f0(new me.j("https?://").e(r, "")).toString();
            s = me.l.f0(new me.j("https?://").e(s, "")).toString();
            String str7 = n + "|" + m + "|" + h + "|" + i + "|" + j + "|";
            kotlin.jvm.internal.k.e(str7, "stringBuilder.toString()");
            f = str7;
        }
        ArrayList global = logResult.getGlobal();
        if (global == null || global.isEmpty()) {
            return;
        }
        ArrayList global2 = logResult.getGlobal();
        kotlin.jvm.internal.k.c(global2);
        Iterator it3 = global2.iterator();
        while (it3.hasNext()) {
            Business business2 = (Business) it3.next();
            Iterator it4 = it3;
            String business_entry2 = business2.getBusiness_entry();
            switch (business_entry2.hashCode()) {
                case -2060497896:
                    str2 = str5;
                    str3 = str;
                    if (business_entry2.equals("subtitle")) {
                        B = ud.j.G(business2.getDetails(), "|", null, null, 0, null, w.e, 30, null);
                        continue;
                    }
                    it3 = it4;
                    str = str3;
                    str5 = str2;
                    break;
                case -1281194706:
                    str2 = str5;
                    str3 = str;
                    if (business_entry2.equals("check-update")) {
                        f9x = ud.j.G(business2.getDetails(), "|", null, null, 0, null, s.e, 30, null);
                        continue;
                    }
                    it3 = it4;
                    str = str3;
                    str5 = str2;
                    break;
                case -1039690024:
                    str2 = str5;
                    str3 = str;
                    if (business_entry2.equals("notice")) {
                        f7v = ud.j.G(business2.getDetails(), "|", null, null, 0, null, q.e, 30, null);
                        continue;
                    }
                    it3 = it4;
                    str = str3;
                    str5 = str2;
                    break;
                case -982480788:
                    str2 = str5;
                    str3 = str;
                    if (business_entry2.equals("portal")) {
                        f10y = ud.j.G(business2.getDetails(), "|", null, null, 0, null, t.e, 30, null);
                        continue;
                    }
                    it3 = it4;
                    str = str3;
                    str5 = str2;
                    break;
                case -982450867:
                    str2 = str5;
                    str3 = str;
                    if (business_entry2.equals("poster")) {
                        A = ud.j.G(business2.getDetails(), "|", null, null, 0, null, v.e, 30, null);
                        continue;
                    }
                    it3 = it4;
                    str = str3;
                    str5 = str2;
                    break;
                case 96432:
                    str2 = str5;
                    str3 = str;
                    if (business_entry2.equals(str3)) {
                        t = ud.j.G(business2.getDetails(), "|", null, null, 0, null, o.e, 30, null);
                        continue;
                    }
                    it3 = it4;
                    str = str3;
                    str5 = str2;
                    break;
                case 99284:
                    if (business_entry2.equals("dcs")) {
                        z = ud.j.G(business2.getDetails(), "|", null, null, 0, null, u.e, 30, null);
                    }
                    break;
                case 100636:
                    if (business_entry2.equals("epg")) {
                        f6u = ud.j.G(business2.getDetails(), "|", null, null, 0, null, p.e, 30, null);
                    }
                    break;
                case 114675:
                    if (business_entry2.equals("tdc")) {
                        f8w = ud.j.G(business2.getDetails(), "|", null, null, 0, null, r.e, 30, null);
                    }
                    break;
                case 109413500:
                    if (business_entry2.equals("short")) {
                        C = ud.j.G(business2.getDetails(), "|", null, null, 0, null, m.e, 30, null);
                    }
                    break;
                case 1403102900:
                    if (business_entry2.equals(str5)) {
                        D = ud.j.G(business2.getDetails(), "|", null, null, 0, null, n.e, 30, null);
                    }
                    break;
            }
            str2 = str5;
            str3 = str;
            it3 = it4;
            str = str3;
            str5 = str2;
        }
        t = me.l.f0(new me.j("https?://").e(t, "")).toString();
        f6u = me.l.f0(new me.j("https?://").e(f6u, "")).toString();
        f7v = me.l.f0(new me.j("https?://").e(f7v, "")).toString();
        f8w = me.l.f0(new me.j("https?://").e(f8w, "")).toString();
        f9x = me.l.f0(new me.j("https?://").e(f9x, "")).toString();
        f10y = me.l.f0(new me.j("https?://").e(f10y, "")).toString();
        z = me.l.f0(new me.j("https?://").e(z, "")).toString();
        A = me.l.f0(new me.j("https?://").e(A, "")).toString();
        B = me.l.f0(new me.j("https?://").e(B, "")).toString();
        C = me.l.f0(new me.j("https?://").e(C, "")).toString();
        D = me.l.f0(new me.j("https?://").e(D, "")).toString();
        String str8 = z + "|" + f10y + "|" + t + "|" + f6u + "|" + f7v + "|";
        kotlin.jvm.internal.k.e(str8, "stringBuilder.toString()");
        g = str8;
    }

    public final void C(String str) {
        N1Random n1Random;
        kotlin.jvm.internal.k.f(str, "result");
        if (!(str.length() > 0) || (n1Random = (N1Random) new Gson().fromJson(str, N1Random.class)) == null) {
            return;
        }
        J = n1Random.getRandom();
    }

    public final void D(Context context) {
        kotlin.jvm.internal.k.f(context, "<set-?>");
        c = context;
    }

    public final void E(String str) {
        kotlin.jvm.internal.k.f(str, "<set-?>");
        L = str;
    }

    public final void F(Boolean bool) {
        e = bool;
    }

    public final void G(String str) {
        N1Random n1Random;
        kotlin.jvm.internal.k.f(str, "result");
        if (!(str.length() > 0) || (n1Random = (N1Random) new Gson().fromJson(str, N1Random.class)) == null) {
            return;
        }
        J = n1Random.getRandom();
    }

    public final void H(String str) {
        I = str;
    }

    public final Context a() {
        Context context = c;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.k.u("applicationContext");
        return null;
    }

    public final DomainInfo b(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "internalDomainMain");
        kotlin.jvm.internal.k.f(str2, "internalDomainSpare");
        kotlin.jvm.internal.k.f(str3, "domainKey");
        List<String> listT = t(str3, true);
        List<String> listT2 = t(str3, false);
        ArrayList<String> arrayListS = s(str3, true);
        ArrayList<String> arrayListS2 = s(str3, false);
        String str4 = "";
        String str5 = str4;
        for (String str6 : listT) {
            if (!arrayListS.contains(str6)) {
                if (str4.length() == 0) {
                    str4 = str6;
                } else if (str5.length() == 0) {
                    str5 = str6;
                }
            }
        }
        if (str4.length() > 0) {
            if (str5.length() == 0) {
                str5 = str4;
            }
            return new DomainInfo(str4, str5, 2);
        }
        for (String str7 : listT2) {
            if (!arrayListS2.contains(str7)) {
                if (str4.length() == 0) {
                    str4 = str7;
                } else if (str5.length() == 0) {
                    str5 = str7;
                }
            }
        }
        if (str4.length() > 0) {
            if (str5.length() == 0) {
                str5 = str4;
            }
            return new DomainInfo(str4, str5, 1);
        }
        String strR = r(str3, true);
        String strR2 = r(str3, false);
        c3.h hVar = c3.h.a;
        hVar.b(strR, "");
        hVar.b(strR2, "");
        return new DomainInfo(str, str2, 0);
    }

    public final DomainInfo c() {
        List listT = me.l.T(f, new String[]{"|"}, false, 0, 6, null);
        List<String> listT2 = me.l.T(g, new String[]{"|"}, false, 0, 6, null);
        Iterator it = listT.iterator();
        String str = "";
        String str2 = str;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            if (!E.contains(str3)) {
                if (str.length() == 0) {
                    str = str3;
                } else if (str2.length() == 0) {
                    str2 = str3;
                }
            }
        }
        if (str.length() > 0) {
            if (str2.length() == 0) {
                str2 = str;
            }
            return new DomainInfo(str, str2, 2);
        }
        for (String str4 : listT2) {
            if (!F.contains(str4)) {
                if (str.length() == 0) {
                    str = str4;
                } else if (str2.length() == 0) {
                    str2 = str4;
                }
            }
        }
        if (str.length() > 0) {
            if (str2.length() == 0) {
                str2 = str;
            }
            return new DomainInfo(str, str2, 1);
        }
        c3.h hVar = c3.h.a;
        hVar.b("log_1", "");
        hVar.b("log_2", "");
        return new DomainInfo((String) d.c(), (String) d.d(), 0);
    }

    public final String d() {
        return L;
    }

    public final Context e() {
        if (c != null) {
            return a();
        }
        return null;
    }

    public final String f() {
        return G;
    }

    public final String g() {
        return K;
    }

    public final String h() {
        return J;
    }

    public final DomainInfo i() {
        Object obj = M.get("portal");
        return obj != null ? av.n.d0((DomainInfo) obj) : av.n.d0(new DomainInfo("", "", 2));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006a */
    public final String j(String str) {
        String str2;
        String str3;
        kotlin.jvm.internal.k.f(str, "domainKey");
        int iHashCode = str.hashCode();
        if (iHashCode != -1075513399) {
            if (iHashCode != -154822152) {
                if (iHashCode == 436290349 && str.equals("key_poster")) {
                    str2 = o + '|' + A;
                    str3 = str2;
                } else {
                    str3 = "";
                }
            } else if (str.equals("key_subtitle")) {
                str2 = p + '|' + B;
                str3 = str2;
            } else {
                str3 = "";
            }
        } else if (str.equals("key_appdownload")) {
            str2 = r + '|' + D;
            str3 = str2;
        } else {
            str3 = "";
        }
        if (str3.length() > 0) {
            for (String str4 : me.l.T(str3, new String[]{"|"}, false, 0, 6, null)) {
                if (str4.length() > 0) {
                    return str4;
                }
            }
        }
        return "";
    }

    public final String k() {
        return I;
    }

    public final void l(Context context, td.l<String, String> lVar, y2.a aVar, Dns dns) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(lVar, "dcsInternalDomain");
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.k.e(applicationContext, "context.applicationContext");
        D(applicationContext);
        d = lVar;
        H = dns;
        u();
    }

    public final void m(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.k.e(applicationContext, "context.applicationContext");
        D(applicationContext);
    }

    public final void n(DomainInfo domainInfo, DomainInfo domainInfo2, DomainInfo domainInfo3) {
        kotlin.jvm.internal.k.f(domainInfo, "pDomainInfo");
        kotlin.jvm.internal.k.f(domainInfo3, "tdcDomainInfo");
        DomainInfo domainInfoC = c();
        DomainInfo domainInfoB = b("", "", "key_p2p_proxy");
        if (domainInfo2 != null) {
            M.put("dcs_internal", domainInfo2);
        }
        ConcurrentHashMap<String, Object> concurrentHashMap = M;
        concurrentHashMap.put("dcs", domainInfoC);
        concurrentHashMap.put("portal", domainInfo);
        concurrentHashMap.put("tdc", domainInfo3);
        if (domainInfoB.getFirst().length() > 0) {
            concurrentHashMap.put("p2p_proxy", domainInfoB);
        }
        ArrayList arrayList = new ArrayList();
        if (!concurrentHashMap.isEmpty()) {
            for (String str : concurrentHashMap.keySet()) {
                Object obj = M.get(str);
                DomainInfo domainInfo4 = obj instanceof DomainInfo ? (DomainInfo) obj : null;
                if (domainInfo4 != null) {
                    arrayList.add(new Service(String.valueOf(str), "https://" + domainInfo4.getFirst(), "https://" + domainInfo4.getSecond(), ""));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            m0.l.a().g0(ud.j.S(arrayList));
        }
    }

    public final DomainInfo o(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "internalDomainMain");
        kotlin.jvm.internal.k.f(str2, "internalDomainSpare");
        kotlin.jvm.internal.k.f(str3, "domainKey");
        return b(str, str2, str3);
    }

    public final Boolean p() {
        return e;
    }

    public final void u() {
        G = "";
        c3.h hVar = c3.h.a;
        String strA = hVar.a("log");
        if (strA.length() > 0) {
            G = c3.f.a.a(strA);
            LogResult logResult = (LogResult) new Gson().fromJson(strA, LogResult.class);
            if (logResult != null) {
                B(logResult);
            }
        }
        K = "";
        String strA2 = hVar.a("n1_log");
        if (strA2.length() > 0) {
            K = c3.f.a.a(strA2);
            G(strA2);
        }
        String strA3 = hVar.a("log_1");
        String strA4 = hVar.a("log_2");
        if (strA3.length() > 0) {
            E.clear();
            E.addAll(me.l.T(strA3, new String[]{"|"}, false, 0, 6, null));
        }
        if (strA4.length() > 0) {
            F.clear();
            F.addAll(me.l.T(strA4, new String[]{"|"}, false, 0, 6, null));
        }
    }

    public final void v(DomainInfo domainInfo, String str) {
        kotlin.jvm.internal.k.f(domainInfo, "domainInfo");
        kotlin.jvm.internal.k.f(str, "domainKey");
        String strR = r(str, true);
        String strR2 = r(str, false);
        int domainType = domainInfo.getDomainType();
        if (domainType == 1) {
            ArrayList<String> arrayListS = s(str, false);
            arrayListS.add(domainInfo.getFirst());
            arrayListS.add(domainInfo.getSecond());
            if (arrayListS.size() >= 10) {
                c3.h.a.b(strR2, "");
                return;
            } else {
                c3.h.a.c(strR2, ud.j.G(arrayListS, "|", null, null, 0, null, null, 62, null));
                return;
            }
        }
        if (domainType != 2) {
            return;
        }
        ArrayList<String> arrayListS2 = s(str, true);
        arrayListS2.add(domainInfo.getFirst());
        arrayListS2.add(domainInfo.getSecond());
        if (arrayListS2.size() >= 10) {
            c3.h.a.b(strR, "");
        } else {
            c3.h.a.c(strR, ud.j.G(arrayListS2, "|", null, null, 0, null, null, 62, null));
        }
    }

    public final void w(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "serviceName");
        kotlin.jvm.internal.k.f(str2, "domainKey");
        Object obj = M.get(str);
        DomainInfo domainInfo = obj instanceof DomainInfo ? (DomainInfo) obj : null;
        if (domainInfo != null) {
            a.v(domainInfo, str2);
            td.t tVar = td.t.a;
        }
    }

    public final void x(V1Result v1Result) {
        kotlin.jvm.internal.k.f(v1Result, "v1Result");
        String log = v1Result.getLog();
        if (log == null || log.length() == 0) {
            return;
        }
        c3.h.a.c("n1_log", v1Result.getLog());
        C(v1Result.getLog());
    }

    public final void y(String str) {
        kotlin.jvm.internal.k.f(str, "serviceName");
        Object obj = M.get(str);
        DomainInfo domainInfo = obj instanceof DomainInfo ? (DomainInfo) obj : null;
        if (domainInfo != null) {
            a.z(domainInfo.getFirst(), domainInfo.getSecond(), domainInfo.getDomainType());
            td.t tVar = td.t.a;
        }
    }

    public final void z(String str, String str2, int i2) {
        kotlin.jvm.internal.k.f(str, "mainUrl");
        kotlin.jvm.internal.k.f(str2, "spareUrl");
        if (i2 == 1) {
            F.add(str);
            F.add(str2);
            if (F.size() >= 30) {
                c3.h.a.b("log_2", "");
                return;
            } else {
                c3.h.a.c("log_2", ud.j.G(F, "|", null, null, 0, null, null, 62, null));
                return;
            }
        }
        if (i2 != 2) {
            return;
        }
        E.add(str);
        E.add(str2);
        if (E.size() >= 30) {
            c3.h.a.b("log_1", "");
        } else {
            c3.h.a.c("log_1", ud.j.G(E, "|", null, null, 0, null, null, 62, null));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final String r(String str, boolean z7) {
        switch (str) {
            case "key_short":
                if (z7) {
                    return "log_15";
                }
            case "key_ads":
                if (z7) {
                    return "log_5";
                }
            case "key_dcs":
                if (z7) {
                    return "log_1";
                }
            case "key_epg":
                if (z7) {
                    return "log_7";
                }
            case "key_tdc":
                if (z7) {
                    return "log_11";
                }
            case "key_notice":
                if (z7) {
                    return "log_9";
                }
            case "key_portal":
                if (z7) {
                    return "log_3";
                }
            case "key_update":
                if (z7) {
                    return "log_13";
                }
            default:
                if (str.equals("key_short")) {
                    if (z7) {
                        return "log_15";
                    }
                    return "log_16";
                }
                return "";
        }
    }

    private final ArrayList<String> s(String str, boolean z7) {
        boolean z8;
        String strA = c3.h.a.a(r(str, z7));
        ArrayList<String> arrayList = new ArrayList<>();
        if (strA.length() > 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (z8) {
            arrayList.addAll(me.l.T(strA, new String[]{"|"}, false, 0, 6, null));
        }
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final List<String> t(String str, boolean z7) {
        switch (str.hashCode()) {
            case -1645935972:
                if (str.equals("key_short")) {
                    if (z7) {
                        return me.l.T(q, new String[]{"|"}, false, 0, 6, null);
                    }
                    return me.l.T(C, new String[]{"|"}, false, 0, 6, null);
                }
                break;
            case -1235952643:
                if (str.equals("key_p2p_proxy")) {
                    if (z7) {
                        return ud.j.e();
                    }
                    return me.l.T(s, new String[]{"|"}, false, 0, 6, null);
                }
                break;
            case -815137072:
                if (str.equals("key_ads")) {
                    if (z7) {
                        return me.l.T(h, new String[]{"|"}, false, 0, 6, null);
                    }
                    return me.l.T(t, new String[]{"|"}, false, 0, 6, null);
                }
                break;
            case -815134220:
                if (str.equals("key_dcs")) {
                    if (z7) {
                        return me.l.T(f, new String[]{"|"}, false, 0, 6, null);
                    }
                    return me.l.T(g, new String[]{"|"}, false, 0, 6, null);
                }
                break;
            case -815132868:
                if (str.equals("key_epg")) {
                    if (z7) {
                        return me.l.T(i, new String[]{"|"}, false, 0, 6, null);
                    }
                    return me.l.T(f6u, new String[]{"|"}, false, 0, 6, null);
                }
                break;
            case -815118829:
                if (str.equals("key_tdc")) {
                    if (z7) {
                        return me.l.T(k, new String[]{"|"}, false, 0, 6, null);
                    }
                    return me.l.T(f8w, new String[]{"|"}, false, 0, 6, null);
                }
                break;
            case 379051192:
                if (str.equals("key_notice")) {
                    if (z7) {
                        return me.l.T(j, new String[]{"|"}, false, 0, 6, null);
                    }
                    return me.l.T(f7v, new String[]{"|"}, false, 0, 6, null);
                }
                break;
            case 436260428:
                if (str.equals("key_portal")) {
                    if (z7) {
                        return me.l.T(m, new String[]{"|"}, false, 0, 6, null);
                    }
                    return me.l.T(f10y, new String[]{"|"}, false, 0, 6, null);
                }
                break;
            case 579894953:
                if (str.equals("key_update")) {
                    if (z7) {
                        return me.l.T(l, new String[]{"|"}, false, 0, 6, null);
                    }
                    return me.l.T(f9x, new String[]{"|"}, false, 0, 6, null);
                }
                break;
        }
        return ud.j.e();
    }

    public final boolean q() {
        if (i().getDomainType() == 0) {
            return true;
        }
        return false;
    }
}
