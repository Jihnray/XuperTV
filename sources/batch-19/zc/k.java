package zc;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class k extends a {
    public static k j(int i, int i2) {
        k kVar;
        if (i2 == 1) {
            kVar = new k(i, 8192, 0);
        } else if (i2 == 2) {
            kVar = new k(i, 0, 8192);
        } else {
            if (i2 != 3) {
                return null;
            }
            kVar = new k(i, 0, 0);
        }
        return kVar;
    }

    @Override // zc.a
    protected int b() {
        return 8192;
    }

    @Override // zc.a
    protected boolean e() {
        return true;
    }

    public k(int i, int i2, int i3) {
        super(i, i2, i3);
    }

    public static int k(View view) {
        return view.getMinimumWidth();
    }

    @Override // zc.a
    protected void f(View view, int i) {
        view.setMinimumWidth(i);
    }
}
