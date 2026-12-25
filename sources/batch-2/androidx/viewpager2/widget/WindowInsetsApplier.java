package androidx.viewpager2.widget;

import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.view.View;
import androidx.core.view.j0;
import androidx.core.view.o1;
import androidx.core.view.q0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class WindowInsetsApplier implements j0 {
    private o1 consumeAllInsets(o1 o1Var) {
        if (Build.VERSION.SDK_INT < 21) {
            return o1Var;
        }
        o1 o1Var2 = o1.b;
        return o1Var2.t() != null ? o1Var2 : o1Var.c().b();
    }

    public o1 onApplyWindowInsets(View view, o1 o1Var) {
        ViewPager2 viewPager2 = (ViewPager2) view;
        o1 o1VarN = q0.N(viewPager2, o1Var);
        if (o1VarN.n()) {
            return o1VarN;
        }
        RecyclerView recyclerView = viewPager2.mRecyclerView;
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            q0.f(recyclerView.getChildAt(i), new o1(o1VarN));
        }
        return consumeAllInsets(o1VarN);
    }

    private WindowInsetsApplier() {
    }

    public static boolean install(ViewPager2 viewPager2) {
        ApplicationInfo applicationInfo = viewPager2.getContext().getApplicationInfo();
        if (Build.VERSION.SDK_INT >= 30 && applicationInfo.targetSdkVersion >= 30) {
            return false;
        }
        q0.g0(viewPager2, new WindowInsetsApplier());
        return true;
    }
}
