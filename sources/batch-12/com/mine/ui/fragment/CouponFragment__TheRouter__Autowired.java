package com.mine.ui.fragment;

import androidx.annotation.Keep;
import ob.i;
import s8.f;
import sb.b;
import wb.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Keep
public class CouponFragment__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.2.1.";
    public static final String THEROUTER_APT_VERSION = "1.2.1";

    public static void autowiredInject(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            for (a aVar : i.h()) {
                try {
                    Boolean bool = (Boolean) aVar.a("boolean", fVar, new b("boolean", "isFromHome", 0, "", "com.mine.ui.fragment.CouponFragment", "isFromHome", false, "No desc."));
                    if (bool != null) {
                        fVar.D0 = bool.booleanValue();
                    }
                } catch (Exception e) {
                    if (i.o()) {
                        e.printStackTrace();
                    }
                }
                try {
                    String str = (String) aVar.a("java.lang.String", fVar, new b("java.lang.String", "couponIdList", 0, "", "com.mine.ui.fragment.CouponFragment", "couponIdJson", false, "No desc."));
                    if (str != null) {
                        fVar.C0 = str;
                    }
                } catch (Exception e2) {
                    if (i.o()) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }
}
