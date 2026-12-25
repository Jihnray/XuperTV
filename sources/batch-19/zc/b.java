package zc;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b extends a {
    public static b j(int i, int i2) {
        b bVar;
        if (i2 == 1) {
            bVar = new b(i, 2, 0);
        } else if (i2 == 2) {
            bVar = new b(i, 0, 2);
        } else {
            if (i2 != 3) {
                return null;
            }
            bVar = new b(i, 0, 0);
        }
        return bVar;
    }

    @Override // zc.a
    protected int b() {
        return 2;
    }

    @Override // zc.a
    protected boolean e() {
        return false;
    }

    public b(int i, int i2, int i3) {
        super(i, i2, i3);
    }

    @Override // zc.a
    protected void f(View view, int i) {
        view.getLayoutParams().height = i;
    }
}
