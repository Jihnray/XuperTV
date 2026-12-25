package zc;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d extends a {
    public static d j(int i, int i2) {
        d dVar;
        if (i2 == 1) {
            dVar = new d(i, 256, 0);
        } else if (i2 == 2) {
            dVar = new d(i, 0, 256);
        } else {
            if (i2 != 3) {
                return null;
            }
            dVar = new d(i, 0, 0);
        }
        return dVar;
    }

    @Override // zc.a
    protected int b() {
        return 256;
    }

    @Override // zc.a
    protected boolean e() {
        return false;
    }

    public d(int i, int i2, int i3) {
        super(i, i2, i3);
    }

    @Override // zc.a
    protected void f(View view, int i) {
        if (!(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin = i;
    }
}
