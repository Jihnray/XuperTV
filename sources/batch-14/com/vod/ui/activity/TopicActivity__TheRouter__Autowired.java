package com.vod.ui.activity;

import androidx.annotation.Keep;
import ob.i;
import sb.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@Keep
public class TopicActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.2.1.";
    public static final String THEROUTER_APT_VERSION = "1.2.1";

    public static void autowiredInject(Object obj) {
        if (obj instanceof TopicActivity) {
            TopicActivity topicActivity = (TopicActivity) obj;
            for (wb.a aVar : i.h()) {
                try {
                    String str = (String) aVar.a("java.lang.String", topicActivity, new b("java.lang.String", "extra_play_entrance", 0, "", "com.vod.ui.activity.TopicActivity", "mPlayEntrance", false, "No desc."));
                    if (str != null) {
                        topicActivity.L = str;
                    }
                } catch (Exception e) {
                    if (i.o()) {
                        e.printStackTrace();
                    }
                }
                try {
                    String str2 = (String) aVar.a("java.lang.String", topicActivity, new b("java.lang.String", "extra_topic_alias", 0, "", "com.vod.ui.activity.TopicActivity", "mTopicAlias", false, "No desc."));
                    if (str2 != null) {
                        topicActivity.H = str2;
                    }
                } catch (Exception e2) {
                    if (i.o()) {
                        e2.printStackTrace();
                    }
                }
                try {
                    String str3 = (String) aVar.a("java.lang.String", topicActivity, new b("java.lang.String", "extra_topic_background", 0, "", "com.vod.ui.activity.TopicActivity", "backgroundUrl", false, "No desc."));
                    if (str3 != null) {
                        topicActivity.J = str3;
                    }
                } catch (Exception e3) {
                    if (i.o()) {
                        e3.printStackTrace();
                    }
                }
                try {
                    String str4 = (String) aVar.a("java.lang.String", topicActivity, new b("java.lang.String", "extra_topic_column_id", 0, "", "com.vod.ui.activity.TopicActivity", "columnId", false, "No desc."));
                    if (str4 != null) {
                        topicActivity.F = str4;
                    }
                } catch (Exception e4) {
                    if (i.o()) {
                        e4.printStackTrace();
                    }
                }
                try {
                    String str5 = (String) aVar.a("java.lang.String", topicActivity, new b("java.lang.String", "extra_topic_name", 0, "", "com.vod.ui.activity.TopicActivity", "mTopicName", false, "No desc."));
                    if (str5 != null) {
                        topicActivity.G = str5;
                    }
                } catch (Exception e5) {
                    if (i.o()) {
                        e5.printStackTrace();
                    }
                }
                try {
                    String str6 = (String) aVar.a("java.lang.String", topicActivity, new b("java.lang.String", "extra_topic_poster", 0, "", "com.vod.ui.activity.TopicActivity", "posterUrl", false, "No desc."));
                    if (str6 != null) {
                        topicActivity.I = str6;
                    }
                } catch (Exception e6) {
                    if (i.o()) {
                        e6.printStackTrace();
                    }
                }
            }
        }
    }
}
