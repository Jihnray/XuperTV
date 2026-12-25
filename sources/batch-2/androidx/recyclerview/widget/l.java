package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class l {
    static int a(RecyclerView.b0 b0Var, i iVar, View view, View view2, RecyclerView.p pVar, boolean z) {
        if (pVar.getChildCount() != 0 && b0Var.c() != 0 && view != null && view2 != null) {
            if (!z) {
                return Math.abs(pVar.getPosition(view) - pVar.getPosition(view2)) + 1;
            }
            return Math.min(iVar.n(), iVar.d(view2) - iVar.g(view));
        }
        return 0;
    }

    static int b(RecyclerView.b0 b0Var, i iVar, View view, View view2, RecyclerView.p pVar, boolean z, boolean z2) {
        int iMax;
        if (pVar.getChildCount() == 0 || b0Var.c() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMin = Math.min(pVar.getPosition(view), pVar.getPosition(view2));
        int iMax2 = Math.max(pVar.getPosition(view), pVar.getPosition(view2));
        if (z2) {
            iMax = Math.max(0, (b0Var.c() - iMax2) - 1);
        } else {
            iMax = Math.max(0, iMin);
        }
        if (!z) {
            return iMax;
        }
        return Math.round((iMax * (Math.abs(iVar.d(view2) - iVar.g(view)) / (Math.abs(pVar.getPosition(view) - pVar.getPosition(view2)) + 1))) + (iVar.m() - iVar.g(view)));
    }

    static int c(RecyclerView.b0 b0Var, i iVar, View view, View view2, RecyclerView.p pVar, boolean z) {
        if (pVar.getChildCount() != 0 && b0Var.c() != 0 && view != null && view2 != null) {
            if (!z) {
                return b0Var.c();
            }
            return (int) (((iVar.d(view2) - iVar.g(view)) / (Math.abs(pVar.getPosition(view) - pVar.getPosition(view2)) + 1)) * b0Var.c());
        }
        return 0;
    }
}
