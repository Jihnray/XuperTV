package zc;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class n extends a {
    public static n j(int i, int i2) {
        n nVar;
        if (i2 == 1) {
            nVar = new n(i, 512, 0);
        } else if (i2 == 2) {
            nVar = new n(i, 0, 512);
        } else {
            if (i2 != 3) {
                return null;
            }
            nVar = new n(i, 0, 0);
        }
        return nVar;
    }

    @Override // zc.a
    protected int b() {
        return 512;
    }

    @Override // zc.a
    protected boolean e() {
        return true;
    }

    public n(int i, int i2, int i3) {
        super(i, i2, i3);
    }

    @Override // zc.a
    protected void f(View view, int i) {
        view.setPadding(i, view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
    }
}
