package zc;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class l extends a {
    @Override // zc.a
    protected int b() {
        return 8;
    }

    @Override // zc.a
    protected boolean e() {
        return false;
    }

    public l(int i, int i2, int i3) {
        super(i, i2, i3);
    }

    @Override // zc.a
    public void a(View view) {
        if (i()) {
            int iH = h();
            int iG = g();
            view.setPadding(iH, iG, iH, iG);
            return;
        }
        super.a(view);
    }

    @Override // zc.a
    protected void f(View view, int i) {
        view.setPadding(i, i, i, i);
    }
}
