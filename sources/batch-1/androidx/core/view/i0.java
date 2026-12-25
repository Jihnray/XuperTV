package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1257b;

    public void b(View view, View view2, int i) {
        c(view, view2, i, 0);
    }

    public void c(View view, View view2, int i, int i2) {
        if (i2 == 1) {
            this.f1257b = i;
        } else {
            this.f1256a = i;
        }
    }

    public void d(View view, int i) {
        if (i == 1) {
            this.f1257b = 0;
        } else {
            this.f1256a = 0;
        }
    }

    public int a() {
        return this.f1256a | this.f1257b;
    }

    public i0(ViewGroup viewGroup) {
    }
}
