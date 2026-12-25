package com.mine.ui.activity;

import androidx.viewpager2.widget.ViewPager2;
import com.mine.R$id;
import i8.l0;
import i8.p0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class UserCenterActivity$c implements p0.a {
    final /* synthetic */ UserCenterActivity a;

    UserCenterActivity$c(UserCenterActivity userCenterActivity) {
        this.a = userCenterActivity;
    }

    @Override // i8.p0.a
    public void a(int i) {
        l0 l0VarY5 = UserCenterActivity.Y5(this.a);
        boolean z = false;
        if (l0VarY5 != null && l0VarY5.a(i)) {
            z = true;
        }
        if (z) {
            p0 p0VarB6 = UserCenterActivity.b6(this.a);
            if (p0VarB6 != null) {
                p0VarB6.x(true);
            }
            l0 l0VarY6 = UserCenterActivity.Y5(this.a);
            if (l0VarY6 != null) {
                l0VarY6.c(i);
            }
        }
    }

    @Override // i8.p0.a
    public void b(int i, boolean z) {
        if (z) {
            ((ViewPager2) this.a.X5(R$id.mViewPager)).setCurrentItem(i);
        }
    }
}
