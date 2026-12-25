package zc;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class i extends a {
    public static i j(int i, int i2) {
        i iVar;
        if (i2 == 1) {
            iVar = new i(i, 16384, 0);
        } else if (i2 == 2) {
            iVar = new i(i, 0, 16384);
        } else {
            if (i2 != 3) {
                return null;
            }
            iVar = new i(i, 0, 0);
        }
        return iVar;
    }

    public static int k(View view) {
        try {
            return ((Integer) view.getClass().getMethod("getMaxWidth", new Class[0]).invoke(view, new Object[0])).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // zc.a
    protected int b() {
        return 16384;
    }

    @Override // zc.a
    protected boolean e() {
        return true;
    }

    public i(int i, int i2, int i3) {
        super(i, i2, i3);
    }

    @Override // zc.a
    protected void f(View view, int i) {
        try {
            view.getClass().getMethod("setMaxWidth", Integer.TYPE).invoke(view, Integer.valueOf(i));
        } catch (Exception unused) {
        }
    }
}
