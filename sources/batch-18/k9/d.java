package k9;

import android.util.Pair;
import ke.h;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.x;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d {
    private static Pair<String, String> i1;
    static final /* synthetic */ h<Object>[] b = {x.e(new q(d.class, "COLUMN_CODE_LIVE", "getCOLUMN_CODE_LIVE()Ljava/lang/String;", 0)), x.e(new q(d.class, "COLUMN_CODE_MATCH", "getCOLUMN_CODE_MATCH()Ljava/lang/String;", 0)), x.e(new q(d.class, "COLUMN_CODE_SPECIAL", "getCOLUMN_CODE_SPECIAL()Ljava/lang/String;", 0)), x.e(new q(d.class, "COLUMN_CODE_FREE", "getCOLUMN_CODE_FREE()Ljava/lang/String;", 0)), x.e(new q(d.class, "COLUMN_CODE_UHD", "getCOLUMN_CODE_UHD()Ljava/lang/String;", 0)), x.e(new q(d.class, "COLUMN_CODE_FEATURED", "getCOLUMN_CODE_FEATURED()Ljava/lang/String;", 0)), x.e(new q(d.class, "COLUMN_CODE_MOVIES", "getCOLUMN_CODE_MOVIES()Ljava/lang/String;", 0)), x.e(new q(d.class, "COLUMN_CODE_SERIES", "getCOLUMN_CODE_SERIES()Ljava/lang/String;", 0)), x.e(new q(d.class, "COLUMN_CODE_KIDS", "getCOLUMN_CODE_KIDS()Ljava/lang/String;", 0)), x.e(new q(d.class, "COLUMN_CODE_ANIME", "getCOLUMN_CODE_ANIME()Ljava/lang/String;", 0)), x.e(new q(d.class, "COLUMN_CODE_EXPLORAR", "getCOLUMN_CODE_EXPLORAR()Ljava/lang/String;", 0)), x.e(new q(d.class, "COLUMN_CODE_HOT", "getCOLUMN_CODE_HOT()Ljava/lang/String;", 0)), x.e(new q(d.class, "COLUMN_CODE_GENRE", "getCOLUMN_CODE_GENRE()Ljava/lang/String;", 0)), x.e(new q(d.class, "COLUMN_CODE_THEME", "getCOLUMN_CODE_THEME()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_UHD1", "getRCM_UHD1()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_UHD2", "getRCM_UHD2()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_UHD3", "getRCM_UHD3()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_UHD4", "getRCM_UHD4()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_FEATURED1", "getRCM_FEATURED1()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_FEATURED2", "getRCM_FEATURED2()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_FEATURED3", "getRCM_FEATURED3()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_FEATURED4", "getRCM_FEATURED4()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_FEATURED5", "getRCM_FEATURED5()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_MOVIES1", "getRCM_MOVIES1()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_MOVIES2", "getRCM_MOVIES2()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_MOVIES3", "getRCM_MOVIES3()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_MOVIES4", "getRCM_MOVIES4()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_MOVIES5", "getRCM_MOVIES5()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_MOVIES6", "getRCM_MOVIES6()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_MOVIES7", "getRCM_MOVIES7()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_SERIES1", "getRCM_SERIES1()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_SERIES2", "getRCM_SERIES2()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_SERIES3", "getRCM_SERIES3()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_SERIES4", "getRCM_SERIES4()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_SERIES5", "getRCM_SERIES5()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_SERIES6", "getRCM_SERIES6()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_SERIES7", "getRCM_SERIES7()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_KIDS1", "getRCM_KIDS1()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_KIDS2", "getRCM_KIDS2()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_KIDS3", "getRCM_KIDS3()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_KIDS4", "getRCM_KIDS4()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_KIDS5", "getRCM_KIDS5()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_KIDS6", "getRCM_KIDS6()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_KIDS7", "getRCM_KIDS7()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_KIDS8", "getRCM_KIDS8()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_ANIME1", "getRCM_ANIME1()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_ANIME2", "getRCM_ANIME2()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_ANIME3", "getRCM_ANIME3()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_ANIME4", "getRCM_ANIME4()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_ANIME5", "getRCM_ANIME5()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_EXPLORAR1", "getRCM_EXPLORAR1()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_EXPLORAR2", "getRCM_EXPLORAR2()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_EXPLORAR3", "getRCM_EXPLORAR3()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_EXPLORAR4", "getRCM_EXPLORAR4()Ljava/lang/String;", 0)), x.e(new q(d.class, "RCM_EXPLORAR5", "getRCM_EXPLORAR5()Ljava/lang/String;", 0))};
    public static final d a = new d();
    private static final String c = "LAUNCH_STATISTICS";
    private static final String d = "IS_ADAPTER_PWD";
    private static final String e = "COUPON_CANCEL_CAL";
    private static final String f = "dd45ef250ae7be5280570621765ac3ff";
    private static final String g = "MOVIES";
    private static final String h = "SERIES";
    private static final String i = "ANIME";
    private static final String j = "KIDS";
    private static final String k = "EXPLORAR";
    private static final String l = "FEATURED";
    private static final String m = "uhd_4k";
    private static final String n = "DOC";
    private static final String o = "NATIONAL";
    private static final String p = "CR";
    private static final String q = "3D";
    private static final String r = "FREE";
    private static final String s = "SPORTS";
    private static final String t = "MUSIC";
    private static final String u = "NEW_MOVIES";
    private static final String v = "ON_THE_AIR_SERIES";
    private static final String w = "TOP_MOVIES";
    private static final String x = "TOP_SERIES";
    private static final String y = "ALL_MOVIES";
    private static final String z = "ALL_SERIES";
    private static final String A = "GENRE_MOVIES";
    private static final String B = "GENRE_SERIES";
    private static final String C = "movie";
    private static final String D = "teleplay";
    private static final String E = "anime";
    private static final String F = "nacional";
    private static final String G = "3d";
    private static final String H = "song";
    private static final String I = "concert";
    private static final String J = "variety";
    private static final String K = "documentary";
    private static final String L = "cartoon";
    private static final String M = "news";
    private static final String N = "topic";
    private static final int O = 2;
    private static final int P = 3;
    private static final c Q = new c("_live");
    private static final c R = new c("_match");
    private static final c S = new c("_special");
    private static final c T = new c("_free");
    private static final c U = new c("_4kuhd");
    private static final c V = new c("_featured");
    private static final c W = new c("_movies");
    private static final c X = new c("_series");
    private static final c Y = new c("_kids");
    private static final c Z = new c("_anime");
    private static final c a0 = new c("_explorar");
    private static final c b0 = new c("_search");
    private static final c c0 = new c("_genre");
    private static final c d0 = new c("_theme");
    private static final c e0 = new c("_4kuhd01");
    private static final c f0 = new c("_4kuhd02");
    private static final c g0 = new c("_4kuhd03");
    private static final c h0 = new c("_4kuhd04");
    private static final c i0 = new c("_featured01");
    private static final c j0 = new c("_featured02");
    private static final c k0 = new c("_featured03");
    private static final c l0 = new c("_featured04");
    private static final c m0 = new c("_featured05");
    private static final c n0 = new c("_movies01");
    private static final c o0 = new c("_movies02");
    private static final c p0 = new c("_movies03");
    private static final c q0 = new c("_movies04");
    private static final c r0 = new c("_movies05");
    private static final c s0 = new c("_movies06");
    private static final c t0 = new c("_movies07");
    private static final c u0 = new c("_series01");
    private static final c v0 = new c("_series02");
    private static final c w0 = new c("_series03");
    private static final c x0 = new c("_series04");
    private static final c y0 = new c("_series05");
    private static final c z0 = new c("_series06");
    private static final c A0 = new c("_series07");
    private static final c B0 = new c("_kids01");
    private static final c C0 = new c("_kids02");
    private static final c D0 = new c("_kids03");
    private static final c E0 = new c("_kids04");
    private static final c F0 = new c("_kids05");
    private static final c G0 = new c("_kids06");
    private static final c H0 = new c("_kids07");
    private static final c I0 = new c("_kids08");
    private static final c J0 = new c("_anime01");
    private static final c K0 = new c("_anime02");
    private static final c L0 = new c("_anime03");
    private static final c M0 = new c("_anime04");
    private static final c N0 = new c("_anime05");
    private static final c O0 = new c("_explorar01");
    private static final c P0 = new c("_explorar02");
    private static final c Q0 = new c("_explorar03");
    private static final c R0 = new c("_explorar04");
    private static final c S0 = new c("_explorar05");
    private static final String T0 = "live";
    private static final String U0 = "featured";
    private static final String V0 = "movies";
    private static final String W0 = "series";
    private static final String X0 = "kids";
    private static final String Y0 = "anime";
    private static final String Z0 = "explorar";
    private static final String a1 = "free";
    private static String b1 = na.a.j();
    private static final String c1 = "0";
    private static final String d1 = "1";
    private static final String e1 = "2";
    private static final String f1 = "3";
    private static final String g1 = "H265";
    private static final String h1 = "UHD";

    private d() {
    }

    public final String A() {
        return K0.a(this, b[46]);
    }

    public final String A0() {
        return m;
    }

    public final String B() {
        return L0.a(this, b[47]);
    }

    public final void B0(Pair<String, String> pair) {
        i1 = pair;
    }

    public final String C() {
        return M0.a(this, b[48]);
    }

    public final String D() {
        return N0.a(this, b[49]);
    }

    public final String E() {
        return Y0;
    }

    public final String F() {
        return Z0;
    }

    public final String G() {
        return U0;
    }

    public final String H() {
        return a1;
    }

    public final String I() {
        return X0;
    }

    public final String J() {
        return T0;
    }

    public final String K() {
        return V0;
    }

    public final String L() {
        return W0;
    }

    public final String M() {
        return O0.a(this, b[50]);
    }

    public final String N() {
        return P0.a(this, b[51]);
    }

    public final String O() {
        return Q0.a(this, b[52]);
    }

    public final String P() {
        return R0.a(this, b[53]);
    }

    public final String Q() {
        return S0.a(this, b[54]);
    }

    public final String R() {
        return i0.a(this, b[18]);
    }

    public final String S() {
        return j0.a(this, b[19]);
    }

    public final String T() {
        return k0.a(this, b[20]);
    }

    public final String U() {
        return l0.a(this, b[21]);
    }

    public final String V() {
        return m0.a(this, b[22]);
    }

    public final String W() {
        return B0.a(this, b[37]);
    }

    public final String X() {
        return C0.a(this, b[38]);
    }

    public final String Y() {
        return D0.a(this, b[39]);
    }

    public final String Z() {
        return E0.a(this, b[40]);
    }

    public final Pair<String, String> a() {
        return i1;
    }

    public final String a0() {
        return F0.a(this, b[41]);
    }

    public final String b() {
        return Z.a(this, b[9]);
    }

    public final String b0() {
        return G0.a(this, b[42]);
    }

    public final String c() {
        return a0.a(this, b[10]);
    }

    public final String c0() {
        return H0.a(this, b[43]);
    }

    public final String d() {
        return V.a(this, b[5]);
    }

    public final String d0() {
        return I0.a(this, b[44]);
    }

    public final String e() {
        return T.a(this, b[3]);
    }

    public final String e0() {
        return n0.a(this, b[23]);
    }

    public final String f() {
        return b0.a(this, b[11]);
    }

    public final String f0() {
        return o0.a(this, b[24]);
    }

    public final String g() {
        return Y.a(this, b[8]);
    }

    public final String g0() {
        return p0.a(this, b[25]);
    }

    public final String h() {
        return Q.a(this, b[0]);
    }

    public final String h0() {
        return q0.a(this, b[26]);
    }

    public final String i() {
        return R.a(this, b[1]);
    }

    public final String i0() {
        return r0.a(this, b[27]);
    }

    public final String j() {
        return W.a(this, b[6]);
    }

    public final String j0() {
        return s0.a(this, b[28]);
    }

    public final String k() {
        return X.a(this, b[7]);
    }

    public final String k0() {
        return t0.a(this, b[29]);
    }

    public final String l() {
        return S.a(this, b[2]);
    }

    public final String l0() {
        return u0.a(this, b[30]);
    }

    public final String m() {
        return U.a(this, b[4]);
    }

    public final String m0() {
        return v0.a(this, b[31]);
    }

    public final String n() {
        return e;
    }

    public final String n0() {
        return w0.a(this, b[32]);
    }

    public final String o() {
        return b1;
    }

    public final String o0() {
        return x0.a(this, b[33]);
    }

    public final String p() {
        return k;
    }

    public final String p0() {
        return y0.a(this, b[34]);
    }

    public final String q() {
        return l;
    }

    public final String q0() {
        return z0.a(this, b[35]);
    }

    public final String r() {
        return r;
    }

    public final String r0() {
        return A0.a(this, b[36]);
    }

    public final String s() {
        return A;
    }

    public final String s0() {
        return e0.a(this, b[14]);
    }

    public final String t() {
        return B;
    }

    public final String t0() {
        return f0.a(this, b[15]);
    }

    public final String u() {
        return g1;
    }

    public final String u0() {
        return g0.a(this, b[16]);
    }

    public final String v() {
        return j;
    }

    public final String v0() {
        return h0.a(this, b[17]);
    }

    public final String w() {
        return c;
    }

    public final String w0() {
        return h;
    }

    public final String x() {
        return g;
    }

    public final String x0() {
        return f1;
    }

    public final String y() {
        return N;
    }

    public final int y0() {
        return O;
    }

    public final String z() {
        return J0.a(this, b[45]);
    }

    public final String z0() {
        return h1;
    }
}
