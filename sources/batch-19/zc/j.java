package zc;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class j extends a {
    public static j j(int i, int i2) {
        j jVar;
        if (i2 == 1) {
            jVar = new j(i, 32768, 0);
        } else if (i2 == 2) {
            jVar = new j(i, 0, 32768);
        } else {
            if (i2 != 3) {
                return null;
            }
            jVar = new j(i, 0, 0);
        }
        return jVar;
    }

    @Override // zc.a
    protected int b() {
        return 32768;
    }

    @Override // zc.a
    protected boolean e() {
        return false;
    }

    public j(int i, int i2, int i3) {
        super(i, i2, i3);
    }

    public static int k(View view) {
        return view.getMinimumHeight();
    }

    @Override // zc.a
    protected void f(View view, int i) {
        try {
            view.setMinimumHeight(i);
        } catch (Exception unused) {
        }
    }
}
