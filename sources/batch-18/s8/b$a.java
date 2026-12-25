package s8;

import com.module.event.LoginSuccessRequestDataEvent;
import core.request.result.GetAuthInfoResult;
import core.request.result.GetAuthInfoResultData;
import core.request.result.LoginResult;
import core.request.result.LoginResultData;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class b$a extends kotlin.jvm.internal.l implements ee.l<LoginResult, td.t> {
    final /* synthetic */ b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    b$a(b bVar) {
        super(1);
        this.e = bVar;
    }

    public final void b(LoginResult loginResult) {
        String bindMail;
        String bindMobile;
        String hasPay;
        String restrictedStatus;
        String hasPwd;
        String getFreeAuthFlag;
        LoginResultData data;
        LoginResultData data2;
        LoginResultData data3;
        LoginResultData data4;
        LoginResultData data5;
        LoginResultData data6;
        LoginResultData data7;
        LoginResultData data8;
        LoginResultData data9;
        LoginResultData data10;
        LoginResultData data11;
        LoginResultData data12;
        LoginResultData data13;
        LoginResultData data14;
        LoginResultData data15;
        LoginResultData data16;
        LoginResultData data17;
        LoginResultData data18;
        LoginResultData data19;
        LoginResultData data20;
        LoginResultData data21;
        LoginResultData data22;
        LoginResultData data23;
        LoginResultData data24;
        LoginResultData data25;
        String chargeFlag = null;
        List authInfoList = (loginResult == null || (data25 = loginResult.getData()) == null) ? null : data25.getAuthInfoList();
        if (loginResult == null || (data24 = loginResult.getData()) == null || (bindMail = data24.getBindMail()) == null) {
            bindMail = "0";
        }
        if (loginResult == null || (data23 = loginResult.getData()) == null || (bindMobile = data23.getBindMobile()) == null) {
            bindMobile = "0";
        }
        if (loginResult == null || (data22 = loginResult.getData()) == null || (hasPay = data22.getHasPay()) == null) {
            hasPay = "0";
        }
        if (loginResult == null || (data21 = loginResult.getData()) == null || (restrictedStatus = data21.getRestrictedStatus()) == null) {
            restrictedStatus = "0";
        }
        String childLockPwd = (loginResult == null || (data20 = loginResult.getData()) == null) ? null : data20.getChildLockPwd();
        if (loginResult == null || (data19 = loginResult.getData()) == null || (hasPwd = data19.getHasPwd()) == null) {
            hasPwd = "0";
        }
        String nowTime = (loginResult == null || (data18 = loginResult.getData()) == null) ? null : data18.getNowTime();
        String tips = (loginResult == null || (data17 = loginResult.getData()) == null) ? null : data17.getTips();
        String type = (loginResult == null || (data16 = loginResult.getData()) == null) ? null : data16.getType();
        int remainingDays = (loginResult == null || (data15 = loginResult.getData()) == null) ? 0 : data15.getRemainingDays();
        String qrcodeMessage = (loginResult == null || (data14 = loginResult.getData()) == null) ? null : data14.getQrcodeMessage();
        String qrcodeDisplay = (loginResult == null || (data13 = loginResult.getData()) == null) ? null : data13.getQrcodeDisplay();
        String payCoreAddress = (loginResult == null || (data12 = loginResult.getData()) == null) ? null : data12.getPayCoreAddress();
        String userType = (loginResult == null || (data11 = loginResult.getData()) == null) ? null : data11.getUserType();
        String userIdentity = (loginResult == null || (data10 = loginResult.getData()) == null) ? null : data10.getUserIdentity();
        if (loginResult == null || (data9 = loginResult.getData()) == null || (getFreeAuthFlag = data9.getGetFreeAuthFlag()) == null) {
            getFreeAuthFlag = "no";
        }
        String str = getFreeAuthFlag;
        String getFreeAuthDays = (loginResult == null || (data8 = loginResult.getData()) == null) ? null : data8.getGetFreeAuthDays();
        String hasFreeAuth = (loginResult == null || (data7 = loginResult.getData()) == null) ? null : data7.getHasFreeAuth();
        String showFlag = (loginResult == null || (data6 = loginResult.getData()) == null) ? null : data6.getShowFlag();
        String showType = (loginResult == null || (data5 = loginResult.getData()) == null) ? null : data5.getShowType();
        String renewFlag = (loginResult == null || (data4 = loginResult.getData()) == null) ? null : data4.getRenewFlag();
        String playlistUrl = (loginResult == null || (data3 = loginResult.getData()) == null) ? null : data3.getPlaylistUrl();
        String areaFlag = (loginResult == null || (data2 = loginResult.getData()) == null) ? null : data2.getAreaFlag();
        if (loginResult != null && (data = loginResult.getData()) != null) {
            chargeFlag = data.getChargeFlag();
        }
        ab.a.a.o(new GetAuthInfoResult("", "", new GetAuthInfoResultData(authInfoList, bindMail, bindMobile, hasPay, restrictedStatus, childLockPwd, hasPwd, nowTime, tips, type, remainingDays, qrcodeMessage, qrcodeDisplay, payCoreAddress, userType, userIdentity, str, getFreeAuthDays, hasFreeAuth, showFlag, showType, renewFlag, playlistUrl, areaFlag, chargeFlag)));
        ((m8.c) this.e.u9()).b0();
        this.e.g();
        re.c.d().m(new LoginSuccessRequestDataEvent(true, false, null, 6, null));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((LoginResult) obj);
        return td.t.a;
    }
}
