package com.main.ui.activity;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import ca.l;
import com.main.R$id;
import com.module.bean.TabBean;
import com.module.view.AdvertiseLayout;
import com.open.leanback.widget.VerticalGridView;
import kotlin.jvm.internal.k;
import v2.e;
import z7.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class HomeActivity$o extends ViewPager2.OnPageChangeCallback {
    final /* synthetic */ HomeActivity a;

    HomeActivity$o(HomeActivity homeActivity) {
        this.a = homeActivity;
    }

    public void onPageSelected(int i) {
        e.d(1, "b" + i);
        HomeActivity homeActivity = this.a;
        int i2 = R$id.mGridTab;
        if (((VerticalGridView) homeActivity.g6(i2)).getFocusedChild() == null) {
            ((VerticalGridView) this.a.g6(i2)).smoothScrollToPosition(i);
            RecyclerView.p layoutManager = ((VerticalGridView) this.a.g6(i2)).getLayoutManager();
            View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(HomeActivity.q6(this.a)) : null;
            if (viewFindViewByPosition != null) {
                viewFindViewByPosition.setSelected(false);
            }
            RecyclerView.p layoutManager2 = ((VerticalGridView) this.a.g6(i2)).getLayoutManager();
            View viewFindViewByPosition2 = layoutManager2 != null ? layoutManager2.findViewByPosition(i) : null;
            if (viewFindViewByPosition2 != null) {
                viewFindViewByPosition2.setSelected(true);
            }
        }
        j jVarO6 = HomeActivity.o6(this.a);
        if (!k.a(jVarO6 != null ? jVarO6.d(((ViewPager2) this.a.g6(R$id.mViewPager)).getCurrentItem()) : null, HomeActivity.n6(this.a))) {
            HomeActivity.n6(this.a).pa();
        }
        HomeActivity.w6(this.a, i);
        ((AdvertiseLayout) this.a.g6(R$id.adLayout)).setColumnUrl(l.a.b(((TabBean) HomeActivity.u6(this.a).get(i)).getTitleStr(), this.a.H4()));
    }
}
