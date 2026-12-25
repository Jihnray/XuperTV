package zc;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class f extends a {
    public static f j(int i, int i2) {
        f fVar;
        if (i2 == 1) {
            fVar = new f(i, 128, 0);
        } else if (i2 == 2) {
            fVar = new f(i, 0, 128);
        } else {
            if (i2 != 3) {
                return null;
            }
            fVar = new f(i, 0, 0);
        }
        return fVar;
    }

    @Override // zc.a
    protected int b() {
        return 128;
    }

    @Override // zc.a
    protected boolean e() {
        return true;
    }

    public f(int i, int i2, int i3) {
        super(i, i2, i3);
    }

    @Override // zc.a
    protected void f(View view, int i) {
        if (!(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = i;
    }
}
