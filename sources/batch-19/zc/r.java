package zc;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class r extends a {
    public static r j(int i, int i2) {
        r rVar;
        if (i2 == 1) {
            rVar = new r(i, 1, 0);
        } else if (i2 == 2) {
            rVar = new r(i, 0, 1);
        } else {
            if (i2 != 3) {
                return null;
            }
            rVar = new r(i, 0, 0);
        }
        return rVar;
    }

    @Override // zc.a
    protected int b() {
        return 1;
    }

    @Override // zc.a
    protected boolean e() {
        return true;
    }

    public r(int i, int i2, int i3) {
        super(i, i2, i3);
    }

    @Override // zc.a
    protected void f(View view, int i) {
        view.getLayoutParams().width = i;
    }
}
