package com.main.ui.activity;

import com.main.R$string;
import com.module.bean.TabBean;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import ud.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class HomeActivity$q extends l implements ee.a<ArrayList<TabBean>> {
    final /* synthetic */ HomeActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeActivity$q(HomeActivity homeActivity) {
        super(0);
        this.e = homeActivity;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final ArrayList<TabBean> invoke() {
        String string = this.e.getResources().getString(R$string.home_category_live);
        k.e(string, "resources.getString(R.string.home_category_live)");
        String string2 = this.e.getResources().getString(R$string.home_category_featured);
        k.e(string2, "resources.getString(R.st…g.home_category_featured)");
        String string3 = this.e.getResources().getString(R$string.home_category_movies);
        k.e(string3, "resources.getString(R.string.home_category_movies)");
        String string4 = this.e.getResources().getString(R$string.home_category_series);
        k.e(string4, "resources.getString(R.string.home_category_series)");
        String string5 = this.e.getResources().getString(R$string.home_category_kids);
        k.e(string5, "resources.getString(R.string.home_category_kids)");
        String string6 = this.e.getResources().getString(R$string.home_category_anime);
        k.e(string6, "resources.getString(R.string.home_category_anime)");
        String string7 = this.e.getResources().getString(R$string.home_category_showtime);
        k.e(string7, "resources.getString(R.st…g.home_category_showtime)");
        return j.c(new TabBean[]{new TabBean(string, 0, 2, null), new TabBean(string2, 0, 2, null), new TabBean(string3, 0, 2, null), new TabBean(string4, 0, 2, null), new TabBean(string5, 0, 2, null), new TabBean(string6, 0, 2, null), new TabBean(string7, 0, 2, null)});
    }
}
