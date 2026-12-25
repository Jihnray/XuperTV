package uc;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.module.bean.TabBean;
import com.module.view.AdvertiseLayout;
import com.open.leanback.widget.HorizontalGridView;
import com.vod.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v1$h implements ViewPager.j {
    final /* synthetic */ v1 a;

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageScrolled(int i, float f, int i2) {
    }

    v1$h(v1 v1Var) {
        this.a = v1Var;
    }

    public void onPageSelected(int i) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('b');
        sb2.append(i);
        v2.e.d(1, sb2.toString());
        v1 v1Var = this.a;
        int i2 = R.id.mGridTab;
        if (((HorizontalGridView) v1Var.Z5(i2)).getFocusedChild() == null) {
            ((HorizontalGridView) this.a.Z5(i2)).smoothScrollToPosition(i);
            RecyclerView.p layoutManager = ((HorizontalGridView) this.a.Z5(i2)).getLayoutManager();
            View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(v1.b6(this.a)) : null;
            if (viewFindViewByPosition != null) {
                viewFindViewByPosition.setSelected(false);
            }
            RecyclerView.p layoutManager2 = ((HorizontalGridView) this.a.Z5(i2)).getLayoutManager();
            View viewFindViewByPosition2 = layoutManager2 != null ? layoutManager2.findViewByPosition(i) : null;
            if (viewFindViewByPosition2 != null) {
                viewFindViewByPosition2.setSelected(true);
            }
        }
        v1.e6(this.a, i);
        ((AdvertiseLayout) this.a.Z5(R.id.adLayout)).setColumnUrl(ca.l.a.b(((TabBean) v1.d6(this.a).get(i)).getTitleStr(), this.a.H4()));
    }
}
