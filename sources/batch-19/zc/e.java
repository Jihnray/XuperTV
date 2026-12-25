package zc;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class e extends a {
    public static e j(int i, int i2) {
        e eVar;
        if (i2 == 1) {
            eVar = new e(i, 32, 0);
        } else if (i2 == 2) {
            eVar = new e(i, 0, 32);
        } else {
            if (i2 != 3) {
                return null;
            }
            eVar = new e(i, 0, 0);
        }
        return eVar;
    }

    @Override // zc.a
    protected int b() {
        return 32;
    }

    @Override // zc.a
    protected boolean e() {
        return true;
    }

    public e(int i, int i2, int i3) {
        super(i, i2, i3);
    }

    @Override // zc.a
    protected void f(View view, int i) {
        if (!(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin = i;
    }
}
