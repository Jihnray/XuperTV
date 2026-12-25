package uc;

import com.module.bean.TabBean;
import com.vod.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class v1$j extends kotlin.jvm.internal.l implements ee.a<ArrayList<TabBean>> {
    final /* synthetic */ v1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    v1$j(v1 v1Var) {
        super(0);
        this.e = v1Var;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final ArrayList<TabBean> invoke() {
        String string = this.e.getResources().getString(R.string.home_category_featured);
        kotlin.jvm.internal.k.e(string, "resources.getString(R.st…g.home_category_featured)");
        String string2 = this.e.getResources().getString(R.string.home_category_movies);
        kotlin.jvm.internal.k.e(string2, "resources.getString(R.string.home_category_movies)");
        String string3 = this.e.getResources().getString(R.string.home_category_series);
        kotlin.jvm.internal.k.e(string3, "resources.getString(R.string.home_category_series)");
        String string4 = this.e.getResources().getString(R.string.home_category_kids);
        kotlin.jvm.internal.k.e(string4, "resources.getString(R.string.home_category_kids)");
        String string5 = this.e.getResources().getString(R.string.home_category_anime);
        kotlin.jvm.internal.k.e(string5, "resources.getString(R.string.home_category_anime)");
        String string6 = this.e.getResources().getString(R.string.home_category_showtime);
        kotlin.jvm.internal.k.e(string6, "resources.getString(R.st…g.home_category_showtime)");
        return ud.l.c(new TabBean(string, 0, 2, null), new TabBean(string2, 0, 2, null), new TabBean(string3, 0, 2, null), new TabBean(string4, R.mipmap.icon_navigation_title_kids), new TabBean(string5, 0, 2, null), new TabBean(string6, 0, 2, null));
    }
}
