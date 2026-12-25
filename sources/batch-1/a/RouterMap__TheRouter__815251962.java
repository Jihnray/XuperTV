package a;

import androidx.annotation.Keep;
import com.therouter.router.RouteItem;
import sb.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Keep
public class RouterMap__TheRouter__815251962 {
    public static final String ROUTERMAP = "[{\"path\":\"http://module_vod/VodDetailsActivity\",\"className\":\"com.vod.ui.activity.VodDetailsActivity\",\"action\":\"\",\"description\":\"\",\"params\":{}},{\"path\":\"http://module_vod/VodCategoryActivity\",\"className\":\"com.vod.ui.activity.VodCategoryActivity\",\"action\":\"\",\"description\":\"\",\"params\":{}},{\"path\":\"http://module_vod/TopicActivity\",\"className\":\"com.vod.ui.activity.TopicActivity\",\"action\":\"\",\"description\":\"\",\"params\":{}}]";
    public static final String TAG = "Created by kymjs, and APT Version is 1.2.1.";
    public static final String THEROUTER_APT_VERSION = "1.2.1";

    public static void addRoute() {
        j.c(new RouteItem("http://module_vod/VodDetailsActivity", "com.vod.ui.activity.VodDetailsActivity", "", ""));
        j.c(new RouteItem("http://module_vod/VodCategoryActivity", "com.vod.ui.activity.VodCategoryActivity", "", ""));
        j.c(new RouteItem("http://module_vod/TopicActivity", "com.vod.ui.activity.TopicActivity", "", ""));
    }
}
