package uc;

import com.vod.R;
import com.widget.custom.CustomViewPager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class v1$i implements c9.y.a {
    final /* synthetic */ v1 a;

    v1$i(v1 v1Var) {
        this.a = v1Var;
    }

    public void a(int i) {
        c9.y yVarC6 = v1.c6(this.a);
        if (yVarC6 != null) {
            yVarC6.n(true);
        }
        v1 v1Var = this.a;
        int i2 = R.id.mViewPager;
        ((CustomViewPager) v1Var.Z5(i2)).requestFocus();
        ((CustomViewPager) this.a.Z5(i2)).setCurrentItem(i);
    }

    public void b(int i, boolean z) {
        if (z) {
            ((CustomViewPager) this.a.Z5(R.id.mViewPager)).setCurrentItem(i);
        }
    }
}
