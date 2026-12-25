package a;

import androidx.annotation.Keep;
import com.therouter.router.RouteItem;
import sb.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Keep
public class RouterMap__TheRouter__1893906464 {
    public static final String ROUTERMAP = "[{\"path\":\"http://module_mine/UserCenterActivity\",\"className\":\"com.mine.ui.activity.UserCenterActivity\",\"action\":\"\",\"description\":\"\",\"params\":{}},{\"path\":\"http://module_mine/InviteFriendsActivity\",\"className\":\"com.mine.ui.activity.InviteFriendsActivity\",\"action\":\"\",\"description\":\"\",\"params\":{}}]";
    public static final String TAG = "Created by kymjs, and APT Version is 1.2.1.";
    public static final String THEROUTER_APT_VERSION = "1.2.1";

    public static void addRoute() {
        j.c(new RouteItem("http://module_mine/UserCenterActivity", "com.mine.ui.activity.UserCenterActivity", "", ""));
        j.c(new RouteItem("http://module_mine/InviteFriendsActivity", "com.mine.ui.activity.InviteFriendsActivity", "", ""));
    }
}
