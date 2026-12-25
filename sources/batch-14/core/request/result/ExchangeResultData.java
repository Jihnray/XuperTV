package core.request.result;

import android.util.Log;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import kd.b;
import kotlin.jvm.internal.k;
import me.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ExchangeResultData implements Serializable {
    private Integer assAuthDays;
    private List<AuthInfoList> authInfoList;
    private Integer authTime;
    private String codeInvalidTime;
    private String exchangeDate;
    private boolean isChangOffservice;
    private boolean isChangeExchange;
    private String offserviceDate;
    private Integer type;
    private String userName;
    private final String dateFormat1 = "yyyy-MM-dd HH:mm:ss";
    private final String dateFormat2 = "yyyy-MM-dd";
    private final SimpleDateFormat formatResult = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private final String TAG = "ExchangeResultData";

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExchangeResultData copy$default(ExchangeResultData exchangeResultData, List list, Integer num, Integer num2, String str, Integer num3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = exchangeResultData.authInfoList;
        }
        if ((i & 2) != 0) {
            num = exchangeResultData.type;
        }
        Integer num4 = num;
        if ((i & 4) != 0) {
            num2 = exchangeResultData.authTime;
        }
        Integer num5 = num2;
        if ((i & 8) != 0) {
            str = exchangeResultData.userName;
        }
        String str2 = str;
        if ((i & 16) != 0) {
            num3 = exchangeResultData.assAuthDays;
        }
        return exchangeResultData.copy(list, num4, num5, str2, num3);
    }

    private final String getDateFormatByLang() {
        return "HH:mm:ss dd-MM-yyyy";
    }

    public final List<AuthInfoList> component1() {
        return this.authInfoList;
    }

    public final Integer component2() {
        return this.type;
    }

    public final Integer component3() {
        return this.authTime;
    }

    public final String component4() {
        return this.userName;
    }

    public final Integer component5() {
        return this.assAuthDays;
    }

    public final ExchangeResultData copy(List<AuthInfoList> list, Integer num, Integer num2, String str, Integer num3) {
        return new ExchangeResultData(list, num, num2, str, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExchangeResultData)) {
            return false;
        }
        ExchangeResultData exchangeResultData = (ExchangeResultData) obj;
        return k.a(this.authInfoList, exchangeResultData.authInfoList) && k.a(this.type, exchangeResultData.type) && k.a(this.authTime, exchangeResultData.authTime) && k.a(this.userName, exchangeResultData.userName) && k.a(this.assAuthDays, exchangeResultData.assAuthDays);
    }

    public int hashCode() {
        List<AuthInfoList> list = this.authInfoList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.type;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.authTime;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.userName;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.assAuthDays;
        return iHashCode4 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "ExchangeResultData(authInfoList=" + this.authInfoList + ", type=" + this.type + ", authTime=" + this.authTime + ", userName=" + this.userName + ", assAuthDays=" + this.assAuthDays + ')';
    }

    public final Integer getAssAuthDays() {
        return this.assAuthDays;
    }

    public final List<AuthInfoList> getAuthInfoList() {
        return this.authInfoList;
    }

    public final Integer getAuthTime() {
        return this.authTime;
    }

    public final String getCodeInvalidTime() {
        String str = this.codeInvalidTime;
        if (str == null) {
            return null;
        }
        try {
            if ((str.length() > 0) && !this.isChangeExchange) {
                this.isChangeExchange = true;
                if (!l.h(b.d(), "GMT+00:00", true) && !l.h(b.d(), "UTC+00:00", true)) {
                    Date dateF = b.f(this.formatResult.format(this.formatResult.parse(this.codeInvalidTime)), "GMT+0", this.dateFormat1);
                    if (dateF != null) {
                        this.codeInvalidTime = new SimpleDateFormat(getDateFormatByLang()).format(dateF);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return this.codeInvalidTime;
    }

    public final String getExchangeDate() {
        String str = this.exchangeDate;
        if (str == null) {
            return null;
        }
        try {
            if ((str.length() > 0) && !this.isChangeExchange) {
                this.isChangeExchange = true;
                if (!l.h(b.d(), "GMT+00:00", true) && !l.h(b.d(), "UTC+00:00", true)) {
                    Date dateF = b.f(this.formatResult.format(this.formatResult.parse(this.exchangeDate)), "GMT+0", this.dateFormat1);
                    if (dateF != null) {
                        this.exchangeDate = new SimpleDateFormat(getDateFormatByLang()).format(dateF);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return this.exchangeDate;
    }

    public final String getOffserviceDate() {
        Date dateF;
        String str = this.offserviceDate;
        if (str == null) {
            return null;
        }
        try {
            if ((str.length() > 0) && !this.isChangOffservice) {
                this.isChangOffservice = true;
                Date date = this.formatResult.parse(this.offserviceDate);
                Log.d(this.TAG, "时区转换前offservice_date= " + this.offserviceDate);
                if (!l.h(b.d(), "GMT+00:00", true) && !l.h(b.d(), "UTC+00:00", true) && (dateF = b.f(this.formatResult.format(date), "GMT+0", this.dateFormat1)) != null) {
                    this.offserviceDate = new SimpleDateFormat(getDateFormatByLang()).format(dateF);
                }
            }
        } catch (Exception unused) {
        }
        return this.offserviceDate;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final void setAssAuthDays(Integer num) {
        this.assAuthDays = num;
    }

    public final void setAuthInfoList(List<AuthInfoList> list) {
        this.authInfoList = list;
    }

    public final void setAuthTime(Integer num) {
        this.authTime = num;
    }

    public final void setCodeInvalidTime(String str) {
        this.codeInvalidTime = str;
    }

    public final void setExchangeDate(String str) {
        this.exchangeDate = str;
    }

    public final void setOffserviceDate(String str) {
        this.offserviceDate = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setUserName(String str) {
        this.userName = str;
    }

    public ExchangeResultData(List<AuthInfoList> list, Integer num, Integer num2, String str, Integer num3) {
        this.authInfoList = list;
        this.type = num;
        this.authTime = num2;
        this.userName = str;
        this.assAuthDays = num3;
    }
}
