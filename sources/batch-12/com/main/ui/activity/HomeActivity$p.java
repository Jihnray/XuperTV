package com.main.ui.activity;

import androidx.viewpager2.widget.ViewPager2;
import c9.y;
import com.main.R$id;
import com.open.leanback.widget.VerticalGridView;
import z7.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class HomeActivity$p implements y.a {
    final /* synthetic */ HomeActivity a;

    HomeActivity$p(HomeActivity homeActivity) {
        this.a = homeActivity;
    }

    @Override // c9.y.a
    public void a(int i) {
        j jVarO6 = HomeActivity.o6(this.a);
        if ((jVarO6 != null && jVarO6.c(i)) && ((ViewPager2) this.a.g6(R$id.mViewPager)).getCurrentItem() == i) {
            y yVarT6 = HomeActivity.t6(this.a);
            if (yVarT6 != null) {
                yVarT6.n(true);
            }
            HomeActivity.h6(this.a, true);
            j jVarO7 = HomeActivity.o6(this.a);
            if (jVarO7 != null) {
                jVarO7.f(i);
            }
        } else {
            y yVarT7 = HomeActivity.t6(this.a);
            if (yVarT7 != null) {
                yVarT7.n(false);
            }
            HomeActivity.h6(this.a, false);
            ((VerticalGridView) this.a.g6(R$id.mGridTab)).requestFocus();
        }
        if (i == 0 && ((ViewPager2) this.a.g6(R$id.mViewPager)).getCurrentItem() == i) {
            HomeActivity.n6(this.a).ta(true);
        } else {
            ((ViewPager2) this.a.g6(R$id.mViewPager)).setCurrentItem(i);
        }
    }

    @Override // c9.y.a
    public void b(int i, boolean z) {
        if (z) {
            ((ViewPager2) this.a.g6(R$id.mViewPager)).setCurrentItem(i);
        }
    }
}
