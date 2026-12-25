package zc;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class o extends a {
    public static o j(int i, int i2) {
        o oVar;
        if (i2 == 1) {
            oVar = new o(i, 2048, 0);
        } else if (i2 == 2) {
            oVar = new o(i, 0, 2048);
        } else {
            if (i2 != 3) {
                return null;
            }
            oVar = new o(i, 0, 0);
        }
        return oVar;
    }

    @Override // zc.a
    protected int b() {
        return 2048;
    }

    @Override // zc.a
    protected boolean e() {
        return true;
    }

    public o(int i, int i2, int i3) {
        super(i, i2, i3);
    }

    @Override // zc.a
    protected void f(View view, int i) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), i, view.getPaddingBottom());
    }
}
