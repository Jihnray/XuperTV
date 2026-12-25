package zc;

import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class q extends a {
    public static q j(int i, int i2) {
        q qVar;
        if (i2 == 1) {
            qVar = new q(i, 4, 0);
        } else if (i2 == 2) {
            qVar = new q(i, 0, 4);
        } else {
            if (i2 != 3) {
                return null;
            }
            qVar = new q(i, 0, 0);
        }
        return qVar;
    }

    @Override // zc.a
    protected int b() {
        return 4;
    }

    @Override // zc.a
    protected boolean e() {
        return false;
    }

    @Override // zc.a
    protected void f(View view, int i) {
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            textView.setIncludeFontPadding(false);
            textView.setTextSize(0, i);
        }
    }

    public q(int i, int i2, int i3) {
        super(i, i2, i3);
    }
}
