package ia;

import android.view.View;
import com.module.view.HorizontalNavBar;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class n implements View.OnFocusChangeListener {
    public final /* synthetic */ HorizontalNavBar a;
    public final /* synthetic */ int b;

    public /* synthetic */ n(HorizontalNavBar horizontalNavBar, int i) {
        this.a = horizontalNavBar;
        this.b = i;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        HorizontalNavBar.c(this.a, this.b, view, z);
    }
}
