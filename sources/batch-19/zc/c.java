package zc;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class c extends a {
    @Override // zc.a
    protected int b() {
        return 16;
    }

    @Override // zc.a
    protected boolean e() {
        return false;
    }

    public c(int i, int i2, int i3) {
        super(i, i2, i3);
    }

    @Override // zc.a
    public void a(View view) {
        if (!(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        if (i()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int iH = h();
            marginLayoutParams.rightMargin = iH;
            marginLayoutParams.leftMargin = iH;
            int iG = g();
            marginLayoutParams.bottomMargin = iG;
            marginLayoutParams.topMargin = iG;
            return;
        }
        super.a(view);
    }

    @Override // zc.a
    protected void f(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.bottomMargin = i;
        marginLayoutParams.topMargin = i;
        marginLayoutParams.rightMargin = i;
        marginLayoutParams.leftMargin = i;
    }
}
