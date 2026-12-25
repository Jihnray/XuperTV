package zc;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class g extends a {
    public static g j(int i, int i2) {
        g gVar;
        if (i2 == 1) {
            gVar = new g(i, 64, 0);
        } else if (i2 == 2) {
            gVar = new g(i, 0, 64);
        } else {
            if (i2 != 3) {
                return null;
            }
            gVar = new g(i, 0, 0);
        }
        return gVar;
    }

    @Override // zc.a
    protected int b() {
        return 64;
    }

    @Override // zc.a
    protected boolean e() {
        return false;
    }

    public g(int i, int i2, int i3) {
        super(i, i2, i3);
    }

    @Override // zc.a
    protected void f(View view, int i) {
        if (!(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = i;
    }
}
