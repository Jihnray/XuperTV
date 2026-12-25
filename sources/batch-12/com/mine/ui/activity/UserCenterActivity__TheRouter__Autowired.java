package com.mine.ui.activity;

import androidx.annotation.Keep;
import ob.i;
import sb.b;
import wb.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Keep
public class UserCenterActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.2.1.";
    public static final String THEROUTER_APT_VERSION = "1.2.1";

    public static void autowiredInject(Object obj) {
        if (obj instanceof UserCenterActivity) {
            UserCenterActivity userCenterActivity = (UserCenterActivity) obj;
            for (a aVar : i.h()) {
                try {
                    Boolean bool = (Boolean) aVar.a("boolean", userCenterActivity, new b("boolean", "needPerformCrSwitch", 0, "", "com.mine.ui.activity.UserCenterActivity", "needPerformCrSwitch", false, "No desc."));
                    if (bool != null) {
                        userCenterActivity.I = bool.booleanValue();
                    }
                } catch (Exception e) {
                    if (i.o()) {
                        e.printStackTrace();
                    }
                }
                try {
                    Integer num = (Integer) aVar.a("int", userCenterActivity, new b("int", "SELECTED_FRAGMENT_POSITION", 0, "", "com.mine.ui.activity.UserCenterActivity", "fragmentTabPosition", false, "No desc."));
                    if (num != null) {
                        userCenterActivity.K = num.intValue();
                    }
                } catch (Exception e2) {
                    if (i.o()) {
                        e2.printStackTrace();
                    }
                }
                try {
                    Integer num2 = (Integer) aVar.a("int", userCenterActivity, new b("int", "SELECTED_POSITION", 0, "", "com.mine.ui.activity.UserCenterActivity", "targetPosition", false, "No desc."));
                    if (num2 != null) {
                        userCenterActivity.J = num2.intValue();
                    }
                } catch (Exception e3) {
                    if (i.o()) {
                        e3.printStackTrace();
                    }
                }
            }
        }
    }
}
