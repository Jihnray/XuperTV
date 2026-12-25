package zc;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class p extends a {
    public static p j(int i, int i2) {
        p pVar;
        if (i2 == 1) {
            pVar = new p(i, 1024, 0);
        } else if (i2 == 2) {
            pVar = new p(i, 0, 1024);
        } else {
            if (i2 != 3) {
                return null;
            }
            pVar = new p(i, 0, 0);
        }
        return pVar;
    }

    @Override // zc.a
    protected int b() {
        return 1024;
    }

    @Override // zc.a
    protected boolean e() {
        return false;
    }

    public p(int i, int i2, int i3) {
        super(i, i2, i3);
    }

    @Override // zc.a
    protected void f(View view, int i) {
        view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), view.getPaddingBottom());
    }
}
