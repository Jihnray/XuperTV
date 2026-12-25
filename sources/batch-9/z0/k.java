package z0;

import android.text.TextUtils;
import com.bigbee.bean.CommonParamBean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k {
    public static final k a = new k();
    private static final String b = k.class.getSimpleName();
    private static CommonParamBean c = new CommonParamBean();

    private k() {
    }

    public final CommonParamBean a() {
        return c;
    }

    public final void b(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        kotlin.jvm.internal.k.f(str, "appId");
        kotlin.jvm.internal.k.f(str2, "appVer");
        kotlin.jvm.internal.k.f(str3, "sysVer");
        kotlin.jvm.internal.k.f(str4, "model");
        kotlin.jvm.internal.k.f(str5, "macAddr");
        kotlin.jvm.internal.k.f(str6, "reserve1");
        kotlin.jvm.internal.k.f(str7, "sn");
        c.setAppId(str);
        c.setAppVer(str2);
        c.setSysVer(str3);
        c.setModel(str4);
        c.setMacAddr(str5);
        c.setReserve1(str6);
        c.setSn(str7);
    }

    public final void c(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        kotlin.jvm.internal.k.f(str, "appId");
        kotlin.jvm.internal.k.f(str2, "appVer");
        kotlin.jvm.internal.k.f(str3, "sysVer");
        kotlin.jvm.internal.k.f(str4, "model");
        kotlin.jvm.internal.k.f(str5, "macAddr");
        kotlin.jvm.internal.k.f(str6, "reserve1");
        kotlin.jvm.internal.k.f(str7, "sn");
        kotlin.jvm.internal.k.f(str8, "userId");
        kotlin.jvm.internal.k.f(str9, "userName");
        b(str, str2, str3, str4, str5, str6, str7);
        c.setUserId(str8);
        c.setUserName(str9);
    }

    public final void d(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "userId");
        kotlin.jvm.internal.k.f(str2, "sn");
        c.setUserId(str);
        c.setSn(str2);
    }

    public final void e(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "userName");
        c.setUserName(str);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        c.setUserId(str2);
    }
}
