package zc;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class h extends a {
    public static h j(int i, int i2) {
        h hVar;
        if (i2 == 1) {
            hVar = new h(i, 65536, 0);
        } else if (i2 == 2) {
            hVar = new h(i, 0, 65536);
        } else {
            if (i2 != 3) {
                return null;
            }
            hVar = new h(i, 0, 0);
        }
        return hVar;
    }

    public static int k(View view) {
        try {
            return ((Integer) view.getClass().getMethod("getMaxHeight", new Class[0]).invoke(view, new Object[0])).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // zc.a
    protected int b() {
        return 65536;
    }

    @Override // zc.a
    protected boolean e() {
        return false;
    }

    public h(int i, int i2, int i3) {
        super(i, i2, i3);
    }

    @Override // zc.a
    protected void f(View view, int i) {
        try {
            view.getClass().getMethod("setMaxHeight", Integer.TYPE).invoke(view, Integer.valueOf(i));
        } catch (Exception unused) {
        }
    }
}
