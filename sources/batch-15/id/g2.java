package id;

import core.request.bean.ActiveBean;
import core.request.bean.AddFavoriteBean;
import core.request.bean.AddSubscribeBean;
import core.request.bean.AllowQRLoginBean;
import core.request.bean.ApkQueryCouponBean;
import core.request.bean.ApkReceiveCouponBean;
import core.request.bean.BindEmailBean;
import core.request.bean.BindEmailGiftDaysBean;
import core.request.bean.BindPhoneBean;
import core.request.bean.BlSearchByContentBean;
import core.request.bean.ChangeBindEmailBean;
import core.request.bean.ChangeBindPhoneBean;
import core.request.bean.CheckVerifiCodeBean;
import core.request.bean.ConfigBean;
import core.request.bean.DelFavoriteBean;
import core.request.bean.DelSubscribeBean;
import core.request.bean.DeleteDevicesBean;
import core.request.bean.EmailResetPwdBean;
import core.request.bean.EpgBean;
import core.request.bean.ExchangeBean;
import core.request.bean.FilterByContentBean;
import core.request.bean.FilterGenreBean;
import core.request.bean.ForceBindBean;
import core.request.bean.FreeTimeBean;
import core.request.bean.GetAreaCodeBean;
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
import core.request.bean.GetQRTokenBean;
import core.request.bean.GetQrResultBean;
import core.request.bean.GetRecommendsBean;
import core.request.bean.GetShelveBean;
import core.request.bean.GetSlbInfoBean;
import core.request.bean.GetSubscribeBean;
import core.request.bean.GetVerifiCodeBean;
import core.request.bean.HeartBeatBean;
import core.request.bean.ItemByPersonBean;
import core.request.bean.LiveSearchBean;
import core.request.bean.LoginBean;
import core.request.bean.LogoutBean;
import core.request.bean.PasswordCheckBean;
import core.request.bean.PasswordSetBean;
import core.request.bean.RestrictedStatusBean;
import core.request.bean.SearchByContentBean;
import core.request.bean.SearchByNameBean;
import core.request.bean.SearchROrPBean;
import core.request.bean.SendEmailVerifyCodeBean;
import core.request.bean.SnTokenBean;
import core.request.bean.StartPlayBTVBean;
import core.request.bean.StartPlayLiveBean;
import core.request.bean.StartPlayVODBean;
import core.request.bean.TerminalAuthBean;
import core.request.bean.UpdateDeviceTokenBean;
import core.request.bean.UpdatePwdBean;
import core.request.bean.UserFeedBackBean;
import core.request.bean.VerifyEmailCodeBean;
import core.request.proxy.bean.GetAllFootballReqParams;
import core.request.proxy.bean.GetAllMatchReqParams;
import core.request.proxy.bean.GetMatchEventReqParams;
import core.request.proxy.bean.GetMatchScoreReqParams;
import core.request.proxy.bean.GetMatchStatReqParams;
import core.request.proxy.bean.GetShelveMatchReqParams;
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
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g2 {
    public static final a c = new a(null);
    private static String d = "";
    private static String e = "";
    private final String a = g2.class.getSimpleName();
    private final f b = f.b.a();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final b e = new b();

        b() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            c3.k kVar = c3.k.a;
            kotlin.jvm.internal.k.e(th, "it");
            if (kVar.j(th)) {
                w2.a.a.w("portal", "key_portal");
            }
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final c e = new c();

        c() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            c3.k kVar = c3.k.a;
            kotlin.jvm.internal.k.e(th, "it");
            if (kVar.j(th)) {
                w2.a.a.w("portal", "key_portal");
            }
        }
    }

    static final class d extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final d e = new d();

        d() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            c3.k kVar = c3.k.a;
            kotlin.jvm.internal.k.e(th, "it");
            if (kVar.j(th)) {
                w2.a.a.w("portal", "key_portal");
            }
        }
    }

    static final class e extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final e e = new e();

        e() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            c3.k kVar = c3.k.a;
            kotlin.jvm.internal.k.e(th, "it");
            if (kVar.j(th)) {
                w2.a.a.w("portal", "key_portal");
            }
        }
    }

    public final Observable<GetSlbInfoBeanResult> y2(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String[] strArr, String str9, final boolean z, String str10, String str11) {
        kotlin.jvm.internal.k.f(str, "userToken");
        kotlin.jvm.internal.k.f(str2, "userId");
        kotlin.jvm.internal.k.f(str3, "portalCode");
        kotlin.jvm.internal.k.f(str4, "hasPay");
        kotlin.jvm.internal.k.f(str5, "identity");
        kotlin.jvm.internal.k.f(str6, "type");
        kotlin.jvm.internal.k.f(str7, "appVer");
        kotlin.jvm.internal.k.f(str8, "lang");
        kotlin.jvm.internal.k.f(strArr, "liveCodeList");
        kotlin.jvm.internal.k.f(str10, "pipFlag");
        kotlin.jvm.internal.k.f(str11, "deviceTag");
        String string = new JSONObject().put("deviceTag", str11).toString();
        kotlin.jvm.internal.k.e(string, "JSONObject().put(\"deviceTag\",deviceTag).toString()");
        final GetSlbInfoBean getSlbInfoBean = new GetSlbInfoBean(str, str2, str4, str5, str3, str6, str7, str8, 1, strArr, string, jd.a.a.h(), str10);
        return jd.c.a.b(getSlbInfoBean, new Function() { // from class: id.t1
            public final Object apply(Object obj) {
                return g2.A2(this.a, getSlbInfoBean, z, (GetSlbInfoBean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable A1(g2 g2Var, ConfigBean configBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(configBean, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(configBean, d, "api/portalCore/config/get", "3des", false, ConfigResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable A2(g2 g2Var, GetSlbInfoBean getSlbInfoBean, boolean z, GetSlbInfoBean getSlbInfoBean2) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(getSlbInfoBean, "$bean");
        kotlin.jvm.internal.k.f(getSlbInfoBean2, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(getSlbInfoBean, d, "api/portalCore/v15/getSlbInfo", "3des", true, GetSlbInfoBeanResult.class, "https", "POST", (1536 & 256) != 0 ? null : map, (1536 & 512) != 0 ? "" : null, (1536 & 1024) != 0 ? "portal" : null, (1536 & 2048) != 0 ? false : z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable B0(g2 g2Var, ActiveBean activeBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(activeBean, "it");
        Observable observableK = g2Var.b.k(activeBean, d, "api/portalCore/v8/active", "3des", true, ActiveResult.class, "https", "POST", (1792 & 256) != 0 ? null : null, (1792 & 512) != 0 ? "" : null, (1792 & 1024) != 0 ? "portal" : null, (1792 & 2048) != 0 ? false : true);
        final b bVar = b.e;
        return observableK.doOnError(new Consumer() { // from class: id.f1
            public final void accept(Object obj) {
                g2.C0(bVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C0(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable C1(g2 g2Var, GetDevicesBean getDevicesBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(getDevicesBean, "it");
        return g2Var.b.k(getDevicesBean, d, "api/portalCore/device-management/getDevice", "3des", true, GetDeviceResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable C2(g2 g2Var, SnTokenBean snTokenBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(snTokenBean, "it");
        Observable observableK = g2Var.b.k(snTokenBean, d, "api/portalCore/v3/snToken", "3des", true, SnTokenResult.class, "https", "POST", (1792 & 256) != 0 ? null : null, (1792 & 512) != 0 ? "" : null, (1792 & 1024) != 0 ? "portal" : null, (1792 & 2048) != 0 ? false : true);
        final c cVar = c.e;
        return observableK.doOnError(new Consumer() { // from class: id.b2
            public final void accept(Object obj) {
                g2.D2(cVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D2(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable E0(g2 g2Var, AddFavoriteBean addFavoriteBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(addFavoriteBean, "it");
        return g2Var.b.k(addFavoriteBean, d, "api/portalCore/v2/addFavorite", "3des", true, AddFavoriteResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable E1(g2 g2Var, String str) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(null, d, "api/portalCore/getEmailSuffix", "3des", true, GetEmailSuffixResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable F2(g2 g2Var, String str, GetSubscribeBean getSubscribeBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$uri");
        kotlin.jvm.internal.k.f(getSubscribeBean, "it");
        return g2Var.b.k(getSubscribeBean, d, str, "3des", true, GetSubscribeResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable G0(g2 g2Var, String str, AddSubscribeBean addSubscribeBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$uri");
        kotlin.jvm.internal.k.f(addSubscribeBean, "it");
        return g2Var.b.k(addSubscribeBean, d, str, "3des", true, AddSubscribeResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable G1(g2 g2Var, String str, HashMap map, EpgBean epgBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$uri");
        kotlin.jvm.internal.k.f(map, "$requestHeaderMap");
        kotlin.jvm.internal.k.f(epgBean, "it");
        return g2Var.b.k(epgBean, d, str, "3des", true, EpgResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable H2(g2 g2Var, GetVerifiCodeBean getVerifiCodeBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(getVerifiCodeBean, "it");
        return g2Var.b.k(getVerifiCodeBean, d, "api/portalCore/getVerifiCode", "3des", true, GetVerifiCodeResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable I0(g2 g2Var, String str, AllowQRLoginBean allowQRLoginBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$uri");
        kotlin.jvm.internal.k.f(allowQRLoginBean, "it");
        return g2Var.b.k(allowQRLoginBean, d, str, "3des", true, BaseResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable I1(g2 g2Var, String str, HashMap map, GetExchangeOrderInfoBean getExchangeOrderInfoBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$uri");
        kotlin.jvm.internal.k.f(map, "$requestHeaderMap");
        kotlin.jvm.internal.k.f(getExchangeOrderInfoBean, "it");
        return g2Var.b.k(getExchangeOrderInfoBean, d, str, "3des", true, GetExchangeOrderInfoResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable J2(g2 g2Var, HeartBeatBean heartBeatBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(heartBeatBean, "it");
        return g2Var.b.k(heartBeatBean, d, "api/portalCore/v5/heartbeat", "3des", true, HeartBeatResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable K0(g2 g2Var, ApkQueryCouponBean apkQueryCouponBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(apkQueryCouponBean, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(apkQueryCouponBean, d, "api/portalCore/apkQueryCoupon", "3des", true, ApkQueryCouponResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable K1(g2 g2Var, GetFavoritesBean getFavoritesBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(getFavoritesBean, "it");
        return g2Var.b.k(getFavoritesBean, d, "api/portalCore/getFavorite", "3des", true, GetFavoritesResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable L2(g2 g2Var, LoginBean loginBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(loginBean, "it");
        Observable observableK = g2Var.b.k(loginBean, d, "api/portalCore/v8/login", "3des", false, LoginResult.class, "https", "POST", (1792 & 256) != 0 ? null : null, (1792 & 512) != 0 ? "" : null, (1792 & 1024) != 0 ? "portal" : null, (1792 & 2048) != 0 ? false : true);
        final d dVar = d.e;
        return observableK.doOnError(new Consumer() { // from class: id.e1
            public final void accept(Object obj) {
                g2.M2(dVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable M0(g2 g2Var, ApkReceiveCouponBean apkReceiveCouponBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(apkReceiveCouponBean, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(apkReceiveCouponBean, d, "api/portalCore/apkReceiveCoupon", "3des", true, ApkReceiveCouponResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable M1(String str, String str2, String str3, String str4, String str5, g2 g2Var, String str6) {
        kotlin.jvm.internal.k.f(str, "$appId");
        kotlin.jvm.internal.k.f(str2, "$match");
        kotlin.jvm.internal.k.f(str3, "$date");
        kotlin.jvm.internal.k.f(str5, "$appLanguage");
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str6, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.o((128 & 1) != 0 ? null : new GetAllFootballReqParams(str, str2, str3, str4, str5), d, "api/portalCore/epg/v3/getFootballMatch", FootballMatchResult.class, (128 & 16) != 0 ? "" : "https", (128 & 32) != 0 ? "" : "GET", map, (128 & 128) != 0 ? "portal" : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M2(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable O0(g2 g2Var, BindEmailBean bindEmailBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(bindEmailBean, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(bindEmailBean, d, "api/portalCore/v2/bindEmail", "3des", true, BaseResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable O1(g2 g2Var, FreeTimeBean freeTimeBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(freeTimeBean, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(freeTimeBean, d, "api/portalCore/v2/getFree", "3des", true, FreeResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable O2(g2 g2Var, LogoutBean logoutBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(logoutBean, "it");
        return g2Var.b.k(logoutBean, d, "api/portalCore/v5/loginOut", "3des", true, LoginResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable Q0(g2 g2Var, String str, HashMap map, BindEmailGiftDaysBean bindEmailGiftDaysBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$uri");
        kotlin.jvm.internal.k.f(map, "$requestHeaderMap");
        kotlin.jvm.internal.k.f(bindEmailGiftDaysBean, "it");
        return g2Var.b.k(bindEmailGiftDaysBean, d, str, "3des", true, BindEmailGiftDaysResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable Q1(g2 g2Var, GetInviteCodeBean getInviteCodeBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(getInviteCodeBean, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(getInviteCodeBean, d, "api/portalCore/v2/getInviteCode", "unencrypted", true, GetInviteCodeResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable Q2(g2 g2Var, String str, HashMap map, PasswordCheckBean passwordCheckBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$uri");
        kotlin.jvm.internal.k.f(map, "$requestHeaderMap");
        kotlin.jvm.internal.k.f(passwordCheckBean, "it");
        return g2Var.b.k(passwordCheckBean, d, str, "3des", true, BaseResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable S0(g2 g2Var, BindPhoneBean bindPhoneBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(bindPhoneBean, "it");
        return g2Var.b.k(bindPhoneBean, d, "api/portalCore/bindPhone", "3des", true, BindPhoneResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable S1(g2 g2Var, ItemByPersonBean itemByPersonBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(itemByPersonBean, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(itemByPersonBean, d, "api/portalCore/getItemByPerson", "3des", true, PersonWorksResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable S2(g2 g2Var, SearchByContentBean searchByContentBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(searchByContentBean, "it");
        return g2Var.b.k(searchByContentBean, d, "api/portalCore/v3/searchByContent", "3des", true, SearchByContentResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable U0(g2 g2Var, SearchByNameBean searchByNameBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(searchByNameBean, "it");
        return g2Var.b.k(searchByNameBean, d, "api/portalCore/blSearchByName", "3des", true, SearchByNameResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable U1(g2 g2Var, GetItemDataBean getItemDataBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(getItemDataBean, "it");
        return g2Var.b.k(getItemDataBean, d, "api/portalCore/v4/getItemData", "3des", true, GetItemDataResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable U2(g2 g2Var, BlSearchByContentBean blSearchByContentBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(blSearchByContentBean, "it");
        return g2Var.b.k(blSearchByContentBean, d, "api/portalCore/blSearchByContent", "3des", true, SearchByContentResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable W0(g2 g2Var, ChangeBindEmailBean changeBindEmailBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(changeBindEmailBean, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(changeBindEmailBean, d, "api/portalCore/v2/changeBindEmail", "3des", true, BaseResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable W1(String str, g2 g2Var, String str2) {
        kotlin.jvm.internal.k.f(str, "$gameId");
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str2, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.o((128 & 1) != 0 ? null : new GetMatchEventReqParams(str), d, "api/portalCore/epg/v2/getLineUps", LineupResult.class, (128 & 16) != 0 ? "" : "https", (128 & 32) != 0 ? "" : "GET", map, (128 & 128) != 0 ? "portal" : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable W2(g2 g2Var, SearchByNameBean searchByNameBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(searchByNameBean, "it");
        return g2Var.b.k(searchByNameBean, d, "api/portalCore/v3/searchByName", "3des", true, SearchByNameResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable Y0(g2 g2Var, ChangeBindPhoneBean changeBindPhoneBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(changeBindPhoneBean, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(changeBindPhoneBean, d, "api/portalCore/changeBindPhone", "3des", true, BaseResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable Y1(g2 g2Var, GetLiveDataBean getLiveDataBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(getLiveDataBean, "it");
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "gzip");
        return g2Var.b.k(getLiveDataBean, d, "api/portalCore/v7/getLiveData", "3des", false, GetLiveDataResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable Y2(g2 g2Var, String str, HashMap map, LiveSearchBean liveSearchBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$uri");
        kotlin.jvm.internal.k.f(map, "$requestHeaderMap");
        kotlin.jvm.internal.k.f(liveSearchBean, "it");
        return g2Var.b.k(liveSearchBean, d, str, "3des", true, GetLiveDataResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable a1(g2 g2Var, ForceBindBean forceBindBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(forceBindBean, "it");
        return g2Var.b.k(forceBindBean, d, "api/portalCore/checkForceBind", "3des", true, CheckForceBindResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable a2(String str, g2 g2Var, String str2) {
        kotlin.jvm.internal.k.f(str, "$gameId");
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str2, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.o((128 & 1) != 0 ? null : new GetMatchEventReqParams(str), d, "api/portalCore/epg/v2/getTeamEvent", MatchEventResult.class, (128 & 16) != 0 ? "" : "https", (128 & 32) != 0 ? "" : "GET", map, (128 & 128) != 0 ? "portal" : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable a3(g2 g2Var, SearchROrPBean searchROrPBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(searchROrPBean, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(searchROrPBean, d, "api/portalCore/searchResourceOrPerson", "3des", true, SearchROrPResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable c1(g2 g2Var, CheckVerifiCodeBean checkVerifiCodeBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(checkVerifiCodeBean, "it");
        return g2Var.b.k(checkVerifiCodeBean, d, "api/portalCore/checkVerifiCode", "3des", true, CheckVerifiCodeResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable c2(String str, String str2, String str3, g2 g2Var, String str4) {
        kotlin.jvm.internal.k.f(str, "$match");
        kotlin.jvm.internal.k.f(str2, "$visitTeamName");
        kotlin.jvm.internal.k.f(str3, "$homeTeamName");
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str4, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.o((128 & 1) != 0 ? null : new GetMatchScoreReqParams(str, str2, str3), d, "api/portalCore/epg/v2/getScoreboard", MatchScoreBoardResult.class, (128 & 16) != 0 ? "" : "https", (128 & 32) != 0 ? "" : "GET", map, (128 & 128) != 0 ? "portal" : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable c3(g2 g2Var, SendEmailVerifyCodeBean sendEmailVerifyCodeBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(sendEmailVerifyCodeBean, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(sendEmailVerifyCodeBean, d, "api/portalCore/v2/sendEmailVerifyCode", "3des", true, BaseResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable e1(g2 g2Var, DelFavoriteBean delFavoriteBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(delFavoriteBean, "it");
        return g2Var.b.k(delFavoriteBean, d, "api/portalCore/v2/delFavorite", "3des", true, DelFavoriteResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable e2(String str, String str2, String str3, g2 g2Var, String str4) {
        kotlin.jvm.internal.k.f(str, "$gameId");
        kotlin.jvm.internal.k.f(str2, "$visitTeamName");
        kotlin.jvm.internal.k.f(str3, "$homeTeamName");
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str4, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.o((128 & 1) != 0 ? null : new GetMatchStatReqParams(str, str2, str3), d, "api/portalCore/epg/v2/getMatchDetail", MatchStatResult.class, (128 & 16) != 0 ? "" : "https", (128 & 32) != 0 ? "" : "GET", map, (128 & 128) != 0 ? "portal" : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable e3(g2 g2Var, String str, HashMap map, PasswordSetBean passwordSetBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$uri");
        kotlin.jvm.internal.k.f(map, "$requestHeaderMap");
        kotlin.jvm.internal.k.f(passwordSetBean, "it");
        return g2Var.b.k(passwordSetBean, d, str, "3des", true, BaseResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable g1(g2 g2Var, String str, DelSubscribeBean delSubscribeBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$uri");
        kotlin.jvm.internal.k.f(delSubscribeBean, "it");
        return g2Var.b.k(delSubscribeBean, d, str, "3des", true, BaseResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable g3(g2 g2Var, StartPlayBTVBean startPlayBTVBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(startPlayBTVBean, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(startPlayBTVBean, d, "api/portalCore/v6/startPlayBTV", "3des", true, StartPlayBTVResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable h2(g2 g2Var, String str, HashMap map, GetOrderInfoBean getOrderInfoBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$uri");
        kotlin.jvm.internal.k.f(map, "$requestHeaderMap");
        kotlin.jvm.internal.k.f(getOrderInfoBean, "it");
        return g2Var.b.k(getOrderInfoBean, d, str, "3des", true, GetOrderInfoResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable i1(g2 g2Var, DeleteDevicesBean deleteDevicesBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(deleteDevicesBean, "it");
        return g2Var.b.k(deleteDevicesBean, d, "api/portalCore/device-management/deleteDevice", "3des", true, BaseResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable i3(g2 g2Var, StartPlayLiveBean startPlayLiveBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(startPlayLiveBean, "it");
        return g2Var.b.k(startPlayLiveBean, d, "api/portalCore/v5/startPlayLive", "3des", true, StartPlayLiveResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable j2(g2 g2Var, String str, HashMap map, GetPackageBean getPackageBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$uri");
        kotlin.jvm.internal.k.f(map, "$requestHeaderMap");
        kotlin.jvm.internal.k.f(getPackageBean, "it");
        return g2Var.b.k(getPackageBean, d, str, "3des", true, GetPackageResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable k1(g2 g2Var, EmailResetPwdBean emailResetPwdBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(emailResetPwdBean, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(emailResetPwdBean, d, "api/portalCore/v4/resetPwd", "3des", true, BaseResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable k3(g2 g2Var, StartPlayVODBean startPlayVODBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(startPlayVODBean, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(startPlayVODBean, d, "api/portalCore/v10/startPlayVOD", "3des", true, StartPlayVODResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable l2(g2 g2Var, GetPersonBean getPersonBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(getPersonBean, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(getPersonBean, d, "api/portalCore/getPerson", "3des", true, PersonResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable m1(g2 g2Var, ExchangeBean exchangeBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(exchangeBean, "it");
        return g2Var.b.k(exchangeBean, d, "api/portalCore/v5/exchange", "3des", false, ExchangeResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable m3(g2 g2Var, TerminalAuthBean terminalAuthBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(terminalAuthBean, "it");
        Observable observableK = g2Var.b.k(terminalAuthBean, d, "api/portalCore/terminalAuth", "3des", true, TerminalAuthResult.class, "https", "POST", (1792 & 256) != 0 ? null : null, (1792 & 512) != 0 ? "" : null, (1792 & 1024) != 0 ? "portal" : null, (1792 & 2048) != 0 ? false : true);
        final e eVar = e.e;
        return observableK.doOnError(new Consumer() { // from class: id.m0
            public final void accept(Object obj) {
                g2.n3(eVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable n2(g2 g2Var, String str, GetQrResultBean getQrResultBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$uri");
        kotlin.jvm.internal.k.f(getQrResultBean, "it");
        return g2Var.b.k(getQrResultBean, d, str, "3des", true, GetQrResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n3(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable o1(g2 g2Var, FilterByContentBean filterByContentBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(filterByContentBean, "it");
        return g2Var.b.k(filterByContentBean, d, "api/portalCore/v3/filterByContent", "3des", true, FilterByContentResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable p2(g2 g2Var, String str, HashMap map, GetQRTokenBean getQRTokenBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$uri");
        kotlin.jvm.internal.k.f(map, "$requestHeaderMap");
        kotlin.jvm.internal.k.f(getQRTokenBean, "it");
        return g2Var.b.k(getQRTokenBean, d, str, "3des", true, GetQrTokenResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable p3(g2 g2Var, UpdateDeviceTokenBean updateDeviceTokenBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(updateDeviceTokenBean, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(updateDeviceTokenBean, d, "api/portalCore/device/updateOrInsert", "3des", true, BaseResult.class, "https", "PUT", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable q1(g2 g2Var, FilterGenreBean filterGenreBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(filterGenreBean, "it");
        return g2Var.b.k(filterGenreBean, d, "api/portalCore/v3/filterGenre", "3des", true, FilterGenreResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable r2(g2 g2Var, GetColumnContentsBean getColumnContentsBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(getColumnContentsBean, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(getColumnContentsBean, d, "api/portalCore/getRecommendColumnContents", "3des", true, RecommendColumnContentResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable r3(g2 g2Var, String str, HashMap map, UpdatePwdBean updatePwdBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$uri");
        kotlin.jvm.internal.k.f(map, "$requestHeaderMap");
        kotlin.jvm.internal.k.f(updatePwdBean, "it");
        return g2Var.b.k(updatePwdBean, d, str, "3des", true, BaseResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable s1(g2 g2Var, String str, String str2, String str3, int i, String str4) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$match");
        kotlin.jvm.internal.k.f(str2, "$gameId");
        kotlin.jvm.internal.k.f(str3, "$appId");
        kotlin.jvm.internal.k.f(str4, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.o((128 & 1) != 0 ? null : new GetAllMatchReqParams(str3, str, str2, i), d, "api/portalCore/epg/v2/getAllMatch", FootballMatchResult.class, (128 & 16) != 0 ? "" : "https", (128 & 32) != 0 ? "" : "GET", map, (128 & 128) != 0 ? "portal" : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable t2(g2 g2Var, GetRecommendsBean getRecommendsBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(getRecommendsBean, "it");
        return g2Var.b.k(getRecommendsBean, d, "api/portalCore/v3/getRecommends", "3des", true, GetRecommendsResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable t3(g2 g2Var, String str, RestrictedStatusBean restrictedStatusBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str, "$uri");
        kotlin.jvm.internal.k.f(restrictedStatusBean, "it");
        return g2Var.b.k(restrictedStatusBean, d, str, "3des", true, BaseResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable u1(g2 g2Var, GetAreaCodeBean getAreaCodeBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(getAreaCodeBean, "it");
        return g2Var.b.k(getAreaCodeBean, d, "api/portalCore/getAreaCode", "3des", true, GetAreaCodeResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable v2(g2 g2Var, GetShelveBean getShelveBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(getShelveBean, "it");
        return g2Var.b.k(getShelveBean, d, "api/portalCore/v3/getShelveData", "3des", true, GetShelveResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable v3(g2 g2Var, UserFeedBackBean userFeedBackBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(userFeedBackBean, "it");
        return g2Var.b.k(userFeedBackBean, d, "api/portalCore/feedback/userFeedBack", "unencrypted", true, UserFeedBackResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable w1(g2 g2Var, GetAuthInfoBean getAuthInfoBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(getAuthInfoBean, "it");
        return g2Var.b.k(getAuthInfoBean, d, "api/portalCore/v9/getAuthInfo", "3des", false, GetAuthInfoResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable x2(String str, g2 g2Var, String str2) {
        kotlin.jvm.internal.k.f(str, "$appId");
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(str2, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.o((128 & 1) != 0 ? null : new GetShelveMatchReqParams(str), d, "api/portalCore/epg/v2/getShelveMatch", ShelveMatchResult.class, (128 & 16) != 0 ? "" : "https", (128 & 32) != 0 ? "" : "GET", map, (128 & 128) != 0 ? "portal" : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable x3(g2 g2Var, VerifyEmailCodeBean verifyEmailCodeBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(verifyEmailCodeBean, "it");
        HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        return g2Var.b.k(verifyEmailCodeBean, d, "api/portalCore/v2/validateVerifyCode", "3des", true, VerifyEmailCodeResult.class, "https", "POST", (3584 & 256) != 0 ? null : map, (3584 & 512) != 0 ? "" : null, (3584 & 1024) != 0 ? "portal" : null, (3584 & 2048) != 0 ? false : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Observable y1(g2 g2Var, GetColumnContentsBean getColumnContentsBean) {
        kotlin.jvm.internal.k.f(g2Var, "this$0");
        kotlin.jvm.internal.k.f(getColumnContentsBean, "it");
        return g2Var.b.k(getColumnContentsBean, d, "api/portalCore/v3/getColumnContents", "3des", true, GetColumnContentsResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    public final Observable<ActiveResult> A0(ActiveBean activeBean, String str) {
        kotlin.jvm.internal.k.f(activeBean, "bean");
        kotlin.jvm.internal.k.f(str, "schedulerType");
        return jd.c.a.a(activeBean, new Function() { // from class: id.o
            public final Object apply(Object obj) {
                return g2.B0(this.a, (ActiveBean) obj);
            }
        }, str);
    }

    public final Observable<GetDeviceResult> B1(GetDevicesBean getDevicesBean) {
        kotlin.jvm.internal.k.f(getDevicesBean, "bean");
        return jd.c.a.b(getDevicesBean, new Function() { // from class: id.c1
            public final Object apply(Object obj) {
                return g2.C1(this.a, (GetDevicesBean) obj);
            }
        });
    }

    public final Observable<SnTokenResult> B2(SnTokenBean snTokenBean, String str) {
        kotlin.jvm.internal.k.f(snTokenBean, "bean");
        kotlin.jvm.internal.k.f(str, "schedulerType");
        return jd.c.a.a(snTokenBean, new Function() { // from class: id.v1
            public final Object apply(Object obj) {
                return g2.C2(this.a, (SnTokenBean) obj);
            }
        }, str);
    }

    public final Observable<AddFavoriteResult> D0(AddFavoriteBean addFavoriteBean) {
        kotlin.jvm.internal.k.f(addFavoriteBean, "bean");
        return jd.c.a.b(addFavoriteBean, new Function() { // from class: id.y0
            public final Object apply(Object obj) {
                return g2.E0(this.a, (AddFavoriteBean) obj);
            }
        });
    }

    public final Observable<GetEmailSuffixResult> D1() {
        return jd.c.a.b("", new Function() { // from class: id.p0
            public final Object apply(Object obj) {
                return g2.E1(this.a, (String) obj);
            }
        });
    }

    public final Observable<GetSubscribeResult> E2(GetSubscribeBean getSubscribeBean) {
        kotlin.jvm.internal.k.f(getSubscribeBean, "bean");
        final String str = "api/portalCore/getSubscribe";
        return jd.c.a.b(getSubscribeBean, new Function() { // from class: id.o0
            public final Object apply(Object obj) {
                return g2.F2(this.a, str, (GetSubscribeBean) obj);
            }
        });
    }

    public final Observable<AddSubscribeResult> F0(AddSubscribeBean addSubscribeBean) {
        kotlin.jvm.internal.k.f(addSubscribeBean, "bean");
        final String str = "api/portalCore/addSubscribe";
        return jd.c.a.b(addSubscribeBean, new Function() { // from class: id.g1
            public final Object apply(Object obj) {
                return g2.G0(this.a, str, (AddSubscribeBean) obj);
            }
        });
    }

    public final Observable<EpgResult> F1(EpgBean epgBean) {
        kotlin.jvm.internal.k.f(epgBean, "bean");
        final HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        final String str = "api/portalCore/v3/getProgram";
        return jd.c.a.b(epgBean, new Function() { // from class: id.s1
            public final Object apply(Object obj) {
                return g2.G1(this.a, str, map, (EpgBean) obj);
            }
        });
    }

    public final Observable<GetVerifiCodeResult> G2(String str, String str2, String str3, String str4, String str5) {
        kotlin.jvm.internal.k.f(str, "phone");
        kotlin.jvm.internal.k.f(str2, "areaCode");
        kotlin.jvm.internal.k.f(str3, "type");
        kotlin.jvm.internal.k.f(str4, "userToken");
        kotlin.jvm.internal.k.f(str5, "userId");
        return jd.c.a.b(new GetVerifiCodeBean(str, str2, str3, str4, str5), new Function() { // from class: id.p1
            public final Object apply(Object obj) {
                return g2.H2(this.a, (GetVerifiCodeBean) obj);
            }
        });
    }

    public final Observable<BaseResult> H0(String str, String str2, String str3, String str4, String str5) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "userToken");
        kotlin.jvm.internal.k.f(str3, "userId");
        kotlin.jvm.internal.k.f(str4, "qrtoken");
        kotlin.jvm.internal.k.f(str5, "isAllow");
        AllowQRLoginBean allowQRLoginBean = new AllowQRLoginBean(str, str2, str3, str4, str5);
        final String str6 = "api/portalCore/qr/allowLogin";
        return jd.c.a.b(allowQRLoginBean, new Function() { // from class: id.x1
            public final Object apply(Object obj) {
                return g2.I0(this.a, str6, (AllowQRLoginBean) obj);
            }
        });
    }

    public final Observable<GetExchangeOrderInfoResult> H1(GetExchangeOrderInfoBean getExchangeOrderInfoBean) {
        kotlin.jvm.internal.k.f(getExchangeOrderInfoBean, "bean");
        final HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        final String str = "api/portalCore/getExchangeOrderInfo";
        return jd.c.a.b(getExchangeOrderInfoBean, new Function() { // from class: id.v0
            public final Object apply(Object obj) {
                return g2.I1(this.a, str, map, (GetExchangeOrderInfoBean) obj);
            }
        });
    }

    public final Observable<HeartBeatResult> I2(HeartBeatBean heartBeatBean) {
        kotlin.jvm.internal.k.f(heartBeatBean, "bean");
        return jd.c.a.b(heartBeatBean, new Function() { // from class: id.d1
            public final Object apply(Object obj) {
                return g2.J2(this.a, (HeartBeatBean) obj);
            }
        });
    }

    public final Observable<ApkQueryCouponResult> J0(ApkQueryCouponBean apkQueryCouponBean) {
        kotlin.jvm.internal.k.f(apkQueryCouponBean, "bean");
        return jd.c.a.b(apkQueryCouponBean, new Function() { // from class: id.l1
            public final Object apply(Object obj) {
                return g2.K0(this.a, (ApkQueryCouponBean) obj);
            }
        });
    }

    public final Observable<GetFavoritesResult> J1(GetFavoritesBean getFavoritesBean) {
        kotlin.jvm.internal.k.f(getFavoritesBean, "bean");
        return jd.c.a.b(getFavoritesBean, new Function() { // from class: id.j1
            public final Object apply(Object obj) {
                return g2.K1(this.a, (GetFavoritesBean) obj);
            }
        });
    }

    public final Observable<LoginResult> K2(LoginBean loginBean, String str) {
        kotlin.jvm.internal.k.f(loginBean, "bean");
        kotlin.jvm.internal.k.f(str, "schedulerType");
        return jd.c.a.a(loginBean, new Function() { // from class: id.i
            public final Object apply(Object obj) {
                return g2.L2(this.a, (LoginBean) obj);
            }
        }, str);
    }

    public final Observable<ApkReceiveCouponResult> L0(ApkReceiveCouponBean apkReceiveCouponBean) {
        kotlin.jvm.internal.k.f(apkReceiveCouponBean, "bean");
        return jd.c.a.b(apkReceiveCouponBean, new Function() { // from class: id.c2
            public final Object apply(Object obj) {
                return g2.M0(this.a, (ApkReceiveCouponBean) obj);
            }
        });
    }

    public final Observable<FootballMatchResult> L1(final String str, final String str2, final String str3, final String str4, final String str5) {
        kotlin.jvm.internal.k.f(str, "appId");
        kotlin.jvm.internal.k.f(str2, "match");
        kotlin.jvm.internal.k.f(str3, "date");
        kotlin.jvm.internal.k.f(str5, "appLanguage");
        return jd.c.a.b("", new Function() { // from class: id.k
            public final Object apply(Object obj) {
                return g2.M1(str, str2, str3, str4, str5, this, (String) obj);
            }
        });
    }

    public final Observable<BaseResult> N0(String str, String str2, String str3, String str4, String str5) {
        kotlin.jvm.internal.k.f(str, "userToken");
        kotlin.jvm.internal.k.f(str2, "userId");
        kotlin.jvm.internal.k.f(str3, "pwd");
        kotlin.jvm.internal.k.f(str4, "email");
        kotlin.jvm.internal.k.f(str5, "type");
        return jd.c.a.b(new BindEmailBean(str4, str5, str3, str, str2), new Function() { // from class: id.d0
            public final Object apply(Object obj) {
                return g2.O0(this.a, (BindEmailBean) obj);
            }
        });
    }

    public final Observable<FreeResult> N1(FreeTimeBean freeTimeBean) {
        kotlin.jvm.internal.k.f(freeTimeBean, "bean");
        return jd.c.a.b(freeTimeBean, new Function() { // from class: id.x
            public final Object apply(Object obj) {
                return g2.O1(this.a, (FreeTimeBean) obj);
            }
        });
    }

    public final Observable<LoginResult> N2(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "userId");
        kotlin.jvm.internal.k.f(str2, "userToken");
        kotlin.jvm.internal.k.f(str3, "schedulerType");
        return jd.c.a.a(new LogoutBean(str, str2), new Function() { // from class: id.q1
            public final Object apply(Object obj) {
                return g2.O2(this.a, (LogoutBean) obj);
            }
        }, str3);
    }

    public final Observable<BindEmailGiftDaysResult> P0(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "userToken");
        kotlin.jvm.internal.k.f(str2, "userId");
        final HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        final String str3 = "api/portalCore/bindEmailGiftDays";
        return jd.c.a.b(new BindEmailGiftDaysBean(str, str2), new Function() { // from class: id.x0
            public final Object apply(Object obj) {
                return g2.Q0(this.a, str3, map, (BindEmailGiftDaysBean) obj);
            }
        });
    }

    public final Observable<GetInviteCodeResult> P1(GetInviteCodeBean getInviteCodeBean) {
        kotlin.jvm.internal.k.f(getInviteCodeBean, "bean");
        return jd.c.a.b(getInviteCodeBean, new Function() { // from class: id.i1
            public final Object apply(Object obj) {
                return g2.Q1(this.a, (GetInviteCodeBean) obj);
            }
        });
    }

    public final Observable<BaseResult> P2(PasswordCheckBean passwordCheckBean) {
        kotlin.jvm.internal.k.f(passwordCheckBean, "bean");
        final HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        final String str = "api/portalCore/pwdCheck";
        return jd.c.a.b(passwordCheckBean, new Function() { // from class: id.j0
            public final Object apply(Object obj) {
                return g2.Q2(this.a, str, map, (PasswordCheckBean) obj);
            }
        });
    }

    public final Observable<BindPhoneResult> R0(String str, String str2, String str3, String str4, String str5, String str6) {
        kotlin.jvm.internal.k.f(str, "phone");
        kotlin.jvm.internal.k.f(str2, "areaCode");
        kotlin.jvm.internal.k.f(str3, "verificationCode");
        kotlin.jvm.internal.k.f(str5, "userId");
        kotlin.jvm.internal.k.f(str6, "userToken");
        return jd.c.a.b(new BindPhoneBean(str, str2, str3, str4, str5, str6), new Function() { // from class: id.m1
            public final Object apply(Object obj) {
                return g2.S0(this.a, (BindPhoneBean) obj);
            }
        });
    }

    public final Observable<PersonWorksResult> R1(ItemByPersonBean itemByPersonBean) {
        kotlin.jvm.internal.k.f(itemByPersonBean, "bean");
        return jd.c.a.b(itemByPersonBean, new Function() { // from class: id.n1
            public final Object apply(Object obj) {
                return g2.S1(this.a, (ItemByPersonBean) obj);
            }
        });
    }

    public final Observable<SearchByContentResult> R2(SearchByContentBean searchByContentBean) {
        kotlin.jvm.internal.k.f(searchByContentBean, "bean");
        return jd.c.a.b(searchByContentBean, new Function() { // from class: id.a0
            public final Object apply(Object obj) {
                return g2.S2(this.a, (SearchByContentBean) obj);
            }
        });
    }

    public final Observable<SearchByNameResult> T0(SearchByNameBean searchByNameBean) {
        kotlin.jvm.internal.k.f(searchByNameBean, "bean");
        return jd.c.a.b(searchByNameBean, new Function() { // from class: id.r0
            public final Object apply(Object obj) {
                return g2.U0(this.a, (SearchByNameBean) obj);
            }
        });
    }

    public final Observable<GetItemDataResult> T1(GetItemDataBean getItemDataBean, String str) {
        kotlin.jvm.internal.k.f(getItemDataBean, "bean");
        kotlin.jvm.internal.k.f(str, "schedulerType");
        return jd.c.a.a(getItemDataBean, new Function() { // from class: id.r1
            public final Object apply(Object obj) {
                return g2.U1(this.a, (GetItemDataBean) obj);
            }
        }, str);
    }

    public final Observable<SearchByContentResult> T2(BlSearchByContentBean blSearchByContentBean) {
        kotlin.jvm.internal.k.f(blSearchByContentBean, "bean");
        return jd.c.a.b(blSearchByContentBean, new Function() { // from class: id.b1
            public final Object apply(Object obj) {
                return g2.U2(this.a, (BlSearchByContentBean) obj);
            }
        });
    }

    public final Observable<BaseResult> V0(String str, String str2, String str3, String str4, String str5) {
        kotlin.jvm.internal.k.f(str, "email");
        kotlin.jvm.internal.k.f(str2, "type");
        kotlin.jvm.internal.k.f(str3, "verifyCode");
        kotlin.jvm.internal.k.f(str4, "userToken");
        kotlin.jvm.internal.k.f(str5, "userId");
        return jd.c.a.b(new ChangeBindEmailBean(str, str2, str3, str4, str5), new Function() { // from class: id.a1
            public final Object apply(Object obj) {
                return g2.W0(this.a, (ChangeBindEmailBean) obj);
            }
        });
    }

    public final Observable<LineupResult> V1(final String str) {
        kotlin.jvm.internal.k.f(str, "gameId");
        return jd.c.a.b("", new Function() { // from class: id.g0
            public final Object apply(Object obj) {
                return g2.W1(str, this, (String) obj);
            }
        });
    }

    public final Observable<SearchByNameResult> V2(SearchByNameBean searchByNameBean) {
        kotlin.jvm.internal.k.f(searchByNameBean, "bean");
        return jd.c.a.b(searchByNameBean, new Function() { // from class: id.s
            public final Object apply(Object obj) {
                return g2.W2(this.a, (SearchByNameBean) obj);
            }
        });
    }

    public final Observable<BaseResult> X0(String str, String str2, String str3, String str4, String str5, String str6) {
        kotlin.jvm.internal.k.f(str, "phone");
        kotlin.jvm.internal.k.f(str2, "areaCode");
        kotlin.jvm.internal.k.f(str3, "verifyCode");
        kotlin.jvm.internal.k.f(str4, "userToken");
        kotlin.jvm.internal.k.f(str5, "userId");
        kotlin.jvm.internal.k.f(str6, "loginType");
        return jd.c.a.b(new ChangeBindPhoneBean(str, str2, str3, str4, str5, str6), new Function() { // from class: id.w0
            public final Object apply(Object obj) {
                return g2.Y0(this.a, (ChangeBindPhoneBean) obj);
            }
        });
    }

    public final Observable<GetLiveDataResult> X1(GetLiveDataBean getLiveDataBean, String str) {
        kotlin.jvm.internal.k.f(getLiveDataBean, "bean");
        kotlin.jvm.internal.k.f(str, "schedulerType");
        return jd.c.a.a(getLiveDataBean, new Function() { // from class: id.w
            public final Object apply(Object obj) {
                return g2.Y1(this.a, (GetLiveDataBean) obj);
            }
        }, str);
    }

    public final Observable<GetLiveDataResult> X2(LiveSearchBean liveSearchBean) {
        kotlin.jvm.internal.k.f(liveSearchBean, "bean");
        final HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        final String str = "api/portalCore/liveSearchByName";
        return jd.c.a.b(liveSearchBean, new Function() { // from class: id.g
            public final Object apply(Object obj) {
                return g2.Y2(this.a, str, map, (LiveSearchBean) obj);
            }
        });
    }

    public final Observable<CheckForceBindResult> Z0(ForceBindBean forceBindBean) {
        kotlin.jvm.internal.k.f(forceBindBean, "forceBindBean");
        return jd.c.a.b(forceBindBean, new Function() { // from class: id.y1
            public final Object apply(Object obj) {
                return g2.a1(this.a, (ForceBindBean) obj);
            }
        });
    }

    public final Observable<MatchEventResult> Z1(final String str) {
        kotlin.jvm.internal.k.f(str, "gameId");
        return jd.c.a.b("", new Function() { // from class: id.l0
            public final Object apply(Object obj) {
                return g2.a2(str, this, (String) obj);
            }
        });
    }

    public final Observable<SearchROrPResult> Z2(SearchROrPBean searchROrPBean) {
        kotlin.jvm.internal.k.f(searchROrPBean, "bean");
        return jd.c.a.b(searchROrPBean, new Function() { // from class: id.z1
            public final Object apply(Object obj) {
                return g2.a3(this.a, (SearchROrPBean) obj);
            }
        });
    }

    public final Observable<CheckVerifiCodeResult> b1(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        kotlin.jvm.internal.k.f(str, "phone");
        kotlin.jvm.internal.k.f(str2, "areaCode");
        kotlin.jvm.internal.k.f(str3, "verificationCode");
        kotlin.jvm.internal.k.f(str4, "type");
        return jd.c.a.b(new CheckVerifiCodeBean(str, str2, str3, str4, str5, str6, str7), new Function() { // from class: id.i0
            public final Object apply(Object obj) {
                return g2.c1(this.a, (CheckVerifiCodeBean) obj);
            }
        });
    }

    public final Observable<MatchScoreBoardResult> b2(final String str, final String str2, final String str3) {
        kotlin.jvm.internal.k.f(str, "match");
        kotlin.jvm.internal.k.f(str2, "visitTeamName");
        kotlin.jvm.internal.k.f(str3, "homeTeamName");
        return jd.c.a.b("", new Function() { // from class: id.k1
            public final Object apply(Object obj) {
                return g2.c2(str, str2, str3, this, (String) obj);
            }
        });
    }

    public final Observable<BaseResult> b3(String str, String str2, String str3, String str4) {
        kotlin.jvm.internal.k.f(str, "email");
        kotlin.jvm.internal.k.f(str2, "type");
        kotlin.jvm.internal.k.f(str3, "userToken");
        kotlin.jvm.internal.k.f(str4, "userId");
        return jd.c.a.b(new SendEmailVerifyCodeBean(str, str2, str3, str4), new Function() { // from class: id.l
            public final Object apply(Object obj) {
                return g2.c3(this.a, (SendEmailVerifyCodeBean) obj);
            }
        });
    }

    public final Observable<DelFavoriteResult> d1(DelFavoriteBean delFavoriteBean) {
        kotlin.jvm.internal.k.f(delFavoriteBean, "bean");
        return jd.c.a.b(delFavoriteBean, new Function() { // from class: id.n0
            public final Object apply(Object obj) {
                return g2.e1(this.a, (DelFavoriteBean) obj);
            }
        });
    }

    public final Observable<MatchStatResult> d2(final String str, final String str2, final String str3) {
        kotlin.jvm.internal.k.f(str, "gameId");
        kotlin.jvm.internal.k.f(str2, "visitTeamName");
        kotlin.jvm.internal.k.f(str3, "homeTeamName");
        return jd.c.a.b("", new Function() { // from class: id.u0
            public final Object apply(Object obj) {
                return g2.e2(str, str2, str3, this, (String) obj);
            }
        });
    }

    public final Observable<BaseResult> d3(PasswordSetBean passwordSetBean) {
        kotlin.jvm.internal.k.f(passwordSetBean, "bean");
        final HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        final String str = "api/portalCore/setPassword";
        return jd.c.a.b(passwordSetBean, new Function() { // from class: id.k0
            public final Object apply(Object obj) {
                return g2.e3(this.a, str, map, (PasswordSetBean) obj);
            }
        });
    }

    public final Observable<BaseResult> f1(DelSubscribeBean delSubscribeBean) {
        kotlin.jvm.internal.k.f(delSubscribeBean, "bean");
        final String str = "api/portalCore/v2/delSubscribe";
        return jd.c.a.b(delSubscribeBean, new Function() { // from class: id.b0
            public final Object apply(Object obj) {
                return g2.g1(this.a, str, (DelSubscribeBean) obj);
            }
        });
    }

    public final Observable<GetNextColumnResult> f2(GetNextColumnBean getNextColumnBean) {
        kotlin.jvm.internal.k.f(getNextColumnBean, "bean");
        return this.b.k(getNextColumnBean, d, "api/portalCore/getNextColumns", "3des", false, GetNextColumnResult.class, "https", "POST", (3840 & 256) != 0 ? null : null, (3840 & 512) != 0 ? "" : null, (3840 & 1024) != 0 ? "portal" : null, (3840 & 2048) != 0 ? false : false);
    }

    public final Observable<StartPlayBTVResult> f3(StartPlayBTVBean startPlayBTVBean) {
        kotlin.jvm.internal.k.f(startPlayBTVBean, "bean");
        return jd.c.a.b(startPlayBTVBean, new Function() { // from class: id.j
            public final Object apply(Object obj) {
                return g2.g3(this.a, (StartPlayBTVBean) obj);
            }
        });
    }

    public final Observable<GetOrderInfoResult> g2(GetOrderInfoBean getOrderInfoBean) {
        kotlin.jvm.internal.k.f(getOrderInfoBean, "bean");
        final HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        final String str = "api/portalCore/package/getOrderInfo";
        return jd.c.a.b(getOrderInfoBean, new Function() { // from class: id.h1
            public final Object apply(Object obj) {
                return g2.h2(this.a, str, map, (GetOrderInfoBean) obj);
            }
        });
    }

    public final Observable<BaseResult> h1(DeleteDevicesBean deleteDevicesBean) {
        kotlin.jvm.internal.k.f(deleteDevicesBean, "bean");
        return jd.c.a.b(deleteDevicesBean, new Function() { // from class: id.s0
            public final Object apply(Object obj) {
                return g2.i1(this.a, (DeleteDevicesBean) obj);
            }
        });
    }

    public final Observable<StartPlayLiveResult> h3(StartPlayLiveBean startPlayLiveBean) {
        kotlin.jvm.internal.k.f(startPlayLiveBean, "bean");
        return jd.c.a.b(startPlayLiveBean, new Function() { // from class: id.h0
            public final Object apply(Object obj) {
                return g2.i3(this.a, (StartPlayLiveBean) obj);
            }
        });
    }

    public final Observable<GetPackageResult> i2(GetPackageBean getPackageBean) {
        kotlin.jvm.internal.k.f(getPackageBean, "bean");
        final HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        final String str = "api/portalCore/package/getPackageCustomization";
        return jd.c.a.b(getPackageBean, new Function() { // from class: id.n
            public final Object apply(Object obj) {
                return g2.j2(this.a, str, map, (GetPackageBean) obj);
            }
        });
    }

    public final Observable<BaseResult> j1(String str, String str2, String str3, String str4, String str5) {
        kotlin.jvm.internal.k.f(str, "email");
        kotlin.jvm.internal.k.f(str2, "password");
        kotlin.jvm.internal.k.f(str3, "verifyCode");
        kotlin.jvm.internal.k.f(str4, "userToken");
        kotlin.jvm.internal.k.f(str5, "userId");
        return jd.c.a.b(new EmailResetPwdBean("3", str, str2, str3, str4, str5), new Function() { // from class: id.q0
            public final Object apply(Object obj) {
                return g2.k1(this.a, (EmailResetPwdBean) obj);
            }
        });
    }

    public final Observable<StartPlayVODResult> j3(StartPlayVODBean startPlayVODBean) {
        kotlin.jvm.internal.k.f(startPlayVODBean, "bean");
        return jd.c.a.b(startPlayVODBean, new Function() { // from class: id.h
            public final Object apply(Object obj) {
                return g2.k3(this.a, (StartPlayVODBean) obj);
            }
        });
    }

    public final Observable<PersonResult> k2(GetPersonBean getPersonBean) {
        kotlin.jvm.internal.k.f(getPersonBean, "bean");
        return jd.c.a.b(getPersonBean, new Function() { // from class: id.o1
            public final Object apply(Object obj) {
                return g2.l2(this.a, (GetPersonBean) obj);
            }
        });
    }

    public final Observable<ExchangeResult> l1(String str, String str2, String str3, String str4) {
        kotlin.jvm.internal.k.f(str, "userToken");
        kotlin.jvm.internal.k.f(str2, "userId");
        kotlin.jvm.internal.k.f(str3, "exchangeCode");
        kotlin.jvm.internal.k.f(str4, "portalCode");
        return jd.c.a.b(new ExchangeBean(str, str2, str3, str4), new Function() { // from class: id.u
            public final Object apply(Object obj) {
                return g2.m1(this.a, (ExchangeBean) obj);
            }
        });
    }

    public final Observable<TerminalAuthResult> l3(TerminalAuthBean terminalAuthBean, String str) {
        kotlin.jvm.internal.k.f(terminalAuthBean, "bean");
        kotlin.jvm.internal.k.f(str, "schedulerType");
        return jd.c.a.a(terminalAuthBean, new Function() { // from class: id.y
            public final Object apply(Object obj) {
                return g2.m3(this.a, (TerminalAuthBean) obj);
            }
        }, str);
    }

    public final Observable<GetQrResult> m2(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "qrtoken");
        final String str3 = "api/portalCore/v5/qr/getResult";
        return jd.c.a.b(new GetQrResultBean(str, str2), new Function() { // from class: id.w1
            public final Object apply(Object obj) {
                return g2.n2(this.a, str3, (GetQrResultBean) obj);
            }
        });
    }

    public final Observable<FilterByContentResult> n1(FilterByContentBean filterByContentBean) {
        kotlin.jvm.internal.k.f(filterByContentBean, "bean");
        return jd.c.a.b(filterByContentBean, new Function() { // from class: id.t0
            public final Object apply(Object obj) {
                return g2.o1(this.a, (FilterByContentBean) obj);
            }
        });
    }

    public final Observable<GetQrTokenResult> o2(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "userToken");
        kotlin.jvm.internal.k.f(str3, "userId");
        GetQRTokenBean getQRTokenBean = new GetQRTokenBean(str, str2, str3);
        final HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        final String str4 = "api/portalCore/qr/token";
        return jd.c.a.b(getQRTokenBean, new Function() { // from class: id.d2
            public final Object apply(Object obj) {
                return g2.p2(this.a, str4, map, (GetQRTokenBean) obj);
            }
        });
    }

    public final Observable<BaseResult> o3(UpdateDeviceTokenBean updateDeviceTokenBean) {
        kotlin.jvm.internal.k.f(updateDeviceTokenBean, "bean");
        return jd.c.a.b(updateDeviceTokenBean, new Function() { // from class: id.t
            public final Object apply(Object obj) {
                return g2.p3(this.a, (UpdateDeviceTokenBean) obj);
            }
        });
    }

    public final Observable<FilterGenreResult> p1(FilterGenreBean filterGenreBean) {
        kotlin.jvm.internal.k.f(filterGenreBean, "bean");
        return jd.c.a.b(filterGenreBean, new Function() { // from class: id.z0
            public final Object apply(Object obj) {
                return g2.q1(this.a, (FilterGenreBean) obj);
            }
        });
    }

    public final Observable<RecommendColumnContentResult> q2(String str, String str2, String str3, Integer num, String str4, int i, Integer num2, Integer num3, String str5) {
        kotlin.jvm.internal.k.f(str, "userToken");
        kotlin.jvm.internal.k.f(str2, "userId");
        kotlin.jvm.internal.k.f(str3, "portalCode");
        return jd.c.a.b(new GetColumnContentsBean(str, str2, str3, num, str4, i, num2, num3, str5), new Function() { // from class: id.e2
            public final Object apply(Object obj) {
                return g2.r2(this.a, (GetColumnContentsBean) obj);
            }
        });
    }

    public final Observable<BaseResult> q3(UpdatePwdBean updatePwdBean) {
        kotlin.jvm.internal.k.f(updatePwdBean, "bean");
        final HashMap map = new HashMap();
        map.put("Cache-Control", "no-store");
        final String str = "api/portalCore/updateBindEmailOrPwd";
        return jd.c.a.b(updatePwdBean, new Function() { // from class: id.r
            public final Object apply(Object obj) {
                return g2.r3(this.a, str, map, (UpdatePwdBean) obj);
            }
        });
    }

    public final Observable<FootballMatchResult> r1(final String str, final String str2, final String str3, final int i) {
        kotlin.jvm.internal.k.f(str, "appId");
        kotlin.jvm.internal.k.f(str2, "match");
        kotlin.jvm.internal.k.f(str3, "gameId");
        return jd.c.a.b("", new Function() { // from class: id.f0
            public final Object apply(Object obj) {
                return g2.s1(this.a, str2, str3, str, i, (String) obj);
            }
        });
    }

    public final Observable<GetRecommendsResult> s2(GetRecommendsBean getRecommendsBean, String str) {
        kotlin.jvm.internal.k.f(getRecommendsBean, "bean");
        kotlin.jvm.internal.k.f(str, "schedulerType");
        return jd.c.a.a(getRecommendsBean, new Function() { // from class: id.a2
            public final Object apply(Object obj) {
                return g2.t2(this.a, (GetRecommendsBean) obj);
            }
        }, str);
    }

    public final Observable<BaseResult> s3(RestrictedStatusBean restrictedStatusBean) {
        kotlin.jvm.internal.k.f(restrictedStatusBean, "bean");
        final String str = "api/portalCore/v2/updateRestrictedStatus";
        return jd.c.a.b(restrictedStatusBean, new Function() { // from class: id.q
            public final Object apply(Object obj) {
                return g2.t3(this.a, str, (RestrictedStatusBean) obj);
            }
        });
    }

    public final Observable<GetAreaCodeResult> t1(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "userToken");
        kotlin.jvm.internal.k.f(str2, "userId");
        return jd.c.a.b(new GetAreaCodeBean(str, str2), new Function() { // from class: id.v
            public final Object apply(Object obj) {
                return g2.u1(this.a, (GetAreaCodeBean) obj);
            }
        });
    }

    public final Observable<GetShelveResult> u2(String str, String str2, String str3, int i, String str4, int i2, int i3, Integer num, int i4) {
        kotlin.jvm.internal.k.f(str, "userToken");
        kotlin.jvm.internal.k.f(str2, "userId");
        kotlin.jvm.internal.k.f(str3, "portalCode");
        kotlin.jvm.internal.k.f(str4, "columnType");
        return jd.c.a.b(new GetShelveBean(str, str2, str3, i, str4, i2, i3, num, Integer.valueOf(i4)), new Function() { // from class: id.c0
            public final Object apply(Object obj) {
                return g2.v2(this.a, (GetShelveBean) obj);
            }
        });
    }

    public final Observable<UserFeedBackResult> u3(UserFeedBackBean userFeedBackBean) {
        kotlin.jvm.internal.k.f(userFeedBackBean, "userFeedBackBean");
        return jd.c.a.b(userFeedBackBean, new Function() { // from class: id.m
            public final Object apply(Object obj) {
                return g2.v3(this.a, (UserFeedBackBean) obj);
            }
        });
    }

    public final Observable<GetAuthInfoResult> v1(GetAuthInfoBean getAuthInfoBean) {
        kotlin.jvm.internal.k.f(getAuthInfoBean, "bean");
        return jd.c.a.b(getAuthInfoBean, new Function() { // from class: id.p
            public final Object apply(Object obj) {
                return g2.w1(this.a, (GetAuthInfoBean) obj);
            }
        });
    }

    public final Observable<ShelveMatchResult> w2(final String str) {
        kotlin.jvm.internal.k.f(str, "appId");
        return jd.c.a.b("", new Function() { // from class: id.z
            public final Object apply(Object obj) {
                return g2.x2(str, this, (String) obj);
            }
        });
    }

    public final Observable<VerifyEmailCodeResult> w3(String str, String str2, String str3, String str4, String str5) {
        kotlin.jvm.internal.k.f(str, "type");
        kotlin.jvm.internal.k.f(str2, "email");
        kotlin.jvm.internal.k.f(str3, "verifyCode");
        kotlin.jvm.internal.k.f(str4, "userToken");
        kotlin.jvm.internal.k.f(str5, "userId");
        return jd.c.a.b(new VerifyEmailCodeBean(str, str2, str3, str4, str5), new Function() { // from class: id.f2
            public final Object apply(Object obj) {
                return g2.x3(this.a, (VerifyEmailCodeBean) obj);
            }
        });
    }

    public final Observable<GetColumnContentsResult> x1(GetColumnContentsBean getColumnContentsBean, String str) {
        kotlin.jvm.internal.k.f(getColumnContentsBean, "bean");
        kotlin.jvm.internal.k.f(str, "schedulerType");
        return jd.c.a.a(getColumnContentsBean, new Function() { // from class: id.u1
            public final Object apply(Object obj) {
                return g2.y1(this.a, (GetColumnContentsBean) obj);
            }
        }, str);
    }

    public final Observable<ConfigResult> z1(ConfigBean configBean) {
        kotlin.jvm.internal.k.f(configBean, "configBean");
        return jd.c.a.b(configBean, new Function() { // from class: id.e0
            public final Object apply(Object obj) {
                return g2.A1(this.a, (ConfigBean) obj);
            }
        });
    }
}
