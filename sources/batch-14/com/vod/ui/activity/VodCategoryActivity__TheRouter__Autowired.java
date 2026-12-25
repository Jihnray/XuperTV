package com.vod.ui.activity;

import androidx.annotation.Keep;
import ob.i;
import sb.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Keep
public class VodCategoryActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.2.1.";
    public static final String THEROUTER_APT_VERSION = "1.2.1";

    public static void autowiredInject(Object obj) {
        if (obj instanceof VodCategoryActivity) {
            VodCategoryActivity vodCategoryActivity = (VodCategoryActivity) obj;
            for (wb.a aVar : i.h()) {
                try {
                    Boolean bool = (Boolean) aVar.a("boolean", vodCategoryActivity, new b("boolean", "extra_restrict", 0, "", "com.vod.ui.activity.VodCategoryActivity", "isRestrict", false, "No desc."));
                    if (bool != null) {
                        vodCategoryActivity.k0 = bool.booleanValue();
                    }
                } catch (Exception e) {
                    if (i.o()) {
                        e.printStackTrace();
                    }
                }
                try {
                    Integer num = (Integer) aVar.a("int", vodCategoryActivity, new b("int", "extra_category_index", 0, "", "com.vod.ui.activity.VodCategoryActivity", "mCategoryIndex", false, "No desc."));
                    if (num != null) {
                        vodCategoryActivity.n0 = num.intValue();
                    }
                } catch (Exception e2) {
                    if (i.o()) {
                        e2.printStackTrace();
                    }
                }
                try {
                    Integer num2 = (Integer) aVar.a("int", vodCategoryActivity, new b("int", "extra_column_id", 0, "", "com.vod.ui.activity.VodCategoryActivity", "mColumnId", false, "No desc."));
                    if (num2 != null) {
                        vodCategoryActivity.K = num2.intValue();
                    }
                } catch (Exception e3) {
                    if (i.o()) {
                        e3.printStackTrace();
                    }
                }
                try {
                    Integer num3 = (Integer) aVar.a("int", vodCategoryActivity, new b("int", "extra_parent_column_id", 0, "", "com.vod.ui.activity.VodCategoryActivity", "mParentColumnId", false, "No desc."));
                    if (num3 != null) {
                        vodCategoryActivity.u0 = num3.intValue();
                    }
                } catch (Exception e4) {
                    if (i.o()) {
                        e4.printStackTrace();
                    }
                }
                try {
                    String str = (String) aVar.a("java.lang.String", vodCategoryActivity, new b("java.lang.String", "extra_category_selected_alias", 0, "", "com.vod.ui.activity.VodCategoryActivity", "mCategorySelectedAlias", false, "No desc."));
                    if (str != null) {
                        vodCategoryActivity.r0 = str;
                    }
                } catch (Exception e5) {
                    if (i.o()) {
                        e5.printStackTrace();
                    }
                }
                try {
                    String str2 = (String) aVar.a("java.lang.String", vodCategoryActivity, new b("java.lang.String", "extra_category_type", 0, "", "com.vod.ui.activity.VodCategoryActivity", "vodType", false, "No desc."));
                    if (str2 != null) {
                        vodCategoryActivity.p0 = str2;
                    }
                } catch (Exception e6) {
                    if (i.o()) {
                        e6.printStackTrace();
                    }
                }
                try {
                    String str3 = (String) aVar.a("java.lang.String", vodCategoryActivity, new b("java.lang.String", "extra_column_code", 0, "", "com.vod.ui.activity.VodCategoryActivity", "mColumnCode", false, "No desc."));
                    if (str3 != null) {
                        vodCategoryActivity.L = str3;
                    }
                } catch (Exception e7) {
                    if (i.o()) {
                        e7.printStackTrace();
                    }
                }
                try {
                    String str4 = (String) aVar.a("java.lang.String", vodCategoryActivity, new b("java.lang.String", "extra_column_name", 0, "", "com.vod.ui.activity.VodCategoryActivity", "mColumnName", false, "No desc."));
                    if (str4 != null) {
                        vodCategoryActivity.V = str4;
                    }
                } catch (Exception e8) {
                    if (i.o()) {
                        e8.printStackTrace();
                    }
                }
                try {
                    String str5 = (String) aVar.a("java.lang.String", vodCategoryActivity, new b("java.lang.String", "extra_play_entrance", 0, "", "com.vod.ui.activity.VodCategoryActivity", "mPlayEntrance", false, "No desc."));
                    if (str5 != null) {
                        vodCategoryActivity.o0 = str5;
                    }
                } catch (Exception e9) {
                    if (i.o()) {
                        e9.printStackTrace();
                    }
                }
            }
        }
    }
}
