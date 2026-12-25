package cd;

import core.request.result.ActiveResult;
import core.request.result.AddFavoriteResult;
import core.request.result.AddSubscribeResult;
import core.request.result.ApkQueryCouponResult;
import core.request.result.ApkReceiveCouponResult;
import core.request.result.BaseResult;
import core.request.result.BaseTimeResult;
import core.request.result.BindEmailGiftDaysResult;
import core.request.result.BindPhoneResult;
import core.request.result.CheckForceBindResult;
import core.request.result.CheckVerifiCodeResult;
import core.request.result.ConfigResult;
import core.request.result.DelFavoriteResult;
import core.request.result.EpgResult;
import core.request.result.ExchangeResult;
import core.request.result.FeedBackContactResult;
import core.request.result.FilterByContentResult;
import core.request.result.FilterGenreResult;
import core.request.result.FootballMatchResult;
import core.request.result.FreeResult;
import core.request.result.GetAllbackProgramResult;
import core.request.result.GetAreaCodeResult;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetColumnContentsResult;
import core.request.result.GetColumnRecommendsResult;
import core.request.result.GetDeviceResult;
import core.request.result.GetEmailSuffixResult;
import core.request.result.GetExchangeOrderInfoResult;
import core.request.result.GetFavoritesResult;
import core.request.result.GetHomeResult;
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
import core.request.result.PropertiesInfoResult;
import core.request.result.RecommendColumnContentResult;
import core.request.result.RegisterResult;
import core.request.result.SearchByContentResult;
import core.request.result.SearchByNameResult;
import core.request.result.SearchROrPResult;
import core.request.result.ShelveMatchResult;
import core.request.result.SnTokenResult;
import core.request.result.StartPlayBTVResult;
import core.request.result.StartPlayLiveResult;
import core.request.result.StartPlayVODResult;
import core.request.result.TerminalAuthResult;
import core.request.result.UnBindEmailResult;
import core.request.result.UserFeedBackResult;
import core.request.result.VerifyEmailCodeResult;
import ff.f;
import ff.k;
import ff.o;
import ff.p;
import ff.s;
import ff.t;
import ff.w;
import io.reactivex.Observable;
import okhttp3.ResponseBody;
import retrofit2.Call;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface a {
    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/pwdCheck")
    Observable<BaseResult> A(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8", "needEncrypt:false"})
    @o("{agreement}://{ip}/api/portalCore/v2/getInviteCode")
    Observable<GetInviteCodeResult> A0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/bindPhone")
    Observable<BindPhoneResult> B(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/blSearchByContent")
    Observable<SearchByContentResult> B0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v3/getColumnContents")
    Observable<GetColumnContentsResult> C(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/unBindEmail")
    Observable<UnBindEmailResult> C0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @f("{agreement}://{ip}/api/portalCore/epg/v2/getLineUps")
    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8", "needEncrypt:false"})
    Observable<LineupResult> D(@s("agreement") String str, @s("ip") String str2, @t("gameId") String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/getEmailSuffix")
    Observable<GetEmailSuffixResult> D0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8", "ProcessResult:false"})
    @o("{agreement}://{ip}/api/portalCore/v6/getLiveData")
    Observable<GetLiveDataResult> E(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v2/changeBindEmail")
    Observable<BaseResult> E0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/getAreaCode")
    Observable<GetAreaCodeResult> F(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @f("{agreement}://{ip}/api/portalCore/epg/v2/getAllMatch")
    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8", "needEncrypt:false"})
    Observable<FootballMatchResult> F0(@s("agreement") String str, @s("ip") String str2, @t("appId") String str3, @t("match") String str4, @t("gameId") String str5, @t("pageSize") int i);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v3/filterGenre")
    Observable<FilterGenreResult> G(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v4/startPlayLive")
    Observable<StartPlayLiveResult> G0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8", "ProcessResult:false"})
    @o("{agreement}://{ip}/api/portalCore/getNextColumns")
    Observable<GetNextColumnResult> H(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/setPassword")
    Observable<BaseResult> H0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/package/getOrderInfo")
    Observable<GetOrderInfoResult> I(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @f("{protocol}://{ip}/epg/v3/live/app/utc{timezone}/{portalcore}")
    @w
    Call<ResponseBody> I0(@s("protocol") String str, @s("ip") String str2, @s("timezone") String str3, @s("portalcore") String str4, @t("md5") String str5);

    @p("{agreement}://{ip}/api/portalCore/device/updateOrInsert")
    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    Observable<BaseResult> J(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/getRecommendColumnContents")
    Observable<RecommendColumnContentResult> J0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v10/startPlayVOD")
    Call<StartPlayVODResult> K(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/getPropertiesInfo")
    Observable<PropertiesInfoResult> K0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/getSubscribe")
    Observable<GetSubscribeResult> L(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/addSubscribe")
    Observable<AddSubscribeResult> L0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v3/getRecommends")
    Observable<GetRecommendsResult> M(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-type:application/json;charset=utf-8", "ProcessResult:false"})
    @o("{agreement}://{ip}/api/portalCore/v8/login")
    Observable<LoginResult> M0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v2/getFree")
    Observable<FreeResult> N(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v2/addFavorite")
    Observable<AddFavoriteResult> N0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/getAllbackProgram")
    Observable<GetAllbackProgramResult> O(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v3/getProgram")
    Observable<EpgResult> O0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @f("{agreement}://{ip}/api/portalCore/epg/v2/getShelveMatch")
    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8", "needEncrypt:false"})
    Observable<ShelveMatchResult> P(@s("agreement") String str, @s("ip") String str2, @t("appId") String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8", "ProcessResult:false"})
    @o("{agreement}://{ip}/api/portalCore/config/get")
    Observable<ConfigResult> P0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v8/active")
    Observable<ActiveResult> Q(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v6/startPlayBTV")
    Observable<StartPlayBTVResult> Q0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @f("{agreement}://{ip}/api/portalCore/epg/v2/getScoreboard")
    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8", "needEncrypt:false"})
    Observable<MatchScoreBoardResult> R(@s("agreement") String str, @s("ip") String str2, @t("match") String str3, @t("teamAName") String str4, @t("teamBName") String str5);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/apkReceiveCoupon")
    Observable<ApkReceiveCouponResult> S(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @f("{agreement}://{ip}/api/portalCore/epg/v2/getTeamEvent")
    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8", "needEncrypt:false"})
    Observable<MatchEventResult> T(@s("agreement") String str, @s("ip") String str2, @t("gameId") String str3);

    @k({"Content-Type:application/json;charset=utf-8", "ProcessResult:false"})
    @o("{agreement}://{ip}/api/portalCore/v5/exchange")
    Observable<ExchangeResult> U(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v10/startPlayVOD")
    Observable<StartPlayVODResult> V(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v3/getColumnRecommendResource")
    Observable<GetColumnRecommendsResult> W(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/updateBindEmailOrPwd")
    Observable<BaseResult> X(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @f("{agreement}://{ip}/api/portalCore/epg/v3/getFootballMatch")
    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8", "needEncrypt:false"})
    Observable<FootballMatchResult> Y(@s("agreement") String str, @s("ip") String str2, @t("appId") String str3, @t("match") String str4, @t("date") String str5, @t("gameId") String str6, @t("appLanguage") String str7);

    @k({"Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/getVerifiCode")
    Observable<GetVerifiCodeResult> Z(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v14/getSlbInfo")
    Observable<GetSlbInfoBeanResult> a0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8", "needEncrypt:false"})
    @o("{agreement}://{ip}/api/portalCore/feedback/getCustomerService")
    Observable<FeedBackContactResult> b0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v3/snToken")
    Observable<SnTokenResult> c0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/getPerson")
    Observable<PersonResult> d(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/checkVerifiCode")
    Observable<CheckVerifiCodeResult> d0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/bindEmailGiftDays")
    Observable<BindEmailGiftDaysResult> e0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v4/getItemData")
    Observable<GetItemDataResult> f(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/blSearchByName")
    Observable<SearchByNameResult> f0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/getExchangeOrderInfo")
    Observable<GetExchangeOrderInfoResult> g(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8", "ProcessResult:false"})
    @o("{agreement}://{ip}/api/portalCore/v9/getAuthInfo")
    Observable<GetAuthInfoResult> g0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v2/bindEmail")
    Observable<BaseResult> h(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/getItemByPerson")
    Observable<PersonWorksResult> h0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/device-management/deleteDevice")
    Observable<BaseResult> i(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v2/updateRestrictedStatus")
    Observable<BaseResult> i0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/apkQueryCoupon")
    Observable<ApkQueryCouponResult> j(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/terminalAuth")
    Observable<TerminalAuthResult> j0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8", "ProcessResult:false"})
    @o("{agreement}://{ip}/api/portalCore/getHome")
    Observable<GetHomeResult> k(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/qr/token")
    Observable<GetQrTokenResult> k0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v5/loginOut")
    Observable<LoginResult> l(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @f("{agreement}://{ip}/api/portalCore/epg/v4/getNearestMatch")
    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8", "needEncrypt:false"})
    Observable<FootballMatchResult> l0(@s("agreement") String str, @s("ip") String str2, @t("appId") String str3, @t("pageSize") int i, @t("appLanguage") String str4);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/package/getPackageCustomization")
    Observable<GetPackageResult> m(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/emailResetPassNotice")
    Observable<BaseResult> m0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/delSubscribe")
    Observable<BaseResult> n(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/checkForceBind")
    Observable<CheckForceBindResult> n0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v3/searchByContent")
    Observable<SearchByContentResult> o(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v2/sendEmailVerifyCode")
    Observable<BaseResult> o0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v2/unBind")
    Observable<BaseResult> p(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v5/heartbeat")
    Observable<HeartBeatResult> p0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v3/filterByContent")
    Observable<FilterByContentResult> q(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/searchResourceOrPerson")
    Observable<SearchROrPResult> q0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/changeBindPhone")
    Observable<BaseResult> r(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-type:application/json;charset=utf-8", "needEncrypt:false"})
    @o("{agreement}://{ip}/api/portalCore/feedback/userFeedBack")
    Observable<UserFeedBackResult> r0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v15/getSlbInfo")
    Observable<GetSlbInfoBeanResult> s(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/liveSearchByName")
    Observable<GetLiveDataResult> s0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @f("{protocol}://{ip}/epg/v2/live/app/utc{timezone}/{liveType}")
    @k({"NoLog:true"})
    @w
    Call<ResponseBody> t(@s("protocol") String str, @s("ip") String str2, @s("timezone") String str3, @s("liveType") int i, @t("md5") String str4);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v4/resetPwd")
    Observable<BaseResult> t0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @f("{agreement}://{ip}/api/portalCore/epg/v2/getMatchDetail")
    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8", "needEncrypt:false"})
    Observable<MatchStatResult> u(@s("agreement") String str, @s("ip") String str2, @t("gameId") String str3, @t("teamAName") String str4, @t("teamBName") String str5);

    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v2/validateVerifyCode")
    Observable<VerifyEmailCodeResult> u0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/qr/allowLogin")
    Observable<BaseResult> v(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @f("{agreement}://{ip}/api/portalCore/epg/v5/getNearestMatch")
    @k({"Cache-Control:no-store;Content-type:application/json;charset=utf-8", "needEncrypt:false"})
    Observable<FootballMatchResult> v0(@s("agreement") String str, @s("ip") String str2, @t("appId") String str3, @t("pageSize") int i);

    @k({"Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v5/qr/getResult")
    Observable<GetQrResult> w(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/getBaseTime")
    Observable<BaseTimeResult> w0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/device-management/getDevice")
    Observable<GetDeviceResult> x(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/delFavorite")
    Observable<DelFavoriteResult> x0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v3/getShelveData")
    Observable<GetShelveResult> y(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/v3/searchByName")
    Observable<SearchByNameResult> y0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/register")
    Observable<RegisterResult> z(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);

    @k({"Content-Type:application/json;charset=utf-8"})
    @o("{agreement}://{ip}/api/portalCore/getFavorite")
    Observable<GetFavoritesResult> z0(@s("agreement") String str, @s("ip") String str2, @ff.a String str3);
}
