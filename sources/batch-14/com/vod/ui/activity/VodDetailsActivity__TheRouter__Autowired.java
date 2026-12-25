package com.vod.ui.activity;

import androidx.annotation.Keep;
import ob.i;
import sb.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Keep
public class VodDetailsActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.2.1.";
    public static final String THEROUTER_APT_VERSION = "1.2.1";

    public static void autowiredInject(Object obj) {
        Exception e;
        String str;
        String str2 = "int";
        if (obj instanceof VodDetailsActivity) {
            VodDetailsActivity vodDetailsActivity = (VodDetailsActivity) obj;
            for (wb.a aVar : i.h()) {
                try {
                    Boolean bool = (Boolean) aVar.a("boolean", vodDetailsActivity, new b("boolean", "extra_free", 0, "", "com.vod.ui.activity.VodDetailsActivity", "isFree", false, "No desc."));
                    if (bool != null) {
                        vodDetailsActivity.V = bool.booleanValue();
                    }
                } catch (Exception e2) {
                    if (i.o()) {
                        e2.printStackTrace();
                    }
                }
                try {
                    Boolean bool2 = (Boolean) aVar.a("boolean", vodDetailsActivity, new b("boolean", "extra_restrict", 0, "", "com.vod.ui.activity.VodDetailsActivity", "isRestrict", false, "No desc."));
                    if (bool2 != null) {
                        vodDetailsActivity.L = bool2.booleanValue();
                    }
                } catch (Exception e3) {
                    if (i.o()) {
                        e3.printStackTrace();
                    }
                }
                try {
                    Boolean bool3 = (Boolean) aVar.a("boolean", vodDetailsActivity, new b("boolean", "extra_ts", 0, "", "com.vod.ui.activity.VodDetailsActivity", "mIsTs", false, "No desc."));
                    if (bool3 != null) {
                        vodDetailsActivity.n0 = bool3.booleanValue();
                    }
                } catch (Exception e4) {
                    if (i.o()) {
                        e4.printStackTrace();
                    }
                }
                try {
                    Boolean bool4 = (Boolean) aVar.a("boolean", vodDetailsActivity, new b("boolean", "extra_voice", 0, "", "com.vod.ui.activity.VodDetailsActivity", "mIsFormVoice", false, "No desc."));
                    if (bool4 != null) {
                        vodDetailsActivity.g0 = bool4.booleanValue();
                    }
                } catch (Exception e5) {
                    if (i.o()) {
                        e5.printStackTrace();
                    }
                }
                try {
                    Integer num = (Integer) aVar.a(str2, vodDetailsActivity, new b("int", "extra_column_id", 0, "", "com.vod.ui.activity.VodDetailsActivity", "mColumnId", false, "No desc."));
                    if (num != null) {
                        vodDetailsActivity.I = num.intValue();
                    }
                } catch (Exception e6) {
                    if (i.o()) {
                        e6.printStackTrace();
                    }
                }
                try {
                    Integer num2 = (Integer) aVar.a(str2, vodDetailsActivity, new b("int", "extra_itemPosition", 0, "", "com.vod.ui.activity.VodDetailsActivity", "voiceItemPosition", false, "No desc."));
                    if (num2 != null) {
                        vodDetailsActivity.i0 = num2.intValue();
                    }
                } catch (Exception e7) {
                    if (i.o()) {
                        e7.printStackTrace();
                    }
                }
                try {
                    String str3 = (String) aVar.a("java.lang.String", vodDetailsActivity, new b("java.lang.String", "extra_content_id", 0, "", "com.vod.ui.activity.VodDetailsActivity", "mContentId", false, "No desc."));
                    if (str3 != null) {
                        vodDetailsActivity.G = str3;
                    }
                } catch (Exception e8) {
                    if (i.o()) {
                        e8.printStackTrace();
                    }
                }
                try {
                    String str4 = (String) aVar.a("java.lang.String", vodDetailsActivity, new b("java.lang.String", "extra_play_entrance", 0, "", "com.vod.ui.activity.VodDetailsActivity", "mPlayEntrance", false, "No desc."));
                    if (str4 != null) {
                        vodDetailsActivity.Y = str4;
                    }
                } catch (Exception e9) {
                    if (i.o()) {
                        e9.printStackTrace();
                    }
                }
                try {
                    String str5 = (String) aVar.a("java.lang.String", vodDetailsActivity, new b("java.lang.String", "extra_play_type", 0, "", "com.vod.ui.activity.VodDetailsActivity", "mPlayType", false, "No desc."));
                    if (str5 != null) {
                        vodDetailsActivity.J = str5;
                    }
                } catch (Exception e10) {
                    if (i.o()) {
                        e10.printStackTrace();
                    }
                }
                try {
                    String str6 = (String) aVar.a("java.lang.String", vodDetailsActivity, new b("java.lang.String", "extra_searchWord", 0, "", "com.vod.ui.activity.VodDetailsActivity", "voiceSearchWord", false, "No desc."));
                    if (str6 != null) {
                        vodDetailsActivity.j0 = str6;
                    }
                } catch (Exception e11) {
                    if (i.o()) {
                        e11.printStackTrace();
                    }
                }
                try {
                    String str7 = (String) aVar.a("java.lang.String", vodDetailsActivity, new b("java.lang.String", "extra_title", 0, "", "com.vod.ui.activity.VodDetailsActivity", "voiceTitle", false, "No desc."));
                    if (str7 != null) {
                        vodDetailsActivity.k0 = str7;
                    }
                } catch (Exception e12) {
                    if (i.o()) {
                        e12.printStackTrace();
                    }
                }
                try {
                    String str8 = (String) aVar.a("java.lang.String", vodDetailsActivity, new b("java.lang.String", "extra_type", 0, "", "com.vod.ui.activity.VodDetailsActivity", "mType", false, "No desc."));
                    if (str8 != null) {
                        vodDetailsActivity.H = str8;
                    }
                } catch (Exception e13) {
                    if (i.o()) {
                        e13.printStackTrace();
                    }
                }
                try {
                    String str9 = (String) aVar.a("java.lang.String", vodDetailsActivity, new b("java.lang.String", "extra_umeng_event_category", 0, "", "com.vod.ui.activity.VodDetailsActivity", "mUmengEventCategory", false, "No desc."));
                    if (str9 != null) {
                        vodDetailsActivity.X = str9;
                    }
                } catch (Exception e14) {
                    if (i.o()) {
                        e14.printStackTrace();
                    }
                }
                try {
                    String str10 = (String) aVar.a("java.lang.String", vodDetailsActivity, new b("java.lang.String", "extra_umeng_event_key", 0, "", "com.vod.ui.activity.VodDetailsActivity", "mUmengEventKey", false, "No desc."));
                    if (str10 != null) {
                        vodDetailsActivity.W = str10;
                    }
                } catch (Exception e15) {
                    if (i.o()) {
                        e15.printStackTrace();
                    }
                }
                try {
                    str = str2;
                    try {
                        Long l = (Long) aVar.a("long", vodDetailsActivity, new b("long", "extra_startTime", 0, "", "com.vod.ui.activity.VodDetailsActivity", "voiceStartTime", false, "No desc."));
                        if (l != null) {
                            vodDetailsActivity.h0 = l.longValue();
                        }
                    } catch (Exception e16) {
                        e = e16;
                        if (i.o()) {
                            e.printStackTrace();
                        }
                    }
                } catch (Exception e17) {
                    e = e17;
                    str = str2;
                }
                str2 = str;
            }
        }
    }
}
