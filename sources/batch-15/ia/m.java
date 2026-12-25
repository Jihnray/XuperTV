package ia;

import android.view.KeyEvent;
import android.view.View;
import com.module.view.HorizontalNavBar;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class m implements View.OnKeyListener {
    public final /* synthetic */ HorizontalNavBar a;
    public final /* synthetic */ int b;

    public /* synthetic */ m(HorizontalNavBar horizontalNavBar, int i) {
        this.a = horizontalNavBar;
        this.b = i;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        return HorizontalNavBar.b(this.a, this.b, view, i, keyEvent);
    }
}
