package com.mine.ui.activity;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.mine.R$id;
import com.open.leanback.widget.VerticalGridView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class UserCenterActivity$b extends ViewPager2.OnPageChangeCallback {
    final /* synthetic */ UserCenterActivity a;

    UserCenterActivity$b(UserCenterActivity userCenterActivity) {
        this.a = userCenterActivity;
    }

    public void onPageSelected(int i) {
        UserCenterActivity userCenterActivity = this.a;
        int i2 = R$id.mTabRecyclerview;
        if (((VerticalGridView) userCenterActivity.X5(i2)).getFocusedChild() == null) {
            ((VerticalGridView) this.a.X5(i2)).smoothScrollToPosition(i);
            RecyclerView.p layoutManager = ((VerticalGridView) this.a.X5(i2)).getLayoutManager();
            View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(UserCenterActivity.Z5(this.a)) : null;
            if (viewFindViewByPosition != null) {
                viewFindViewByPosition.setSelected(false);
            }
            RecyclerView.p layoutManager2 = ((VerticalGridView) this.a.X5(i2)).getLayoutManager();
            View viewFindViewByPosition2 = layoutManager2 != null ? layoutManager2.findViewByPosition(i) : null;
            if (viewFindViewByPosition2 != null) {
                viewFindViewByPosition2.setSelected(true);
            }
        }
        UserCenterActivity.c6(this.a, i);
        this.a.J = i;
    }
}
