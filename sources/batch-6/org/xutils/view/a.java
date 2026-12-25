package org.xutils.view;

import android.app.Activity;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class a {
    private View a;
    private Activity b;

    public a(View view) {
        this.a = view;
    }

    public View a(int i) {
        View view = this.a;
        if (view != null) {
            return view.findViewById(i);
        }
        Activity activity = this.b;
        if (activity != null) {
            return activity.findViewById(i);
        }
        return null;
    }

    public View b(int i, int i2) {
        View viewA = i2 > 0 ? a(i2) : null;
        return viewA != null ? viewA.findViewById(i) : a(i);
    }

    public View c(b bVar) {
        return b(bVar.a, bVar.b);
    }

    public a(Activity activity) {
        this.b = activity;
    }
}
