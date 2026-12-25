package db;

import android.content.Context;
import core.request.bean.ActiveBean;
import core.request.bean.AddFavoriteBean;
import core.request.bean.AddSubscribeBean;
import core.request.bean.ApkQueryCouponBean;
import core.request.bean.ApkReceiveCouponBean;
import core.request.bean.BlSearchByContentBean;
import core.request.bean.ConfigBean;
import core.request.bean.DelFavoriteBean;
import core.request.bean.DelSubscribeBean;
import core.request.bean.DeleteDevicesBean;
import core.request.bean.EpgBean;
import core.request.bean.FilterByContentBean;
import core.request.bean.FilterGenreBean;
import core.request.bean.ForceBindBean;
import core.request.bean.FreeTimeBean;
import core.request.bean.GetAuthInfoBean;
import core.request.bean.GetColumnContentsBean;
import core.request.bean.GetDevicesBean;
import core.request.bean.GetExchangeOrderInfoBean;
import core.request.bean.GetFavoritesBean;
import core.request.bean.GetInviteCodeBean;
import core.request.bean.GetItemDataBean;
import core.request.bean.GetLiveDataBean;
import core.request.bean.GetNextColumnBean;
import core.request.bean.GetOrderInfoBean;
import core.request.bean.GetPackageBean;
import core.request.bean.GetPersonBean;
import core.request.bean.GetRecommendsBean;
import core.request.bean.GetSubscribeBean;
import core.request.bean.HeartBeatBean;
import core.request.bean.ItemByPersonBean;
import core.request.bean.LiveSearchBean;
import core.request.bean.LoginBean;
import core.request.bean.PasswordCheckBean;
import core.request.bean.PasswordSetBean;
import core.request.bean.RestrictedStatusBean;
import core.request.bean.SearchByContentBean;
import core.request.bean.SearchByNameBean;
import core.request.bean.SearchROrPBean;
import core.request.bean.SnTokenBean;
import core.request.bean.StartPlayBTVBean;
import core.request.bean.StartPlayLiveBean;
import core.request.bean.StartPlayVODBean;
import core.request.bean.TerminalAuthBean;
import core.request.bean.UpdateDeviceTokenBean;
import core.request.bean.UpdatePwdBean;
import core.request.bean.UserFeedBackBean;
import core.request.result.ActiveResult;
import core.request.result.AddFavoriteResult;
import core.request.result.AddSubscribeResult;
import core.request.result.ApkQueryCouponResult;
import core.request.result.ApkReceiveCouponResult;
import core.request.result.BaseResult;
import core.request.result.BindEmailGiftDaysResult;
import core.request.result.BindPhoneResult;
import core.request.result.CheckForceBindResult;
import core.request.result.CheckVerifiCodeResult;
import core.request.result.ConfigResult;
import core.request.result.DelFavoriteResult;
import core.request.result.EpgResult;
import core.request.result.ExchangeResult;
import core.request.result.FilterByContentResult;
import core.request.result.FilterGenreResult;
import core.request.result.FootballMatchResult;
import core.request.result.FreeResult;
import core.request.result.GetAreaCodeResult;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetColumnContentsResult;
import core.request.result.GetDeviceResult;
import core.request.result.GetEmailSuffixResult;
import core.request.result.GetExchangeOrderInfoResult;
import core.request.result.GetFavoritesResult;
import core.request.result.GetInviteCodeResult;
import core.request.result.GetItemDataResult;
import core.request.result.GetLiveDataResult;
import core.request.result.GetNextColumnResult;
import core.request.result.GetOrderInfoResult;
import core.request.result.GetPackageResult;
import core.request.result.GetQrResult;
import core.request.result.GetQrTokenResult;
import core.request.result.GetRecommendsResult;
import core.request.result.GetShelveResult;
import core.request.result.GetSlbInfoBeanResult;
import core.request.result.GetSubscribeResult;
import core.request.result.GetVerifiCodeResult;
import core.request.result.HeartBeatResult;
import core.request.result.LineupResult;
import core.request.result.LoginResult;
import core.request.result.MatchEventResult;
import core.request.result.MatchScoreBoardResult;
import core.request.result.MatchStatResult;
import core.request.result.PersonResult;
import core.request.result.PersonWorksResult;
import core.request.result.RecommendColumnContentResult;
import core.request.result.SearchByContentResult;
import core.request.result.SearchByNameResult;
import core.request.result.SearchROrPResult;
import core.request.result.ShelveMatchResult;
import core.request.result.SnTokenResult;
import core.request.result.StartPlayBTVResult;
import core.request.result.StartPlayLiveResult;
import core.request.result.StartPlayVODResult;
import core.request.result.TerminalAuthResult;
import core.request.result.UserFeedBackResult;
import core.request.result.VerifyEmailCodeResult;
import eb.e0;
import eb.f0;
import eb.u;
import id.g2;
import io.appmetrica.analytics.coreutils.internal.io.Base64Utils;
import io.reactivex.Observable;
import java.util.List;
import java.util.Locale;
import okhttp3.ResponseBody;
import retrofit2.Call;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f {
    public static final b f = new b(null);
    private static final td.f<f> g = td.g.a(a.e);
    private String a = "";
    private String b = "";
    private String c = "";
    private final td.f d = td.g.a(d.e);
    private final td.f e = td.g.a(c.e);

    static final class a extends kotlin.jvm.internal.l implements ee.a<f> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final f invoke() {
            return new f();
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.a<g2> {
        public static final c e = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final g2 invoke() {
            return new g2();
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.a<jd.b> {
        public static final d e = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final jd.b invoke() {
            return new jd.b();
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        private final f b() {
            return (f) f.g.getValue();
        }

        public final f a() {
            return b();
        }

        public final boolean c() {
            if (wa.b.f(b().Q()) && wa.b.f(b().R()) && wa.b.f(b().N())) {
                return true;
            }
            return false;
        }
    }

    private final g2 O() {
        return (g2) this.e.getValue();
    }

    private final jd.b P() {
        return (jd.b) this.d.getValue();
    }

    public final Observable<GetColumnContentsResult> A(Integer num, String str, int i, Integer num2, Integer num3, String str2, String str3) {
        kotlin.jvm.internal.k.f(str3, "schedulerType");
        return O().x1(new GetColumnContentsBean(R(), Q(), N(), num, str, i, num2, num3, str2), str3);
    }

    public final Observable<BaseResult> A0(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "password");
        kotlin.jvm.internal.k.f(str2, "newPwd");
        return O().q3(new UpdatePwdBean(R(), Q(), str, str2));
    }

    public final Observable<ConfigResult> B() {
        return O().z1(new ConfigBean("ApkConfig", k2.a.a.a().j(ua.c.b.a())));
    }

    public final Observable<BaseResult> B0(String str) {
        kotlin.jvm.internal.k.f(str, "status");
        return O().s3(new RestrictedStatusBean(R(), Q(), str));
    }

    public final Observable<GetDeviceResult> C(String str) {
        kotlin.jvm.internal.k.f(str, "temToken");
        return O().B1(new GetDevicesBean(str, eb.h.a.f()));
    }

    public final Observable<UserFeedBackResult> C0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "userSug");
        kotlin.jvm.internal.k.f(str3, "email");
        kotlin.jvm.internal.k.f(str4, "mobile");
        kotlin.jvm.internal.k.f(str5, "appVersion");
        kotlin.jvm.internal.k.f(str6, "pkg");
        kotlin.jvm.internal.k.f(str7, "userName");
        kotlin.jvm.internal.k.f(str8, "sysVersion");
        kotlin.jvm.internal.k.f(str9, "programName");
        kotlin.jvm.internal.k.f(str10, "customer");
        return O().u3(new UserFeedBackBean(str, str2, str3, str4, str5, str6, "tv", str7, str8, str9, "", str10, Q(), null, null, 24576, null));
    }

    public final Observable<VerifyEmailCodeResult> D0(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "email");
        kotlin.jvm.internal.k.f(str2, "type");
        kotlin.jvm.internal.k.f(str3, "verifyCode");
        return O().w3(str2, str, str3, R(), Q());
    }

    public final Observable<GetExchangeOrderInfoResult> E() {
        return O().H1(new GetExchangeOrderInfoBean(Q(), R()));
    }

    public final Observable<GetFavoritesResult> F(String str, boolean z) {
        kotlin.jvm.internal.k.f(str, "queryType");
        return O().J1(new GetFavoritesBean(R(), Q(), str, z ? "1" : "0"));
    }

    public final Observable<FootballMatchResult> G(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "match");
        kotlin.jvm.internal.k.f(str2, "date");
        String strJ = k2.a.a.a().j(ua.c.b.a());
        g2 g2VarO = O();
        String language = Locale.getDefault().getLanguage();
        kotlin.jvm.internal.k.e(language, "getDefault().language");
        return g2VarO.L1(strJ, str, str2, str3, language);
    }

    public final Observable<FreeResult> H() {
        return O().N1(new FreeTimeBean(R(), Q(), N()));
    }

    public final Observable<GetInviteCodeResult> I() {
        return O().P1(new GetInviteCodeBean(Q(), R()));
    }

    public final Observable<PersonWorksResult> J(String str, String str2, int i, int i2) {
        kotlin.jvm.internal.k.f(str, "puId");
        kotlin.jvm.internal.k.f(str2, "type");
        String strN = N();
        String strR = R();
        String strQ = Q();
        String strH = m2.k.h(ua.c.b.a());
        kotlin.jvm.internal.k.e(strH, "getMacAddr(BaseApp.context)");
        return O().R1(new ItemByPersonBean(strN, strR, strQ, str, str2, strH, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public final Observable<GetItemDataResult> K(String str, String str2, String str3, String str4) {
        kotlin.jvm.internal.k.f(str, "contentId");
        kotlin.jvm.internal.k.f(str2, "type");
        kotlin.jvm.internal.k.f(str4, "schedulerType");
        g2 g2VarO = O();
        String strR = R();
        String strQ = Q();
        String strN = N();
        String str5 = m2.i.a().a;
        String strH = m2.k.h(ua.c.b.a());
        kotlin.jvm.internal.k.e(strH, "getMacAddr(BaseApp.context)");
        return g2VarO.T1(new GetItemDataBean(strR, strQ, strN, str, str2, str3, str5, strH), str4);
    }

    public final Observable<LineupResult> L(String str) {
        kotlin.jvm.internal.k.f(str, "gameId");
        return O().V1(str);
    }

    public final Observable<GetLiveDataResult> M(int i, String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "dataVersion");
        kotlin.jvm.internal.k.f(str2, "expireTimeStr");
        kotlin.jvm.internal.k.f(str3, "schedulerType");
        return O().X1(new GetLiveDataBean(R(), Q(), N(), i, str, 3000, 1, str2), str3);
    }

    public final String N() {
        return e0.a.m();
    }

    public final String Q() {
        return e0.a.o();
    }

    public final String R() {
        return e0.a.p();
    }

    public final Observable<MatchEventResult> S(String str) {
        kotlin.jvm.internal.k.f(str, "gameId");
        return O().Z1(str);
    }

    public final Observable<MatchScoreBoardResult> T(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "matchName");
        kotlin.jvm.internal.k.f(str2, "visitTeamName");
        kotlin.jvm.internal.k.f(str3, "homeTeamName");
        return O().b2(str, str2, str3);
    }

    public final Observable<MatchStatResult> U(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "gameId");
        kotlin.jvm.internal.k.f(str2, "visitTeamName");
        kotlin.jvm.internal.k.f(str3, "homeTeamName");
        return O().d2(str, str2, str3);
    }

    public final Observable<GetNextColumnResult> V(int i, Integer num, String str, String str2) {
        kotlin.jvm.internal.k.f(str, "columnCode");
        kotlin.jvm.internal.k.f(str2, "version");
        return O().f2(new GetNextColumnBean(Q(), R(), N(), i, num, str, str2));
    }

    public final Observable<GetOrderInfoResult> W() {
        return O().g2(new GetOrderInfoBean(R(), Q()));
    }

    public final Observable<GetPackageResult> X(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "packageType");
        kotlin.jvm.internal.k.f(str2, "appVersion");
        return O().i2(new GetPackageBean(R(), Q(), str, str2));
    }

    public final Observable<PersonResult> Y(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "contentId");
        kotlin.jvm.internal.k.f(str2, "imdb");
        kotlin.jvm.internal.k.f(str3, "type");
        String strR = R();
        String strQ = Q();
        String strH = m2.k.h(ua.c.b.a());
        kotlin.jvm.internal.k.e(strH, "getMacAddr(BaseApp.context)");
        return O().k2(new GetPersonBean(strR, strQ, str, str2, str3, strH));
    }

    public final Observable<EpgResult> Z(String str, int i) {
        kotlin.jvm.internal.k.f(str, "channelCode");
        return O().F1(new EpgBean(N(), str, i, "2", R(), Q()));
    }

    public final Observable<GetQrResult> a0(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "qrToken");
        return O().m2(str, str2);
    }

    public final Observable<ActiveResult> b(String str, String str2, String str3, int i, String str4) {
        String str5;
        kotlin.jvm.internal.k.f(str4, "schedulerType");
        e0 e0Var = e0.a;
        String strU = e0Var.u();
        ua.c.a aVar = ua.c.b;
        String strH = m2.k.h(aVar.a());
        String strF = e0Var.f();
        if (wa.b.c(strF)) {
            strF = (String) e0Var.k("KEY_APP_CHANNEL", "");
        }
        if (wa.b.c(strF)) {
            String strB = h8.g.b(aVar.a());
            if (strB == null) {
                strB = "default";
            }
            str5 = strB;
        } else {
            str5 = strF;
        }
        e0Var.R("KEY_APP_CHANNEL", str5);
        e0Var.T(str5);
        String strR = e0Var.r();
        String strW = e0Var.w();
        kotlin.jvm.internal.k.e(strH, "macAddr");
        String strD = f0.d();
        kotlin.jvm.internal.k.e(strD, "getLocalMac()");
        return O().A0(new ActiveBean(strU, str, str2, str3, strH, strD, i, str5, strR, strW), str4);
    }

    public final Observable<GetQrTokenResult> b0(String str) {
        kotlin.jvm.internal.k.f(str, "type");
        return O().o2(str, R(), Q());
    }

    public final Observable<AddFavoriteResult> c(String str, List<String> list, boolean z) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(list, "contentId");
        return O().D0(new AddFavoriteBean(str, list, R(), Q(), z ? "1" : "0"));
    }

    public final Observable<AddSubscribeResult> d(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "contentId");
        return O().F0(new AddSubscribeBean(R(), Q(), str, str2));
    }

    public final Observable<GetRecommendsResult> d0(String[] strArr, String str) {
        kotlin.jvm.internal.k.f(strArr, "recommendCodeArr");
        kotlin.jvm.internal.k.f(str, "schedulerType");
        return O().s2(new GetRecommendsBean(R(), Q(), N(), strArr), str);
    }

    public final Observable<BaseResult> e(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "isAllow");
        kotlin.jvm.internal.k.f(str3, "qrToken");
        return O().H0(str, R(), Q(), str3, str2);
    }

    public final Observable<GetShelveResult> e0(int i, String str, int i2, int i3, Integer num, int i4) {
        kotlin.jvm.internal.k.f(str, "columnType");
        return O().u2(R(), Q(), N(), i, str, i2, i3, num, i4);
    }

    public final Observable<ApkQueryCouponResult> f(String str, String str2, String str3, String str4) {
        kotlin.jvm.internal.k.f(str, "userId");
        kotlin.jvm.internal.k.f(str2, "userToken");
        return O().J0(new ApkQueryCouponBean(str, str2, str3, str4));
    }

    public final Observable<ShelveMatchResult> f0() {
        return O().w2(k2.a.a.a().j(ua.c.b.a()));
    }

    public final Observable<ApkReceiveCouponResult> g(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "userId");
        kotlin.jvm.internal.k.f(str2, "userToken");
        return O().L0(new ApkReceiveCouponBean(str, str2));
    }

    public final Observable<GetSlbInfoBeanResult> g0(String str, String str2, String[] strArr, String str3, String str4, boolean z) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "lang");
        kotlin.jvm.internal.k.f(strArr, "liveCodeList");
        kotlin.jvm.internal.k.f(str3, "hasPay");
        kotlin.jvm.internal.k.f(str4, "identity");
        return O().y2(R(), Q(), N(), str3, str4, str, m2.c.l(ua.c.b.a()) + "", str2, strArr, (6656 & 512) != 0 ? "" : null, z, (6656 & 2048) != 0 ? "0" : null, (6656 & Base64Utils.IO_BUFFER_SIZE) != 0 ? "" : null);
    }

    public final Observable<BaseResult> h(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "email");
        kotlin.jvm.internal.k.f(str2, "type");
        kotlin.jvm.internal.k.f(str3, "pwd");
        return O().N0(R(), Q(), str3, str, str2);
    }

    public final Observable<SnTokenResult> h0(Context context, String str) {
        kotlin.jvm.internal.k.f(context, "context");
        kotlin.jvm.internal.k.f(str, "schedulerType");
        g2 g2VarO = O();
        u uVar = u.a;
        return g2VarO.B2(new SnTokenBean(uVar.j(context), uVar.x(context), uVar.o(), uVar.v(), uVar.l(), uVar.t(context), uVar.u(context), uVar.p(), uVar.k(), null, null, null, null, null, null, null, null, null, null, null, 1048064, null), str);
    }

    public final Observable<GetSubscribeResult> i0(String str) {
        return O().E2(new GetSubscribeBean(R(), Q(), str));
    }

    public final Observable<BindPhoneResult> j(String str, String str2, String str3, String str4) {
        kotlin.jvm.internal.k.f(str, "phone");
        kotlin.jvm.internal.k.f(str2, "areaCode");
        kotlin.jvm.internal.k.f(str3, "verificationCode");
        return O().R0(str, str2, str3, str4, Q(), R());
    }

    public final Observable<GetVerifiCodeResult> j0(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "phone");
        kotlin.jvm.internal.k.f(str2, "areaCode");
        kotlin.jvm.internal.k.f(str3, "type");
        return O().G2(str, str2, str3, R(), Q());
    }

    public final Observable<SearchByNameResult> k(String str, String str2, String str3, int i, int i2, String str4) {
        kotlin.jvm.internal.k.f(str2, "value");
        kotlin.jvm.internal.k.f(str3, "type");
        return O().T0(new SearchByNameBean(R(), Q(), N(), str, str2, str3, Integer.valueOf(i), Integer.valueOf(i2), str4));
    }

    public final Observable<HeartBeatResult> k0() {
        return O().I2(new HeartBeatBean(R(), Q()));
    }

    public final Observable<BaseResult> l(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "email");
        kotlin.jvm.internal.k.f(str2, "type");
        kotlin.jvm.internal.k.f(str3, "verifyCode");
        return O().V0(str, str2, str3, R(), Q());
    }

    public final Observable<LoginResult> l0(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        String str9;
        LoginBean loginBean;
        kotlin.jvm.internal.k.f(str, "accountType");
        kotlin.jvm.internal.k.f(str2, "userName");
        kotlin.jvm.internal.k.f(str3, "password");
        kotlin.jvm.internal.k.f(str4, "type");
        kotlin.jvm.internal.k.f(str8, "schedulerType");
        ua.c.a aVar = ua.c.b;
        String strH = m2.k.h(aVar.a());
        e0 e0Var = e0.a;
        String strR = e0Var.r();
        String strW = e0Var.w();
        String strF = e0Var.f();
        if (wa.b.c(strF)) {
            strF = (String) e0Var.k("KEY_APP_CHANNEL", "");
        }
        if (wa.b.c(strF)) {
            String strB = h8.g.b(aVar.a());
            if (strB == null) {
                strB = "default";
            }
            str9 = strB;
        } else {
            str9 = strF;
        }
        e0Var.R("KEY_APP_CHANNEL", str9);
        e0Var.T(str9);
        if (kotlin.jvm.internal.k.a(str4, "0")) {
            kotlin.jvm.internal.k.e(strH, "macAddr");
            loginBean = new LoginBean(str, str2, str3, str4, strH, str5, str6, str7, strR, strW, R(), str9);
        } else {
            kotlin.jvm.internal.k.e(strH, "macAddr");
            loginBean = new LoginBean(str, str2, str3, str4, strH, str5, str6, str7, strR, strW, null, str9);
        }
        return O().K2(loginBean, str8);
    }

    public final Observable<BaseResult> m(String str, String str2, String str3, String str4) {
        kotlin.jvm.internal.k.f(str, "phone");
        kotlin.jvm.internal.k.f(str2, "areaCode");
        kotlin.jvm.internal.k.f(str3, "verifyCode");
        kotlin.jvm.internal.k.f(str4, "loginType");
        return O().X0(str, str2, str3, R(), Q(), str4);
    }

    public final Observable<LoginResult> m0(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "userId");
        kotlin.jvm.internal.k.f(str2, "userToken");
        kotlin.jvm.internal.k.f(str3, "schedulerType");
        return O().N2(str, str2, str3);
    }

    public final Observable<CheckForceBindResult> n() {
        return O().Z0(new ForceBindBean(Q(), R()));
    }

    public final Observable<BaseResult> n0(String str) {
        kotlin.jvm.internal.k.f(str, "pwd");
        return O().P2(new PasswordCheckBean(R(), Q(), str));
    }

    public final Observable<CheckVerifiCodeResult> o(String str, String str2, String str3, String str4, String str5) {
        kotlin.jvm.internal.k.f(str, "phone");
        kotlin.jvm.internal.k.f(str2, "areaCode");
        kotlin.jvm.internal.k.f(str3, "verificationCode");
        kotlin.jvm.internal.k.f(str4, "type");
        return O().b1(str, str2, str3, str4, Q(), R(), str5);
    }

    public final Observable<SearchByContentResult> o0(String str, String str2, int i, int i2, int i3) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "contentId");
        return O().R2(new SearchByContentBean(R(), Q(), N(), str, str2, i, i2, i3));
    }

    public final Observable<DelFavoriteResult> p(String str, List<String> list) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(list, "ids");
        return O().d1(new DelFavoriteBean(list, R(), Q(), str));
    }

    public final Observable<SearchByContentResult> p0(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "contentId");
        kotlin.jvm.internal.k.f(str2, "rows");
        return O().T2(new BlSearchByContentBean(R(), Q(), N(), str, str2));
    }

    public final Observable<BaseResult> q(List<String> list) {
        kotlin.jvm.internal.k.f(list, "ids");
        return O().f1(new DelSubscribeBean(R(), Q(), list));
    }

    public final Observable<SearchByNameResult> q0(int i, String str, String str2, int i2, int i3, String str3) {
        kotlin.jvm.internal.k.f(str, "value");
        kotlin.jvm.internal.k.f(str2, "type");
        return O().V2(new SearchByNameBean(R(), Q(), N(), String.valueOf(i), str, str2, Integer.valueOf(i2), Integer.valueOf(i3), str3));
    }

    public final Observable<BaseResult> r(List<String> list, String str) {
        kotlin.jvm.internal.k.f(list, "deleteList");
        kotlin.jvm.internal.k.f(str, "temToken");
        return O().h1(new DeleteDevicesBean(list, str, eb.h.a.f()));
    }

    public final Observable<GetLiveDataResult> r0(String str, int i) {
        kotlin.jvm.internal.k.f(str, "value");
        return O().X2(new LiveSearchBean(R(), Q(), N(), str, 20, i));
    }

    public final Call<ResponseBody> s(String str, String str2, String str3, int i, String str4) {
        kotlin.jvm.internal.k.f(str, "protocol");
        kotlin.jvm.internal.k.f(str2, "epgIp");
        kotlin.jvm.internal.k.f(str3, "timeZone");
        kotlin.jvm.internal.k.f(str4, "epgFileMd5");
        return P().a(str, str2, str3, i, str4);
    }

    public final Observable<SearchROrPResult> s0(String str, String str2, int i, int i2) {
        kotlin.jvm.internal.k.f(str, "value");
        return O().Z2(new SearchROrPBean(R(), Q(), N(), str, str2, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public final Observable<BaseResult> t(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "email");
        kotlin.jvm.internal.k.f(str2, "password");
        kotlin.jvm.internal.k.f(str3, "verifyCode");
        return O().j1(str, str2, str3, R(), Q());
    }

    public final Observable<BaseResult> t0(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "email");
        kotlin.jvm.internal.k.f(str2, "type");
        return O().b3(str, str2, R(), Q());
    }

    public final Observable<ExchangeResult> u(String str) {
        kotlin.jvm.internal.k.f(str, "exchangeCode");
        return O().l1(R(), Q(), str, N());
    }

    public final Observable<BaseResult> u0(String str) {
        kotlin.jvm.internal.k.f(str, "password");
        return O().d3(new PasswordSetBean(R(), Q(), str));
    }

    public final Observable<StartPlayBTVResult> v0(String str, int i, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "channelCode");
        kotlin.jvm.internal.k.f(str3, "contentId");
        return O().f3(new StartPlayBTVBean(R(), Q(), N(), str, i, str2, str3));
    }

    public final Observable<StartPlayLiveResult> w0(String str, Integer num, String str2) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "channelCode");
        return O().h3(new StartPlayLiveBean(R(), Q(), N(), str, num, str2));
    }

    public final Observable<FootballMatchResult> x(String str, String str2, int i) {
        kotlin.jvm.internal.k.f(str, "match");
        kotlin.jvm.internal.k.f(str2, "gameId");
        return O().r1(k2.a.a.a().j(ua.c.b.a()), str, str2, i);
    }

    public final Observable<StartPlayVODResult> x0(int i, String str, String str2, String str3, int i2, String str4, int[] iArr) {
        kotlin.jvm.internal.k.f(str, "contentId");
        kotlin.jvm.internal.k.f(str3, "type");
        return O().j3(new StartPlayVODBean(R(), Q(), N(), Integer.valueOf(i), str, str2, str3, i2, str4, iArr));
    }

    public final Observable<TerminalAuthResult> y0(String str, String str2, int i, String str3) {
        kotlin.jvm.internal.k.f(str, "authVersion");
        kotlin.jvm.internal.k.f(str2, "authCode");
        kotlin.jvm.internal.k.f(str3, "schedulerType");
        String strD = f0.d();
        kotlin.jvm.internal.k.e(strD, "getLocalMac()");
        return O().l3(new TerminalAuthBean(str, str2, strD, i), str3);
    }

    public final Observable<GetAuthInfoResult> z(String str) {
        kotlin.jvm.internal.k.f(str, "type");
        String strR = R();
        String strQ = Q();
        String strN = N();
        String language = Locale.getDefault().getLanguage();
        kotlin.jvm.internal.k.e(language, "getDefault().language");
        return O().v1(new GetAuthInfoBean(strR, strQ, str, strN, language));
    }

    public final Observable<BaseResult> z0() {
        return O().o3(new UpdateDeviceTokenBean(null, Q(), R(), null, null, null, 57, null));
    }

    public final Observable<GetEmailSuffixResult> D() {
        return O().D1();
    }

    public final Observable<RecommendColumnContentResult> c0(Integer num, String str, int i, Integer num2, Integer num3, String str2) {
        return O().q2(R(), Q(), N(), num, str, i, num2, num3, str2);
    }

    public final Observable<BindEmailGiftDaysResult> i() {
        return O().P0(R(), Q());
    }

    public final Observable<FilterByContentResult> v(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3) {
        return O().n1(new FilterByContentBean(R(), Q(), N(), str, str2, str3, str4, str5, Integer.valueOf(i), m2.i.a().a, i2, i3));
    }

    public final Observable<FilterGenreResult> w() {
        return O().p1(new FilterGenreBean(R(), Q(), N(), m2.i.a().a));
    }

    public final Observable<GetAreaCodeResult> y() {
        return O().t1(R(), Q());
    }
}
